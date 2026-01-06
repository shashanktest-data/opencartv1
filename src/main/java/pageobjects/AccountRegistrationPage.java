package pageobjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import baseclass.BasePage;

public class AccountRegistrationPage extends BasePage {
	
	public AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(id="input-firstname")
	WebElement firstName;
	@FindBy(id="input-lastname")
	WebElement lastName;
	@FindBy(id="input-email")
	WebElement email;
	@FindBy(id="input-telephone")
	WebElement phone;
	@FindBy(id="input-password")
	WebElement pwd;
	
	@FindBy(id="input-confirm")
	WebElement pwdconfirm;
	
	@FindBy(css="[type='checkbox']")
	WebElement agree;
	
	@FindBy(css=".btn-primary")
	WebElement continueButton;
	
	@FindBy(css=".col-sm-9 h1")
	WebElement successMsg;
	
	public void accountRegistration(String fname,String lname,String emailid,String phonenum,String pwddata,String confirmpwddata)
	{
		
		firstName.sendKeys(fname);
		lastName.sendKeys(lname);
		email.sendKeys(emailid);
		phone.sendKeys(phonenum);
		pwd.sendKeys(pwddata);
		pwdconfirm.sendKeys(confirmpwddata);
		agree.click();
		continueButton.click();
		
	}
	
	public String getConfirmationMessage()
	{
		try{waitForElementToAppear(successMsg);
			return successMsg.getText();
		}catch(Exception e)
		{
			return (e.getMessage());
		}
		}
	}
	
	
	
	
	


