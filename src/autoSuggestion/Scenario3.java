package autoSuggestion;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scenario3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.co.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement field=driver.findElement(By.id("APjFqb"));
		field.sendKeys("lap");
		
		Thread.sleep(3000);
		
		List<WebElement> ele = driver.findElements(By.cssSelector("li[role=\"presentation\"]"));
		
		System.out.println(ele.size());
		 
		
		for(WebElement w: ele) {
			
			System.out.println(w.getText());
			
		}
		driver.close();

	}

}
