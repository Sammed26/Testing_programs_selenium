package com.demo;


import org.testng.ISuite;
import org.testng.ISuiteListener;

public class SuiteListen implements ISuiteListener{

	@Override
	public void onStart(ISuite suite)
	{
		System.out.println("inside onStart method");
	}
	
	@Override
	public void onFinish(ISuite suite)
	{
		System.out.println("inside onFinish method");
	}
	
}

