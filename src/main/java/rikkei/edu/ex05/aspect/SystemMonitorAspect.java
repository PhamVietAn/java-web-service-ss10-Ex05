package rikkei.edu.ex05.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SystemMonitorAspect {

    private static final Logger logger = LoggerFactory.getLogger(SystemMonitorAspect.class);

    @AfterThrowing(pointcut = "execution(* rikkei.edu.ex05.service..*(..))", throwing = "exception")
    public void logServiceException(JoinPoint joinPoint, Throwable exception) {
        String requestId = MDC.get("requestId");
        logger.error("[{}] {}.{} - Error: {}",
                requestId,
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName(),
                exception.getMessage());
    }
}