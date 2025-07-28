package Login_Gate;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;

public class TS_LG_023 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_LG_023";
		testDescription = "\"Verify whether the error validation is displayed for the followings:\r\n"
				+ "1. For valid UserID and Invalid Password\r\n"
				+ "2. For valid Password and Invalid UserID\r\n"
				+ "3. For Invalid UserID and Invalid Password\r\n"
				+ "4. For Inactive user with valid UserID and Password\r\n"
				+ "\"";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_LG_023() throws Exception {
		Login_Gate a = new Login_Gate(driver, node);
		a.launch_webbrowser1();
		a.verify_Localsignin_Navigation();
		a.verify_Local_Password_Invalid_message("Enter valid User ID/password");
		Thread.sleep(2000);
		a.verify_Local_username_Invalid_message("Enter valid User ID/password");
		Thread.sleep(2000);
		a.verify_Local_Invalid_message("Enter valid User ID/password");
		Thread.sleep(2000);
		a.verify_Local_inactive_user_login("Enter valid User ID/password");            
		
	
		
	}

}
