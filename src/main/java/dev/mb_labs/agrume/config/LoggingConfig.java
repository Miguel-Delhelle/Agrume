package dev.mb_labs.agrume.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingConfig {

    private static final Logger logger = LoggerFactory.getLogger(LoggingConfig.class);

    // RÈGLE : Cibler toutes les méthodes du package service et sous-packages
    @Pointcut("execution(* fr.ico.gestico.service..*(..))")
    public void serviceMethods() {}

    // ACTION : Avant l'exécution
    @Before("serviceMethods()")
    public void logBefore(JoinPoint joinPoint) {
        logger.info("Entrée : {} avec arguments : {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    // ACTION : Après retour succès
    @AfterReturning(pointcut = "serviceMethods()", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        logger.info("Sortie : {} a retourné : {}",
                joinPoint.getSignature().getName(),
                result);
    }

    // ACTION : En cas d'exception
    @AfterThrowing(pointcut = "serviceMethods()", throwing = "error")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable error) {
        logger.error("exception dans : {} avec cause : {}",
                joinPoint.getSignature().getName(),
                error.getMessage());
    }

    // ALTERNATIVE : Autour (mesure de temps d'exécution)
    @Around("serviceMethods()")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long duration = System.currentTimeMillis() - start;
            logger.info("Exécution de {} en {} ms",
                    joinPoint.getSignature().getName(),
                    duration);
        }
    }
}
