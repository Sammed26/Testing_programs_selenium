package com.demo;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListen implements ITestListener{

	public void onStart(ITestResult result)
	{
		System.out.println("inside test listen onStart method " + result.getName());
	}
	
	public void onFinish(ITestResult result)
	{
		System.out.println("inside test listen onFinish method " + result.getName());
	}
	
	public void onTestStart(ITestResult result)
	{
		System.out.println("inside test listen onTestStart method " + result.getName());
	}
	
	public void onTestSuccess(ITestResult result)
	{
		System.out.println("inside test listen onTestSuccess method " + result.getName());
	}
	
	public void onTestFailure(ITestResult result)
	{
		System.out.println("inside test listen onTestFailure method " + result.getName());
	}
	
	public void onTestSkipped(ITestResult result)
	{
		System.out.println("inside skip method");
	}
	
}
