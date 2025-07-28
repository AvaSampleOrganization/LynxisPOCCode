package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_097 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_097";
		testDescription = "Verify whether the no of record count is displayed when applying filter or search in the \"Grid Name\" grid page.";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_098() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		waitUntilElementIsDisplayed(40, getLocators("User_Management", "user_management_header"));
		a.verify_usermanagement_navigation();
		a.scrollbartill("User_Management", "next_pagination");
		
		
	
		
	}

}
