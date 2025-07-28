package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_016to22 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_016 to 22";
		testDescription = "Verify whether when the user clicks on \" Edit \" icon in the \" properties grid, \" Tick and cross\" icons will be displayed to the user in the Actions column"
				+ "Verify whether user can update the data entered by clicking on \" Edit\" icon , changing the data and by clicking on \"Tick\"   in the \" Properties \" grid. "
				+ "Verify whether the user can cancel the edit by clicking on \" cross\" icon under actions columns in the \" Properties\" inline grid"
				+ "Verify whether on click of \" Delete \" icon from the \" Actions \" column, record should be deleted from the \" Properties\" inline grid. "
				+ "\"Verify whether on entering all the data in the \"\" Add New Refrence Data\"\" form and by clicking on \"\" Add\"\" button,  user will be navigated to the Refrence Data screen. A toast message will displayed with the verbiage - \"\"Refrence Data Added Successfully\"\", for 3 seconds.\r\n"
				+ "Verify whether  when the user creates a Refrence Data and properties, and then adds data to that table, user cannot  edit any of the fields in the Refrence Data properties, such as the field name, field type, or primary status. Edit and Delete fields will be disabled"
				+ "\"Verify whether when the user creates an new Refrence Data by filling in \"\"List Name \"\" and Fields, it will be displayed in the \"\" Refrence Data\"\" grid on saving with the following UI\r\n";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_016() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.click_AddNewCustomList();
		c.areBreadcrumbsDisplayed();
		c.enterRandomAlphaInListField();
		c.enterRandomAlphaInFieldName();
		c.selectDropdownByIndexInFieldType();
		c.click_IsPrimaryCheckBox();
		c.isIsPrimaryCheckBoxSelected();
		c.click_PlusIcon();
		c.isPropertiesGridDisplayed();
		c.isEditIconDisplayed();
		c.click_EditIcon();
		c.verifyFieldTypeDropdown1();
		c.isTickIconDisplayed();
		c.isCrossIconDisplayed();
		c.click_TickIcon();
		c.click_EditIcon();
		c.click_CrossIcon();
		c.isPropertiesGridDisplayed();
		c.click_DeleteIcon();
		c.isRecordsDisplayed();
		c.enterRandomAlphaInFieldName();
		c.selectDropdownByIndexInFieldType();
		c.click_IsPrimaryCheckBox();
		c.isIsPrimaryCheckBoxSelected();
		c.click_PlusIcon();
		c.isPropertiesGridDisplayed();
		c.click_AddButton();
		c.isCustomListToastDisplayed();
		c.isCustomListTitleDisplayed();
		c.areAllElementsDisplayed();


	}
}