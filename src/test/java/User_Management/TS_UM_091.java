package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_091 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_091";
		testDescription = "Verify whether the dropdown values got adjusted based on the grid data ";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_091() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		waitUntilElementIsDisplayed(40, getLocators("User_Management", "user_management_header"));
		a.verify_usermanagement_navigation();
		waitUntilElementIsDisplayed(40, getLocators("User_Management", "PaginationBar"));
		a.scrollbartill("User_Management", "PaginationBar");
		a.verify_Records_Dropdown_gets_adjusted();
		
	
		
	}

}
