package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_099 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_099";
		testDescription = "Verify whether initially pagination will be in hidden mode, When there is more than \"10\", \"Records\" in the grid the pagination will be displayed";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_099() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		waitUntilElementIsDisplayed(40, getLocators("User_Management", "user_management_header"));
		a.verify_usermanagement_navigation();
		a.scrollbartill("User_Management", "next_pagination");
		a.verify_pagination_visibility_based_on_records();
		
	
		
	}

}
