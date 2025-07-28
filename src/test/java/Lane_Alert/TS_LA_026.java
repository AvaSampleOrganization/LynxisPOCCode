package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_026 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_026";
		testDescription = "Verify whether the mentioned functionalities in Lane dropdown field";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_026() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Filter_Navigation();
		a.Verify_LaneDropdown("Lane_Dropdown","(//label[text() = 'Lane']/following::span)[2]");  
	}                                                          

}