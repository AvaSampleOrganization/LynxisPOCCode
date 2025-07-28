package Login_Gate;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;

public class TS_LG_002 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_LG_002";
		testDescription = "\"Verify whether the following UI details displayed in the Login Page.\r\n"
				+ "1.enVision control|ORCA Logo\r\n"
				+ "2.Sign In with LDAP icon\r\n"
				+ "3. Sign In with Local icon\r\n"
				+ "4.Terms of Use and Privacy Policy\"";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_LG_002() throws Exception {
		Login_Gate a = new Login_Gate(driver, node);
		a.launch_webbrowser1();
		a.verify_UI_elements();
		Thread.sleep(3000);       
		
	}

}
