package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.User_Management;

public class TS_UM_078 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_078";
		testDescription = "Verify whether the number of Saved Filters is displayed in paranthesis and its dynamically changed on addition of filters.";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_078() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		a.filter_navigation();
		a.verifySavedFiltersDisplay();         
		    
	}

}
