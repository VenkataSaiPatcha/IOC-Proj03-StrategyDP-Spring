package com.sai.client;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sai.config.AppConfig;
import com.sai.sbeans.Student;

public class Main 
{
	public static void main(String[] args) 
	{
		AnnotationConfigApplicationContext ctx = 
				new AnnotationConfigApplicationContext(AppConfig.class);
				
		Student std =ctx.getBean("student",Student.class);
		String details =std.materialType("sai");
		System.out.println(details);
		ctx.close();
	}

}
