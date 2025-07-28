package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_024 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_024";
		testDescription = "Verify whether  the Advanced Filter pop-up will be displayed with the mentioned UI on clicking the filter icon-"
				+ "1. Tabs: Filter and Save Filter (Count)\r\n"
				+ "2. Area\r\n"
				+ "3.Lane\r\n"
				+ "4.Work Item Status\r\n"
				+ "5.Lane Status\r\n"
				+ "4. Clear button\r\n"
				+ "5. Apply button (Disabled)\r\n"
				+ "6. Save & Apply button (Disabled)\r\n"
				+ "7. Filter Name (Only when Save and Apply is clicked)\r\n"
				+ "8. Save Button (Only when Save and Apply is clicked)\r\n"
				+ "9. Cancel Button (Only when Save and Apply is clicked)\r\n"
				+ "10. Close icon";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_024() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Filter_Navigation();
		a.Filter_UI();
	}                                               

}