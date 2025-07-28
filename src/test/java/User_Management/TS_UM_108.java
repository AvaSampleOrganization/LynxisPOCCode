package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_108 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_108";
		testDescription = "Verify whether the sort icon is applicable when there is more than one records in the grid.";
		category = "test";
		testAuthor = "Nagaraj";
	}
 
	@Test
	public void tS_UM_108() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		waitUntilElementIsDisplayed(20, getLocators("User_Management", "RoleColumn"));
		a.VerifySort_MoreRecords("User_Management", "RoleColumn");                 		
	}

}
