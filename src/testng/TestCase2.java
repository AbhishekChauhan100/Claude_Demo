package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestCase2 {
	public WebDriver driver;
	
	@BeforeMethod
	public void openApp() {
		ChromeOptions options= new ChromeOptions();
		options.setBinary("C:\\Users\\abhis\\Downloads\\chrome-win64\\chrome-win64\\chrome.exe");
		driver= new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/bitsflow/login.do");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	@Test
	public void tc2() {
		driver.findElement(By.xpath("//a[text()=\"Forgot your password?\"]")).click();
		driver.findElement(By.name("forgetPasswordEmailOrUsername")).sendKeys("12345");
		driver.findElement(By.xpath("//div[text()=\"Request Login Info\"]")).click();
		Reporter.log(driver.getTitle(),true);
		Reporter.log(driver.getCurrentUrl(),true);
		Reporter.log("this is test case 2",true);
		
	}
	@AfterMethod
	public void closeApp() {
		driver.close();
	}

}
