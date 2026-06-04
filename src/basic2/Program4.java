package basic2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Program4 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		WebElement prime = driver.findElement(By.xpath("//span[text()=\"Prime\"]"));
		Actions a= new Actions(driver);
		a.moveToElement(prime).perform();
		driver.findElement(By.id("multiasins-img-link")).click();
		Thread.sleep(3000);
		WebElement mobile = driver.findElement(By.xpath("//a[text()=\"Mobiles\"]"));
		a.contextClick(mobile).perform();

	}

}
