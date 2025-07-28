package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_008 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_008";
		testDescription = "Verify whether the following UI will displayed if the One container option is selected in the equipment classification.\r\n"
				+ "1.Container #"
				+ "2.License Plate # "
				+ "3.Chassis #"
				+ "Verify whether the done button is in disabled status if the mandatory fields are not filled.";
		category = "test";
		testAuthor = "Uday";   
	}

	@Test
	public void tS_EC_008() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection(); 
		a.PortalOneContainersHighlightCheck("One_Container", "One_ContainerNumber", "One_LiscensePlate","One_Chasis");
    
	}                            

}