package com.sumit.demo;

import com.sumit.demo.controller.DevController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(DemoApplication.class, args);
		DevController obj = context.getBean(DevController.class);
		obj.build();
	}

}
