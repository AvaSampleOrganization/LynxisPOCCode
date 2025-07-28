package input_grid;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.input_grid;

public class TS_IG_016 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_IG_016";
		testDescription = "Verify whether the UI of the \" Select Input\" tiles should be displayed in below format, \r\n"
				+ "\r\n"
				+ "1. D11 - Device Number\r\n"
				+ "2. Label - Device ( Greyed out) \r\n"
				+ "3. Name of the Device \r\n"
				+ "";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_IG_016() throws Exception {
		input_grid a = new input_grid(driver, node);
		a.login_as_local();
		a.InputGridNavigation(); 
		a.Add_Input_Navigation();
		a.verify_UI_select_inputs();         	
	}        

}
