package LaneMonitors;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;

public class TS_LM_003 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_LM_003";
		testDescription = "Verify Search Functionality and Results Across Columns in the Grid**\r\n"
				+ "\r\n"
				+ "This test covers the following scenarios:\r\n"
				+ "1. Verify whether the search can be applied for the **\"Lane\"** column in the grid.\r\n"
				+ "2. Verify whether the search can be applied for the **\"Lane Status\"** column in the grid.\r\n"
				+ "3. Verify whether the search can be applied for the **\"Tickets Remaining\"** column in the grid (Note: Not planned for Wylie).\r\n"
				+ "4. Verify whether the search can be applied for the **\"Loops\"** column in the grid.\r\n"
				+ "5. Verify whether the search results are displayed upon pressing the **Enter key**.\r\n"
				+ "6. Verify whether the **like search** functionality displays results for the entered keywords.\r\n"
				+ "7. Verify whether the **\"X\" remove icon** is displayed in the search box after entering values.\r\n"
				+ "8. Verify whether the entered keywords are **cleared on clicking the \"X\" remove icon**.\r\n"
				+ "9. Verify whether all records are displayed on **clearing the keywords and clicking the Search icon/Enter button**.\r\n"
				+ "10. Verify whether the entire report is displayed in the grid upon **removing the entered keywords and clicking the Search icon or pressing the Enter key**."
				+ ""
				+ "";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_LM_001() throws Exception {

		LaneMonitors c = new LaneMonitors(driver, node);

		c.LoginFlow();
		c.navigateToLaneMonitor();
		c.lanelikeSearchFunctionality();
		c.LoopSearchFunctionality();

	}

}