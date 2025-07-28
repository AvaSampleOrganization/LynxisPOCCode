package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_081 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_081";
		testDescription = "Verify whether on click of delete the saved filter will be deleted";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_081() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		//a.filter_navigation();
		a.SaveFilter();
		a.verify_Delete_Filter();	
	}            

}
