package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_101 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_101";
		testDescription = "Verify whether ” Prev” will be disabled when the user is in first page.";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_101() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		waitUntilElementIsDisplayed(40, getLocators("User_Management", "next_pagination"));
		a.scrollbartill("User_Management", "next_pagination");
		a.previous_page_disabled_in_first_page();
		
	
		
	}

}
