package CompletedWorkItems;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.CompletedWorkItems;

public class TS_CW_017  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_CW_017";
		testDescription = "Verify the CompletedWorkItems Navigation.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test() throws Exception {
		CompletedWorkItems o= new CompletedWorkItems(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Automation01", "Testing@123");
		Thread.sleep(3000);
		o.isFilterApplyVerified("2025/04/16","2025/04/19");
	}

}
