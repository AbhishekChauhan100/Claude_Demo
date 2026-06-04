package xpath;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class XpathUsingCssSelector {

	public static void main(String[] args) throws InterruptedException {
		
		//ChromeOptions options= new ChromeOptions();
	//	options.setBinary("C:\\Users\\abhis\\Downloads\\chrome-win64\\chrome-win64\\chrome.exe");
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.cssSelector("img[alt=\"Mobiles\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("img[class=\"kJjFO0\"]")).click();
		Thread.sleep(2000);
		driver.close();
		

	}

}
