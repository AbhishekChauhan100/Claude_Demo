package dataDriven;

import java.io.FileInputStream;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class EbayScenario1 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis= new FileInputStream("./Book1.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		
		String url=wb.getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
		String user = wb.getSheet("Sheet1").getRow(1).getCell(2).getStringCellValue();
		String search = wb.getSheet("Sheet1").getRow(1).getCell(1).getStringCellValue();
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        WebElement ele = driver.findElement(By.id("gh-cat"));
        Select s= new Select(ele);
        s.selectByIndex(11);
        
        driver.findElement(By.id("gh-btn")).click();
        
        
	}

}
