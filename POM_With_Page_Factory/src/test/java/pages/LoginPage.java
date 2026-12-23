package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BaseTest;

public class LoginPage {

//	By email = By.id("email");   // in case of without page factory
	
	@FindBy(id = "Email")   // checks first in cache
	WebElement email;
	
	@FindBy(id = "Password")
	WebElement password;
	
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[5]/input")
	WebElement login_btn;

	@FindBy(xpath = "/html/body/div[4]/div[1]/div[1]/div[2]/div[1]/ul/li[2]/a")
	WebElement click_to_login;
	
	public LoginPage()
	{
		PageFactory.initElements(BaseTest.driver, this);
	}
	
	
	public void login(String emailinput, String passwordinput) throws InterruptedException
	{
		click_to_login.click();   // clicking on login button to open login page
		
		email.sendKeys(emailinput);
		password.sendKeys(passwordinput);
		Thread.sleep(2000);
		login_btn.click();
	}
	
}