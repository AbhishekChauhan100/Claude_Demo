package basic2;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("apple phone 15");
		driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
		WebElement mobile = driver.findElement(By.xpath("//span[text()=\"Apple iPhone 15 (128 GB) - Blue\"]"));
		
		Point loc=mobile.getLocation();
		System.out.println(loc);
		int x=loc.getX();
		int y=loc.getY();
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollTo("+x+","+y+")");
		Thread.sleep(3000);
		mobile.click();
		
		// child window par koi action perform karna hai toh pointer ko child window par switch karana hota hai
		Set<String> childID=driver.getWindowHandles();
		for(String s: childID) {
			driver.switchTo().window(s);  // switch pointer to child window 
		}
		driver.findElement(By.xpath("//span[text()=\"With Exchange\"]")).click(); // perform action at child window only when pointer is on child window
        driver.quit();
	}

}
