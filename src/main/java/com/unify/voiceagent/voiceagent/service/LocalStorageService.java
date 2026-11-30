package com.unify.voiceagent.voiceagent.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.*;

@Service
public class LocalStorageService {

    private final Path fileStorageLocation;

    public LocalStorageService(@Value("${file.upload-dir:./uploads}") String uploadDir) {
        this.fileStorageLocation = Paths.get(uploadDir).toAbsolutePath().normalize();
        try{
            Files.createDirectories(this.fileStorageLocation);
        } catch (IOException e) {
            throw new RuntimeException("not able to create the directory "+ e.getMessage());
        }
    }

    public String uploadFile(MultipartFile file){
        return saveFileToDisk(file);
    }

    public Map<String, MultipartFile> uploadMultipleFiles(List<MultipartFile> files){
        Map<String, MultipartFile> fileData = new HashMap<>();
        for( MultipartFile f: files){
            fileData.put(saveFileToDisk(f),f);
        }
        return fileData;
    }


    public String saveFileToDisk(MultipartFile file){
        if(file.isEmpty()){
            throw new RuntimeException("Cannot store an empty file.");
        }
        String originalFileName = file.getOriginalFilename();
        String fileName = UUID.randomUUID() + "_" + originalFileName;

        try{
            if (fileName.contains("..")) {
                throw new RuntimeException("Filename contains invalid path sequence: " + originalFileName);
            }
            Path targetLocation = this.fileStorageLocation.resolve(fileName);
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);
            return "/uploads/" + fileName;

        }catch(Exception ex){
            throw new RuntimeException("Could not store file " + fileName + ". Please try again!", ex);
        }
    }
}
