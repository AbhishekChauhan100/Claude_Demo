package genericLib;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenShot {
	
	public void getScreenshot(WebDriver driver, String name) throws IOException {
		Date d= new Date();
		String currentDate = d.toString().replace(":", "-");
		
		TakesScreenshot ts= (TakesScreenshot)driver;
		File ram=ts.getScreenshotAs(OutputType.FILE);
		File dest= new File(AutoConstant.screenshotPath+currentDate+name+".png");
		FileUtils.copyDirectory(ram, dest);
	}

}
