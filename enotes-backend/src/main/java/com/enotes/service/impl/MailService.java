package com.enotes.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {
  private final JavaMailSender mailSender;

  @Value("${app.oauth2.redirectUri}")
  private String appUrl;

  public MailService(JavaMailSender mailSender) {
    this.mailSender = mailSender;
  }

  public void sendVerificationEmail(String to, String token) {
    String link = appUrl.replace("/oauth2/redirect", "/verify-email") + "?token=" + token;
    SimpleMailMessage msg = new SimpleMailMessage();
    msg.setTo(to);
    msg.setSubject("Verify your E-Notes account");
    msg.setText("Click to verify: " + link);
    mailSender.send(msg);
  }

  public void sendReminderEmail(String to, String subject, String body) {
    SimpleMailMessage msg = new SimpleMailMessage();
    msg.setTo(to);
    msg.setSubject(subject);
    msg.setText(body);
    mailSender.send(msg);
  }
}
