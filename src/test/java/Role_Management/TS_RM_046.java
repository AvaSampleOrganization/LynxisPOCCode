package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.Role_Management;


public class TS_RM_046 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_046";
		testDescription = "Verify whether when the user clicks on the Sort icon again, the up arrow icon is displayed and the column is sorted in descending order.";
		category = "Test";
		testAuthor = "Nagaraj";
	}
 
	@Test
	public void tS_RM_046() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();  
		waitUntilElementIsDisplayed(20, getLocators("Role_Management", "Role_header_grid_column"));
		a.verifyDescendingSortFunctionality("Role_header_grid_column");
	}  

}
