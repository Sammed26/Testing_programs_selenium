package onTestFailedButWithinSuccPerc;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(MyListener.class)
public class MyListenerTest {

	/*
	 	total time method is executing = 10
	 	
		invocation  |  Success %  |  failure %
			1			  90			10
			2			  80			20
			3			  70			30
			4			  60			40
			.
			.
			.
			.
			
	
	
	*/
	
	@Test(invocationCount = 3, successPercentage = 90)
	public void loginTest()
	{
		System.out.println("inside loginTest method");
		Assert.fail();
	}
	
}
