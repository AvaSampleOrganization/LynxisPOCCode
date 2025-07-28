package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_113 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_113";
		testDescription = "Verify the user is able to export the records from the \"User Management\" grid page.";
		category = "test";
		testAuthor = "Nagaraj";
	}
 
	@Test
	public void tS_UM_113() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		waitUntilElementIsDisplayed(20, getLocators("User_Management", "admin_tab"));
		a.verify_usermanagement_navigation();
		a.verify_UserManagement_ExcelExport();
		
	}

}
