package ManageWorkFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;
import pages.ManageWorkflow;

public class TS_MW_061 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_061";
		testDescription = "Verify whether on click of the filter icon, the Advanced Filter pop-up will be displayed with the mentioned UI.";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_MW_001() throws Exception {

		ManageWorkflow m = new ManageWorkflow(driver, node);

		m.LoginFlow();
		m.navigateToManageWorkflow();
		m.applyAdvancedFilter();
		
		
		

	}

}