package autoSuggestion;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scenario1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement ele=driver.findElement(By.name("q"));
		ele.sendKeys("lap");
		Thread.sleep(2000);
		
		List<WebElement> ele1 = driver.findElements(By.cssSelector("li[role=\"presentation\"]"));
	//	System.out.println(ele1);
		System.out.println(ele1.size());
		for(WebElement w:ele1) {
			System.out.println(w.getText());
		}
		driver.close();
		
		
		
		
	}

}
