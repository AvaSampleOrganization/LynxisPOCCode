package WorkflowDeployment;

import java.util.Random;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkflowDeployment;

public class TS_WFD_004  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_WFD_004";
		testDescription = "Verify the CompletedWorkItems Navigation.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test() throws Exception {
		WorkflowDeployment o= new WorkflowDeployment(driver, node);
		Random random = new Random();
		int twoDigitNumber = 10 + random.nextInt(90); 
		
		o.launch_Wobrowser();
		o.VerifyUserLogin("Automation01", "Testing@123");
		Thread.sleep(5000);
		o.isWorkflowDataCreatedVerified("TestWorkflow - "+twoDigitNumber);
	}

}
