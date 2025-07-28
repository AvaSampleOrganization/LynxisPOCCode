package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_100 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_100";
		testDescription = "Verify whether there are 1,2,3 paginations displayed. Clicking on 1 will navigate to 1st page . Clicking on 2 will navigate to 2nd page and so on.";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_100() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		waitUntilElementIsDisplayed(40, getLocators("User_Management", "next_pagination"));
		a.scrollbartill("User_Management", "next_pagination");
		a.previous_page_disabled_in_first_page();
		
	
		
	}

}
