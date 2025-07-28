package Login_Gate;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;

public class TS_LG_015 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_LG_015";
		testDescription = "Verify whether the user can login with valid Username and valid password by clicking 'Sign In'button";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_LG_015() throws Exception {
		Login_Gate a = new Login_Gate(driver, node);
		a.launch_webbrowser1();
		a.verify_LDAP_Navigation();
		a.verify_valid_LDAP_login();
		
	
		
	}

}
