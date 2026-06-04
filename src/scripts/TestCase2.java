package scripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestCase2 {
	
	public WebDriver driver;
	@Parameters({"browserName"})
	@Test
	public void parallel(String browser){
		if(browser.equals("chrome")){
			driver= new ChromeDriver();
	}
		else {
			driver= new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/login/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.id("email")).sendKeys("cabhishek122@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("machine@10");
		driver.findElement(By.id("loginbutton")).click();
		String title=driver.getTitle();
		System.out.println(title);
		
		
		
	}

}
