package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_082 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_082";
		testDescription = "Verify whether on click of \"Set as Default\" the filter will be marked as \"Default\" tag and the tag should be removed for the previously marked filter. ";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_082() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		//a.filter_navigation();
		a.SaveFilter();
		a.verify_set_as_default_marked_as_default_and_removed_for_previous_filters();
		a.delete_saved_filter();
	}

}
