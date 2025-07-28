package Login_Gate;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;

public class TS_LG_010 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_LG_010";
		testDescription = "Verify whether the user is able to perform the functionalities in Password field\r\n";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_LG_010() throws Exception {
		Login_Gate a = new Login_Gate(driver, node);
		a.launch_webbrowser1();
		a.verify_LDAP_Navigation();
		a.verify_password("Login_Gate", "LDAP_Password");
		//Thread.sleep(3000);
		
	}

}
