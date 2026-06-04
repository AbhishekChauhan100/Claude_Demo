package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestCase1 {
	
	public WebDriver driver;
	
	@BeforeMethod
	public void openApp() {
		ChromeOptions options= new ChromeOptions();
		options.setBinary("C:\\Users\\abhis\\Downloads\\chrome-win64\\chrome-win64\\chrome.exe");
		driver=new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/bitsflow/login.do");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
		
		@Test
		public void tc1() {
			driver.findElement(By.id("username")).sendKeys("ac003001@gmail.com");
			driver.findElement(By.name("pwd")).sendKeys("machine@10");
			driver.findElement(By.xpath("//div[text()=\"Login \"]")).click();
			String title = driver.getTitle();
			
			// how hard assert works (line no 41,42,43,44 not execute because in hard assert after assertion error next line of code not executed)
			Assert.assertEquals(title,"actiTIME - Login");
			
			// hwo soft assert work(line no 47,48,49,50 executed because in soft assert after the error line executed and this job doing is doing by assertAll method)
		//	SoftAssert s= new SoftAssert();
		//	s.assertEquals(title,"sddfdsfefdf");
			
			
	
			String url = driver.getCurrentUrl();
			Reporter.log(title,true);
			Reporter.log(url,true);
			Reporter.log("this is test case 1",true);
		//	s.assertAll();
			
		}
		@AfterMethod
		public void closeApp() {
			
			driver.close();
			
		}
		
		
		
		
		
	}
	


