package pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import baseclass.BasePage;

public class MyAccountPage extends BasePage {

	public MyAccountPage(WebDriver driver) {
		super(driver);
		
	}
	
	@FindBy(xpath="//h2[text()='My Account']")
	WebElement myAccountHeading;
	
	//By myAccountHeading=By.xpath("//h2[text()='My Account']");
	
	

	
	@FindBy(xpath="//span[text()='My Account']")
	WebElement myAccountLink;
	
	@FindBy(xpath="(//a[text()='Logout'])[1]")
WebElement logoutLink;	
	
	@FindBy(xpath="//a[text()='Continue']")
	WebElement continueBtn;
	
	public String getMyAccountText()
	{
		waitForElementToAppear(myAccountHeading);
		return myAccountHeading.getText();
	}
	
	
	
	public void clickMyAccountLink()
	{
		myAccountLink.click();
	}
	public void clicklogOutLink()
	{
		logoutLink.click();
	}
	
	public void clickContinue()
	{
		continueBtn.click();
	}
	
	public String getTitle()
	{
		return driver.getTitle();
	}
	
	

}
