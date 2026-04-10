package com.enotes.service.impl;

import com.enotes.entity.User;
import com.enotes.exception.ResourceNotFoundException;
import com.enotes.repository.UserRepository;
import com.enotes.security.UserPrincipal;
import com.enotes.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
  private final UserRepository userRepository;

  public UserServiceImpl(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  public User getCurrentUser() {
    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    if (auth == null || !(auth.getPrincipal() instanceof UserPrincipal principal)) {
      throw new ResourceNotFoundException("User not authenticated");
    }
    return userRepository.findById(principal.getId())
      .orElseThrow(() -> new ResourceNotFoundException("User not found"));
  }
}
