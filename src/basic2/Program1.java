package basic2;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program1 {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.findElement(By.xpath("//a[text()=\"Amazon miniTV\"]")).click();
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		System.out.println(driver.getPageSource());
		 String parentID = driver.getWindowHandle();
		 System.out.println(parentID);
		 driver.switchTo().newWindow(WindowType.TAB);
		 driver.navigate().to("https://www.flipkart.com/9695");
		 Set<String> childID=driver.getWindowHandles();
	     for(String s: childID) {
	    	 System.out.println(s);
	     }
		

	}

}
