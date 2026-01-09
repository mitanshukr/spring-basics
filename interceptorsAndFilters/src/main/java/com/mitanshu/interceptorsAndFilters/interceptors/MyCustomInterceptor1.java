package com.mitanshu.interceptorsAndFilters.interceptors;

import com.mitanshu.interceptorsAndFilters.annotations.MyCustomAnnotation;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Component
@Aspect
public class MyCustomInterceptor1 {

    @Around("@annotation(com.mitanshu.interceptorsAndFilters.annotations.MyCustomAnnotation)") // pointcut
    public void invoke(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("log before method invocation");

        Method method = ((MethodSignature) joinPoint.getSignature()).getMethod();
        if (method.isAnnotationPresent(MyCustomAnnotation.class)) {
            MyCustomAnnotation annotation = method.getAnnotation(MyCustomAnnotation.class);
            System.out.println("name for annotation: " + annotation.name());
        }

        joinPoint.proceed();
        System.out.println("log after actual method invocation");
    }
}
