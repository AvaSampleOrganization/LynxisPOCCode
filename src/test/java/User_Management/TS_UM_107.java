package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_107 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_107";
		testDescription = "Verify whether the sort icon functionality is not applicable when there is no records in the grid.";
		category = "test";
		testAuthor = "Nagaraj";
	}
 
	@Test
	public void tS_UM_107() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		a.VerifySort_NotDisplayed("User_Management", "RoleColumn", "Role_SORT_Arrow");                 		
	}

}
