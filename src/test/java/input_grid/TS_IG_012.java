package input_grid;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.input_grid;

public class TS_IG_012 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_IG_012";
		testDescription = "Verify whether the user should be able to enable the \" Reverse State?\" toggle to select \"Yes\"";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_IG_012() throws Exception {
		input_grid a = new input_grid(driver, node);
		a.login_as_local();
		a.InputGridNavigation(); 
		a.Add_Input_Navigation();
		a.verifyToggleEnabled("Input_grid", "Reverse_state_toggle");    	
	}            

}
