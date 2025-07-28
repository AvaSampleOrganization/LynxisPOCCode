package WorkFlowConfigIO;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.WorkflowConfigConnector;
import pages.WorkflowConfigIO;


public class TS_IO_076  extends WebBase {

	@BeforeTest
	public void setValues() {
		
		testName = "TS_IO_076";
		testDescription = "Verify whether On clicking the back icon, the user will be navigated to the I/O grid page.";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}	

	@Test
	public void Test() throws Exception {
		WorkflowConfigIO o= new WorkflowConfigIO(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.isBackIconNavigationVerifeid();
		
	}
}
