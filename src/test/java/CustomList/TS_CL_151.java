package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_CL_151 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_CL_151";
		testDescription = "Verify whether on click of \" <-\" icon, user navigated back to the \" Custom List\" grid page."
				+ "";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_CL_151() throws Exception {

		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		Thread.sleep(3000);
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		
		c.enterTextInSearchInput();
		c.pressEnter();
		Thread.sleep(3000);
		c.click_kebabIcon();
		Thread.sleep(3000);
		c.click_KebabConfigure();
		c.isConfigurationsPageDisplayed();
		Thread.sleep(3000);
		c.clickConfigCustomListElement();
		c.isCustomListTitleDisplayed();
		
		
		
		
		
		
	}

	
	
}