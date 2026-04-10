package com.enotes.scheduler;

import com.enotes.entity.Todo;
import com.enotes.repository.TodoRepository;
import com.enotes.service.impl.MailService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

@Component
public class ReminderScheduler {
  private final TodoRepository todoRepository;
  private final MailService mailService;

  public ReminderScheduler(TodoRepository todoRepository, MailService mailService) {
    this.todoRepository = todoRepository;
    this.mailService = mailService;
  }

  @Scheduled(fixedDelay = 60000)
  public void sendReminders() {
    List<Todo> dueTodos = todoRepository.findByReminderTimeBeforeAndReminderSentFalse(Instant.now());
    for (Todo todo : dueTodos) {
      String to = todo.getUser().getEmail();
      String subject = "E-Notes Reminder: " + todo.getTitle();
      String body = "Reminder for task: " + todo.getTitle() + "\nStatus: " + todo.getStatus();
      mailService.sendReminderEmail(to, subject, body);
      todo.setReminderSent(true);
      todoRepository.save(todo);
    }
  }
}
