package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_036  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_036";
		testDescription = "Verify wether when the provided User ID is already present, then validation must be displayed as- 'User ID already exists', on click of Add button.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test036() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyExistingUserID("John","Wick","John","JohnWick@gmail.com","Manoj03","John@123","John@123");
	}

}
