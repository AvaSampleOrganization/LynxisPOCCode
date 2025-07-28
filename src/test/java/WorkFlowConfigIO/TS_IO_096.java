package WorkFlowConfigIO;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.WorkflowConfigConnector;
import pages.WorkflowConfigIO;


public class TS_IO_096  extends WebBase {

	@BeforeTest
	public void setValues() {
		
		testName = "TS_IO_096";
		testDescription = "Verify whether when user clicks on the checkbox against the I/O column, all the records in the I/O grid will be selected.Verify whether when user clicks on the checkbox against the Connector column, all the records in the Connector grid will be selected.";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}	

	@Test
	public void Test() throws Exception {
		WorkflowConfigIO o= new WorkflowConfigIO(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.isIOCheckBoxVerified();
	}
}