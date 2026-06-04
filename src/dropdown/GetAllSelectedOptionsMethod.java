package dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetAllSelectedOptionsMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/select-menu");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement value = driver.findElement(By.id("oldSelectMenu"));
		Select s= new Select(value);
	    s.selectByValue("4");
	    Thread.sleep(3000);
	    s.selectByIndex(3);
	    Thread.sleep(3000);
	    s.selectByVisibleText("Magenta");
		Thread.sleep(2000);
		
		List<WebElement> all = s.getAllSelectedOptions();
		System.out.println(all.size());
		
		for(WebElement w:all) {
			System.out.println(w.getText());
		}
		driver.close();
		

	}

}
