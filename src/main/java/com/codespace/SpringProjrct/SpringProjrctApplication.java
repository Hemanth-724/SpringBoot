package com.codespace.SpringProjrct;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;




@SpringBootApplication
public class SpringProjrctApplication {

	public static void main(String[] args) {
 
       ApplicationContext context =SpringApplication.run(SpringProjrctApplication.class, args);
	   PaymnetManager manager = context.getBean(PaymnetManager.class);
	   manager.makePayment();       
		

	}	

}
