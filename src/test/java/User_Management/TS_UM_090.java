package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_090 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_090";
		testDescription = "Verify whether the dropdown values got adjusted based on the grid data ";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_090() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		a.scrollbartill("User_Management", "pageindicator");
		a.verify_Records_Dropdown_gets_adjusted();
		
	
		
	}

}
