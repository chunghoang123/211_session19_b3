package com.example.b3;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository
        extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken>
    findByToken(String token);

    void deleteByUserId(Long userId);

    void deleteByUserIdAndDeviceId(
            Long userId,
            String deviceId);
}