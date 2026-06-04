package genericLib;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	public WebDriver driver;
	public PropertyFile p= new PropertyFile();
	
	@BeforeMethod
	public void openApp() throws IOException {
		//WebDriverManager.chromedriver().setup();
		ChromeOptions options= new ChromeOptions();
		options.setBinary("C:\\Users\\abhis\\Downloads\\chrome-win64\\chrome-win64\\chrome.exe");
		driver= new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/bitsflow/login.do");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@AfterMethod
	public void closeApp(ITestResult result) throws IOException {
		int status=result.getStatus();
		String name=result.getName();
		if(status==2) {
			ScreenShot s= new ScreenShot();
			s.getScreenshot(driver, name);
		}
		driver.quit();
		
	}

}
