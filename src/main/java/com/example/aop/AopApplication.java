//package com.example.aop;
//
//import org.apache.catalina.core.ApplicationContext;
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.context.support.ClassPathXmlApplicationContext;
//
////@SpringBootApplication
//public class AopApplication {
//
//	public static void main(String[] args) {
//
//
////		SpringApplication.run(AopApplication.class, args);
//
//		ApplicationContext context = new ClassPathXmlApplicationContext("com/example/aop/config.xml");
//	}
//
//}


package com.example.aop;

import com.example.aop.service.PaymentService;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.support.ClassPathXmlApplicationContext;
@SpringBootApplication

public class AopApplication {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

//		PaymentServiceImpl paymentService = context.getBean("payment", PaymentServiceImpl.class);
//		paymentService.paymentMethod();

		PaymentService paymentService  = context.getBean("payment",PaymentService.class);
		paymentService.paymentMethod();
	}
}