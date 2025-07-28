package Login_Gate;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;

public class TS_LG_027 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_LG_027";
		testDescription = "Verify whether the user can login with valid UserID and password by clicking 'Sign In' button";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_LG_027() throws Exception {
		Login_Gate a = new Login_Gate(driver, node);
		a.launch_webbrowser1();
		a.verify_Localsignin_Navigation();
		a.verify_valid_Local_login();  
		
	
		
	}

}
