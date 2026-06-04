package loginscenario;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestCase2 {
	
	public static void main(String[]args) throws IOException {
		
		Properties p= new Properties();
		FileInputStream fis = new FileInputStream("./data.properties");
		p.load(fis);
		
		
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://test.tutree.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.linkText("Login")).click();
		driver.findElement(By.id("phone")).sendKeys("2020202020");
		
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(15));
	//	wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type=\\\"submit\\\"]")));
		
		driver.findElement(By.cssSelector("button[type=\"submit\"]")).click();
		
		String expectedTitle="Online Coding Classes for Kids Near Me | Roblox & Scratch Coding Classes";
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		
		if(expectedTitle.equals(actualTitle)) {
			System.out.println("test case passed");		
			}
		else {
			System.out.println("test case failed");
		}
		
		
		
	}

}
