package com.app.matrimony.service;

import com.app.matrimony.entity.District;
import com.app.matrimony.entity.IndianState;
import com.app.matrimony.entity.State;
import com.app.matrimony.repository.DistrictRepository;
import com.app.matrimony.repository.StateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationService {

    private final StateRepository stateRepository;

    private final DistrictRepository districtRepository;

    public List<String> getDistrictsByState(String stateName) {

        State state = stateRepository
                .findByName(IndianState.valueOf(stateName.toUpperCase()))
                .orElseThrow(() -> new RuntimeException("State not found"));

        List<District> districts = districtRepository.findByState(state);

        return districts.stream()
                .map(District::getName)
                .toList();
    }
}