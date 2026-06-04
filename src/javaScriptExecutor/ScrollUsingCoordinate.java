package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollUsingCoordinate {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ebay.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement shoes = driver.findElement(By.xpath("(//div[@class=\"vlp-merch-image-frame\"])[3]"));
		
		Point loc = shoes.getLocation();
		int x=loc.getX();
		int y=loc.getY();
		
		System.out.println(x);
		System.out.println(y);
		
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy("+x+","+y+")");
		Thread.sleep(3000);
		
		shoes.click();
		
		//driver.close(); // if you use this code it only close the child pop up
		driver.quit();
	}

}
