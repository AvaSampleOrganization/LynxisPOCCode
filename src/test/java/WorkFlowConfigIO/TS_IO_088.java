package WorkFlowConfigIO;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.WorkflowConfigConnector;
import pages.WorkflowConfigIO;


public class TS_IO_088  extends WebBase {

	@BeforeTest
	public void setValues() {
		
		testName = "TS_IO_088, TS_IO_089, TS_IO_090";
		testDescription = "Verify whether on checking the 'Show deleted items' in filter. The deleted items will be restored in the grid and only deleted records will be displayed in mentioned UI-\r\n"
				+ "		1. All the delete records are highlighted in red colour with 'Restore' icon.";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}	

	@Test
	public void Test() throws Exception {
		WorkflowConfigIO o= new WorkflowConfigIO(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.isRestoreFunctionalityVerified("Test_I/O_1");
		
	}
}
