package dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Scenario1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement drop=driver.findElement(By.id("searchDropdownBox"));
		
		Select s= new Select(drop);
		
		Thread.sleep(2000);
		s.selectByIndex(2);
	//	Thread.sleep(2000);
		
	//	s.deselectByIndex(2);     // if u try to perform deselect operation on single select dropdown then you get a unsupported0operationException
		
		Thread.sleep(2000);
		s.selectByValue("search-alias=nowstore");
		boolean mul=s.isMultiple();
		System.out.println(mul);
		
		List<WebElement> all = s.getOptions();
		System.out.println(all.size());
		
		for(WebElement w: all) {
			System.out.println(w.getText());
		}
		driver.close();
		
	
		

	}

}
