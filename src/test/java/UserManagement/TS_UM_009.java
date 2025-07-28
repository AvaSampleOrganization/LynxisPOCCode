package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_009  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_009";
		testDescription = "Verify whether once the pop-up is closed the results are refelcted in the grid.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test009() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Automation","Sample@123");
		Thread.sleep(5000);
		o.VerifyReorderResult();
		
	}

}
