package com.kaibar.task_management_learn.tasks.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.aspectj.lang.reflect.MethodSignature;

@Component
@Aspect
public class LoggingAspect {

    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.kaibar.task_management_learn.tasks.controller.TaskController.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();

        String[] names = signature.getParameterNames();
        Object[] args = joinPoint.getArgs();

        StringBuilder namesAndArgs = new StringBuilder();

        for(int i = 0; i < names.length; i++) {

            if (i > 0) {
                namesAndArgs.append(", ");
            }

            namesAndArgs.append(names[i]);
            namesAndArgs.append(" = ");
            namesAndArgs.append(args[i]);
        }

        log.info("Called method: {}, with arguments: {}", joinPoint.getSignature().getName(), namesAndArgs);
    }

    @AfterReturning(
            pointcut = "execution(* com.kaibar.task_management_learn.tasks.controller.TaskController.*(..))",
            returning = "result"
    )
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        log.info("Method: {}, finished with result:  {} ", joinPoint.getSignature().getName(), result);
    }

    @AfterThrowing(
            pointcut = "execution(* com.kaibar.task_management_learn.tasks.controller.TaskController.*(..))",
            throwing = "e"
    )
    public void logAfterThrowing(JoinPoint joinPoint, Exception e) {
        log.error("Method: {}, finished with exception: {}", joinPoint.getSignature().getName(), e.getMessage());
    }





}
