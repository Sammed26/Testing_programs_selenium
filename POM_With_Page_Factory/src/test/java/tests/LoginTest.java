package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest{

	@Test
	public void loginTest() throws InterruptedException
	{
		String email_input = "sammedk4321@gmail.com";
		String password_input = "abc@123";
		
		LoginPage login_page = new LoginPage();
		login_page.login(email_input, password_input);
		
		String actaulText = driver.findElement(By.className("topic-html-content-header")).getText();
		String ExpectedText = "Welcome to our store";
		
		Thread.sleep(2000);
		Assert.assertEquals(actaulText, ExpectedText);
		
	}	
	
}
