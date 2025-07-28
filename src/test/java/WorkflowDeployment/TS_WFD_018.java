package WorkflowDeployment;


import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkflowDeployment;

public class TS_WFD_018  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_WFD_018";
		testDescription = "Verify the CompletedWorkItems Navigation.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test() throws Exception {
		WorkflowDeployment o= new WorkflowDeployment(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Automation01", "Testing@123");
		Thread.sleep(5000);
		o.isLaneInvalidSearchVerified("Invalid");
	}

}
