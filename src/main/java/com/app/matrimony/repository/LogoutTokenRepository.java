package com.app.matrimony.repository;

import com.app.matrimony.entity.LogoutToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LogoutTokenRepository
        extends JpaRepository<LogoutToken, Long> {

    boolean existsByToken(String token);
}