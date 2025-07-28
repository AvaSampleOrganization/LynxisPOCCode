package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_059  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_059";
		testDescription = "Verify whether the search results is displayed by clicking the search icon.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test059() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifySearchUsingSearchIcon("Arokya");
	}

}
