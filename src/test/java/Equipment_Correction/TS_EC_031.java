package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_031 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_031";
		testDescription = "Verify whether the user is able to select Flat Rack Bundle classification by clicking the \"7\" key";
		category = "test";
		testAuthor = "Uday";   
	}

	@Test
	public void tS_EC_031() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection(); 
		a.Verify_Clicking_Shortcuts("ContainerBundle", "KEY7", "ContainerBundle_FlatRock1");

	}                     

}