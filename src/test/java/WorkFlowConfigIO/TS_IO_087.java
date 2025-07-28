package WorkFlowConfigIO;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.WorkflowConfigConnector;
import pages.WorkflowConfigIO;


public class TS_IO_087  extends WebBase {

	@BeforeTest
	public void setValues() {
		
		testName = "TS_IO_087";
		testDescription = "Verify whether  the I/O is already associated with any workflows, the pop-up will appear as info message:\r\n"
				+ "		'Unable to Delete: 'I/O name' is associated with 'Workflow Name'' for 3 seconds.";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}	

	@Test
	public void Test() throws Exception {
		WorkflowConfigIO o= new WorkflowConfigIO(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.isNotDeleteFunctionalityVerified("Call Button Pressed");
		
	}
}
