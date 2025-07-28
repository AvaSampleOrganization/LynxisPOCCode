package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;

public class TS_EC_006 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_006";
		testDescription = "Verify whether the done button is in enabled if all the mandatory fields are filled."
				+ "Verify whether the work item closed and the user navigated to the work item queue screen on clicking the done button in the details "
				+ "Verify whether the work item closed and the user navigated to the work item queue screen on pressing the enter key in the details";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_EC_006() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection();
		a.BareChasisContainerDataCheck("PortalBareChasisTitle", "PortalBareChasis_Chasis", "PortalRecordPage",
				"PortalSumbitButton_BareChasis");
      
	}       

}