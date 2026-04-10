package com.enotes.controller;

import com.enotes.dto.*;
import com.enotes.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
  private final AuthService authService;

  public AuthController(AuthService authService) {
    this.authService = authService;
  }

  @PostMapping("/register")
  public ResponseEntity<ApiResponse<String>> register(@Valid @RequestBody RegisterRequest request) {
    authService.register(request);
    return ResponseEntity.ok(ApiResponse.<String>builder().success(true).message("Registered. Verify email.").build());
  }

  @PostMapping("/login")
  public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody AuthRequest request) {
    AuthResponse response = authService.login(request);
    return ResponseEntity.ok(ApiResponse.<AuthResponse>builder().success(true).message("Login successful").data(response).build());
  }

  @GetMapping("/verify")
  public ResponseEntity<ApiResponse<String>> verify(@RequestParam String token) {
    authService.verifyEmail(token);
    return ResponseEntity.ok(ApiResponse.<String>builder().success(true).message("Email verified").build());
  }

  @PostMapping("/resend")
  public ResponseEntity<ApiResponse<String>> resend(@RequestParam String email) {
    authService.resendVerification(email);
    return ResponseEntity.ok(ApiResponse.<String>builder().success(true).message("Verification email sent").build());
  }
}
