package com.example.b3;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final RefreshTokenService service;

    public AuthController(
            RefreshTokenService service) {

        this.service = service;
    }

    @PostMapping("/logout")
    public String logout(
            @RequestParam Long userId,
            @RequestParam String deviceId) {

        service.logoutCurrentDevice(
                userId,
                deviceId);

        return "Logout current device success";
    }

    @PostMapping("/logoutAllDevices")
    public String logoutAllDevices(
            @RequestParam Long userId) {

        service.logoutAllDevices(userId);

        return "Logout all devices success";
    }
}