package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_138to143 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_138 to 143";
		testDescription = "\"Verify whether on click of \"\" Import\"\" icon, \"\"Import\"\" popup will be displayed to the user with the following UI and details, \r\n"
				+ "\r\n"
				+ "1. Title: Import\r\n"
				+ "2. Template Format \r\n"
				+ "2.1. JSON\r\n"
				+ "2.2. Excel\r\n"
				+ "3. Upload\r\n"
				+ "4. Placeholder: \"\"Drag and drop file here or choose file\"\".\r\n"
				+ "5. Download Template\r\n"
				+ "6. Cancel- Button\r\n"
				+ "7. Import- Button\""
				+ "Verify whether on click of \" Download Template\" , user should be able to download the template in the selected template format."
				+ "Verify whether the user can \" Drag and Drop\" the file to the upload section of Import popup"
				+ "Verify whether the user can \" choose the file\"  from the local  to  upload  in the import popup"
				+ "Verify whether on uploading \" invalid file format\" other than the selected format, \"  \"Invalid file format. Please upload file in 'xlsx' format.\" or \"Invalid file format. Please upload file in 'JSON' format.\" message will be displayed to the user."
				+ "\"Verify whether on click of \"\" import \"\" button, the file will be imported and toaster will be displayed as- \"\"File Imported Successfully\"\" for 3 seconds.The imported record will be displayed in the grid.\r\n";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	
	public void runTS_RD_138to143() throws Exception {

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
		c.click_KebabData();
		c.isDataPageDisplayed();
		c.clickDownloadIcon();
		c.isImportDisabled();
		c.areDataImportElementsDisplayed();
		c.clickUploadFile();
		c.uploadFile();
		//Waiting for file to upload
		Thread.sleep(7000);
		c.isExcelValidationDisplayed();
		
	}
}