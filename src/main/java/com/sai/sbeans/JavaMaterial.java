package com.sai.sbeans;

import org.springframework.stereotype.Component;
// dependent class 1
@Component("java")
public class JavaMaterial implements ICourseMaterial
{
	@Override
	public void material() 
	{
	System.out.println("Java language material contains OOPS concepts");	
	}

	@Override
	public String toString() {
		return "JavaMaterial";
	}
	
}
