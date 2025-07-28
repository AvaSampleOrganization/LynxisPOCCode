package input_grid;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.input_grid;

public class TS_IG_002 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_IG_002";
		testDescription = "Verify whether when there is no data, \"-\" hyphen will be displayed to the user.";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_IG_002() throws Exception {
		input_grid a = new input_grid(driver, node);
		a.InputGridNavigation();
		a.verifyHyphenDisplayedWhenNoRecords();       	
	}    

}
