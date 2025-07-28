package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_019 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_019";
		testDescription = "\\\"The following UI should displayed if the container bundle option is selected in the equipment classification.\\r\\n\"\r\n"
				+ "				+ \"1.Flat Rack 1 #\\r\\n\"\r\n"
				+ "				+ \"2.Flat Rack 2 #\\r\\n\"\r\n"
				+ "				+ \"3.Flat Rack 3 #\\r\\n\"\r\n"
				+ "				+ \"4.License Plate # \\r\\n\"\r\n"
				+ "				+ \"5.Chassis #\\\""
				+ " User can enter numeric characters.\r\n"
				+ "- User can enter alphabetic characters.\r\n"
				+ "- User cannot enter special characters.\r\n"
				+ "- User can enter a combination of alphabetic and numeric characters.\r\n"
				+ "- User cannot enter a combination of numeric and special characters.\r\n"
				+ "- User cannot enter a combination of special characters and alphabetic characters.\r\n"
				+ "- User cannot enter alphanumeric characters along with special characters.\r\n"
				+ "- User can enter a minimum of 3 characters\r\n"
				+ "- User can enter a maximum of 255 characters\r\n"
				+ "- User can't enter a more than 255 characters";
		category = "test";
		testAuthor = "Uday";   
	}

	@Test
	public void tS_EC_019() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection(); 
		a.ContainersFlatrackAllCombinationCheck("ContainerBundle", "ContainerBundle_FlatRock1",
				"ContainerBundle_FlatRock2","ContainerBundle_FlatRock3","ContainerBundle_Chasis","ContainerBundle_Liscense");

	}                

}