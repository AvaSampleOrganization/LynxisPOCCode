package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_087 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_087";
		testDescription = "Verify whether the no of records displayed as read only text if records are less than 10 or equal to 10";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_087() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		waitUntilElementIsDisplayed(40, getLocators("Login_Gate", "pageindicator"));
		a.scrollbartill("Login_Gate", "pageindicator");
		a.verifyRecordsDisplayedAsReadOnly();	
		
	}   

}
