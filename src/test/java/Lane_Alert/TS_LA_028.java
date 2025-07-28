package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_028 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_028";
		testDescription = "Verify whether the mentioned functionalities in Lane Status dropdown field";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_028() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Filter_Navigation();
		a.Verify_LaneDropdown("LaneStatus_Dropdown","(((//label[text() = 'Lane Status'])[1]/following::div/button)[1]/following::span)[1]");  
	}                                                           

}