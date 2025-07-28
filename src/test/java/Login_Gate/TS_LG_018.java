package Login_Gate;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;

public class TS_LG_018 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_LG_018";
		testDescription = "Verify whether the user can able to navigate to the Local login page on clicking 'Sign in with Local'";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_LG_018() throws Exception {
		Login_Gate a = new Login_Gate(driver, node);
		a.launch_webbrowser1();
		a.verify_Localsignin_Navigation();            
	
		
	}

}
