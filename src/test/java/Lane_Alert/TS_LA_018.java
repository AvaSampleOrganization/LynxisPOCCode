package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_018 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_018";
		testDescription = "Verify whether Initially all the Column option will be checked.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_018() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Verify_Initially_Column_Selected();
	}                                     

}