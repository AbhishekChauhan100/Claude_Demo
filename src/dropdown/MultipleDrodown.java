package dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultipleDrodown {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/select-menu");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement ele=driver.findElement(By.id("cars"));
		 Select s= new Select(ele);
		 
		 // select operation 
		 s.selectByIndex(0);
		 s.selectByValue("saab");
		 s.selectByVisibleText("Opel");
		 
		 
		/* // deselect operation
		 s.deselectByIndex(0);
		 s.deselectByValue("saab");
		 s.deselectByVisibleText("Opel");  */
		 
		 List<WebElement> all = s.getAllSelectedOptions();
		 System.out.println(all.size());
		 
		 for(WebElement w: all) {
			 System.out.println(w.getText());
		 }
		 
		 // deselect operation
		 s.deselectByIndex(0);
		 s.deselectByValue("saab");
		 s.deselectByVisibleText("Opel");
		 
		 
		 driver.close();
	}

}
