package scripts;

import java.io.IOException;


import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import genericLib.BaseClass;
import pompage.CreateNewtaskPage;
import pompage.DemoActitimeHomePage;
import pompage.DemoActitimeLoginPage;

public class TestCase1 extends BaseClass {
	
	@Test
	public void tc1() throws IOException {
		DemoActitimeLoginPage d= new DemoActitimeLoginPage(driver);
		d.usernamefield();
		d.pasdfield();
		d.loginbutton();
		
		DemoActitimeHomePage d1= new DemoActitimeHomePage(driver);
		d1.addbutton();
		d1.addnewbutton();
		
		CreateNewtaskPage c= new CreateNewtaskPage(driver);
		c.dropdown1(null,"Our company");
		c.dropdown2(null,"Android testing");
		c.cutbutton();
		c.poup(driver);
		
		
		
	}
	

}
