package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.Role_Management;


public class TS_RM_045 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_045";
		testDescription = "Verify whether on clicking the sort icon from the column name, a down arrow is appeared and the column is sorted in ascending order.";
		category = "Test";
		testAuthor = "Nagaraj";
	}
 
	@Test
	public void tS_RM_045() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();  
		waitUntilElementIsDisplayed(20, getLocators("Role_Management", "Role_header_grid_column"));
		a.verifyAscendingSortFunctionality("Role_header_grid_column");
	}  

}
