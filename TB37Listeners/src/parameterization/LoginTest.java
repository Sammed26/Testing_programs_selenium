package parameterization;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.demo.SuiteListen;
import com.demo.TestListen;


@Listeners({TestListen.class, SuiteListen.class})
public class LoginTest {

	
	@Test
	@Parameters({"username", "password"})
	public void loginTest(String username, String password)
	{
		System.out.println("username = " + username);
		System.out.println("password = " +  password);
	}
	
	
	@Test
	public void fillLoginInfo()
	{
		System.out.println("filling username and password");
		
		Assert.fail();
	}
	
	@Test(dependsOnMethods = "fillLoginInfo")
	public void clickOnLogin()
	{
		System.out.println("clicked on login button");
	}
	
	
}
