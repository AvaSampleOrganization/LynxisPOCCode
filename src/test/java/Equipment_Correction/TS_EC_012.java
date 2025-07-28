package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_012 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_012";
		testDescription = "\\\"Verify whether the following UI will displayed if the three container option is selected in the equipment classification.\\r\\n\"\r\n"
				+ "				+ \"1.Container front #\\r\\n\" + \"2.Container Middle #\\r\\n\" + \"3.Container Rear\\r\\n\"\r\n"
				+ "				+ \"4.License Plate # \\r\\n\" + \"5.Chassis #\\r\\n\" + \"\\r\\n\" + \"\\r\\n\" + \"\\\"";
		category = "test";
		testAuthor = "Uday";   
	}

	@Test
	public void tS_EC_012() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection(); 
		a.PortalthreeContainersHighlightCheck("Three_Container", "Three_ContainerFront", "Three_ContainerMiddle", "Three_ContainerRear", "Three_ContainerLiscensePlate", "Three_ContainerChasis");  

	}            

}