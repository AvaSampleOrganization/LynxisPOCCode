package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_104 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_104";
		testDescription = "Verify whether Next will be enabled when the grid has more than \"10\" entity.";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_104() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		waitUntilElementIsDisplayed(40, getLocators("User_Management", "TotalRecordCount"));
		a.verify_next_button_enabled_more_than_10();	
	}

}
