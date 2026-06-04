package basic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Program1 {
	public static void main(String[]args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://test-v2.tutree.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String ExpectedTitle= "Online Coding Classes for Kids Near Me | Roblox & Scratch Coding Classes";
		String ActualTitle=driver.getTitle();
		System.out.println("expected title :"+ ExpectedTitle );
		System.out.println("Actual title :"+ ActualTitle );
		
		// use normal if-else block for verification
		if(ExpectedTitle.equals(ActualTitle)) {
			System.out.println("test case passed");
		}
		else {
			System.out.println("test case failed");
		}
		// use assertion for verification
		Assert.assertEquals(ActualTitle, ExpectedTitle);
			System.out.println("test case passed");
			
			System.out.println("hii git hub");
			
		
		
	}

}
