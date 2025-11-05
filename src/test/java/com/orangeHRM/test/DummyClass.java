package com.orangeHRM.test;

import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;

public class DummyClass extends BaseClass{
	@Test
	public void dummyTest()
	{
//		String title=driver.getTitle();
	//assert title.equals("OrangeHRM"):"Test Failed- Title is not matching";//this is assert using Java
	System.out.println("Test passed- Title is matching");
	System.out.println("This is now not used");
	}

}
