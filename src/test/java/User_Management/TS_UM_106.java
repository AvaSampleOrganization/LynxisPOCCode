package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_106 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_106";
		testDescription = "Verify whether when user clicks on next button it will go to next page of Record";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_106() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		waitUntilElementIsDisplayed(40, getLocators("User_Management", "next_pagination"));
		a.verify_next_page_navigation();                 		
	}

}
