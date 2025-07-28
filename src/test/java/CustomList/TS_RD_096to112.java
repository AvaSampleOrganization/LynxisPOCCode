package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_096to112 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_096 to 112";
		testDescription = "\"Verify whether the user can view the following columns in the \"\"List name - Data\"\" inline grid, \r\n"
				+ "\r\n"
				+ " Field Names of the list will be displayed as columns dynamically\r\n"
				+ " Created By - Auto populated \r\n"
				+ " Modified By  - Auto populated\r\n"
				+ " Actions - \"\"+\"\"\""
				+ "\"Verify whether the user can able to enter the \"\" Field Names of the list\"\" field with ,\r\n"
				+ "\"Verify whether if the user chooses \"\" String\"\" as \"\"Field Type\"\", Input  Field will be displayed in the Data Field column, \r\n"
				+ "\r\n"
				+ "INF- Placeholder (Enter \"\"Field Name\"\")\""
				+ "Verify whether the user can able to enter the \" Field Names of the list\" field with"
				+ "\" User can able to enter alphabetic characters\r\n"
				+ " User can able to enter Numeric characters\r\n"
				+ " User can able to enter Special characters\r\n"
				+ " User can able to enter a combination of alphabetic and numeric characters.\r\n"
				+ " User can able to enter a combination of numeric and special characters.\r\n"
				+ " User can able to enter a combination of special characters and alphabetic characters.\r\n"
				+ " User can able to enter alphanumeric characters along with special characters.\r\n"
				+ "User can able to copy & paste the alpha, numeric and special character \r\n"
				+ " User can able to enter a maximum of 255 characters\""
				+ "\"Verify whether if the user chooses \"\" Float\"\" as \"\"Field Type\"\", Input  Field will be displayed in the data Field column, \r\n"
				+ "\r\n"
				+ "INF- Placeholder (Enter \"\"Field Name\"\")\""
				+ "Verify whether the user can able to enter the \" Field Names of the list\" field with ,"
				+ "\" User can able to enter alphabetic characters\r\n"
				+ " User can able to enter Numeric characters\r\n"
				+ " User can able to enter Special characters\r\n"
				+ " User can able to enter a combination of alphabetic and numeric characters.\r\n"
				+ " User can able to enter a combination of numeric and special characters.\r\n"
				+ " User can able to enter a combination of special characters and alphabetic characters.\r\n"
				+ " User can able to enter alphanumeric characters along with special characters.\r\n"
				+ "User can able to copy & paste the alpha, numeric and special character \r\n"
				+ " User can able to enter a maximum of 255 characters\""
				+ "\"Verify whether if the user chooses \"\" Boolean\"\" as \"\"Field Type\"\", Radiobutton  Field will be displayed in the  data Field column, \r\n"
				+ "\r\n"
				+ "RBN- Placeholder (NA)\""
				+ "\"Verify whether if the user chooses \"\" Date\"\" as \"\"Field Type\"\", Datepicker  Field will be displayed in the Data Field column, \r\n"
				+ "\r\n"
				+ "(Placeholder- System date format)\""
				+ "Verify whether on click of \" +\" button, entered data will be saved in the data grid"
				+ "\"Verify whether the Created By column is displayed automatically to the user with the below details\r\n"
				+ " List data created user Name ( Logined in Person's name)\r\n"
				+ " Date- System date format\r\n"
				+ "\r\n"
				+ "Note- Date format will be based on system settings.\""
				+ "\"Verify whether the Modified By column is displayed automatically to the user with the below details\r\n"
				+ " List data Modified user Name \r\n"
				+ " Date- \"\"System Date format\r\n"
				+ "\r\n"
				+ "Note- Date format will be based on system settings.\""
				+ "Verify whether on clicking \" +\" button, edit and delete icon will be displayed to the user under actions column"
				+ "\"Verify whether on click of \"\" Edit \"\" icon of \"\" data grid\"\" under actions columns, \r\n"
				+ "following fields will be displayed in editable mode with pre-filled data. \""
				+ "Verify whether when the user clicks on \" Edit \" icon in the \" data grid, \" Tick and Cross\" icons will be displayed to the user in the Actions column"
				+ "Verify whether user can update the data entered by clicking on \" Edit\" icon in the \" data \" grid. "
				+ "Verify whether the user can cancel the edit by clicking on \" cross\" icon under actions columns in the \" Data\" inline grid"
				+ "Verify whether on click of \" Delete \" icon from the \" Actions \" column, record should be deleted from the \" Data\" inline grid. ";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_096to112() throws Exception {

		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.enterTextInSearchInput();
		c.pressEnter();
		waitUntilElementIsDisplayed(30, getLocators("CustomList", "kebabIcon"));
		c.click_kebabIcon();
		waitUntilElementIsDisplayed(30, getLocators("CustomList", "KebabData"));
		c.click_KebabData();
		c.isDataPageDisplayed();
		c.verifyFollowingFunctionalitiesInDataField();
		c.isModifiedDataDisplayed();
		c.isCreatedDataDisplayed();
		c.areAllDataGridValuesDisplayed();
		c.isDataEditDisplayed();
		c.isDataDeleteDisplayed();
		c.clickDataEdit();
		c.isDataTickIconDisplayed();
		c.isDataCrossIconDisplayed();
		c.click_TickIcon();
		//waitUntilElementIsDisplayed is not working in this page
		Thread.sleep(2000);
		c.clickDataEdit();
		c.click_CrossIcon();
		c.verifyFollowingFunctionalitiesInDataField();


	}
}