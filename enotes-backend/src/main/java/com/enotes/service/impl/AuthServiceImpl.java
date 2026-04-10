package com.enotes.service.impl;

import com.enotes.dto.AuthRequest;
import com.enotes.dto.AuthResponse;
import com.enotes.dto.RegisterRequest;
import com.enotes.entity.Role;
import com.enotes.entity.User;
import com.enotes.entity.VerificationToken;
import com.enotes.exception.BadRequestException;
import com.enotes.exception.ResourceNotFoundException;
import com.enotes.repository.RoleRepository;
import com.enotes.repository.UserRepository;
import com.enotes.repository.VerificationTokenRepository;
import com.enotes.security.JwtTokenProvider;
import com.enotes.service.AuthService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.UUID;

@Service
public class AuthServiceImpl implements AuthService {
  private final UserRepository userRepository;
  private final RoleRepository roleRepository;
  private final VerificationTokenRepository tokenRepository;
  private final PasswordEncoder passwordEncoder;
  private final AuthenticationManager authenticationManager;
  private final JwtTokenProvider jwtTokenProvider;
  private final MailService mailService;
  private final int tokenExpiryHours;

  public AuthServiceImpl(UserRepository userRepository,
                         RoleRepository roleRepository,
                         VerificationTokenRepository tokenRepository,
                         PasswordEncoder passwordEncoder,
                         AuthenticationManager authenticationManager,
                         JwtTokenProvider jwtTokenProvider,
                         MailService mailService,
                         @Value("${app.verification.tokenExpiryHours}") int tokenExpiryHours) {
    this.userRepository = userRepository;
    this.roleRepository = roleRepository;
    this.tokenRepository = tokenRepository;
    this.passwordEncoder = passwordEncoder;
    this.authenticationManager = authenticationManager;
    this.jwtTokenProvider = jwtTokenProvider;
    this.mailService = mailService;
    this.tokenExpiryHours = tokenExpiryHours;
  }

  @Override
  public void register(RegisterRequest request) {
    if (userRepository.existsByEmail(request.getEmail())) {
      throw new BadRequestException("Email already registered");
    }

    Role roleUser = roleRepository.findByName("ROLE_USER")
      .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_USER").build()));

    User user = User.builder()
      .name(request.getName())
      .email(request.getEmail())
      .password(passwordEncoder.encode(request.getPassword()))
      .enabled(false)
      .roles(Collections.singleton(roleUser))
      .build();

    User saved = userRepository.save(user);
    createAndSendVerification(saved);
  }

  @Override
  public AuthResponse login(AuthRequest request) {
    authenticationManager.authenticate(
      new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
    );

    User user = userRepository.findByEmail(request.getEmail())
      .orElseThrow(() -> new ResourceNotFoundException("User not found"));

    if (!user.isEnabled()) {
      throw new BadRequestException("Email not verified");
    }

    String token = jwtTokenProvider.generateToken(user.getEmail());
    return AuthResponse.builder().token(token).tokenType("Bearer").build();
  }

  @Override
  public void verifyEmail(String token) {
    VerificationToken verificationToken = tokenRepository.findByToken(token)
      .orElseThrow(() -> new BadRequestException("Invalid token"));

    if (verificationToken.getExpiryDate().isBefore(Instant.now())) {
      throw new BadRequestException("Token expired");
    }

    User user = verificationToken.getUser();
    user.setEnabled(true);
    userRepository.save(user);
    tokenRepository.delete(verificationToken);
  }

  @Override
  public void resendVerification(String email) {
    User user = userRepository.findByEmail(email)
      .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    if (user.isEnabled()) {
      throw new BadRequestException("User already verified");
    }
    createAndSendVerification(user);
  }

  private void createAndSendVerification(User user) {
    String token = UUID.randomUUID().toString();
    VerificationToken verificationToken = VerificationToken.builder()
      .token(token)
      .user(user)
      .expiryDate(Instant.now().plus(tokenExpiryHours, ChronoUnit.HOURS))
      .build();
    tokenRepository.save(verificationToken);
    mailService.sendVerificationEmail(user.getEmail(), token);
  }
}
