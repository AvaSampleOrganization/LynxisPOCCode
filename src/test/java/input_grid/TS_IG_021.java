package input_grid;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.input_grid;

public class TS_IG_021 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_IG_021";
		testDescription = "Verify Pre filled data in the edit screen";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_IG_021() throws Exception {
		input_grid a = new input_grid(driver, node);
		a.login_as_local();
		a.InputGridNavigation();
		a.verifyNewDevicesAddedInGrid();
		a.validatePrefilledData();
	}                      

}
