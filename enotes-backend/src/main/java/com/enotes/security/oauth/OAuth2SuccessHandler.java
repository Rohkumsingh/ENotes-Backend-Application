package com.enotes.security.oauth;

import com.enotes.security.JwtTokenProvider;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {
  private final JwtTokenProvider jwtTokenProvider;

  @Value("${app.oauth2.redirectUri}")
  private String redirectUri;

  public OAuth2SuccessHandler(JwtTokenProvider jwtTokenProvider) {
    this.jwtTokenProvider = jwtTokenProvider;
  }

  @Override
  public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication)
    throws IOException, ServletException {

    String email = authentication.getName();
    String token = jwtTokenProvider.generateToken(email);
    String targetUrl = redirectUri + "?token=" + token;
    getRedirectStrategy().sendRedirect(request, response, targetUrl);
  }
}
