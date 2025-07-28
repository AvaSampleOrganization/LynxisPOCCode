package Login_Gate;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;

public class TS_LG_026 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_LG_026";
		testDescription = "Verify whether the entered password is unmasked form by clicking the eye icon again";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_LG_026() throws Exception {
		Login_Gate a = new Login_Gate(driver, node);
		a.launch_webbrowser1();
		a.verify_Localsignin_Navigation();
		a.enter_Local_password_click_password_eye_field();
		a.verify_decrypted_attribute_password_field("Login_Gate", "Local_password");   
		
	
		
	}

}
