package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_109 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_109";
		testDescription = "Verify whether the mentioned column has Alphabetical sort in the grid 1. Name, 2. Role";
		category = "test";
		testAuthor = "Nagaraj";
	}
 
	@Test
	public void tS_UM_109() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		waitUntilElementIsDisplayed(20, getLocators("User_Management", "NameColumn"));
		a.verifySortFunctionality("NameColumn", "FirstGridElement_Name");
		a.verifySortFunctionality("RoleColumn", "FirstGridElement_Role");
		                 		
	}

}
