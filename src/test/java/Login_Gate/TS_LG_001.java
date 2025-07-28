package Login_Gate;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;

public class TS_LG_001 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_LG_001";
		testDescription = "Verify whether the user can able to navigate to the lynxis login screen";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_LG_001() throws Exception {
		Login_Gate a = new Login_Gate(driver, node);
		a.launch_webbrowser1();                
		                 
		   
	}  

}
