package Equipment_Correction;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Equipment_Correction;




public class TS_EC_009 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_EC_009";
		testDescription = "Verify whether the following combinations will be achieved in the license plate # field.\r\n"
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
	public void tS_EC_009() throws Exception {
		Equipment_Correction a = new Equipment_Correction(driver, node);
		a.EquipmentCorrectionLogin();
		a.NavigateToTakeWorkItemEquipmentCorrection(); 
		a.PortalOneContainerAllCombinationCheck("One_Container", "One_ContainerNumber", "One_LiscensePlate","One_Chasis");
  
	}                        
   
}