package com.app.matrimony.controller;


import com.app.matrimony.config.JwtUserDetails;
import com.app.matrimony.dto.SubscriptionRequest;
import com.app.matrimony.dto.SubscriptionResponse;
import com.app.matrimony.dto.UserSubscriptionRequest;
import com.app.matrimony.dto.UserSubscriptionResponse;
import com.app.matrimony.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subscription")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService service;

    @PostMapping("/create")
    public SubscriptionResponse createPlan(@RequestBody SubscriptionRequest dto){
        return service.create(dto);
    }
    @GetMapping("/all")
    public Page<SubscriptionResponse> getAll(@AuthenticationPrincipal JwtUserDetails details,
                                             @RequestParam(defaultValue="0") int page,
                                             @RequestParam(defaultValue="10") int size){
        return service.getAll(details,page,size);
    }
}