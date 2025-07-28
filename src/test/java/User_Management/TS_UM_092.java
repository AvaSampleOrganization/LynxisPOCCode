package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_092 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_092";
		testDescription = "Verify whether the based on the selected dropdown value the grid data got displayed ";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_092() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		waitUntilElementIsDisplayed(40, getLocators("User_Management", "user_management_header"));
		a.verify_usermanagement_navigation();
		a.scrollbartill("User_Management", "pageindicator");
		a.verify_selected_dropdown_grid_data_displayed();
		
	
		
	}

}
