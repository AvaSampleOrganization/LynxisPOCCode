package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_166 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_166";
		testDescription = "Verify whether on click of \" Cancel\" button, user will be navigated to the \"Refrence Data\" grid and the entered details will not get saved ";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_166() throws Exception {

		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate(); 
		c.executeWorkflow(); 
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.enterTextInSearchInput1();
		c.pressEnter();
		c.click_kebabIcon();
		c.click_KebabConfigure();
		c.isConfigurationsPageDisplayed();
		c.verifyBreadcrumbElementsDisplayed();
		c.clickEnableRadio();
		c.scrollDown();
		c.click_CancelButton();
		c.isCustomListTitleDisplayed();

	}
}