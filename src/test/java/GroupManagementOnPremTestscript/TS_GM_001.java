package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_001 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_001";
		testDescription = "Verify whether the following details displayed in the group management screen initially\r\n"
				+ "1.Title \" the group management\"\r\n"
				+ "2.breadcrumbs: Admin> Group management\r\n"
				+ "3.The group management grid.\r\n"
				+ "*Group Name with placeholder \"Enter Groupname\"\r\n"
				+ "*Description with placeholder \"Enter Description\"\r\n"
				+ "*# of the users with placeholder \"Enter users\"\r\n"
				+ "*Handling Method.\r\n"
				+ "*Area\r\n"
				+ "*Lane\r\n"
				+ "*Work Items\r\n"
				+ "*Actions\r\n"
				+ "4.No Data Found message with image\r\n"
				+ "5.Veribage \"Groups will be appeared once they are created\"\r\n"
				+ "6. Reordering Icon\r\n"
				+ "7.Add New Group button\r\n"
				+ "";
		category = "UI";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_001() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		g.verifyAllGroupManagementElements();

	}
}