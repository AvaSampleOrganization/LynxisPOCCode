package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_010 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_010";
		testDescription = "Verify whether the following functionalities in Device Alias name filed\r\n"
				+ "1. This will be a dynamic dropdown field and also user can able to search and select the values.\r\n"
				+ "2. All the Device Alias Name of created device will be displayed as dropdown values.\r\n"
				+ "3. Scroll will be displayed if there are more than 5 values in dropdown and it should be highlighted on hovering.\r\n"
				+ "";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_010() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Navigate_IO_Screen();
		a.QueueName_DropdownValues();
	}                                                                                    
}        