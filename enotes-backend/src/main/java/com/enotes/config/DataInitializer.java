package com.enotes.config;

import com.enotes.entity.Role;
import com.enotes.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
  private final RoleRepository roleRepository;

  public DataInitializer(RoleRepository roleRepository) {
    this.roleRepository = roleRepository;
  }

  @Override
  public void run(String... args) {
    roleRepository.findByName("ROLE_USER")
      .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_USER").build()));
    roleRepository.findByName("ROLE_ADMIN")
      .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_ADMIN").build()));
  }
}
