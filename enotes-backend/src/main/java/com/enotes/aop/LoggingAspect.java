package com.enotes.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
  private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

  @Around("execution(* com.enotes.controller..*(..))")
  public Object logApiCalls(ProceedingJoinPoint joinPoint) throws Throwable {
    long start = System.currentTimeMillis();
    try {
      Object result = joinPoint.proceed();
      long time = System.currentTimeMillis() - start;
      log.info("API {} executed in {} ms", joinPoint.getSignature(), time);
      return result;
    } catch (Throwable ex) {
      log.error("API {} failed: {}", joinPoint.getSignature(), ex.getMessage());
      throw ex;
    }
  }
}
