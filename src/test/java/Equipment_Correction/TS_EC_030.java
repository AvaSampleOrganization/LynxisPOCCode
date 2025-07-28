package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_030 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_030";
		testDescription = "Verify whether the user is able to select flat rack classification by clicking the \"6\" key";
		category = "test";
		testAuthor = "Uday";   
	}

	@Test
	public void tS_EC_030() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection(); 
		a.Verify_Clicking_Shortcuts("FlatRock_Container", "KEY6", "FlatRock_Chasis");

	}                   

}