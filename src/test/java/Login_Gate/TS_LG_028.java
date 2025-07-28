package Login_Gate;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;

public class TS_LG_028 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_LG_028";
		testDescription = "Verify whether  the user can able to navigate to the Terms and Conditions page on clicking the Terms of use.";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_LG_028() throws Exception {
		Login_Gate a = new Login_Gate(driver, node);
		a.launch_webbrowser1();
		a.verify_Localsignin_Navigation();
		a.verify_terms_displayed("Login_Gate", "Local_Terms_page");  
				
	}

}
