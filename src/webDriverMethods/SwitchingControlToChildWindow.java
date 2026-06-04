package webDriverMethods;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchingControlToChildWindow {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String parentId = driver.getWindowHandle();
		System.out.println(parentId);
		
		driver.findElement(By.name("q")).sendKeys("apple phone");
		driver.findElement(By.cssSelector("svg[fill=\"none\"]")).click();
		driver.findElement(By.xpath("//div[text()=\"Apple iPhone 14 (Blue, 128 GB)\"]/../div")).click();
		
		//driver.findElement(By.cssSelector("div[class=\"_24_Dny\"]")).click(); // here our control is in the parent window so it is not click on the checkbox because this checkbox is in child window so first move the pointer to the child window
		
		Set<String> childId = driver.getWindowHandles();
		System.out.println(childId);
		for(String s:childId) {          // by using this for loop we store the childId in s refrence variable
			driver.switchTo().window(s);  // now we move our control to the child Window which is store in s refrence variable
		}
		driver.findElement(By.cssSelector("div[class=\"_24_Dny\"]")).click();
		driver.findElement(By.xpath("//span[text()=\"COMPARE\"]")).click();
		
		driver.close();  // this close method only close the child window it is not close the parent window, if anyone ask to close the child window only then use only close method if anyone ask close all the window then use quit mehtod
		
		
	}
	

}
