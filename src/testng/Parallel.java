package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parallel {
	
	public WebDriver driver;
	@Parameters("browserName")
	
	@Test
	public void tc1(String browser) {
		if(browser.equals("chrome")) {
			driver= new ChromeDriver();
		}
		else {
			driver=new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/bitsflow/login.do");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.id("username")).sendKeys("ac003001@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("machine@10");
		driver.findElement(By.xpath("//div[text()=\"Login \"]")).click();
		String title = driver.getTitle();
		String url = driver.getCurrentUrl();
		Reporter.log(title,true);
		Reporter.log(url,true);
		Reporter.log("this is test case 1",true);
		
		
	}

}
