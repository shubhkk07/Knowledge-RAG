package com.unify.voiceagent.voiceagent.service;

import com.unify.voiceagent.voiceagent.entity.StoredFile;
import com.unify.voiceagent.voiceagent.entity.Users;
import com.unify.voiceagent.voiceagent.repository.UploadFileRepo;
import com.unify.voiceagent.voiceagent.security.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UploadFileService {

    private final UploadFileRepo uploadFileRepo;

    public Map<StoredFile, MultipartFile> storeFile(Map<String, MultipartFile> fileMap, Long userId){

        if(fileMap.isEmpty()){
            throw new RuntimeException("Something went wrong");
        }
        List<StoredFile> files = new ArrayList<>();

        fileMap.forEach((key, value) -> {
            StoredFile file = StoredFile.builder()
                    .fileName(value.getOriginalFilename())
                    .storagePath(key)
                    .user(Users.builder().id(userId).build())
                    .build();
            files.add(file);
        });
        List<StoredFile> savedFiles = uploadFileRepo.saveAll(files);

        Map<StoredFile, MultipartFile> data = savedFiles.stream().collect(Collectors.toMap(
                Function.identity(),b->fileMap.get(b.getStoragePath())));

        return data;
    }
}
