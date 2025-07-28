package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_015 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_015";
		testDescription = "Verify whether the following UI will displayed if the flat rack option is selected in the equipment classification.\r\n"
				+ "1.Container #\r\n"
				+ "2.License Plate # \r\n"
				+ "3.Chassis #"
				+ "Verify whether the done button is in disabled status if the mandatory fields are not filled.";
		category = "test";
		testAuthor = "Uday";   
	}

	@Test
	public void tS_EC_015() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection(); 
		a.FlatRackContainersHighlightCheck("FlatRock_Container", "FlatRock_Chasis",
				"FlatRock_Liscense");    
  
	}                  

}