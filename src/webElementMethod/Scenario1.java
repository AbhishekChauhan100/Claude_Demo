package webElementMethod;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scenario1 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/bitsflow/login.do");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement text=driver.findElement(By.xpath("//td[text()=\"Please identify yourself\"]"));
		System.out.println(text.getText());
		System.out.println(text.getTagName());
		
		System.out.println(text.getLocation());
		
		System.out.println(text.isEnabled());
		
	}

}
