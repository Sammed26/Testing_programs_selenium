package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest{

	@Test
	public void loginTest()
	{
		LoginPage login_page = new LoginPage(driver);
		
		login_page.login();
		
		String actual_login_status = driver.findElement(By.className("topic-html-content-header")).getText();
		
		Assert.assertEquals(actual_login_status, "Welcome to our store", "Login Failed");
		
		
	}
	
	
}
