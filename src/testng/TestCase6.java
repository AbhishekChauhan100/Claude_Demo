package testng;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestCase6 {
	public WebDriver driver;
	
	@BeforeMethod
	public void lastPage() {
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test
	public void tc3() throws InterruptedException {
		driver.findElement(By.name("q")).sendKeys("trolly bag");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("svg[fill=\"none\"]")).click();
		driver.findElement(By.xpath("(//img[@class=\"_2r_T1I\"])[3]")).click();
		String parent=driver.getWindowHandle();
		System.out.println(parent);
		Set<String> child = driver.getWindowHandles();
		System.out.println(child);
		for(String s: child) {
			driver.switchTo().window(s);
		}
		driver.findElement(By.xpath("//div[contains(@class,'_2C41yO ')]")).click();
		WebElement ele = driver.findElement(By.xpath("//button[contains(@class,'_2KpZ6l ')]"));
		Point loc=ele.getLocation();
		int x=loc.getX();
		int y=loc.getY();
		System.out.println(x);
		System.out.println(y);
		
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo("+x+","+y+")");
		ele.click();
	}
	@AfterMethod
	public void close() {
		driver.quit();
	}

}
