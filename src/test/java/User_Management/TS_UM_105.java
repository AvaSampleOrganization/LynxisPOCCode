package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.User_Management;

public class TS_UM_105 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_105";
		testDescription = "Verify whether “Next” will be disabled when the user is in last page of the grid.";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_105() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.VerifyPaginationFunctionality();               
	}                                                      

}
