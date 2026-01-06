package basetest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.Logger;

public class BaseTest {
	public static WebDriver driver;
	public Logger logger;
	public Properties prop;
	@Parameters({"browser","os"})
	@BeforeClass(alwaysRun=true,groups = {"Regression","DataDriven","Smoke","Sanity"})
	public void setup(@Optional("chrome") String browserName,@Optional("windows") String osName) throws IOException
	{
		logger=LogManager.getLogger(this.getClass());
		 prop=new Properties();
		FileInputStream fs=new FileInputStream(System.getProperty("user.dir")+"//src//main//resources//config.properties");
		prop.load(fs);
		if(prop.getProperty("execution_environment").equalsIgnoreCase("remote"))
		{
			DesiredCapabilities dc=new DesiredCapabilities();
			if(osName.equalsIgnoreCase("windows"))
			{
				dc.setPlatform(Platform.WIN11);
			}
			else if(osName.equalsIgnoreCase("linux"))
			{
				dc.setPlatform(Platform.LINUX);
			}
			else if(osName.equals("mac"))
			{
				dc.setPlatform(Platform.MAC);
			}
			else
			{
				 throw new RuntimeException("Invalid OS");
			}
		
		
		//remote browser setup
			if(browserName.equalsIgnoreCase("chrome"))
			{
				dc.setBrowserName("chrome");
			}else if(browserName.equalsIgnoreCase("firefox"))
			{
				dc.setBrowserName("firefox");
			}else if(browserName.equalsIgnoreCase("edge"))
			{
				dc.setBrowserName("edge");
			}
			else
			{
				throw new RuntimeException("browser not found");
				
			}
		
		driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),dc);
		
	}
		if(prop.getProperty("execution_environment").equalsIgnoreCase("local"))
		
		{
			if(browserName.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
			
		}else if(browserName.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if(browserName.equalsIgnoreCase("edge"))
		{
			driver=new EdgeDriver();
		}else
		{
			throw new RuntimeException("browser not found");
		}
		
	}
		driver.get(prop.getProperty("app_url"));
		driver.manage().window().maximize();
		
		
	
	}
	
	@AfterClass(alwaysRun=true)
	
	public void tearDown() {
	if(driver!=null)
	{
		driver.quit();
	}
	}
		
	
	
	public String randomeString()
	{
		String generatedString=RandomStringUtils.randomAlphabetic(5);
		return generatedString;
		}

	public String randomeNumber()
	{
		String generatedNumber=RandomStringUtils.randomNumeric(5);
		return generatedNumber;
		}

	public String randomlphanumeric()
	{
		String generatedString=RandomStringUtils.randomAlphabetic(5);
		String generatedNumber=RandomStringUtils.randomNumeric(5);
		return (generatedString+"@"+generatedNumber);
		}
	
	public String captureScreen(String tname) throws IOException
	{
		String timestamp=new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		String targetfilepath=System.getProperty("user.dir")+"\\Screenshots"+"_"+tname+ timestamp+".png";
		File targetfile=new File (targetfilepath);
		FileUtils.copyFile(src, targetfile);
		
		//src.renameTo(targetfile);
		return targetfilepath;
		
		
	}

}
