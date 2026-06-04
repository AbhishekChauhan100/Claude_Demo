package pompage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class DemoActitimeHomePage {
	
	@FindBy(xpath="//button[text()=\"+\"]")
	private WebElement plusbtn;
	
	@FindBy(xpath="//button[text()=\"Add New\"]")
	private WebElement addnewbtn;
	
	public DemoActitimeHomePage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public void addbutton() {
		plusbtn.click();
	}
	public void addnewbutton() {
		addnewbtn.click();
	}
	
	

}
