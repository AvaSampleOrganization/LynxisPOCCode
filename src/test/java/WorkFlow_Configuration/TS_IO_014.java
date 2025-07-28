package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_014 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_014";
		testDescription = "Verify whether the field describes about the 'Field type'.\r\n"
				+ "*This will be a static dropdown field.\r\n"
				+ "*The following will be displayed as dropdown values.-\r\n"
				+ "1. Numbers\r\n"
				+ "2. String\r\n"
				+ "3. Objects\r\n"
				+ "5. Boolean \r\n"
				+ "6. Array\r\n"
				+ "*Scroll will be displayed if there are more than 5 values in dropdown and it should be highlighted on hovering.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_014() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Navigate_IO_Screen();
		a.FieldType_DropdownValues();    
	}                                                                        
}        