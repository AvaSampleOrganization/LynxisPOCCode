package Login_Gate;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;

public class TS_LG_006 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_LG_006";
		testDescription = "\"Verify whether the following UI details displayed in the LDAP Login Page.\r\n"
				+ "1.enVision control ORCA Logo\r\n"
				+ "2. Heading- LDAP with back icon.\r\n"
				+ "3. User name\r\n"
				+ "4. Password with eye icon \r\n"
				+ "5. Sign In - button\r\n"
				+ "6. Terms of Use and Privacy Policy\"";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_LG_006() throws Exception {
		Login_Gate a = new Login_Gate(driver, node);
		a.launch_webbrowser1();
		a.verify_LDAP_Navigation();
		a.verify_UI_LDAP_login();
		//Thread.sleep(3000);
		
	}

}
