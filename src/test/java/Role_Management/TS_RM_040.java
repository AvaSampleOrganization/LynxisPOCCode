package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.Role_Management;


public class TS_RM_040 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_040";
		testDescription = "Verify the user is able to export the records from the \"Role Management\" grid page.";
		category = "Test";
		testAuthor = "Nagaraj";
	}
 
	@Test
	public void tS_RM_040() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		waitUntilElementIsDisplayed(20, getLocators("Role_Management", "AdminTab"));
		a.Role_Management_Navigation();  
		a.verify_RoleManagement_ExcelExport();
	}  

}
