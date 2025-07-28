package Edit_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.Edit_Lane;





public class TS_MS_36 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_36";
		testDescription = "Verify the user is able to verify the Pre filled data in the LaneType Field while Editing .";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_36() throws Exception {
		Edit_Lane a = new Edit_Lane(driver, node);
		a.login_as_local();    
		a.EditNavigation();      
		a.VerifyDataEntered("Edit_Lane", "LaneNameField");
	}                                                                                                                                                                                                                                                           

}
