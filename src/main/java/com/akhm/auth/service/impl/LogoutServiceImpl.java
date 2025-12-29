package com.akhm.auth.service.impl;

import com.akhm.auth.service.LogoutService;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class LogoutServiceImpl implements LogoutService {

    private final Set<String> blacklistedTokens = new HashSet<>();

    @Override
    public void logoutToken(String token) {
        blacklistedTokens.add(token);
    }

    @Override
    public boolean isTokenBlacklisted(String token) {
        return blacklistedTokens.contains(token);
    }
}
