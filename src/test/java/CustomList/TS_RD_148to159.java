package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_148to159 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_148 to 159";
		testDescription = "Verify whether on click of \" Configure\" option under Actions column, user should be navigated to the \" Configure\"  page with the following UI and details"
				+ "\"Verify whether the user can view the breadcrumbs in the below format, \r\n"
				+ "\r\n"
				+ "1. First level menu- Admin - Disable\r\n"
				+ "2. Second level menu- Refrence Data - Navigates to Refrence Data grid page\r\n"
				+ "3. Third Level - List Name  - User navigates to \"\" List Name\"\" page on clicking\r\n"
				+ "4. Fourth Level - Configuration  - Disable\""
				+ "Verify whether if the user should be able to choose the \" Enable \" radio button by clicking on it. "
				+ "Verify whether if the user should be able to choose the \" Disable \" radio button by clicking on it"
				+ "Verify whether if the user should be able to choose the \" Add as new list \" radio button by clicking on it in the \" How would you like to handle the imported data?\" section. "
				+ "Verify whether if the user should be able to choose the \" Update the existing list \" radio button by clicking on it in the \" How would you like to handle the imported data?\" section. "
				+ "Verify whether the user can able to enter the \" Path \" field with"
				+ "\"1. User can able to enter alphabetic characters\r\n"
				+ "2. User can able to enter Numeric characters\r\n"
				+ "3. User can able to enter Special characters\r\n"
				+ "4. User can able to enter a combination of alphabetic and numeric characters.\r\n"
				+ "5. User can able to enter a combination of numeric and special characters.\r\n"
				+ "6. User can able to enter a combination of special characters and alphabetic characters.\r\n"
				+ "7. User can able to enter alphanumeric characters along with special characters.\r\n"
				+ "8.User can able to copy & paste the alpha, numeric and special character \r\n"
				+ "\"";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_148to159() throws Exception {

		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate(); 
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.enterTextInSearchInput();
		c.pressEnter();
		c.click_kebabIcon();
		c.click_KebabConfigure();
		c.isConfigurationsPageDisplayed();
		c.verifyBreadcrumbElementsDisplayed();
		c.areConfigurationElementsDisplayed();
		c.clickEnableRadio();
		c.isEnableRadioSelected();
		c.clickdisableRadio();
		c.isDisableRadioSelected();
		c.clickUpdateRadio();
		c.isUpdateRadioSelected();
		c.verifyFollowingFunctionalitiesInPathDataField();
		c.verifyFollowingFunctionalitiesInHostField();
		c.verifyFollowingFunctionalitiesInPortField();
		c.verifyFollowingFunctionalitiesInUsernameField();
		c.verifyFollowingFunctionalitiesInPasswordField();
		

	}

}