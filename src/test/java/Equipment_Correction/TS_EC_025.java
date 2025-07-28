package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_025 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_025";
		testDescription = "Verify whether the following breadcrumb will displayed in the Work item queue screen.\r\n"
				+ "Work item Queue > Equipment Correction On lane (Lane number).";
		category = "test";
		testAuthor = "Uday";   
	}

	@Test
	public void tS_EC_025() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection(); 
		a.Verify_Breadcrumbs();

	}                

}