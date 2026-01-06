package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import basetest.BaseTest;
import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.MyAccountPage;

public class MyAccountPageTest extends BaseTest {
	MyAccountPage map;
	
	@BeforeMethod(groups = "Smoke")
	public void verifyLoginSuccess()
	{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(prop.getProperty("validusername"));
		lp.setPassword(prop.getProperty("validpassword"));
		lp.clickLoginButton();
	map=new MyAccountPage(driver);
		map.getMyAccountText();
		Assert.assertEquals(map.getMyAccountText(), "My Account");
	}

	
	//@Test(dependsOnMethods = {"tests.LoginPageTest.verifyLogin"},groups = "Smoke")
	@Test(groups="Smoke")
	public void verifyMyAccountPageTitle()
	{
		
		try {
			logger.info("****Verify my account page title test case execution started******");
			map=new MyAccountPage(driver);
			Assert.assertEquals(map.getTitle(), "My Account");
		} catch (AssertionError e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			logger.error("Test Failed");
			logger.debug("Test Debug");
			Assert.fail();
		}
		logger.info("****Verify my account page title test case execution finished******");
	}

}
