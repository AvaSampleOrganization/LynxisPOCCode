package input_grid;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.input_grid;

public class TS_IG_018 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_IG_018";
		testDescription = "Verify whether on entering the fields and by selecting the device and by clicking on \" X \" button, Entered data will not be saved to the Input Grid and pop-up will be closed";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_IG_018() throws Exception {
		input_grid a = new input_grid(driver, node);
		a.login_as_local();
		a.InputGridNavigation(); 
		a.Add_Input_Navigation();
		a.verify_clicking_x_icon_closes_popup();       	
	}  

}
