package WorkFlowConfigIO;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.WorkflowConfigConnector;
import pages.WorkflowConfigIO;


public class TS_IO_077  extends WebBase {

	@BeforeTest
	public void setValues() {
		
		testName = "TS_IO_077";
		testDescription = "Verify whether the user clicks on the 'Cancel' button,  the user will be navigated to the 'Input/Output' page without saving the data.";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}	

	@Test
	public void Test() throws Exception {
		WorkflowConfigIO o= new WorkflowConfigIO(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.isCancelFunctionalityVerified("TestEditDescription");
		
	}
}
