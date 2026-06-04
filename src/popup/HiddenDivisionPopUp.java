package popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenDivisionPopUp {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/bitsflow/login.do");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("username")).sendKeys("ac003001@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("machine@10");
		
		driver.findElement(By.xpath("//div[text()=\"Login \"]")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//span[text()=\"Feb 12 - Feb 18, 2024\"]")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//div[text()=\"17\"]")).click();
		

	}

}
