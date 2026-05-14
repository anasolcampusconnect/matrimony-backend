package com.app.matrimony.repository;

import com.app.matrimony.entity.IndianState;
import com.app.matrimony.entity.State;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StateRepository extends JpaRepository<State, Long> {
    Optional<State> findByName(IndianState name);
}