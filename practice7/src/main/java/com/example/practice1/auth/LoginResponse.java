package com.example.practice1.auth;
public record LoginResponse(String token, String type, long expiresInMinutes) {}
