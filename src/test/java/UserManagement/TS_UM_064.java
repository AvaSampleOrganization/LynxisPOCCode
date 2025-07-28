package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_064  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_064";
		testDescription = "Verify whether all the records are displayed on clearing the keywords and click on the Search icon/ Enter button.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test064() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyEmptySearch();
	}

}
