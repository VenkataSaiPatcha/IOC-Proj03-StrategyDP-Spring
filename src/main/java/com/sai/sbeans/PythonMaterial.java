package com.sai.sbeans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
// dependent class 3
@Component("python")
@Primary
public class PythonMaterial implements ICourseMaterial
{
	@Override
	public void material() 
	{
	System.out.println("Python language material is does not support OOPS concept ");	
	}

	@Override
	public String toString() {
		return "PythonMaterial ";
	}
	
}
