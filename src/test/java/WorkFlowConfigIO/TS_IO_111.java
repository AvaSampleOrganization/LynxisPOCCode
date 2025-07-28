package WorkFlowConfigIO;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.WorkflowConfigConnector;
import pages.WorkflowConfigIO;


public class TS_IO_111  extends WebBase {

	@BeforeTest
	public void setValues() {
		
		testName = "TS_IO_111, TS_IO_112, TS_IO_113, TS_IO_114, TS_IO_115, TS_IO_116, TS_IO_117, TS_IO_118 ";
		testDescription = "Verify whether the no of records displayed as read only text if records are less than 10 or equal to 10.";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}	

	@Test
	public void Test() throws Exception {
		WorkflowConfigIO o= new WorkflowConfigIO(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.IsRecordsDropdownVerified();
	}
}