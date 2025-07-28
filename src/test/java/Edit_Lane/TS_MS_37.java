package Edit_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.Edit_Lane;





public class TS_MS_37 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_37";
		testDescription = "Verify the user is able to verify the backicon in the edit lane screen.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_37() throws Exception {
		Edit_Lane a = new Edit_Lane(driver, node);
		a.login_as_local();    
		a.EditNavigation();        
		a.VerifyBackIconNavigation("BackIcon", "LaneScreenTitle");
	}                                                                                                                                                                                                                                                                         

}
