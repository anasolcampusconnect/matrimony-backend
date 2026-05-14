package com.app.matrimony.controller;

import com.app.matrimony.config.JwtUserDetails;
import com.app.matrimony.dto.*;
import com.app.matrimony.service.FamilyDetailsService;
import com.app.matrimony.service.UserImageService;
import com.app.matrimony.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService service;
    private final UserImageService imageService;
    private final FamilyDetailsService familyService;
    @PutMapping("/update/profile")
    public UserResponseDto update(@AuthenticationPrincipal JwtUserDetails details,@RequestBody UserRequestDto dto){
        return service.updateUser(details,dto);
    }
    @PostMapping("/upload-images")
    public List<UserImageResponseDto> uploadImages(@AuthenticationPrincipal JwtUserDetails details,
                                                   @RequestPart("files") List<MultipartFile> files
    ) {

        return imageService.uploadImages(details,files);
    }
    @DeleteMapping("/delete-image/{imageId}")
    public String deleteImage(@AuthenticationPrincipal JwtUserDetails details,
            @PathVariable Long imageId
    ) {

        return imageService.deleteImage(details,imageId);
    }
    @PutMapping("/update-image/{imageId}")
    public UserImageResponseDto updateImage(@AuthenticationPrincipal JwtUserDetails details,
            @PathVariable Long imageId,
            @RequestPart("file") MultipartFile file
    ) {
        return imageService.updateImage(
                details,
                imageId,
                file
        );
    }
    @GetMapping("/images")
    public List<UserImageResponseDto> getAllImages(

            @AuthenticationPrincipal
            JwtUserDetails details
    ) {

        return imageService.getAllImages(details);
    }
    @GetMapping("/image/{id}")
    public UserImageResponseDto getImage(@AuthenticationPrincipal JwtUserDetails details,@PathVariable Long id){
        return imageService.getImage(details,id);
    }
    @GetMapping("/brides/all")
    public Page<UserResponseDto> getAllBrides(@AuthenticationPrincipal JwtUserDetails details,
                                              @RequestParam(defaultValue = "0") int page,
                                              @RequestParam(defaultValue = "10") int size){
        return service.getallBrides(details,page,size);
    }
    @GetMapping("/grooms/all")
    public Page<UserResponseDto> getAllGrooms(@AuthenticationPrincipal JwtUserDetails details,
                                              @RequestParam(defaultValue = "0") int page,
                                              @RequestParam(defaultValue = "10") int size){
        return service.getallGrooms(details,page,size);
    }
    @GetMapping("/profile")
    public UserResponseDto getUserProfile(@AuthenticationPrincipal JwtUserDetails details){
        return service.getUserProfile(details);
    }
    @GetMapping("/profile/{profileId}")
    public UserResponseDto getProfile(@AuthenticationPrincipal JwtUserDetails details,
                                      @PathVariable String profileId){
        return service.getProfile(details,profileId);
    }
    @PostMapping("/family")
    public FamilyDetailsResponseDto familydetails(@AuthenticationPrincipal JwtUserDetails details,
                                                  @RequestBody FamilyDetailsRequestDto dto){
        return familyService.familyDetails(details,dto);
    }
    @GetMapping("/family/details")
    public FamilyDetailsResponseDto getFamilydetails(@AuthenticationPrincipal JwtUserDetails details){
        return familyService.getFamilyDetails(details);
    }
    @GetMapping("/family/{profileId}")
    public FamilyDetailsResponseDto getFamilyByProfileId(@AuthenticationPrincipal JwtUserDetails details
            ,@PathVariable String profileId){
        return familyService.getFamilyProfile(details,profileId);
    }
    @PostMapping("/resetPassword")
    public String resetPassword(@AuthenticationPrincipal JwtUserDetails details,@RequestBody ChangePasswordRequestDto dto){
        return service.changePassword(details,dto);
    }
    @PostMapping("/logout")
    public String logout(@AuthenticationPrincipal JwtUserDetails details,
                         @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7);
        return service.logout(
                details,
                token
        );
    }

    @PostMapping("/filter")
    public Page<UserResponseDto> filterProfiles(@RequestParam(defaultValue = "0") int page,
                                                @RequestParam(defaultValue = "10") int size,
                                                @RequestBody ProfileFilterRequestDto request) {
        return service.filterProfiles(page,size,request);
    }
}
