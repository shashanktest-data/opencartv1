import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class login {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//ChromeOptions options=new ChromeOptions();
		//options.addArguments("--disable-notifications");
		WebDriver driver=new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.findElement(By.id("input-email")).sendKeys("testjoy123@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("Abc1@345");
		driver.findElement(By.cssSelector(".btn-primary:nth-child(3)")).click();
		Thread.sleep(3000);
	}

}
