package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.Role_Management;


public class TS_RM_041 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_041";
		testDescription = "Verify whether the sort icon functionality is not applicable when there is no records in the grid.";
		category = "Test";
		testAuthor = "Nagaraj";
	}
 
	@Test
	public void tS_RM_041() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();  
		a.VerifySort_NotDisplayed("Role_Management", "RoleColumn", "Role_SORT_Arrow"); 
	}  

}
