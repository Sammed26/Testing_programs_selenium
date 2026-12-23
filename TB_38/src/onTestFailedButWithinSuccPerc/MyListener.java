package onTestFailedButWithinSuccPerc;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener{

	public void onTestFailedButWithinSuccessPercentage(ITestResult result)
	{
		System.out.println("inside onTestFailedButWithinSuccessPercentage " + result.getName());
	}
	
}
