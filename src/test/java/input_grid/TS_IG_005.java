package input_grid;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.input_grid;

public class TS_IG_005 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_IG_005";
		testDescription = "Verify whether on click of \" + Input\" button, \" Add Input\" pop-up will be displayed to the user. ";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_IG_005() throws Exception {
		input_grid a = new input_grid(driver, node);
		a.login_as_local();
		a.InputGridNavigation(); 
		a.verifyAddInputPopUpDisplayed(10);      	
	}       

}
