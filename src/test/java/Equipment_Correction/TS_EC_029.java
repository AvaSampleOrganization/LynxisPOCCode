package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_029 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_029";
		testDescription = "Verify whether the user is able to select three container classification by clicking the \"5\" key";
		category = "test";
		testAuthor = "Uday";   
	}

	@Test
	public void tS_EC_029() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection(); 
		a.Verify_Clicking_Shortcuts("Three_Container", "KEY5", "Three_ContainerFront");

	}                 

}