package Login_Gate;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;

public class TS_LG_011 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_LG_011";
		testDescription = "\"Verify whether the error validation is displayed for the followings:\r\n"
				+ "1. For valid Username and Invalid Password\r\n"
				+ "2. For valid Password and Invalid Username\r\n"
				+ "3. For Invalid Username and Invalid Password\r\n"
				+ "4. For Inactive user with valid Username and Password\r\n"
				+ "\"";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_LG_011() throws Exception {
		Login_Gate a = new Login_Gate(driver, node);
		a.launch_webbrowser1();
		a.verify_LDAP_Navigation();
		a.verify_Password_Invalid_message("Invalid Password entered");
		Thread.sleep(3000);
		a.verify_username_Invalid_message("Invalid Username entered");
		Thread.sleep(3000);
		a.verify_Invalid_message("Invalid username or password entered");
		Thread.sleep(3000);
		a.verify_inactive_user_login("Inactive user login");
		Thread.sleep(2000);
	}

}
