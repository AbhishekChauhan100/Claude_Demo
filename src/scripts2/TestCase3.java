package scripts2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestCase3 {
	public WebDriver driver;

	@BeforeMethod
	public void openApp() {
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test
	public void tc3() throws InterruptedException {
		
		WebElement dropdown = driver.findElement(By.id("searchDropdownBox"));
		
		Select s= new Select(dropdown);
		s.selectByIndex(12);
		driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
		
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,300)");
		driver.findElement(By.xpath("//img[contains(@alt,'your ')]")).click();
		
		WebElement next = driver.findElement(By.xpath("//a[text()=\"Next\"]"));
		
		Point loc=next.getLocation();
		int x=loc.getX();
		int y=loc.getY();
		
		js.executeScript("window.scrollTo("+x+","+y+")");
		next.click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()=\"English\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[contains(@title,'Bhagvad ')])[2]")).click();
		
		js.executeScript("window.scrollBy(0,100)");
		
		driver.findElement(By.id("add-to-cart-button")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[@class=\"a-button-text\"])[3]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type=\"checkbox\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@type=\"submit\"])[2]")).click();
		
	}
	@AfterMethod
	public void closepp() {
		
		driver.quit();
	}
		
		

	}


