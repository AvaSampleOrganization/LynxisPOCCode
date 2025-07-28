package input_grid;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.input_grid;

public class TS_IG_020 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_IG_020";
		testDescription = "\"Verify whether user can edit the following fields in the \\\"Edit Input\\\" pop-up by clicking the update button\\r\\n\"\r\n"
				+ "				+ \"\\r\\n\"\r\n"
				+ "				+ \"1. Device Name \\r\\n\"\r\n"
				+ "				+ \"2. Reverse State? \\r\\n\"\r\n"
				+ "				+ \"3. Initialliy High? \\r\\n\"\r\n"
				+ "				+ \"4. Port \\r\\n\"\r\n"
				+ "				+ \"5. Select Input\"\r\n"
				+ "";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_IG_020() throws Exception {
		input_grid a = new input_grid(driver, node);
		a.login_as_local();
		a.InputGridNavigation();
		a.verifyNewDevicesAddedInGrid();
		a.verifyEditPopUp();
		a.verify_fields_are_edited_savedin_grid();
	}                    

}
