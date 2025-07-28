package Login_Gate;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;

public class TS_LG_020 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_LG_020";
		testDescription = "\"Verify whether the following UI details displayed in the Local Login Page.\r\n"
				+ "1.enVision control ORCA Logo\r\n"
				+ "2. Heading- Local with back icon.\r\n"
				+ "3. User name\r\n"
				+ "4. Password with eye icon \r\n"
				+ "5. Sign In - button\r\n"
				+ "6. Terms of Use and Privacy Policy\"";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_LG_020() throws Exception {
		Login_Gate a = new Login_Gate(driver, node);
		a.launch_webbrowser1();
		a.verify_Localsignin_Navigation();
		a.verify_Local_signin_Back_Navigation();      
	
		
	}

}
