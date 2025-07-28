package WorkFlowConfigIO;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.WorkflowConfigConnector;
import pages.WorkflowConfigIO;


public class TS_IO_080  extends WebBase {

	@BeforeTest
	public void setValues() {
		
		testName = "TS_IO_080";
		testDescription = "Verify whether On clicking the 'Update' button,a toast message will displayed with the verbiage - 'I/O name' Updated Successfully.' for 3 seconds and user will be navigated to the 'Input/Output' grid.";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}	

	@Test
	public void Test() throws Exception {
		WorkflowConfigIO o= new WorkflowConfigIO(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.isUpdateToastVerified("TestEditDescription");	
	}
}
