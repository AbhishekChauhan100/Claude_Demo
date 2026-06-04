package pompage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreateNewtaskPage {
	@FindBy(xpath="//div[@class=\"dropdownButton\"]")
	private WebElement glaxydropdown;
	
	@FindBy(xpath="//div[@class=\"dropdownButton\"]")
	private WebElement androiddropdown;
	
	@FindBy(id="closeCreateTasksPopupButton")
	private WebElement cutbtn;
	
	public CreateNewtaskPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	public void dropdown1(WebElement ele,String name) {
		glaxydropdown.click();
		Select s= new Select(ele);
		s.selectByVisibleText(name);
	}
	public void dropdown2(WebElement ele, String name) {
		androiddropdown.click();
		Select s= new Select(ele);
		s.selectByVisibleText(name);
	}
	
	public void cutbutton() {
		cutbtn.click();
	}
	public void poup(WebDriver driver) {
		driver.switchTo().alert().accept();
		
	}
	

}
