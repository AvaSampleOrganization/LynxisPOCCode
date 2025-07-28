package Edit_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.Edit_Lane;





public class TS_MS_30 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_30";
		testDescription = "Verify the user is able to check the Update button in the Edit Lane Screen.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_30() throws Exception {
		Edit_Lane a = new Edit_Lane(driver, node);
		a.login_as_local();    
		a.UpdateButtonFunctionality("UpdateButton", "LaneNameField", "DescriptionField", "LaneCodeField", "LaneTyepField");
		
	}                                                                                                                                                                                            

}
