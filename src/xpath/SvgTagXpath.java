package xpath;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SvgTagXpath {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.name("q")).sendKeys("i phone 15");
		String parentId = driver.getWindowHandle();
		System.out.println(parentId);
		driver.findElement(By.cssSelector("svg[fill='none']")).click();

		driver.findElement(By.xpath("//div[text()=\"Apple iPhone 15 (Blue, 128 GB)\"]/../div")).click();
		Set<String> childId = driver.getWindowHandles();
		System.out.println(childId);
		
		for(String s:childId) {
			driver.switchTo().window(s);
		}
		driver.quit();
	}	

}
