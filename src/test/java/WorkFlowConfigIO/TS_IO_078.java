package WorkFlowConfigIO;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.WorkflowConfigConnector;
import pages.WorkflowConfigIO;


public class TS_IO_078  extends WebBase {

	@BeforeTest
	public void setValues() {
		
		testName = "TS_IO_078";
		testDescription = "Verify whether that Initially the 'Update' button will be in disabled until any changes are made or same changes done again and atleast one record must be added in Field Mapping grid.";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}	

	@Test
	public void Test() throws Exception {
		WorkflowConfigIO o= new WorkflowConfigIO(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.isUpdateButtonVerified("TestEditDescription");
		
	}
}
