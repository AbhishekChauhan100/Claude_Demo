package popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConfirmationPopUp2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/alerts");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,800)");
		
		WebElement ele = driver.findElement(By.xpath("(//button[text()=\"Click me\"])[3]"));
		Point loc=ele.getLocation();
		
		int x=loc.getX();
		int y=loc.getY();
		System.out.println(x);
		System.out.println(y);
		
		js.executeScript("window.scrollTo("+x+","+y+") ");
		
		ele.click();
	
		Thread.sleep(2000);
		
		driver.switchTo().alert().dismiss();
		
		Thread.sleep(2000);
		driver.close();

	}

}
