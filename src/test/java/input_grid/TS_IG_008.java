package input_grid;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.input_grid;

public class TS_IG_008 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_IG_007";
		testDescription = "Verify whether user can add input devices";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_IG_008() throws Exception {
		input_grid a = new input_grid(driver, node);
		a.login_as_local();
		a.InputGridNavigation(); 
		a.verifyNewDevicesAddedInGrid();    	
	}        

}
