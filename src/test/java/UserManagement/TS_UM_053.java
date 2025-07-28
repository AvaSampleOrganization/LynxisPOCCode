package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_053  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_053";
		testDescription = "Verify whether the newly created and modified records are displayed at the top.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test053() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyNewModifiedRecordTopDisplay("Test User", "New Test", "Abi", "Nandha", "Abi Ram 09", "Abin@123","Abin@123");
	}

}
