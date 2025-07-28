package Edit_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.Edit_Lane;





public class TS_MS_33 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_33";
		testDescription = "Verify the user is able to verify the Pre filled data in the LaneName Field while Editing .";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_33() throws Exception {
		Edit_Lane a = new Edit_Lane(driver, node);
		a.login_as_local();    
		a.EditNavigation();  
		a.VerifyDataEntered("Edit_Lane", "LaneNameField");
		
		
	}                                                                                                                                                                                                                                              

}
