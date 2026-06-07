package com.example.b3;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String token;

    private Instant expiryDate;

    private String deviceId;

    private Long userId;

    public RefreshToken() {
    }

    public RefreshToken(
            String token,
            Instant expiryDate,
            String deviceId,
            Long userId) {

        this.token = token;
        this.expiryDate = expiryDate;
        this.deviceId = deviceId;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public String getToken() {
        return token;
    }

    public Instant getExpiryDate() {
        return expiryDate;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public Long getUserId() {
        return userId;
    }
}