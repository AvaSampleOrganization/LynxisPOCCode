package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_005 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_005";
		testDescription = "Verify whether the following details will displayed if the bare chassis option is selected in the equipment classification.\r\n"
				+ "1.Chassis #"
				+ "2.LP #"
				+ "Verify whether the done button is in disabled status if the mandatory fields are not filled.";
		category = "test";
		testAuthor = "Uday";   
	}

	@Test
	public void tS_EC_005() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection(); 
		a.BareChasisContainerHighlightCheck("PortalBareChasisTitle", "PortalBareChasis_Chasis");  
	}                  

}