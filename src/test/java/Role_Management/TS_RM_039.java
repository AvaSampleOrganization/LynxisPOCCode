package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.Role_Management;


public class TS_RM_039 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_039";
		testDescription = "Verify Whether the Edit Role Screen menu in Read Only Mode";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_039() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();  
		a.verify_clicking_edit_navigates_edit_role();
		a.verifyEditRoleScreenIsReadOnly();
	}  

}
