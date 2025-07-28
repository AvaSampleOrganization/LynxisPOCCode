package Manage_Site_Add_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site_Add_Lane;



public class TS_MS_121 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_121";
		testDescription = "\"Verify whether user can able to view the following UI elements displayed on right section by clicking the Add Lane option\r\n"
				+ "\r\n"
				+ "*Breadcrumbs\r\n"
				+ "*Title: Add Lane with back icon\r\n"
				+ "*Title: Add Lane\r\n"
				+ "1. Lane Code- INF,MND, Placeholder- Enter Lane Code\r\n"
				+ "2. Lane Type- DDL, MND, Placeholder- Select\r\n"
				+ "3. Lane Name- INF, MND, Placeholder- Enter Lane Name\r\n"
				+ "4. Description- INF, MND, Placeholder- Enter Lane Description\r\n"
				+ "5. Server- DDL, MND, Placeholder- Select\r\n"
				+ "\r\n"
				+ "*Cancel- Button\r\n"
				+ "*Add- Button (Disabled until all the mandatory fields are entered)\"";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_121() throws Exception {
		Manage_Site_Add_Lane a = new Manage_Site_Add_Lane(driver, node);
		a.login_as_local();
		a.NavigateToAddLane();   
		a.VerfiyUIAddLane("BreadCrumbs", "BackIconAddLane", "AddLaneTitle", "LaneNameField", "DescriptionField", "LaneCodeField", "LaneTyepField", "CancelButton", "AddButton");
	}       

}
