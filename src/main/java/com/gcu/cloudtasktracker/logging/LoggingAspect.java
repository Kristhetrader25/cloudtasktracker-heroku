package com.gcu.cloudtasktracker.logging;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * LoggingAspect provides centralized logging for the Cloud Task Tracker application.
 *
 * This class uses Spring AOP to log method entry, successful method exit, and exceptions
 * for controller, service, and repository classes.
 */
@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.gcu.cloudtasktracker..*(..))")
    public void logMethodEntry(JoinPoint joinPoint) {
        logger.info("ENTERING: {}.{}",
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName());
    }

    @AfterReturning("execution(* com.gcu.cloudtasktracker..*(..))")
    public void logMethodExit(JoinPoint joinPoint) {
        logger.info("EXITING: {}.{}",
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName());
    }

    @AfterThrowing(pointcut = "execution(* com.gcu.cloudtasktracker..*(..))", throwing = "ex")
    public void logException(JoinPoint joinPoint, Throwable ex) {
        logger.error("EXCEPTION in {}.{}: {}",
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName(),
                ex.getMessage(),
                ex);
    }
}
