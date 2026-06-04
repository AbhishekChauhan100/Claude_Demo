package screenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class Test1 {

	public static void main(String[] args) throws IOException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com/watch?v=uJ6WU-u4i3w&list=RDX863jtQGXys&index=25");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.cssSelector("svg[class=\"external-icon\"]"));
		
		// downcasting 
		TakesScreenshot ts=(TakesScreenshot) driver;
		
		// date class
		Date d= new Date();
		
		// convert normal date into string type
		String datetime = d.toString().replace(" ", "_").replace(":", "_");
		
		File ram = ts.getScreenshotAs(OutputType.FILE);
		
		File destination= new File("./Screenshot/"+"YouTube"+datetime+".png");
		
		Files.copy(ram,destination);

	}

}
