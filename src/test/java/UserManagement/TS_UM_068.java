package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.AddDevice;
import pages.UserManagement;

public class TS_UM_068  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_068";
		testDescription = "Verify the Pagination Feature.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test066() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(3000);
		o.VerifyPaginationFunctionality();
	}  

}
