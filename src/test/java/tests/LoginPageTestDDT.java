package tests;

import java.io.IOException;

import org.testng.Assert;

// change to your package name

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import enums.LoginResults;
import basetest.BaseTest;
import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.MyAccountPage;
import utility.ExcelUtility;

public class LoginPageTestDDT extends BaseTest {
	
	@Test(dataProvider="testdata",groups = "DataDriven")
	public void verifyLoginUsingDDT(String emailtext,String passwordtext,String expectedResults)
	{
		
		try {
			
			logger.info("verifyLoginUsingDDT test started");
			HomePage hp=new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin();
			LoginPage lp=new LoginPage(driver);
			lp.setEmail(emailtext);
			lp.setPassword(passwordtext);
			lp.clickLoginButton();
			if(expectedResults.equalsIgnoreCase("success"))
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
			// TODO Auto-generated catch block
			logger.error("test failed");
			Assert.fail("exception occured during login test using ddt"+e.getMessage());
		}
		logger.info("verifyLoginUsingDDT test finished");
		
		
		
	}
	
	@DataProvider(name="testdata")
	public Object [][] getData() throws IOException
	{
		String path=System.getProperty("user.dir")+"//TestData//data2.xlsx";
		return ExcelUtility.getExcelData(path, "Sheet1");
	}
	
	

}
