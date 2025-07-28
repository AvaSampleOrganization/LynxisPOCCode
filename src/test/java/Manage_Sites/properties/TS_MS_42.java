package Manage_Sites.properties;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site;




public class TS_MS_42 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_42";
		testDescription = "\"Verify whether the below mentioned columns can be sorted from ascending to decending\r\n"
				+ "\r\n"
				+ "*Lane\r\n"
				+ "*Type\r\n"
				+ "*Device\"";
		category = "Test";
		testAuthor = "Uday";  
	}       
	
 
	@Test
	public void tS_MS_42() throws Exception {
		Manage_Site a = new Manage_Site(driver, node);    
		a.login_as_local();
//		Manage_Site_Add_Lane b = new Manage_Site_Add_Lane(driver, node);
//		b.NavigateToAddLane();     
//		b.AddbuttonFunctionality("AddButton", "LaneNameField", "DescriptionField", "LaneCodeField", "LaneTyepField", "ServerDropdown", "SuccessfullAddLaneToaster", "SearchField", "SearchIcon", "FirstElementAfterSearch");
		a.NavigateToSite();  
		a.verifySortFunctionality("LanecodeGridTitle", "LaneCodeSortedColumn");
	}                                                                                       

}