package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_CL_156to164 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_CL_156to164";
		testDescription = "Verify whether the Type dropdown field is populated with dynamic values "
				+ "";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_CL_156() throws Exception {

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
		c.verifyBreadcrumbElementsDisplayed();
		c.clickEnableRadio();
		Thread.sleep(3000);
		c.scrollDown();
		//c.isConfigAddDisabled();
//		c.verifyTypeDropdownFunctionalities();
//		c.verifyHoursDropdownFunctionalities();
		
		c.enterminuteInSearchInput();
		c.enterTimeInSearchInput();
		c.clickConfigCancel();
		c.isCustomListTitleDisplayed();
		
		
		
		
		
		
	}

	
	
}