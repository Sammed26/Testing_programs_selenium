package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.RegisterPage;

public class RegisterTest extends BaseTest{

	@Test
	public void testRegister() throws InterruptedException
	{
		RegisterPage registerPage = new RegisterPage();
		
		registerPage.register("tb38", "batch", "tb38_1@gmail.com", "123456");
		
		String reg_status = driver.findElement(By.className("result")).getText();
	
		Assert.assertEquals(reg_status, "Your registration completed");
	}
	
}
