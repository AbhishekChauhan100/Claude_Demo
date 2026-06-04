package actionClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mousehover {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ebay.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement electronics = driver.findElement(By.xpath("(//a[text()=\"Electronics\"])[2]"));
		
		Actions a= new Actions(driver);
		
		// mouse hover
		a.moveToElement(electronics).perform();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[text()=\"Samsung\"]")).click();
		
		driver.close();

	}

}
