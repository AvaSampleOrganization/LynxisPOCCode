package input_grid;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.input_grid;

public class TS_IG_022 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_IG_022";
		testDescription = "Verify whether user can click on \" Cancel \" button in the Edit Input pop-up prefilled data will be cleared.";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_IG_022() throws Exception {
		input_grid a = new input_grid(driver, node);
		a.verifyEditPopUp();    
		a.verify_clicking_x_icon_closes_edit_popup("", "", "");
	}  

}
