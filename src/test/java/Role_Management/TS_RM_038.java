package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.Role_Management;


public class TS_RM_038 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_038";
		testDescription = "Verify the user is able to add Role by selecting  in active";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_038() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();  
		a.verify_clicking_edit_navigates_edit_role();
		a.verify_user_is_able_to_add_inactive_role("","", false);
	}    

}
