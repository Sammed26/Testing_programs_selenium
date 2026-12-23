package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
	}
	
	By login_page_button = By.className("ico-login");
	By email_input = By.id("Email");
	By password_input = By.id("Password");
	By login_button = By.xpath("//input[@value='Log in']");
	
	public void open_login_page()
	{
		// we are clicking on login button so that our login page will open and we 
		// will able to pass the email and password
		driver.findElement(login_page_button).click();
	}
	
	public void pass_email()
	{
		driver.findElement(email_input).sendKeys("rppp12@gmail.co.in");
	}
	
	public void pass_password()
	{
		driver.findElement(password_input).sendKeys("123456");
	}
	
	public void click_on_login()
	{
		driver.findElement(login_button).click();
	}
	
	
	public void login()
	{
		open_login_page();
		pass_email();
		pass_password();
		click_on_login();
	}
	
	
	
	
}
