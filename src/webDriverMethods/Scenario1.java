package webDriverMethods;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scenario1 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String parentId=driver.getWindowHandle();
		System.out.println(parentId);
		
		String url=driver.getCurrentUrl();
		System.out.println(url);
		
		String title=driver.getTitle();
		System.out.println(title);
		
		String source = driver.getPageSource();
		//System.out.println(source);
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		//driver.navigate().to("https://www.amazon.com/");
		
		Set<String> childId = driver.getWindowHandles();
		System.out.println(childId);
		for(String s:childId) {
			driver.switchTo().window(s);
		}
		//driver.navigate().back();
		driver.navigate().refresh();
		

	}

}
