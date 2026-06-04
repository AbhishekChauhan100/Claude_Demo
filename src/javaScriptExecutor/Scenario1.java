package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scenario1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ebay.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		
		WebElement ele = driver.findElement(By.xpath("//a[text()=\"Twitter\"]"));
		Point loc = ele.getLocation();
		int x=loc.getX();
		int y=loc.getY();
		System.out.println(x);
		System.out.println(y);
		
		JavascriptExecutor js= (JavascriptExecutor) driver;
		Thread.sleep(3000);
		js.executeScript("window.scrollTo("+x+", "+y+")");
		ele.click();
		
		driver.quit();
		
	}

}
