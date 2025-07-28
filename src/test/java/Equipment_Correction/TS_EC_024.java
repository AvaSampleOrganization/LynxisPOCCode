package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_024 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_024";
		testDescription = "Verify that the Done button is enabled when all mandatory fields are filled, and that the work item closes and the user is navigated to the work item queue screen upon clicking the Done button or pressing the Enter key in the details.";
		category = "test";
		testAuthor = "Uday";   
	}

	@Test
	public void tS_EC_024() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection(); 
		a.ChasisBundleContainersDataCheck("ChasisBundle", "ChasisBundle_Chasis1", "ChasisBundle_Chasis2", "ChasisBundle_Chasis3","ChasisBundle_Chasis4","ChasisBundle_Chasis5","ChasisBundle_Liscense","Records_ChasisBundle");

	}                  

}