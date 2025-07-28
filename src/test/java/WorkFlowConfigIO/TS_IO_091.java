package WorkFlowConfigIO;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.WorkflowConfigConnector;
import pages.WorkflowConfigIO;


public class TS_IO_091  extends WebBase {

	@BeforeTest
	public void setValues() {
		
		testName = "TS_IO_091";
		testDescription = "Verify whether the  following details will be displayed in the reorder popup,\r\n"
				+ "		1. Grid columns with checkboxes\r\n"
				+ "		  - Versions\r\n"
				+ "		  - Type\r\n"
				+ "		  - Associated Work Flows\r\n"
				+ "		  - Created By\r\n"
				+ "		  - Modified By\r\n"
				+ "		2. Restore defaults- Button";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}	

	@Test
	public void Test() throws Exception {
		WorkflowConfigIO o= new WorkflowConfigIO(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.isReorderUIVerified();
		
	}
}
