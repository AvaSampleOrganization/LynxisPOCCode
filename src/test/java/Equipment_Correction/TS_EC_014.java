package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;

public class TS_EC_014 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_014";
		testDescription = "Verify that the Done button is enabled when all mandatory fields are filled, and that upon clicking the Done button or pressing the Enter key in the details, the work item is closed and the user is navigated to the work item queue screen. ";
		category = "test";
		testAuthor = "Uday";
	}  

	@Test
	public void tS_EC_014() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection();
		a.PortalthreeContainersDataCheck("Three_Container", "Three_ContainerFront", "Three_ContainerMiddle",
				"Three_ContainerRear", "Three_ContainerLiscensePlate", "Three_ContainerChasis",
				"Records_ThreeContainerText");
	}    

}