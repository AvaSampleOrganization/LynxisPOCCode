package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.Role_Management;


public class TS_RM_044 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_044";
		testDescription = "Verify whether the mentioned column has Numerical sort in the grid."
				+ "- Created On"
				+ "- Last Modified On";
		category = "Test";
		testAuthor = "Nagaraj";
	}
 
	@Test
	public void tS_RM_044() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();  
		waitUntilElementIsDisplayed(20, getLocators("Role_Management", "Role_header_grid_column"));
		a.verifySortFunctionality("Created_On", "CreatedOnColumn_FirstElement");
		a.verifySortFunctionality("Last_modified_On", "ModifiedOnColumn_FirstElement");
	}  

}
