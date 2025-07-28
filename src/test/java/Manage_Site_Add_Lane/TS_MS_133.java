package Manage_Site_Add_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site_Add_Lane;



public class TS_MS_133 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_133";
		testDescription = "Verify whether the user is able to perform the functionalities  on clicking the Add button:";
		category = "Test";
		testAuthor = "Uday";
	}
	
   
	@Test
	public void tS_MS_133() throws Exception {
		Manage_Site_Add_Lane a = new Manage_Site_Add_Lane(driver, node);
		a.login_as_local();
		a.NavigateToAddLane();     
		a.AddbuttonFunctionality("AddButton", "LaneNameField", "DescriptionField", "LaneCodeField", "LaneTyepField", "ServerDropdown", "SuccessfullAddLaneToaster", "SearchField", "SearchIcon", "FirstElementAfterSearch");
	}                 

}
