package actionClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapp.skillrary.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement course = driver.findElement(By.xpath("//a[text()=\"COURSE\"]"));
		
		Actions a= new Actions(driver);
		Thread.sleep(3000);
		
		// mouse hover
		a.moveToElement(course).perform();
		driver.findElement(By.xpath("//a[text()=\"selenium Testing987\"]")).click();
		WebElement plusbutton = driver.findElement(By.cssSelector("i[class=\"fa fa-plus\"]"));
		Thread.sleep(3000);
		
		//double click
		a.doubleClick(plusbutton).perform();
		
		
		driver.close();

	}

}
