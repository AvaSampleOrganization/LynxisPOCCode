package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_WC_002 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WC_002";
		testDescription = "Verify whether the following Details are  displayed in the Portal Images feature, "
				+ "1.Filter "
				+ "2.ReOrder"
				+ "3.SearchField"
				+ "4.Input/OutputTab"
				+ "5.ProcessTab"
				+ "6.ConnectorTab";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_WC_002() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Verify_UI_Elements();    
	}                            
}     