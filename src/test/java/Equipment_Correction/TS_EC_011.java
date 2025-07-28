package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;

public class TS_EC_011 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_011";
		testDescription = "Verify whether the following UI will displayed if the two container option is selected in the equipment classification.\r\n"
				+ "1.Container front #\r\n" + "2.Container Rear\r\n" + "3.License Plate # \r\n" + "4.Chassis #\r\n"
				+ "Verify whether the done button is in disabled status if the mandatory fields are not filled.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_EC_011() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection();
		a.PortaltwoContainersHighlightCheck("Two_Container", "Two_ContainerFront", "Two_ContainerRear",
				"Two_LiscensePlate", "Two_Chasis");

	}     

}