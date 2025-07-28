package WorkFlowConfigIO;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.WorkflowConfigConnector;
import pages.WorkflowConfigIO;


public class TS_IO_079  extends WebBase {

	@BeforeTest
	public void setValues() {
		
		testName = "TS_IO_079";
		testDescription = "Verify whether the 'Update' button will be enabled only when the user enters the mandatory fields. User will not able to edit the Type and Queue Name it will be in Read-Only mode.";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}	

	@Test
	public void Test() throws Exception {
		WorkflowConfigIO o= new WorkflowConfigIO(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.isUpdateButtonFunctionalityVerified("TestEditDescription");
		
	}
}
