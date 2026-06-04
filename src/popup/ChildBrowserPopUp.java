package popup;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ChildBrowserPopUp {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ebay.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("gh-ac")).sendKeys("phone");
		driver.findElement(By.id("gh-btn")).click();
		
		driver.findElement(By.xpath("//span[text()=\"Apple iPhone 6/6s 16GB 32GB 128GB Unlocked Verizon Hayai Mobile AT&T 4G LTE\"]/../span")).click();
		
		Set<String> child = driver.getWindowHandles();
		System.out.println(child.size());
		for(String s:child) {
		driver.switchTo().window(s);
	
		}
		System.out.println(child);
		
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,200)");
		
		WebElement childpage = driver.findElement(By.id("x-msku__select-box-1000"));
		
		Select s= new Select(childpage);
		s.selectByVisibleText("6s");
		List<WebElement> all = s.getOptions();
		System.out.println(all.size());
		for(WebElement w: all) {
			System.out.println(w.getText());
		}
		
		WebElement drop = driver.findElement(By.id("x-msku__select-box-1001"));
		Select s1= new Select(drop);
		s1.selectByVisibleText("Rose Gold");
		List<WebElement> all2 = s1.getOptions();
		System.out.println(all2.size());
		for(WebElement w1:all2) {
			System.out.println(w1.getText());
		}
		
		driver.quit();
	}

}
