package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.Role_Management;


public class TS_RM_042 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_042";
		testDescription = "Verify whether the sort icon is applicable when there is more than one records in the grid.";
		category = "Test";
		testAuthor = "Nagaraj";
	}
 
	@Test
	public void tS_RM_042() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		Thread.sleep(2000);
		a.Role_Management_Navigation();  
		waitUntilElementIsDisplayed(20, getLocators("Role_Management", "RoleColumn"));
		a.VerifySort_MoreRecords("Role_Management", "RoleColumn");
	}  

}
