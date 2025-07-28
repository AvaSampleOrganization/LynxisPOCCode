package Delete_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Delete_Lane;
import pages.Manage_Site_Add_Lane;






public class TS_MS_21 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_21";
		testDescription = "Verify the user is able to Perform the Delete Lane Functionality.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test   
	public void tS_MS_21() throws Exception {     
		Delete_Lane a = new Delete_Lane(driver, node);
		a.login_as_local();             
		Manage_Site_Add_Lane b = new Manage_Site_Add_Lane(driver, node);
		b.NavigateToAddLane();
		b.AddbuttonFunctionality("AddButton", "LaneNameField", "DescriptionField", "LaneCodeField", "LaneTyepField", "ServerDropdown", "SuccessfullAddLaneToaster", "SearchField", "SearchIcon", "FirstElementAfterSearch");
		a.DeleteAreaNavigation();                               
		a.DeleteFunctionality("YesConfirmationDeleteButton");       
	 }                                                                                                                                                                                                                                                                                                                                                                                        

}
