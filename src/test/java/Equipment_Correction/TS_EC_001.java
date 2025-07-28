package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;



public class TS_EC_001 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_001";
		testDescription = "Verify whether the user can able to navigate to the equipment correction screen on accepting the work item.";
		category = "test";
		testAuthor = "Uday";   
	}

	@Test
	public void tS_EC_001() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection();                               
	}                                 
     
} 