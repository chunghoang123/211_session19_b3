package com.example.b3;

import jakarta.transaction.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

public class RefreshTokenService {

    private final RefreshTokenRepository repository;

    public RefreshTokenService(
            RefreshTokenRepository repository) {

        this.repository = repository;
    }

    public RefreshToken createRefreshToken(
            Long userId,
            String deviceId) {

        if (deviceId == null ||
                deviceId.isBlank()) {

            deviceId = UUID.randomUUID()
                    .toString();
        }

        RefreshToken token =
                new RefreshToken(
                        UUID.randomUUID().toString(),
                        Instant.now()
                                .plus(7,
                                        ChronoUnit.DAYS),
                        deviceId,
                        userId
                );

        return repository.save(token);
    }

    @Transactional
    public void logoutCurrentDevice(
            Long userId,
            String deviceId) {

        repository.deleteByUserIdAndDeviceId(
                userId,
                deviceId);
    }

    @Transactional
    public void logoutAllDevices(
            Long userId) {

        repository.deleteByUserId(userId);
    }

    public void cleanExpiredTokens() {

        repository.findAll()
                .stream()
                .filter(token ->
                        token.getExpiryDate()
                                .isBefore(
                                        Instant.now()))
                .forEach(repository::delete);
    }
}