package com.unify.voiceagent.voiceagent.service;

import com.unify.voiceagent.voiceagent.config.EmitterRegistry;
import com.unify.voiceagent.voiceagent.entity.StoredFile;
import com.unify.voiceagent.voiceagent.security.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class EmbeddingService {

    private final VectorStore vectorStore;
    private final EmbeddingModel embeddingModel;
    private final EmitterRegistry emitterRegistry;
    private final LocalStorageService localStorageService;
    private final UploadFileService uploadFileService;

    public float[] getEmbeddings(String text){
        return embeddingModel.embed(text);
    }

    public void ingestData(String data){
        Document document = new Document(data);
        vectorStore.add(List.of(document));
    }

    public String uploadFilesInVectorDb(List<MultipartFile> files) {
        if(files.isEmpty()){
            throw new RuntimeException("No Files found");
        }
        String jobId = UUID.randomUUID().toString();
        Long userId = SecurityUtils.getUserId();

        CompletableFuture.supplyAsync(()-> localStorageService.uploadMultipleFiles(files))
                .thenApplyAsync((fd) ->uploadFileService.storeFile(fd, userId))
                .thenAcceptAsync((data)->{
                    List<Document> chunkList = new ArrayList<>();
                    for(Map.Entry<StoredFile,MultipartFile> m: data.entrySet()){
                        if(m.getValue().isEmpty()){
                            continue;
                        }
                        PagePdfDocumentReader reader = new PagePdfDocumentReader(m.getValue().getResource());
                        List<Document> docs = reader.get();
                        TokenTextSplitter splitter = TokenTextSplitter.builder()
                                .withChunkSize(200)
                                .build();
                        List<Document> chunks = splitter.apply(docs);
                        chunks.forEach((c)-> {
                            c.getMetadata().put("fileId", m.getKey().getId());
                            c.getMetadata().put("fileName", Objects.requireNonNull(m.getKey().getFileName()));
                        });
                        chunkList.addAll(chunks);
                    }
                    if(chunkList.isEmpty()){
                        throw new RuntimeException("something went wrong");
                    }
                    vectorStore.add(chunkList);
                }).whenComplete((result,ex)->{
                    if(ex != null){
                        try {
                            emitterRegistry.sendProgressToClient(jobId,"FAILED", "something went wrong, "+ex.getMessage());
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                        //close emitter
                        emitterRegistry.closeEmitter(jobId);
                        throw new RuntimeException("Getting error in processing upload.");
                    }
                    //success;
                    try {
                        emitterRegistry.sendProgressToClient(jobId,"SUCCESS", "completed");
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    //close emitter
                    emitterRegistry.closeEmitter(jobId);
                });
        return jobId;
    }


    public List<Document> findRelevantDocuments(String prompt) {
        return vectorStore.similaritySearch(SearchRequest.builder()
                .query(prompt)
                .topK(2)
                .build());
    }
}
