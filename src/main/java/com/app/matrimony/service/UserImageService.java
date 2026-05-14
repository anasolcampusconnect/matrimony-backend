package com.app.matrimony.service;

import com.app.matrimony.config.JwtUserDetails;
import com.app.matrimony.dto.UserImageResponseDto;
import com.app.matrimony.entity.MatrimonyUser;
import com.app.matrimony.entity.UserImage;
import com.app.matrimony.exception.BadRequestException;
import com.app.matrimony.exception.ImageException;
import com.app.matrimony.exception.NotFoundException;
import com.app.matrimony.repository.UserImageRepository;
import com.app.matrimony.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserImageService {

    private final S3Service s3Service;

    private final UserRepository userRepository;

    private final UserImageRepository userImageRepository;

    public List<UserImageResponseDto> uploadImages(
            JwtUserDetails details,
            List<MultipartFile> files
    ) {

        if (files == null || files.isEmpty()) {

            throw new NotFoundException(
                    "Please upload atleast one image"
            );
        }

        if (files.size() > 4) {

            throw new BadRequestException(
                    "Maximum 4 images allowed"
            );
        }

        MatrimonyUser user =
                userRepository
                        .findByProfileId(details.getProfileId())
                        .orElseThrow(() ->
                                new NotFoundException("User Not Found"));

        // Existing Images Count
        int existingImages =
                user.getImages() == null
                        ? 0
                        : user.getImages().size();

        // Max 4 Images Validation
        if (existingImages + files.size() > 4) {

            throw new BadRequestException(
                    "User can upload only 4 images"
            );
        }

        List<UserImageResponseDto> response =
                new ArrayList<>();

        for (MultipartFile file : files) {

            // Upload To S3
            String imageUrl =
                    s3Service.uploadFile(file);

            // Save Image
            UserImage userImage =
                    UserImage.builder()
                            .imageUrl(imageUrl)
                            .user(user)
                            .build();

            UserImage savedImage =
                    userImageRepository.save(userImage);

            // Response DTO
            UserImageResponseDto dto =
                    UserImageResponseDto.builder()
                            .id(savedImage.getId())
                            .imageUrl(savedImage.getImageUrl())
                            .userid(user.getId())
                            .build();

            response.add(dto);
        }

        return response;
    }

    public String deleteImage(
            JwtUserDetails details,
            Long imageId
    ) {

        MatrimonyUser user =
                userRepository
                        .findByProfileId(details.getProfileId())
                        .orElseThrow(() ->
                                new NotFoundException("User Not Found"));

        UserImage image =
                userImageRepository.findById(imageId)
                        .orElseThrow(() ->
                                new NotFoundException("Image Not Found"));

        // Check Ownership
        if (!image.getUser()
                .getId()
                .equals(user.getId())) {

            throw new BadRequestException(
                    "You cannot delete this image"
            );
        }

        // Delete From S3
        s3Service.deleteFile(
                image.getImageUrl()
        );

        // Delete From Database
        userImageRepository.delete(image);

        return "Image Deleted Successfully";
    }
    public UserImageResponseDto updateImage(
            JwtUserDetails details,
            Long imageId,
            MultipartFile file
    ) {

        // Find User
        MatrimonyUser user =
                userRepository
                        .findByProfileId(details.getProfileId())
                        .orElseThrow(() ->
                                new NotFoundException("User Not Found"));

        // Find Image
        UserImage image =
                userImageRepository.findById(imageId)
                        .orElseThrow(() ->
                                new NotFoundException("Image Not Found"));

        // Check Ownership
        if (!image.getUser()
                .getId()
                .equals(user.getId())) {

            throw new BadRequestException(
                    "You cannot update this image"
            );
        }

        // Delete Old Image From S3
        s3Service.deleteFile(
                image.getImageUrl()
        );

        // Upload New Image
        String newImageUrl =
                s3Service.uploadFile(file);

        // Update DB
        image.setImageUrl(newImageUrl);

        UserImage updatedImage =
                userImageRepository.save(image);

        // Response
        return UserImageResponseDto.builder()
                .id(updatedImage.getId())
                .imageUrl(updatedImage.getImageUrl())
                .userid(user.getId())
                .build();
    }
    public List<UserImageResponseDto> getAllImages(
            JwtUserDetails details
    ) {

        // Find User
        MatrimonyUser user =
                userRepository
                        .findByProfileId(details.getProfileId())
                        .orElseThrow(() ->
                                new NotFoundException("User Not Found"));

        // Get Images
        List<UserImage> images = user.getImages();

        // Convert To DTO
        return images.stream()

                .map(image -> UserImageResponseDto.builder()

                        .id(image.getId())

                        .imageUrl(image.getImageUrl())

                        .userid(user.getId())

                        .build())

                .toList();
    }
    public UserImageResponseDto getImage(
            JwtUserDetails details,Long Id
    ) {
        MatrimonyUser user =
                userRepository
                        .findByProfileId(details.getProfileId())
                        .orElseThrow(() ->
                                new NotFoundException("User Not Found"));
        // Find User
        UserImage image =
                userImageRepository.findById(Id)
                        .orElseThrow(() ->
                                new NotFoundException("Image Not Found"));

        // Check Ownership
        if (!image.getUser()
                .getId()
                .equals(user.getId())) {

            throw new BadRequestException(
                    "You cannot see this image"
            );
        }
        // Convert To DTO
        return UserImageResponseDto.builder()
                .id(image.getId())
                .imageUrl(image.getImageUrl())
                .userid(user.getId())
                .build();
    }
}