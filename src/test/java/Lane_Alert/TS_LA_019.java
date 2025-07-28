package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_019 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_019";
		testDescription = "Verify whether On unchecking the checkbox against the option, the particular option will be unchecked and the column will be hidden in the grid";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_019() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Verify_Unchecked_Columns_Hidden();
	}                                       

}