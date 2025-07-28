package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_056 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_056";
		testDescription = "Verify whether the following funtionalities perform in the Filter Name:\r\n"
				+ "*This will be a input textand mandatory field.\r\n"
				+ "*User can enter ANS characters in the field.\r\n" + "*The field limit should be 255.\r\n"
				+ "*User should able to enter only unique filter name, already taken name should not be acceptable validation will be displayed as- \"Filter name already taken\".";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_055() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.VerifyFilterNameCombination();
		
	}   
}