package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_008 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_008";
		testDescription = "Verify whether the user can able to perform the mentioned functionality in  \" Field   Mapping\" field."
				+ "\" User can able to enter alphabetic characters\r\n"
				+ " User can able to enter Numeric characters\r\n"
				+ " User can able to enter Special characters\r\n"
				+ " User can able to enter a combination of alphabetic and numeric characters.\r\n"
				+ " User can able to enter a combination of numeric and special characters.\r\n"
				+ " User can able to enter a combination of special characters and alphabetic characters.\r\n"
				+ " User can able to enter alphanumeric characters along with special characters.\r\n"
				+ "User can able to copy & paste the alpha, numeric and special character \r\n"
				+ " User can able to enter a maximum of 200 characters\"";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_008() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.click_AddNewCustomList();
		c.areBreadcrumbsDisplayed();
		c.verifyFollowingFunctionalitiesInFieldMapping();
		
	


	}
}