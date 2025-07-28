package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_037 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_037";
		testDescription = "Verify whether the user name is displayed in the assign popup to assign work item by supervisor when the user is currently working.";
		category = "test";
		testAuthor = "Uday";   
	}

	@Test
	public void tS_EC_037() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.Verify_AssignPopup(); 
		a.Verify_AssignFields();
      
	}                                           

}