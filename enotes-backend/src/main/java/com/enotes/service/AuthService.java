package com.enotes.service;

import com.enotes.dto.AuthRequest;
import com.enotes.dto.AuthResponse;
import com.enotes.dto.RegisterRequest;

public interface AuthService {
  void register(RegisterRequest request);
  AuthResponse login(AuthRequest request);
  void verifyEmail(String token);
  void resendVerification(String email);
}
