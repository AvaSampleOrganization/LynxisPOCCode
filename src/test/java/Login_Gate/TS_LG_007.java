package Login_Gate;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;

public class TS_LG_007 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_LG_007";
		testDescription = "Verify whether the user can return to the login screen by clicking the back arrow in LDAP page";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_LG_007() throws Exception {
		Login_Gate a = new Login_Gate(driver, node);
		a.launch_webbrowser1();
		a.verify_LDAP_Navigation();
		a.verify_LDAP_Back_Navigation();
		//Thread.sleep(3000);
		
	}

}
