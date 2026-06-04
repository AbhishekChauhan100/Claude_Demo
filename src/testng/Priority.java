package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {
	
	@Test(priority=-1)				// priority is the annotation in testNG to give the priority of test cases
		public void test() {
		Reporter.log("hello",true);
		}
	
	@Test(priority=1)
	public void calls() {
		Reporter.log("calls",true);
		
	}
	@Test(priority=0)
	public void demo() {
		Reporter.log("demo",true);
		
	}
	
	@Test(priority=2)
	public void chats() {
		Reporter.log("chats",true);
		
	}

}
