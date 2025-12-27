package com.examly.springapp.aop;

import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.examly.springapp..*(..))")
    public void log() {
        // logging hook
    }
}
