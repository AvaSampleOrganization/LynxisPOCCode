package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;

public class TS_EC_004 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_004";
		testDescription = "Verify whether the work item is displayed In the in progress work items when the work item is not yet completed."
				+ "Verify whether the work item is closed and the user navigated to the work item queue screen on clicking the yes button in the details ";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_EC_004() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection();
		a.BobTailContainerFunctionalCheck("PortalBobTailContainer", "PortalYesButton", "PortalNoRecordsFound");

	}    

}