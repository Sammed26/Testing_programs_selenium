/*
		Listeners TestNG
		1) ITestListener
			- onStart()
				executed when test method is about to start execution
			- onFinish()
				
			- onTestStart()
			- onTestFailure()
			- onTestSuccess()
			- onTestSkipped()
			- onTestFailedButWithSuccessPercentage()
			
		2) ISuiteListener
			- onStart()
			- onFinish()
	
	*/



package com.demo;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({TestListen.class, SuiteListen.class})
public class LoginTest {

	@Test
	public void enterLoginDetails()
	{
		System.out.println("username and password entered");
	}
	
	@Test
	public void login()
	{
		System.out.println("logged in successfully");
		Assert.fail();
	}
	
}
