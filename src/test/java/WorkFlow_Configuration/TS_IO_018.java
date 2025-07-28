package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_018 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_018";
		testDescription = "Verify whether, on clicking the plus icon, the selected inputs will be added and displayed.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_018() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Navigate_IO_Screen();
		a.AddedDetailsDisplayed();
	}               
}