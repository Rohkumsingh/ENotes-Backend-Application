package com.enotes.security.oauth;

import com.enotes.entity.Role;
import com.enotes.entity.User;
import com.enotes.repository.RoleRepository;
import com.enotes.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.UUID;

@Service
public class OAuth2UserService extends DefaultOAuth2UserService {
  private final UserRepository userRepository;
  private final RoleRepository roleRepository;
  private final PasswordEncoder passwordEncoder;

  public OAuth2UserService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.roleRepository = roleRepository;
    this.passwordEncoder = passwordEncoder;
  }

  @Override
  public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
    OAuth2User user = super.loadUser(userRequest);
    String email = user.getAttribute("email");
    String name = user.getAttribute("name");

    if (email != null && userRepository.findByEmail(email).isEmpty()) {
      Role roleUser = roleRepository.findByName("ROLE_USER")
        .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_USER").build()));

      User newUser = User.builder()
        .name(name != null ? name : "User")
        .email(email)
        .password(passwordEncoder.encode(UUID.randomUUID().toString()))
        .enabled(true)
        .roles(Collections.singleton(roleUser))
        .build();
      userRepository.save(newUser);
    }

    return user;
  }
}
