package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_021 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_021";
		testDescription = "Verify whether the following UI will displayed if the chassis bundle option is selected in the equipment classification.\r\n"
				+ "1.Chassis 1 #\r\n"
				+ "2.Chassis 2 #\r\n"
				+ "3.Chassis 3 #\r\n"
				+ "4.Chassis 4 #\r\n"
				+ "5.License Plate # \r\n"
				+ "Verify whether the done button is in disabled status if the mandatory fields are not filled.";
		category = "test";
		testAuthor = "Uday";   
	}

	@Test
	public void tS_EC_021() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection(); 
		a.ContainersFlatrackDataCheck("ContainerBundle", "ContainerBundle_FlatRock1",
				"ContainerBundle_FlatRock2","ContainerBundle_FlatRock3","ContainerBundle_Chasis","ContainerBundle_Liscense","Records_ContainerBundle");

	}          

}