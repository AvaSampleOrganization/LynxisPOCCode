package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_044  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_044";
		testDescription = "Verify whether on clicking  the 'Add' button, a successful toast message 'User Added Successfully' will be displayed for 3 seconds.The added record will be reflected in the User management grid.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test044() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyLocalAddButtonFunctionality("Test","User","LocalAddTest","JohnWick001@gmail.com","JohnWick101","John@123","John@123");
	}

}
