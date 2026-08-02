package org.mahj.feelbit.auth.dto;

public record AuthResponse(String accessToken, String refreshToken, String username) {}
