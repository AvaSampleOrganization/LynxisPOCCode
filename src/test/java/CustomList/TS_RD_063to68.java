package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_063to68 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_063 to 68";
		testDescription = "Verify whether on click of \" Actions\" vertical meat balls icon, Following options will be displayed to the user, \r\n"
				+ "\r\n"
				+ "* Edit \r\n"
				+ "* Delete \r\n"
				+ "* Data \r\n"
				+ "* Configure"
				+ "Verify whether if there is any list is associated with  data, \"Edit\" and \"Delete\" option will be disabled to the user. "
				+ "Verify whether on click of \" Edit\" option under Actions column, user should be navigated to the \" Edit Refrence Data\" form page with the following UI in editable mode "
				+ "Verify whether user can update the editted data, by clicking on \" update\" button in the \" Edit Refrence Data\" form and toaster message should be displayed as \"Refrence Data Updated Successfully\"."
				+ "Verify whether user can cancel the editted data, by clicking on \" cancel\" button in the \" Edit Refrence Data\" form"
				+ "Verify whether on click of \" Data\" option under Actions column, user should be navigated to the \" Data\"  page.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_063to68() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.click_kebabIcon();
		c.verifyAllKebabElementsDisplayed();
		c.click_KebabEdit();
		c.verify_Custom_Edit();
		c.enterRandomAlphaInFieldName();
		c.selectDropdownByIndexInFieldType();
		c.enterRandomAlphaInFieldMappingName();
		c.click_PlusIcon();
		c.isPropertiesGridDisplayed();
		c.scrollDown();
		c.click_EditUpdate();
		c.click_kebabIcon();
		c.click_KebabEdit();
		Thread.sleep(3000);
		c.scrollDown();
		c.click_CancelButton();
		c.isCustomListTitleDisplayed();
		Thread.sleep(3000);
		c.scrollUp();
		c.click_kebabIcon();
		Thread.sleep(3000);
		c.click_KebabData();
		c.isDataPageDisplayed();

	}
}