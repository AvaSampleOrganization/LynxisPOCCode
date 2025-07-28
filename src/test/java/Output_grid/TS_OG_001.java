package Output_grid;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Output_grid;

public class TS_OG_001 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_OG_001";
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
	public void tS_OG_001() throws Exception {
		Output_grid a = new Output_grid(driver, node);
		a.login_as_local();
		a.OutputGridNavigation();  
		a.verify_Output_grid_elements_displayed();     	
	}                                                                                                                                           
  
}
