package com.rehnuma.backend.pennywise.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect     // tells spring, this class maintains AOP rules
@Component //tells spring, treat this class as a bean
public class LoggingAspect {
 //   @Around("@annotation(com.rehnuma.backend.pennywise.annotation.LogActivity)")
//  │          │
//  │          └── Pointcut Expression (The WHERE: "any method with @LogActivity")
//  └───────────── Advice Type (The WHEN: "run before and after the method")
    // "Around" means: wrap around any method that has the @LogActivity sticker
    @Around("@annotation(com.rehnuma.backend.pennywise.annotation.LogActivity)")
    public Object logMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();

        //Before the method starts execution
        System.out.println("Log: starting "+ methodName + "....");

        //Run the actual business method
        Object result = joinPoint.proceed();

        // After the method executes
        System.out.println("Log: Finished"+methodName+".");

        return result;
    }
}
