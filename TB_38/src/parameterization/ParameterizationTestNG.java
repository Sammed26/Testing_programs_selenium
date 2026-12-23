package parameterization;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterizationTestNG {

	@Test
	@Parameters({"username", "password"})
	public void loginTest(String username, String pass)
	{
		System.out.println("------ inside loginTest method ---------");
		System.out.println("username = " + username);
		System.out.println("password = " + pass);
		
	}
	
}
