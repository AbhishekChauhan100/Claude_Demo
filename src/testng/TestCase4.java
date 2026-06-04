package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestCase4 {
	public WebDriver driver;
	
	@BeforeMethod
	
	public void login() {
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	@Test
	public void tc1() throws InterruptedException {
		
		driver.findElement(By.name("q")).sendKeys("trolly bag");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("svg[fill=\"none\"]")).click();
		driver.findElement(By.xpath("(//img[@class=\"_2r_T1I\"])[3]")).click();
		
		
	}
	@AfterMethod
	public void close() {
		driver.close();
	}

}
