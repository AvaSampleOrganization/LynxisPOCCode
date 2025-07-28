package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_054  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_054";
		testDescription = "Verify whether the following message is displayed in tooltip on click of delete icon, when the user is already associated with a group-'The user is currently associated with XX group'";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test054() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyDeleteToolTip("Suweatha");
	}

}
