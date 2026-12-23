package dependsOnandOnTestBut;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SignUpTest {
	
	/*
		DependsOn method
			- this should be used when one test method should execute after other specified method
				and other specified method must be passed then only other test method will execute
			- if depend method fails then the next dependent method will be skipped
	 
	 
	 */

	@Test
	public void enterDetails()
	{
		System.out.println("SignUp details entered");
		Assert.fail();
	}
	
	@Test(dependsOnMethods = {"enterDetails"})
	public void clickOnSignUp()
	{
		System.out.println("SignUp Successful.....");
	}
	
}
