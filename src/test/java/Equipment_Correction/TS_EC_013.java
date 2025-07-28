package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_013 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_013";
		testDescription = "Verify whether the following combinations will be achieved in the "
				+ "1.container front # field.\r\n"
				+ "2.container rear #"
				+ "3.license plate #"
				+ "4.chassis # "
				+ ""
				+ "- User can enter numeric characters.\r\n"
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
	public void tS_EC_013() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection(); 
		a.PortalthreeContainersAllCombinationCheck("Three_Container", "Three_ContainerFront", "Three_ContainerMiddle", "Three_ContainerRear", "Three_ContainerLiscensePlate", "Three_ContainerChasis");
  
	}            

}