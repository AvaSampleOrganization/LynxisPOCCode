package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_003 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_003";
		testDescription = "Verify whether the following details displayed in the details while the bobtail classification is selected.\r\n"
				+ "1. Verbiage - \"Are you sure this is a Bobtail?"
				+ "2.Yes Enter Button.";
		category = "test";
		testAuthor = "Uday";   
	}

	@Test
	public void tS_EC_003() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection(); 
		a.BobTailContainerHighlightCheck("PortalBobTailContainer", "PortalYesButton", "PortalNoButton");  

	}                     

}