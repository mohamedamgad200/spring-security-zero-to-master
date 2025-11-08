package com.eazybytes.springsecsection1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
//@ComponentScan("com.eazybytes.springsecsection1.controller")
public class EazyBankBackEndApplication {

	public static void main(String[] args) {
		SpringApplication.run(EazyBankBackEndApplication.class, args);
	}

}
