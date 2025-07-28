package LynxisDemo;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.LynxisDemo;

public class TS_DemoLogin_001 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_DemoLogin_001";
		testDescription = "Verify whether the user can able to navigate to the lynxis login screen";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void TS_DemoLogin_001() throws Exception {
		LynxisDemo a = new LynxisDemo(driver, node);
		a.launchLynxisDemo();
		a.verifyDemoLoginFunctionality();	                 
	}  
}

