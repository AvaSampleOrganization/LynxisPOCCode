package Login_Gate;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;

public class TS_LG_013 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_LG_013";
		testDescription = "Verify whether the entered password is covered with mask by clicking the eye icon.";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_LG_013() throws Exception {
		Login_Gate a = new Login_Gate(driver, node);
		a.launch_webbrowser1();
		a.verify_LDAP_Navigation();
		a.enter_LDAP_password_click_password_eye_field();
		a.verify_encrypted_attribute_password_field("Login_Gate", "Local_password");
		
	}

}
