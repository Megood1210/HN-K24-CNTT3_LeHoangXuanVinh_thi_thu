package com.examplehackathon.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class MedicationLoggingAspect {
    @Pointcut("execution(* com.examplehackathon.service.impl.MedicationServiceImpl.createMedication(..)) || " + "execution(* com.examplehackathon.service.impl.MedicationServiceImpl.updateMedication(..)) || " + "execution(* com.examplehackathon.service.impl.MedicationServiceImpl.patchMedication(..))")
    public void medicationMethods() {
    }

    @Before("medicationMethods()")
    public void logMethodName(JoinPoint joinPoint) {
        log.info("Method Name: {}", joinPoint.getSignature().getName());
    }
}