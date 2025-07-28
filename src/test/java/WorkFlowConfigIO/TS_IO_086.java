package WorkFlowConfigIO;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.WorkflowConfigConnector;
import pages.WorkflowConfigIO;


public class TS_IO_086  extends WebBase {

	@BeforeTest
	public void setValues() {
		
		testName = "TS_IO_086";
		testDescription = "Verify whether on clicking the Delete icon in the actions, the particular I/O will be deleted and the toaster 'The I/O has been successfully deleted' and can be restored later in the filter will be displayed for 3 seconds.";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}	

	@Test
	public void Test() throws Exception {
		WorkflowConfigIO o= new WorkflowConfigIO(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.isDeleteToastVerified();
		
	}
}
