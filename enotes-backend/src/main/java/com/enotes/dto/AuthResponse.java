package com.enotes.dto;

public class AuthResponse {
  private String token;
  private String tokenType;

  public AuthResponse() {
  }

  public AuthResponse(String token, String tokenType) {
    this.token = token;
    this.tokenType = tokenType;
  }

  public String getToken() { return token; }
  public void setToken(String token) { this.token = token; }
  public String getTokenType() { return tokenType; }
  public void setTokenType(String tokenType) { this.tokenType = tokenType; }

  public static Builder builder() { return new Builder(); }

  public static class Builder {
    private String token;
    private String tokenType;

    public Builder token(String token) { this.token = token; return this; }
    public Builder tokenType(String tokenType) { this.tokenType = tokenType; return this; }
    public AuthResponse build() { return new AuthResponse(token, tokenType); }
  }
}
