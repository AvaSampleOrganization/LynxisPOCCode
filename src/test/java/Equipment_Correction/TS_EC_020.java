package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;

public class TS_EC_020 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_020";
		testDescription = "Verify that the Done button is enabled when all mandatory fields are filled, and that the work item closes and the user is navigated to the work item queue screen upon clicking the Done button or pressing the Enter key in the details.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_EC_020() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection();
		a.ContainersFlatrackDataCheck("ContainerBundle", "ContainerBundle_FlatRock1", "ContainerBundle_FlatRock2",
				"ContainerBundle_FlatRock3", "ContainerBundle_Chasis", "ContainerBundle_Liscense",
				"Records_ContainerBundle");

	}     

}