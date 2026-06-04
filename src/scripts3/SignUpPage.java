package scripts3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SignUpPage {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/register.php");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("firstname")).sendKeys("abhishek");
		Thread.sleep(2000);
		driver.findElement(By.id("lastname")).sendKeys("chauhan");
		Thread.sleep(2000);
		driver.findElement(By.id("username")).sendKeys("depti2202@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("Machine@10");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@value=\"Register\"]")).click();
		

	}

}
