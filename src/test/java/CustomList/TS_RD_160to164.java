package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_160to164 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_160 to 164";
		testDescription = "Verify whether the user can able to enter the \"Minute\" field with"
				+ "Verify whether the user can able to enter the \"Hour\" field with"
				+ "Verify whether the user can able to enter the \"Day\" field with "
				+ "Verify whether the user can able to enter the \"Month\" field with"
				+ "Verify whether the user can able to enter the \"Week\" field with "
				+ "\"1. User can able to enter Numeric characters\r\n"
				+ "2.User can able to copy & paste the numeric.\r\n"
				+ "3. If user exceeds the limit the cannot type in the field\"";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_160to164() throws Exception {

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
		c.verifyFollowingFunctionalitiesInRecurrenceField("Minute");
		c.verifyFollowingFunctionalitiesInRecurrenceField("Hour");
		c.verifyFollowingFunctionalitiesInRecurrenceField("Day");
		c.verifyFollowingFunctionalitiesInRecurrenceField("Month");
		c.verifyFollowingFunctionalitiesInRecurrenceField("Week");

	}
}