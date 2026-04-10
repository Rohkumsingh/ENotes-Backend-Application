package com.enotes.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "verification_tokens")
public class VerificationToken {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true)
  private String token;

  @OneToOne(optional = false)
  @JoinColumn(name = "user_id")
  private User user;

  @Column(nullable = false)
  private Instant expiryDate;

  public VerificationToken() {
  }

  public VerificationToken(Long id, String token, User user, Instant expiryDate) {
    this.id = id;
    this.token = token;
    this.user = user;
    this.expiryDate = expiryDate;
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getToken() { return token; }
  public void setToken(String token) { this.token = token; }
  public User getUser() { return user; }
  public void setUser(User user) { this.user = user; }
  public Instant getExpiryDate() { return expiryDate; }
  public void setExpiryDate(Instant expiryDate) { this.expiryDate = expiryDate; }

  public static Builder builder() { return new Builder(); }

  public static class Builder {
    private Long id;
    private String token;
    private User user;
    private Instant expiryDate;

    public Builder id(Long id) { this.id = id; return this; }
    public Builder token(String token) { this.token = token; return this; }
    public Builder user(User user) { this.user = user; return this; }
    public Builder expiryDate(Instant expiryDate) { this.expiryDate = expiryDate; return this; }

    public VerificationToken build() {
      return new VerificationToken(id, token, user, expiryDate);
    }
  }
}
