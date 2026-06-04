package dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class IsMultiple {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/select-menu");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement multi = driver.findElement(By.id("cars"));
		
		Select s= new Select(multi);
		Thread.sleep(2000);
		
		//select operation
		s.selectByIndex(0);
		Thread.sleep(2000);
		s.selectByValue("saab");
		Thread.sleep(2000);
		s.selectByVisibleText("Opel");
		Thread.sleep(2000);
		
		List<WebElement> all = s.getAllSelectedOptions();
		System.out.println(all.size());
		
		for(WebElement w:all) {
			System.out.println(w.getText());
		}
		
		
		boolean mult = s.isMultiple();
		System.out.println(mult);
		
		if(mult==true) {
			s.deselectAll();
		}
		else {
			System.out.println("it is false");
		}
		driver.close();
	}

}
