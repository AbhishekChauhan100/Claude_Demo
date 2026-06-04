package scripts2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class TestCase1 {
	public WebDriver driver;

	@BeforeMethod
	public void openApp() {
		
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.demoblaze.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
		
		@Test
		public void tc1() {
		String expectedTitle="STORE";
		System.out.println("expected title is "+ expectedTitle);
		
		driver.findElement(By.xpath("//a[text()=\"Log in\"]")).click();
		driver.findElement(By.id("loginusername")).sendKeys("Abhishek Chauhan");
		driver.findElement(By.id("loginpassword")).sendKeys("machine@10");
		driver.findElement(By.xpath("//button[text()=\"Log in\"]")).click();
		String actualTitle = driver.getTitle();	
		System.out.println("actual title is " +actualTitle);
		
		if(expectedTitle.equals(actualTitle)) {
			System.out.println("Test case passed");
		}
		else {
			System.out.println("Test case failed");
		}
		}
		
		@AfterMethod
		public void closeApp() {
			
		driver.close();
	}
}

