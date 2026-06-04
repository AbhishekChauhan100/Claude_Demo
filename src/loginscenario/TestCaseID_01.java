package loginscenario;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestCaseID_01 {
	public WebDriver driver;
	
	@BeforeMethod
	public void login() {
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/bitsflow/login.do");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@Test
	public void tc_01() {
		driver.findElement(By.id("username")).sendKeys("ac003001@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("machine@10");
		driver.findElement(By.xpath("//div[text()=\"Login \"]")).click();
		
		// verification of login page
		String expectedTile = driver.getTitle();
		String actualTitle="actiTIME - Login";
		// assertion
		Assert.assertEquals(actualTitle,expectedTile);
	}
	@AfterMethod
	public void close() {
		driver.close();
	}
	
	

}
