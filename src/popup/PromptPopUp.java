package popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PromptPopUp {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/alerts");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		
		WebElement prompt = driver.findElement(By.xpath("(//button[text()=\"Click me\"])[4]"));
		Thread.sleep(3000);
		prompt.click();
		Thread.sleep(3000);
		driver.switchTo().alert().sendKeys("hello");
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		driver.close();

	}

}
