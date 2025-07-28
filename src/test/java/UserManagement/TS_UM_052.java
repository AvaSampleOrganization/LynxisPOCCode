package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_052  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_052";
		testDescription = "Verify whether on clicking  the \"Update \"button, a success toast message 'User Details Updated Successfully' will be displayed for 3 seconds. The update record will be reflected in the User management grid.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test052() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyEditUpdateButtonFunctionality("TestEditUpdate");
	}

}
