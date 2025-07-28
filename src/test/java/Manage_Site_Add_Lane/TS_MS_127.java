package Manage_Site_Add_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site_Add_Lane;



public class TS_MS_127 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_127";
		testDescription = "\"Verify whether the error validation 'The Lane Code already exist'  displayed for the followings:\r\n"
				+ "1. When the Lane code is not unique\r\n"
				+ "\"";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_127() throws Exception {
		Manage_Site_Add_Lane a = new Manage_Site_Add_Lane(driver, node);
		a.login_as_local();
		a.NavigateToAddLane();   
		a.ValidationMessageCheck("LaneNameField", "DescriptionField", "LaneCodeField", "LaneTyepField", "ServerDropdown", "AddButton");
	}                

}
