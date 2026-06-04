package loginscenario;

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

public class Screenshot {
	
	public static void main(String[]args) throws IOException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://test.tutree.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.findElement(By.linkText("Try a free lesson"));
		
		TakesScreenshot ts= (TakesScreenshot)driver;
		Date d = new Date();
		String dateTime= d.toString().replace("","_" ).replace(":","_");
		
		File ram =ts.getScreenshotAs(OutputType.FILE);
		File dest= new File("./Screenshot/"+dateTime+".png");
		Files.copy(ram, dest);
		
		
	}

}
