package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_102 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_102";
		testDescription = "Verify whether “Prev” will be enabled when the user is in 2nd page or more than that.";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_102() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		waitUntilElementIsDisplayed(40, getLocators("User_Management", "next_pagination"));
		a.scrollbartill("User_Management", "next_pagination");
		a.verify_previous_page_enabled_secondpage();		
	}
}
