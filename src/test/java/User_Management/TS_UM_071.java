package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.User_Management;

public class TS_UM_071 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_071";
		testDescription = "Verify whether on providing same filter name again by the user validation will be displayed as-\"Filter name already taken\".";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_071() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		a.filter_navigation();
		a.verify_duplicate_filter_name_validation();
		a.delete_saved_filter();
	}      

}
