package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_035 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_035";
		testDescription = "Verify that the Done button is enabled when all mandatory fields are filled, and that the work item is closed and the user is navigated to the work item queue screen upon either clicking the Done button or pressing the Enter key in the details.";
		category = "test";
		testAuthor = "Uday";   
	}

	@Test
	public void tS_EC_035() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection(); 
		a.PortalTwoContainerDataCheck("Two_Container", "Two_ContainerFront", "Two_ContainerRear", "Two_LiscensePlate", "Two_Chasis", "SumbitButton_TwoContainer", "Records_TwoContainer"); 

	}                                 

}