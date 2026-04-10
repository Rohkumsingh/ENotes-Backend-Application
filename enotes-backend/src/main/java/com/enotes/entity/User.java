package com.enotes.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 100)
  private String name;

  @Column(nullable = false, unique = true, length = 150)
  private String email;

  @Column(nullable = false)
  private String password;

  @Column(nullable = false)
  private boolean enabled;

  @ManyToMany(fetch = FetchType.EAGER)
  @JoinTable(
    name = "user_roles",
    joinColumns = @JoinColumn(name = "user_id"),
    inverseJoinColumns = @JoinColumn(name = "role_id")
  )
  private Set<Role> roles = new HashSet<>();

  public User() {
  }

  public User(Long id, String name, String email, String password, boolean enabled, Set<Role> roles) {
    this.id = id;
    this.name = name;
    this.email = email;
    this.password = password;
    this.enabled = enabled;
    this.roles = roles != null ? roles : new HashSet<>();
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public String getPassword() { return password; }
  public void setPassword(String password) { this.password = password; }
  public boolean isEnabled() { return enabled; }
  public void setEnabled(boolean enabled) { this.enabled = enabled; }
  public Set<Role> getRoles() { return roles; }
  public void setRoles(Set<Role> roles) { this.roles = roles; }

  public static Builder builder() { return new Builder(); }

  public static class Builder {
    private Long id;
    private String name;
    private String email;
    private String password;
    private boolean enabled;
    private Set<Role> roles = new HashSet<>();

    public Builder id(Long id) { this.id = id; return this; }
    public Builder name(String name) { this.name = name; return this; }
    public Builder email(String email) { this.email = email; return this; }
    public Builder password(String password) { this.password = password; return this; }
    public Builder enabled(boolean enabled) { this.enabled = enabled; return this; }
    public Builder roles(Set<Role> roles) { this.roles = roles; return this; }

    public User build() { return new User(id, name, email, password, enabled, roles); }
  }
}
