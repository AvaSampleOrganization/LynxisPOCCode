package Manage_Site_Add_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site_Add_Lane;



public class TS_MS_134 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_134";
		testDescription = "Verify whether user can able to view the following UI elements displayed on right section on  clicking Edit option.";
		category = "Test";
		testAuthor = "Uday";
	}
	
   
	@Test
	public void tS_MS_134() throws Exception {
		Manage_Site_Add_Lane a = new Manage_Site_Add_Lane(driver, node);
		a.login_as_local();
		a.EditNavigation();     
		a.VerfiyUIAddLane("BreadCrumbs", "BackIconAddLane", "AddLaneTitle", "LaneNameField", "DescriptionField", "LaneCodeField", "LaneTyepField", "CancelButton", "AddButton");
	}                          

}
