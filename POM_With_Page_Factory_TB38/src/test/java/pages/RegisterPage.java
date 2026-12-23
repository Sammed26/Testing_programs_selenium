package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BaseTest;

public class RegisterPage {
	
	@FindBy(xpath = "//a[@class='ico-register']")
	WebElement click_on_register;
	
	@FindBy(id = "gender-male")
	WebElement gender;
	
	@FindBy(id = "FirstName")
	WebElement firstname;
	
	@FindBy(id = "LastName")
	WebElement lastname;
	
	@FindBy(id = "Email")
	WebElement email;
	
	@FindBy(id = "Password")
	WebElement password;
	
	@FindBy(id = "ConfirmPassword")
	WebElement confirm_password;
	
	@FindBy(id = "register-button")
	WebElement register_button;
	
	public RegisterPage()
	{
		PageFactory.initElements(BaseTest.driver, this);
	}

	
	public void register(String fname, String lname, String email_inp, String password_inp) throws InterruptedException
	{
		click_on_register.click();
		gender.click();
		firstname.sendKeys(fname);
		lastname.sendKeys(lname);
		email.sendKeys(email_inp);
		password.sendKeys(password_inp);
		confirm_password.sendKeys(password_inp);
		
		Thread.sleep(2000);
		
		register_button.click();
	}
	
}
