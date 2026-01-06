package tests;

import org.testng.Assert;

// change to your package name

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import enums.LoginResults;
import basetest.BaseTest;
import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.MyAccountPage;

public class LoginPageTest extends BaseTest {
	
	@Test(dataProvider="testdata",groups={"DataDriven","Regression"})
	public void verifyLogin(String emailtext,String passwordtext,LoginResults expectedResults)
	{
		
		try {
			logger.info("************verify login test started************");
			HomePage hp=new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin();
			LoginPage lp=new LoginPage(driver);
			lp.setEmail(emailtext);
			lp.setPassword(passwordtext);
			lp.clickLoginButton();
			if(expectedResults==LoginResults.SUCCESS)
			{
			MyAccountPage map=new MyAccountPage(driver);
			map.getMyAccountText();
			
			Assert.assertEquals(map.getMyAccountText(), "My Account");
			map.clickMyAccountLink();
			map.clicklogOutLink();
			map.clickContinue();
			}else {
				
				Assert.assertTrue(lp.isErrorMessageDisplayed());
			}
		} catch (Exception e) {
			logger.error("Test Failed");
			Assert.fail("Exception occurred during login test: "+e.getMessage());
		}
		logger.info("************verify login test finished************");
		
		
		
	}
	
	@DataProvider(name="testdata")
	public Object [][] getData()
	{
		return new Object[][]{{prop.getProperty("validusername"),prop.getProperty("validpassword"),LoginResults.SUCCESS},{prop.getProperty("invalidusername"),prop.getProperty("invalidpassword"),LoginResults.FAILURE}};
	}
	
	

}
