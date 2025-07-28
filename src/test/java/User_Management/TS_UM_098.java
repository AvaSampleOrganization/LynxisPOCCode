package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_098 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_098";
		testDescription = "Verify whether scroll should be displayed if more than 10 records are selected.";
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
