package com.app.matrimony.service;

import com.app.matrimony.exception.ImageException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class S3Service {

    private final S3Client s3client;

    @Value("${aws-bucket}")
    private String bucketname;

    public String uploadFile(MultipartFile file) {

        try {

            String filename =
                    UUID.randomUUID()
                            + "_"
                            + file.getOriginalFilename();

            PutObjectRequest request =
                    PutObjectRequest.builder()
                            .bucket(bucketname)
                            .key(filename)
                            .contentType(file.getContentType())
                            .build();

            s3client.putObject(
                    request,
                    RequestBody.fromBytes(file.getBytes())
            );

            return "https://"
                    + bucketname
                    + ".s3.amazonaws.com/"
                    + filename;

        } catch (Exception e) {

            log.error("S3 Upload Failed", e);

            throw new ImageException(
                    "Failed to upload image : "
                            + e.getMessage()
            );
        }
    }

    public void deleteFile(String photo) {

        try {

            String image = extractphoto(photo);

            DeleteObjectRequest request =
                    DeleteObjectRequest.builder()
                            .bucket(bucketname)
                            .key(image)
                            .build();

            s3client.deleteObject(request);

        } catch (Exception e) {

            log.error("Failed to delete file", e);

            throw new ImageException(
                    "Failed to delete file"
            );
        }
    }

    private String extractphoto(String photo) {

        if (photo == null || !photo.contains("/")) {

            throw new ImageException("Invalid photo");
        }

        return photo.substring(
                photo.lastIndexOf("/") + 1
        );
    }
}