package WorkFlowConfigIO;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.WorkflowConfigConnector;
import pages.WorkflowConfigIO;


public class TS_IO_120  extends WebBase {

	@BeforeTest
	public void setValues() {
		
		testName = "TS_IO_120, TS_IO_121, TS_IO_122, TS_IO_123, TS_IO_124, TS_IO_125";
		testDescription = "Verify whether initially pagination will be in hidden mode, When there is more than '10', 'Records' in the grid the pagination will be displayed";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}	

	@Test
	public void Test() throws Exception {
		WorkflowConfigIO o= new WorkflowConfigIO(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.IsPaginationVerified();
	}
}