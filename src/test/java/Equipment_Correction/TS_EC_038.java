package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_038 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_038";
		testDescription = "Verify that the user can click the Defer Lane option and is successfully navigated to the Queue Work Title page.";
		category = "test";
		testAuthor = "Uday";   
	}

	@Test
	public void tS_EC_038() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection(); 
		a.Verify_Deferred_Lane();
      
	}                                             

}