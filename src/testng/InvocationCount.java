package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class InvocationCount {
	
	@Test(priority=-1,invocationCount=2)  // invocationCount is the annotation in testNG to run more than one times of test cases
	public void learn() {
		Reporter.log("learn",true);
	}
	@Test(priority=1)
	public void chats() {
		Reporter.log("chats",true);
	}
	@Test(priority=2,invocationCount=3)
	public void demo() {
		Reporter.log("demo",true);
	}
	@Test(priority=0,invocationCount=2)
	public void test() {
		Reporter.log("test",true);
	}

}
