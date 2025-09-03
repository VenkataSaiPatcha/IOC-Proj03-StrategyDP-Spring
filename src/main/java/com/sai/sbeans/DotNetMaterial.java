package com.sai.sbeans;

import org.springframework.stereotype.Component;
// dependent class 2
@Component("dotnet")
public class DotNetMaterial implements ICourseMaterial
{
	@Override
	public void material()
	{
	System.out.println("DotNet language material is similar to java");	
	}

	@Override
	public String toString() {
		return "DotNetMaterial";
	}
	
}
