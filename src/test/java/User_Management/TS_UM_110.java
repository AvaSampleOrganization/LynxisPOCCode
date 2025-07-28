package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_110 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_110";
		testDescription = "Verify whether on clicking the sort icon from the column name, a down arrow is appeared and the column is sorted in ascending order.";
		category = "test";
		testAuthor = "Nagaraj";
	}
 
	@Test
	public void tS_UM_110() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		waitUntilElementIsDisplayed(20, getLocators("User_Management", "admin_tab"));
		a.verify_usermanagement_navigation();
		waitUntilElementIsDisplayed(20, getLocators("User_Management", "NameColumn"));
		a.verifyAscendingSortFunctionality("NameColumn");
	}

}
