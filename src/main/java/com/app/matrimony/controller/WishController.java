package com.app.matrimony.controller;

import com.app.matrimony.config.JwtUserDetails;
import com.app.matrimony.dto.WishlistRequestDto;
import com.app.matrimony.dto.WishlistResponseDto;
import com.app.matrimony.service.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
public class WishController {
    private final WishlistService service;
    @PostMapping("/add")
    public WishlistResponseDto add(@AuthenticationPrincipal JwtUserDetails details,@RequestBody WishlistRequestDto dto){
        return service.add(details,dto);
    }
    @GetMapping("/all")
    public Page<WishlistResponseDto> getAll(@AuthenticationPrincipal JwtUserDetails details,
                                            @RequestParam(defaultValue = "0") int page,
                                            @RequestParam(defaultValue = "10") int size){
        return service.getAll(details,page,size);
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@AuthenticationPrincipal JwtUserDetails details,@PathVariable Long id){
        return service.deleteById(details,id);
    }
    @GetMapping("/{id}")
    public WishlistResponseDto getById(@AuthenticationPrincipal JwtUserDetails details,@PathVariable Long id){
        return service.getById(details,id);
    }
}
