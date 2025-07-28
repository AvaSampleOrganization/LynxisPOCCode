package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_079 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_079";
		testDescription = "Verify whether initially the first saved filter will be marked as \"Default\" tag and against each filter vertical icons are dsiplayed.";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_079() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		a.SaveFilter();
		a.verify_default_tag_for_first_saved_filter();
		a.delete_saved_filter();
	}  

}
