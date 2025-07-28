package ManageWorkFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;
import pages.ManageWorkflow;

public class TS_MW_065to68 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_065to68";
		testDescription = "Verify whether the user can able to select the workflow in the line level and the action dropdown is enabled ";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_MW_001() throws Exception {

		ManageWorkflow m = new ManageWorkflow(driver, node);

		m.LoginFlow();
		m.navigateToManageWorkflow();
		m.verifyMultiselectTheWorkflow();
		
		
		

	}

}