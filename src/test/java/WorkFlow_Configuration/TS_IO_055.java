package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_055 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_055";
		testDescription = "Verify whether On clicking the save and apply button the chosed options will be displayed in the filter along with-\r\n"
				+ "1. Filter Name \r\n"
				+ "2. Save Button\r\n"
				+ "3. Clear Button";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_055() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.SavedFilter_UI();           
	}                                                                                             
}