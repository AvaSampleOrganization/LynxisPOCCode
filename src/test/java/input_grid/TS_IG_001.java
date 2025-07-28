package input_grid;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.input_grid;

public class TS_IG_001 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_IG_001";
		testDescription = "Verify whether the following columns is displayed under Input grid\r\n"
				+ "* Device Code \r\n"
				+ "* Device Name \r\n"
				+ "* Input \r\n"
				+ "* Reverse State ? \r\n"
				+ "* Initially High? \r\n"
				+ "* Port\r\n"
				+ "* + Input\" - button\r\n"
				+ "* Actions - Edit and Delete icon";
		category = "Test";
		testAuthor = "Uday";
	}  
 
	@Test
	public void tS_IG_001() throws Exception {
		input_grid a = new input_grid(driver, node);
		a.login_as_local();
		a.InputGridNavigation();  
		a.verify_Input_grid_elements_displayed();       	
	}                                                                                                   
  
}
