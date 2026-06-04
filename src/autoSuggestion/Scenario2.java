package autoSuggestion;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scenario2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.co.in/");
		WebElement ele=driver.findElement(By.cssSelector("textarea[title=\"Search\"]"));
		ele.sendKeys("i pho");
		Thread.sleep(3000);
		
		List<WebElement> ele1 = driver.findElements(By.cssSelector("li[role=\"presentation\"]"));
		System.out.println(ele1.size());
		
		for(WebElement w:ele1) {
			System.out.println(w.getText());
		}
		driver.close();
		
	}

}
