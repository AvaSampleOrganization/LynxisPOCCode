package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_WC_003 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WC_003";
		testDescription = "Verify whether the following Details are  displayed in the Input/Output Images feature, "
				+ "1.I/O_GridTitle "
				+ "2.Version_GridTitle"
				+ "3.Type_GridTitle"
				+ "4.DeviceAlias_GridTitle"
				+ "5.AssociatedWorkflow_GridTitle"
				+ "6.CreatedBy_GridTitle"
				+ "7.ModifiedBy_GridTitle";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_WC_003() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Verify__InputOuput_UI_Elements();   
	}                                 
}     