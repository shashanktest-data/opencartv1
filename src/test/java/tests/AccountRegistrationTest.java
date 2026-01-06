package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import basetest.BaseTest;
import pageobjects.AccountRegistrationPage;
import pageobjects.HomePage;

public class AccountRegistrationTest extends BaseTest{
	
	@Test(groups = {"Regression","Sanity"})
	public void registrationSuccessTest()
	{
		try {
			String passsword=randomlphanumeric();
			logger.info("********Account registration test case execution started********");
			HomePage hp=new HomePage(driver);
			hp.clickMyAccount();
			logger.info("********Clicked on my account link********");
			hp.clickRegister();
			logger.info("********Clicked on register link********");
			AccountRegistrationPage arp=new AccountRegistrationPage(driver);
			logger.info("Providing Customer Details");
			arp.accountRegistration(randomeString(), randomeString(),randomeString()+"@"+"gmail.com",randomeNumber(),passsword,passsword);
			logger.info("validating expected success message");
			String confirmationMsg=arp.getConfirmationMessage();
			Assert.assertEquals(confirmationMsg, "Your Account Has Been Created!");
			logger.info("Account registration test cases verified");
		} catch (AssertionError e) {
			logger.error("Test Failed...");
			logger.debug("Debug Logs...");
			Assert.fail();
		}
		logger.info("Account registration test case execution fincished");
	}

}
