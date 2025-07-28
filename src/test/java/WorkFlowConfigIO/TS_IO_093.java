package WorkFlowConfigIO;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.WorkflowConfigConnector;
import pages.WorkflowConfigIO;


public class TS_IO_093  extends WebBase {

	@BeforeTest
	public void setValues() {
		
		testName = "TS_IO_093";
		testDescription = "Verify whether On unchecking the checkbox against the option, the particular option will be unchecked and the column will be hidden in the grid";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}	

	@Test
	public void Test() throws Exception {
		WorkflowConfigIO o= new WorkflowConfigIO(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.isReorderUnCheckboxFunctionVerified();
		
	}
}
