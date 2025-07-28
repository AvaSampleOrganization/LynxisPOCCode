package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;

public class TS_EC_010 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_010";
		testDescription = "Verify that the Done button is enabled when all mandatory fields are filled, and that the work item is closed and the user is navigated to the work item queue screen upon either clicking the Done button or pressing the Enter key in the details.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_EC_010() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection();
		a.PortalOneContainerDataCheck("One_Container", "One_ContainerNumber", "One_LiscensePlate", "One_Chasis",
				"Records_OneContainerText");
   
	}

}