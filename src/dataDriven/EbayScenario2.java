package dataDriven;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class EbayScenario2 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		
		FileInputStream fis= new FileInputStream("./Book1.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String url=wb.getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		 WebElement ele = driver.findElement(By.id("gh-cat"));
	        Select s= new Select(ele);
	        s.selectByIndex(7);
	        
	        driver.findElement(By.id("gh-btn")).click();
	        
	        WebElement mac = driver.findElement(By.xpath("//div[text()=\"iPhone\"]"));
	         Point loc = mac.getLocation();
	         int x=loc.getX();
	         int y=loc.getY();
	         System.out.println(x);
	         System.out.println(y);
	         
	         JavascriptExecutor js= (JavascriptExecutor) driver;
	         js.executeScript("window.scrollTo("+x+","+y+")");
	         
	         mac.click();
	         
	         driver.findElement(By.xpath("//p[text()=\"Apple iPhone 13 Pro Max\"]")).click();
	         
	         Thread.sleep(3000);
	         driver.findElement(By.xpath("//h3[contains(text(),'Apple ')]/../h3")).click();
	         
	       //  Thread.sleep(2000);
	         
	     //    WebElement maclap = driver.findElement(By.xpath("(//span[contains(text(),'Apple ')])[9]/../span"));
	      //   Point loc2 = maclap.getLocation();
	       //  int x1=loc2.getX();
	       //  int y1=loc2.getY();
	       //  System.out.println(x1);
	        // System.out.println(y1);
	         
	       //  Thread.sleep(2000);
	       //  js.executeScript("window.scrollTo("+x1+","+y1+")");
	         
	     //    Thread.sleep(2000);
	    //    maclap.click();
	         
	         

	}

}
