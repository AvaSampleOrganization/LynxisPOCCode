package input_grid;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.input_grid;

public class TS_IG_004 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_IG_004";
		testDescription = "Verify whether the below mentioned columns can be sorted from ascending to decending and it will be displayed only if there is more than one value\r\n"
				+ "\r\n"
				+ "* Device Code \r\n"
				+ "* Device Name \r\n"
				+ "* Input \r\n"
				+ "* Reverse State ? \r\n"
				+ "* Initially High? \r\n"
				+ "* Port";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_IG_004() throws Exception {
		input_grid a = new input_grid(driver, node);
		a.verifyAscendingSort();       	
	}  

}
