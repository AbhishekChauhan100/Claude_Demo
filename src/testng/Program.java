package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Program {
	
	@Test
	
	public void demo() {
		Reporter.log("hello java",true);
		Reporter.log("hello selenium",false);
		
	}

}
