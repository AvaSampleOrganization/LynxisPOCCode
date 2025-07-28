package Login_Gate;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;

public class TS_LG_029 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_LG_029";
		testDescription = "Verify whether  the user can able to navigate to the Privacy policy page on clicking the Privacy policy";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_LG_029() throws Exception {
		Login_Gate a = new Login_Gate(driver, node);
		a.launch_webbrowser1();
		a.verify_Localsignin_Navigation();
		a.verify_privacypage_displayed("Login_Gate", "Local_Privacy_page");     
		
	
		
	}

}
