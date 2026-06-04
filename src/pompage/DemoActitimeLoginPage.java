package pompage;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericLib.PropertyFile;

public class DemoActitimeLoginPage {
	
	@FindBy(id="username")
	private WebElement username;
	
	@FindBy(name="pwd")
	private WebElement psd;
	
	@FindBy(xpath="//div[text()=\"Login \"]")
	private WebElement loginbtn;
	
	public DemoActitimeLoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public void usernamefield(){
		username.sendKeys("ac003001@gmail.com");
	}
	public void pasdfield() {
		psd.sendKeys("machine@10");
	}
	public void loginbutton() {
		loginbtn.click();
	}

}
