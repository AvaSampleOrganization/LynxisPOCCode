package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_006  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_006";
		testDescription = "Verify whether on click of the column reorder icon, the following columns and UI will be displayed with checkbox and drag and drop icon, in reorder pop-up-\r\n"
				+ "  - Business Email\r\n"
				+ "  - Role";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test006() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Automation","Sample@123");
		Thread.sleep(5000);
		o.VerifyReorderIcon();
		
	}

}
