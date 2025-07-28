package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.Role_Management;


public class TS_RM_043 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_043";
		testDescription = "Verify whether the mentioned column has Alphabetical sort in the grid."
				+ "- Role\r\n"
				+ "- Created By\r\n"
				+ "- Last Modified By\"";
		category = "Test";
		testAuthor = "Nagaraj";
	}
 
	@Test
	public void tS_RM_043() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		Thread.sleep(2000);
		a.Role_Management_Navigation();  
		waitUntilElementIsDisplayed(20, getLocators("Role_Management", "Role_header_grid_column"));
		a.verifySortFunctionality("Role_header_grid_column", "RoleColumn_FirstElement");
		a.verifySortFunctionality("Created_By", "CreatedByColumn_FirstElement");
		a.verifySortFunctionality("Last_modified_By", "ModifiedByColumn_FirstElement");
	}  

}
