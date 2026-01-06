package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import baseclass.BasePage;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
		
	}
	
	@FindBy(xpath="//span[text()='My Account']")
	WebElement myAccountLink;
	
	@FindBy(xpath="//a[text()='Register']")
	WebElement registerLink;
	
	@FindBy(xpath="//a[text()='Login']")
	WebElement loginLink;
	
	
	
	
	public void clickMyAccount()
	{
	myAccountLink.click();
	}
	
	public void clickRegister()
	{
		registerLink.click();
		
	}
	
	public void clickLogin()
	{
		loginLink.click();
		
	}
	
	
	
	

}
