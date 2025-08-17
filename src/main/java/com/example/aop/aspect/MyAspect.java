package com.example.aop.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyAspect {
@Before("execution(* com.example.aop.service.PaymentServiceImpl.*)")
    public void payBefore(){
    System.out.println("This method will be called before the main payment service");
}
}
