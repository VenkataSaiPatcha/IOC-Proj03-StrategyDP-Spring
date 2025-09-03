package com.sai.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
// target class
@Component("student")
public class Student 
{
	@Autowired
	@Qualifier("java")
	private ICourseMaterial course;
	
	public Student()
	{
		System.out.println("student class :: 0 - param constructor");
	}
	
	public String materialType(String user)
	{
			course.material();
			return user+" is reading "+course;
	}
}
