package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_038 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_038";
		testDescription = " Verify whether user  get the search results after entering the search keyword by clicking on the search icon or clicking the enter key.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_038() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Search_EnterKeyFunction();
	}                                                          
}