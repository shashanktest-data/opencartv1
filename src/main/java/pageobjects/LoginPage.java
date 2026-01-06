package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import baseclass.BasePage;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
		
	}
	
	@FindBy(id="input-email")
	WebElement email;
	
	@FindBy(id="input-password")
	WebElement password;
	
	@FindBy(css=".btn-primary:nth-child(3)")
	WebElement loginButtobn;
	
	@FindBy(css=".alert-dismissible")
	WebElement errorMessgae;
	
	public void setEmail(String emailText)
	{
		email.sendKeys(emailText);
	}
	
	public void setPassword(String passwordText)
	{
		password.sendKeys(passwordText);
		
	}
	
	public void clickLoginButton()
	{
		loginButtobn.click();
	}
	
	public boolean isErrorMessageDisplayed()
	{
		return errorMessgae.isDisplayed();
	}
	
	

}
