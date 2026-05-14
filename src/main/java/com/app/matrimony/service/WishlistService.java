package com.app.matrimony.service;

import com.app.matrimony.config.JwtUserDetails;
import com.app.matrimony.dto.WishlistRequestDto;
import com.app.matrimony.dto.WishlistResponseDto;
import com.app.matrimony.entity.Wishlist;
import com.app.matrimony.exception.AlreadyExistsException;
import com.app.matrimony.exception.BadRequestException;
import com.app.matrimony.exception.NotFoundException;
import com.app.matrimony.repository.WishlistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class WishlistService {
    private final WishlistRepository wishlistRepository;

    public WishlistResponseDto add(JwtUserDetails details, WishlistRequestDto dto){
        if(wishlistRepository.existsByUserIdAndTargetUserId(details.getId(),dto.getTargetUserId())){
            throw new AlreadyExistsException("Already in the wished profiles");
        }
        Wishlist wish=new Wishlist();
        wish.setTargetUserId(dto.getTargetUserId());
        wish.setUserId(details.getId());
        wish.setCreatedAt(LocalDateTime.now());
        Wishlist saved=wishlistRepository.save(wish);
        return maptoDto(saved);
    }
    public Page<WishlistResponseDto> getAll(JwtUserDetails details,int page,int size){
        Pageable pageable= PageRequest.of(page,size,Sort.by("id").descending());
        Page<Wishlist> wish=wishlistRepository.findAll(pageable);
        return wish.map(this::maptoDto);
    }
    public WishlistResponseDto getById(JwtUserDetails details,Long id){
        Wishlist wish=wishlistRepository.findById(id)
                .orElseThrow(()->new NotFoundException("Profile not found in wish profiles"));
        return maptoDto(wish);
    }
    public String deleteById(JwtUserDetails details,Long id){
        Wishlist wish=wishlistRepository.findById(id)
                .orElseThrow(()->new NotFoundException("Profile not found in wish profiles"));
        if(!wish.getUserId().equals(details.getId())){
            throw new BadRequestException("You cannot remove");
        }
        wishlistRepository.deleteById(id);
        return "Profile removed from the wished profiles";
    }
    private WishlistResponseDto maptoDto(Wishlist wish){
        return WishlistResponseDto.builder()
                .id(wish.getId())
                .userId(wish.getUserId())
                .targetUserId(wish.getTargetUserId())
                .createdAt(wish.getCreatedAt())
                .build();
    }
}
