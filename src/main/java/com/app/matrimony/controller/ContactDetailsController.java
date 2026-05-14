package com.app.matrimony.controller;
import com.app.matrimony.config.JwtUserDetails;
import com.app.matrimony.dto.*;
import com.app.matrimony.service.ContactDetailsService;
import com.app.matrimony.service.LocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor
public class ContactDetailsController {

    private final ContactDetailsService service;
    private final LocationService location;

    @PostMapping("details/post")
    public ResponseEntity<ContactDetailsResponseDto> saveOrUpdate(
            @AuthenticationPrincipal JwtUserDetails userDetails,
            @RequestBody ContactDetailsRequestDto request) {

        return ResponseEntity.ok(service.saveOrUpdate(userDetails, request));
    }

    @GetMapping("/details")
    public ResponseEntity<ContactDetailsResponseDto> getDetails(
            @AuthenticationPrincipal JwtUserDetails userDetails) {

        return ResponseEntity.ok(service.getContactDetails(userDetails));
    }

    @GetMapping("/details/{profileId}")
    public ResponseEntity<ContactDetailsResponseDto> getDetails(
            @AuthenticationPrincipal JwtUserDetails userDetails,@PathVariable String profileId) {

        return ResponseEntity.ok(service.getContactProfile(userDetails,profileId));
    }
    @GetMapping("/districts/{state}")
    public ResponseEntity<List<String>> getDistricts(@PathVariable String state) {
        return ResponseEntity.ok(location.getDistrictsByState(state));
    }
}