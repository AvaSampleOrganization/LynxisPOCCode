package Login_Gate;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;

public class TS_LG_012 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_LG_012";
		testDescription = "Verify whether the Sign in button is disabled when madatory fields are empty.";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_LG_012() throws Exception {
		Login_Gate a = new Login_Gate(driver, node);
		a.launch_webbrowser1();
		a.verify_LDAP_Navigation();
		a.verify_signin_isdisabled("Login_Gate", "LDAP_Sign_in");;
		
	}

}
