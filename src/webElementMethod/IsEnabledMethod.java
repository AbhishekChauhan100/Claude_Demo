package webElementMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabledMethod {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapp.skillrary.com/index.php");
		WebElement text=driver.findElement(By.xpath("(//input[@type=\"text\"])[2]"));
		boolean d=text.isDisplayed();
		System.out.println(d);
		boolean e=text.isEnabled();
		System.out.println(e);
		if(text.isEnabled()) {
			System.out.println("field is enabled you can enter any value");
		}
		else{
			System.out.println("field is not enabled you cant enter any value");
		}
		}

	}


