package com.itsMicah.app.services;

import com.google.cloud.storage.*;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class GoogleStorageService {

    final static private String bucketName = System.getenv("STORAGE_BUCKET");

    @SneakyThrows
    public Blob createFile(com.itsMicah.app.domain.File file, MultipartFile fileData) {
        Storage storage = this.getGoogleStorage();
        String objectName = file.getName();
        BlobId blobId = BlobId.of(bucketName, objectName);

        BlobInfo blobInfo = BlobInfo.newBuilder(blobId).setContentType("image/" + file.getType()).build();
        return storage.create(blobInfo, fileData.getBytes());
    }

    @SneakyThrows
    public Blob createFile(com.itsMicah.app.domain.File file, MultipartFile fileData, String bucketName) {
        Storage storage = this.getGoogleStorage();
        String objectName = file.getName();
        BlobId blobId = BlobId.of(bucketName, objectName);

        BlobInfo blobInfo = BlobInfo.newBuilder(blobId).setContentType("image/" + file.getType()).build();
        return storage.create(blobInfo, fileData.getBytes());
    }

    public void deleteFile(com.itsMicah.app.domain.File file) {
        Storage storage = StorageOptions.newBuilder().setProjectId("website-317315").build().getService();
        storage.delete(bucketName, file.getName());
    }

    private Storage getGoogleStorage() {
        return StorageOptions.newBuilder().setProjectId("website-317315").build().getService();
    }

}
