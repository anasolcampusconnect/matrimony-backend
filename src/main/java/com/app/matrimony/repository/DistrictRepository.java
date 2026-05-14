package com.app.matrimony.repository;

import com.app.matrimony.entity.District;
import com.app.matrimony.entity.State;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DistrictRepository extends JpaRepository<District, Long> {
    List<District> findByState(State state);
}