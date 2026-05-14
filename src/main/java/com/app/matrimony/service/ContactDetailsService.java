package com.app.matrimony.service;

import com.app.matrimony.config.JwtUserDetails;
import com.app.matrimony.dto.*;
import com.app.matrimony.entity.*;
import com.app.matrimony.exception.NotFoundException;
import com.app.matrimony.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ContactDetailsService {

    private final ContactDetailsRepository repository;
    private final UserRepository userRepository;
    private final SubscriptionService service;

    public ContactDetailsResponseDto saveOrUpdate(
            JwtUserDetails details,
            ContactDetailsRequestDto request) {
        Long userId = details.getId();
        ContactDetails contact = repository.findByUserId(userId);
        MatrimonyUser user1 = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
        if (contact == null) {
            contact = new ContactDetails();

            MatrimonyUser user = userRepository.findById(userId)
                    .orElseThrow(() -> new NotFoundException("User not found"));

            contact.setUser(user);
        }
        contact.setPhoneNumber(request.getPhoneNumber());
        contact.setAlternatePhoneNumber(request.getAlternatePhoneNumber());
        contact.setEmail(request.getEmail());
        contact.setAddress(request.getAddress());
        contact.setCity(request.getCity());
        contact.setState(IndianState.valueOf(request.getState().toUpperCase()));
        contact.setDistrict(request.getDistrict());
        contact.setCountry(request.getCountry());
        contact.setPincode(request.getPincode());
        user1.setState(IndianState.valueOf(request.getState().toUpperCase()));
        user1.setDistrict(request.getDistrict());
        userRepository.save(user1);
        ContactDetails saved = repository.save(contact);

        return mapToResponse(saved);
    }

    public ContactDetailsResponseDto getContactDetails(JwtUserDetails details) {
        ContactDetails contact = repository.findByUserId(details.getId());
        if (contact == null) {
            throw new NotFoundException("Contact details not found");
        }
        return mapToResponse(contact);
    }
    public ContactDetailsResponseDto getContactProfile(JwtUserDetails details,String profileId) {
        service.validateAndConsume(details.getId(),profileId);
        ContactDetails contact = repository.findByUserProfileId(profileId).
                orElseThrow(()->new NotFoundException("User contact details not fount"));
        return mapToResponse(contact);
    }

    private ContactDetailsResponseDto mapToResponse(ContactDetails c) {
        return ContactDetailsResponseDto.builder()
                .id(c.getId())
                .phoneNumber(c.getPhoneNumber())
                .alternatePhoneNumber(c.getAlternatePhoneNumber())
                .email(c.getEmail())
                .address(c.getAddress())
                .city(c.getCity())
                .state(c.getState().name())
                .district(c.getDistrict())
                .country(c.getCountry())
                .pincode(c.getPincode())
                .build();
    }
}