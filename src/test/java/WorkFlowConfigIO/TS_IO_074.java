package WorkFlowConfigIO;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.WorkflowConfigConnector;
import pages.WorkflowConfigIO;


public class TS_IO_074  extends WebBase {

	@BeforeTest
	public void setValues() {
		
		testName = "TS_IO_074, TS_IO_075";
		testDescription = "Verify whether the following UI will be displayed under Edit I/O screen\r\n"
				+ "		1. Breadcrums\r\n"
				+ "		2.Title: Edit New I/O (with back icon)\r\n"
				+ "		  *I/O Name\r\n"
				+ "		  *Queue Name- Disabled\r\n"
				+ "		  *Type- Disabled\r\n"
				+ "		  *Description\r\n"
				+ "		3. Title-Field Mapping ( Following columns will be displayed inline Grid)\r\n"
				+ "		  *Field\r\n"
				+ "		  *Field Type\r\n"
				+ "		  *Default Value\r\n"
				+ "		  *Actions\r\n"
				+ "		4. Cancel button\r\n"
				+ "		5. Save button";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}	

	@Test
	public void Test() throws Exception {
		WorkflowConfigIO o= new WorkflowConfigIO(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.isEditUIVerified("Test_I/O");
		
	}
}
