package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.Register;

public class RegisterTest extends BaseTest {

	@Test
	public void signup() throws InterruptedException
	{
		Register reg = new Register();
		reg.signUp("hello", "testing", "sammedk43210@gmail.com", "abc@123");
		
		String expected = "Your registration completed";
		String actual = driver.findElement(By.className("result")).getText();
		
		Thread.sleep(2000);
		
		Assert.assertEquals(expected, actual);
	}
}
