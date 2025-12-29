package com.akhm.auth.service;

public interface LogoutService {
    void logoutToken(String token);
    boolean isTokenBlacklisted(String token);
}
