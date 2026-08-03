package feelbit.auth;

public record AuthResponse(String accessToken, String refreshToken, String username) {}
