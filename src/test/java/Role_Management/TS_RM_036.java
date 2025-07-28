package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.Role_Management;


public class TS_RM_036 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_036";
		testDescription = "Verify whether the user able to select \"In Active\"";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_036() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();  
		a.verify_clicking_edit_navigates_edit_role();
		a.verify_user_is_able_to_select_In_Active();
	}      

}
