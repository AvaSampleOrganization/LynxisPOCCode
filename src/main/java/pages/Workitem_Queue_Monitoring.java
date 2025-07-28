package pages;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v85.network.model.ResourceTiming;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import com.amazonaws.Response;
import com.aventstack.extentreports.ExtentTest;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import ProjectSpecificBase.WebBase;


public class Workitem_Queue_Monitoring extends WebBase {
	public Workitem_Queue_Monitoring(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	public void login_as_local() throws Exception {
		Login_Gate obj = new Login_Gate(driver, node);
		obj.launch_webbrowser1();
		obj.verify_valid_Local_login();
	}

	/**
	 * This method is used to verify element is displayed
	 *
	 * @param key:      A String that represents the key used to locate the element
	 *                  whose text needs to be verified.
	 * @param expected: A String that represents the expected text value that the
	 *                  element should display.
	 * @return
	 * @throws Exception
	 */
	public boolean verify_element_isdisplayed(String key) throws Exception {
		try {
			boolean flag = isDisplayed(getLocators("Workitem_Queue_Monitoring", key));
			if (flag) {
				reportStep(key + " is displayed sucessfully in UI", "Pass");
			} else {
				reportStep(key + " is not displayed sucessfully in UI", "Fail");
			}

		} catch (Exception e) {
			reportStep(key + " is not displayed sucessfully in UI " + e, "Fail");
		}
		return false;
	}

	/**
	 * This method is used to the Click element
	 *
	 * @param key: A String that represents the key used to locate the element to be
	 *             clicked.
	 * @throws Exception
	 */
	public void click_element(String key) throws Exception {
		try {
			clickElement(getLocators("Workitem_Queue_Monitoring", key));
			reportStep("The user has clicked the " + key + " button", "Pass");
		} catch (Exception e) {
			reportStep("The user has not clicked the " + key + " button due to expection" + e, "Fail");
		}
	}

	/**
	 * This method is used to the scroll bar method
	 *
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                element within the module.
	 * @throws Exception
	 */
	public void scrollbartill(String Module, String Key) throws Exception {
		try {
			// Locate the element
			WebElement element = locateElement(getLocators(Module, Key));

			// Ensure the element is present
			if (element != null) {
				// Scroll to the element using JavaScript
				((JavascriptExecutor) driver).executeScript(
						"arguments[0].scrollIntoView({behavior: 'smooth', block: 'center', inline: 'nearest'});",
						element);
				reportStep("Scrolled to " + Key, "pass");
			} else {
				reportStep("Element not found for key: " + Key, "fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while scrolling: " + e.getMessage(), "fail");
			System.out.println(e);
		}
	}

	/**
	 * This method is used to verify element text
	 *
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                element within the module.
	 * @return
	 * @throws Exception
	 */
	public boolean verify_element_text(String key, String expected) throws Exception {
		try {
			boolean flag = verifyElementtext(getLocators("Workitem_Queue_Monitoring", key), expected);
			if (flag == true) {
				reportStep(key + " is displayed sucessfully in UI", "Pass");
			} else {
				reportStep(key + " is not displayed sucessfully in UI", "Fail");
			}

		} catch (Exception e) {
			reportStep(key + " is not displayed sucessfully in UI due to exception" + e, "Fail");
		}
		return false;
	}

	/**
	 * This method is used to verify if a button is disabled.
	 *
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public void isDisabled(String Module, String Key) throws Exception {
		try {
			boolean a = locateElement(getLocators(Module, Key)).isEnabled();
			if (a = false) {
				reportStep("The button is disabled", "Pass");
			} else {
				reportStep("The button is enabled", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the button status: " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify that an element is not displayed.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean ElementIsNotDisplayed(String Module, String Key) throws Exception {
		try {
			boolean elementIsDisplayed = elementIsDisplayed(getLocators(Module, Key));
			if (elementIsDisplayed == false) {
				reportStep("The element " + Key + "is not displayed", "Pass");
				System.out.println("The element " + Key + "is not displayed: Pass");
			} else {
				reportStep("The element " + Key + "is displayed", "Fail");
				System.out.println("The element " + Key + "is displayed: Fail");
			}
		} catch (Exception e) {
			String Exception = e.getMessage();
			if (Exception.contains("no such element")) {
				System.out.println("The element " + Key + "is not displayed: Pass");
				reportStep("The element " + Key + "is not displayed", "Pass");
			} else {
				reportStep("An exception occured while verifying the element " + Key + " and the exception is:" + e,
						"Fail");
			}
		}
		return true;
	}

	/**
	 * Verify whether on clicking the "Operations" menu and by selecting the "Work
	 * item queue & User Activity" navigates to "Workitem queue".
	 * 
	 * @throws Exception
	 */
	public void verifyNavigationToWorkItemQueue() throws Exception {
		try {
			Thread.sleep(3000);
//			// Set implicit wait (if not set globally)
			driver.manage().timeouts().implicitlyWait(20, java.util.concurrent.TimeUnit.SECONDS);
			
			
			// Click on the Operations menu
			click_element("Operations");

			// Select the Workitems & User Activity tab
			click_element("Workitems_Useractivity_Tab");
			
			Thread.sleep(2000);

			// Wait until the In Progress Workitems title is displayed
			waitUntilElementIsDisplayed(10, getLocators("Workitem_Queue_Monitoring", "WorkItemQueue_Header"));

			// Verify if the In Progress Workitems title is displayed
			boolean InProgressWorkitemsTitle = elementIsDisplayed(getLocators("Workitem_Queue_Monitoring", "WorkItemQueue_Header"));

			// Report the result
			if (InProgressWorkitemsTitle) {
				reportStep(
						"The user is able to click the Workitems Queue from the operation menu and landed on the Workitems Queue screen successfully",
						"Pass");
			} else {
				reportStep(
						"The user is not able to click the Workitems Queue from the operation menu and not landed on the Workitem Queue screen as expected",
						"Fail");
			}
		} catch (Exception e) {
			// Report any errors that occur
			reportStep("An error occurred while verifying the Workitem Queue Navigation: " + e, "Fail");
		}
	}

	public boolean verifyDefaultUIAcrossScreens() throws Exception {
		try {
			boolean WorkitemsQueueBreadCrumbs = verify_element_isdisplayed("Workitems_Queue_BreadCrumbs");
			boolean WorkitemsQueueTab = verify_element_isdisplayed("Workitems_Queue_Tab");
			boolean UserActivityTab = verify_element_isdisplayed("User_Activity_Tab");
			boolean GroupDropdown = verify_element_isdisplayed("Group_Dropdown");

			boolean InProgressGridTitle = verify_element_text("In_Progress_Workitems_Title", "In Progress Work Items");
			boolean ReOrderInProgressWorkitems = verify_element_isdisplayed("ReOrder_InProgress_Workitems");
			boolean QueuedWorkItems = verify_element_text("Queued_Work_Items_Title", "Queued Work Items");
			boolean ReOrderQueuedWorkitems = verify_element_isdisplayed("ReOrder_Queued_Workitems");
			boolean EscalateToWorkItemsTitle = verify_element_text("Escalate_To_Lane_Workitems_Title",
					"Escalate to Lane Work Items");
			boolean EscalateReOrder = verify_element_isdisplayed("ReOrder_Escalate");
			if (WorkitemsQueueBreadCrumbs && WorkitemsQueueTab && UserActivityTab && GroupDropdown
					&& InProgressGridTitle && ReOrderInProgressWorkitems && QueuedWorkItems && ReOrderQueuedWorkitems
					&& EscalateToWorkItemsTitle && EscalateReOrder) {
				reportStep("The user is able to view all the UI elements as mentioned", "Pass");
			} else {
				reportStep("The user is not able to view all the UI elements as mentioned", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying UI elements in Workitems Queue: " + e, "Fail");
		}
		return false;
	}

	/**
	 * Verify the following UI
	 * 
	 * 1. Header 2. Breadcrumbs 3. Tab : Work Item queue and User Activity - By
	 * default, WorkItem queue will be selected 4. Group Dropdown Field - MND , DDL,
	 * Dynamic values , ANS 5. Filter 6. Grid Title - InProgress Work Items (
	 * Dynamic Count )
	 * 
	 * Work Item Inprogress Lane Site Lane Assigned To Action - Take Over Work Item
	 * and Escalate to Customer 7. Reorder columns icon
	 * 
	 * 8. Grid Title - Queued Work Items ( Dynamic Count )
	 * 
	 * Work Item Queued Time Site Lane Action - Take Over Work Item and Assign 9.
	 * Reorder columns icon
	 * 
	 * 10. Grid Title - Escalate to Lane Work Items ( Dynamic Count )
	 * 
	 * Work Item Queued Time Site Lane Action - Take Over Work Item and Assign,
	 * Delete 9. Reorder columns icon
	 * 
	 * @throws Exception
	 */
	public void verifyWorkItemsQueueUI() throws Exception {
		try {
			boolean CommonUI = verifyDefaultUIAcrossScreens();

			boolean Filter_Workitems_Queue = verify_element_isdisplayed("Filter_Workitems_Queue");
			boolean WorkitemGridTitle = verify_element_text("Workitem_Grid_Title", "Work Item");
			boolean InProgressTimeGridTitle = verify_element_text("In_Progress_Time_Grid_Title", "");
			boolean SiteGridTitle = verify_element_text("Site_Grid_Title", "Site");
			boolean LaneGridTitle = verify_element_text("Lane_Grid_Title", "Lane");
			boolean AssignedToTitle = verify_element_text("Assigned_To_Grid_Title", "Assigned To");
			boolean ActionTitle = verify_element_isdisplayed("Action_Grid_Title");

			boolean WorkitemsQueuedWorkitems = verify_element_text("Workitems_Queued_Workitems_Grid_Title",
					"Work Item");
			boolean QueuedTimeGridTitle = verify_element_text("Queued_Time_Grid_Title", "Queued Time");
			boolean SiteQueuedGridTitle = verify_element_text("Site_Queued_Site_Grid_Title", "Site");
			boolean LaneQueuedGridTitle = verify_element_text("Lane_Queued_Site_Grid_Title", "Lane");

			boolean WorkItemsEscalateGridTitle = verify_element_text("Workitems_Escalate_Workitems_Grid_Title",
					"Work Item");
			boolean QueuedWorkItemsEscalateGridTitle = verify_element_text("Queued_Work_Items_Escalate_Grid_Title",
					"Queued Time");
			boolean SiteEscalateGridTitle = verify_element_text("Site_Escalate_Grid_Title", "Site");
			boolean LaneEscalateGridTitle = verify_element_text("Lane_Escalate_Grid_Title", "Lane");
			if (Filter_Workitems_Queue && WorkitemGridTitle && InProgressTimeGridTitle && SiteGridTitle && LaneGridTitle
					&& AssignedToTitle && ActionTitle && WorkitemsQueuedWorkitems && QueuedTimeGridTitle
					&& SiteQueuedGridTitle && LaneQueuedGridTitle && WorkItemsEscalateGridTitle
					&& QueuedWorkItemsEscalateGridTitle && SiteEscalateGridTitle && LaneEscalateGridTitle && CommonUI) {
				reportStep("The user is able to view all the UI elements as mentioned", "Pass");
			} else {
				reportStep("The user is not able to view all the UI elements as mentioned", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying UI elements in Workitems Queue: " + e, "Fail");
		}
	}

	/**
	 * Verify whether when there is no data, the following UI will be displayed to
	 * the user,
	 * 
	 * 1. Header 2. Breadcrumbs 3. Work item Queue and User Activity Tab [By default
	 * Work Item Queue will be selected] 4. In Progress grid, Queued work items and
	 * Defer to Lane workitems grid. 5. Group - Dropdown field 6. Re-order icon 7.No
	 * records found verbiage in all the three work item grids
	 * 
	 * @throws Exception
	 */
	public void verifyNoDataInGridDisplaysNoRecords() throws Exception {
		// Step 1: Retrieve the total count of records
		String InProgresstotalCountText = getElementText(
				getLocators("Workitem_Queue_Monitoring", "Input_Progress_Work_Items_Count"));

		// Step 2: Check for null and parse the total count
		if (InProgresstotalCountText == null) {
			reportStep("Total count text is null, unable to verify records.", "Info");
			return; // Exit if totalCountText is null
		}
		boolean DefaultUI = verifyDefaultUIAcrossScreens();
		boolean InProgressNoRecordsFound = verify_element_isdisplayed("In_Progress_No_Records_Found");
		int count1 = Integer.parseInt(InProgresstotalCountText);
		if (count1 == 0)
			if (InProgressNoRecordsFound && DefaultUI) {
				reportStep("There is no records in the In Progress Work Items as expected.", "Pass");
			} else {
				reportStep(
						"The no records is not displayed as expected when there is no data In Progress Work Items as expected.",
						"Fail");
			}

		String InQueuedtotalCountText = getElementText(
				getLocators("Workitem_Queue_Monitoring", "Queued_Work_Items_Count"));

		// Step 2: Check for null and parse the total count
		if (InQueuedtotalCountText == null) {
			reportStep("Total count text is null, unable to verify records.", "Info");
			return; // Exit if totalCountText is null
		}
		boolean QueuedWorkItemsNoRecordsFound = verify_element_isdisplayed("Queued_Work_Items_No_Records_Found");
		int count2 = Integer.parseInt(InQueuedtotalCountText);
		if (count2 == 0) {
			if (QueuedWorkItemsNoRecordsFound) {
				reportStep("There is no records in the Queued Work Items as expected.", "Pass");
			} else {
				reportStep(
						"The no records is not displayed as expected when there is no data Queued Work Items as expected.",
						"Fail");
			}
			String EscalatetototalCountText = getElementText(
					getLocators("Workitem_Queue_Monitoring", "Escalate_to_Lane_Work_Items_Count"));

			// Step 2: Check for null and parse the total count
			if (EscalatetototalCountText == null) {
				reportStep("Total count text is null, unable to verify records.", "Info");
				return; // Exit if totalCountText is null
			}
			boolean EscalateNoRecordsFound = verify_element_isdisplayed("Escalate_No_Records_Found");
			int count3 = Integer.parseInt(InQueuedtotalCountText);
			if (count3 == 0) {
				if (EscalateNoRecordsFound) {
					reportStep("There is no records in the Escalate to Lane Work Items as expected.", "Pass");
				} else {
					reportStep(
							"The no records is not displayed as expected when there is no data in Escalate to Lane Work Items as expected.",
							"Fail");
				}
			}
		}
	}

	/**
	 * Verify whether the user can view the breadcrums in the below format,
	 * 
	 * 1. First level menu- Operations 2. Second level menu- Work Item Queue
	 * 
	 * @throws Exception
	 */
	public void verifyBreadcrumbsInOperationWorkItemsAndUserActivity() throws Exception {
		try {
			verify_element_isdisplayed("Operation_Breadcrums");
			click_element("Operation_Breadcrums");
			waitUntilElementIsDisplayed(10, getLocators("Workitem_Queue_Monitoring", "Operation_Title"));
			boolean isOperationTitleDisplayed = verify_element_isdisplayed("Operation_Title");
			if (isOperationTitleDisplayed) {
				reportStep(
						"The User is displayed with the Operation Breadcrumbs and navigated to the Operation screen successfully",
						"Pass");
			} else {
				reportStep("The User is not displayed with the Operation Breadcrumbs as expected", "Fail");
			}
			click_element("Workitem_Queue_Breadcrums");
			waitUntilElementIsDisplayed(10, getLocators("Workitem_Queue_Monitoring", "In_Progress_Workitems_Title"));
			boolean isInProgressTitleDisplayed = verify_element_isdisplayed("In_Progress_Workitems_Title");
			if (isInProgressTitleDisplayed) {
				reportStep(
						"The User is displayed with the Workitems Breadcrumbs and navigated to the Workitems screen successfully",
						"Pass");
			} else {
				reportStep("The User is not displayed with the Workitems Breadcrumbs as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Breadcrums :" + e, "Fail");
		}
	}

	/**
	 * Verify whether against each work item the following details displayed based
	 * on the arrival- - 1. Work item Name 2. Date- "MM/DD/YYYY Hrs: Mins AM/PM
	 * [Time zone customized for the user in the user profile ] 3. Time- Hrs: Mins
	 * AM/PM
	 * 
	 * @throws Exception
	 * 
	 */
	public void verifyDetailsDisplayedInProgressWorkItemsGrid(String module, String key) throws Exception {

		try {
			String dateFormat = "MM/DD/YYYY";
			String ActualDateFormat = getElementText(getLocators(module, key));
			if (dateFormat.equals(ActualDateFormat)) {
				reportStep("The data format in the" + key + "as expected", "Pass");
			} else {
				reportStep("The data format in the" + key + "is not in the expected format", "Fail");
			}
			String timeFormat = "HH:MM";
			String ActualTimeFormat = getElementText(getLocators(module, key));
			if (timeFormat.equals(ActualTimeFormat)) {
				reportStep("The time format in the" + key + "as expected", "Pass");
			} else {
				reportStep("The time format in the" + key + "is not in the excpected format", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying" + key + e, "Fail");
		}
	}

	/**
	 * Verify whether the "In Progress Time" displays the time taken till the
	 * current moment for the operator.
	 * 
	 * @throws Exception
	 */

	public void verifyInProgressTimeDisplaysCurrentTime() throws Exception {
		// First Element In Progress Time
		String InProgressTimeFirstData = getElementText(
				getLocators("Workitem_Queue_Monitoring", "In_Progress_Time_FirstElement"));
		System.out.println("InProgressTimeFirstData :" + InProgressTimeFirstData);
		String InProgressTimeSplit = InProgressTimeFirstData.replace("sec", "").trim();
		System.out.println("InProgressTimeSplit: " + InProgressTimeSplit);

		Integer InProgressTimeSplitInt = null;
		try {
			// Convert to Integer
			InProgressTimeSplitInt = Integer.parseInt(InProgressTimeSplit);
		} catch (NumberFormatException e) {
			System.out.println("Error parsing first time data: " + e.getMessage());
		}
		Thread.sleep(5000); // Web Driver can't be used.
		// Second Element In Progress Time
		String InProgressTimeSecondData = getElementText(
				getLocators("Workitem_Queue_Monitoring", "In_Progress_Time_SecondElement"));
		System.out.println("InProgressTimeSecondData :" + InProgressTimeSecondData);
		String InProgressTimeSplitSecond = InProgressTimeSecondData.replace("sec", "").trim();
		System.out.println("InProgressTimeSplitSecond: " + InProgressTimeSplitSecond);

		Integer InProgressTimeSplitSecondInt = null;
		try {
			// Correctly parse the second time
			InProgressTimeSplitSecondInt = Integer.parseInt(InProgressTimeSplitSecond);
		} catch (NumberFormatException e) {
			System.out.println("Error parsing second time data: " + e.getMessage());
		}

		// Compare In Progress Time between two elements
		if (InProgressTimeSplitInt != null && InProgressTimeSplitSecondInt != null) {
			if (InProgressTimeSplitInt < InProgressTimeSplitSecondInt) {
				reportStep("The In Progress Time is working Successfully", "Pass");
			} else {
				reportStep("The In Progress Time is not working as expected", "Fail");
			}
		} else {
			reportStep("One of the times could not be parsed correctly.", "Fail");
		}
	}

	public static void main(String[] args) {
		// Get the current date and time
		LocalDateTime now = LocalDateTime.now();

		// Define the desired format including seconds
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ss");

		// Format the current date and time
		String formattedTime = now.format(formatter);

		// Print the formatted time
		System.out.println("Current time with seconds: " + formattedTime);
	}

	/**
	 * 
	 * @throws Exception
	 */
	public void verifyInProgressTimeDisplayWithClockIconAndSlaColorCoding() throws Exception {

		try {
			boolean IsTimeClockDisplayed = verify_element_isdisplayed("In_Progress_Time_Clock_Icon");
			if (IsTimeClockDisplayed) {
				reportStep("The In Progress Time column has the clock icon successfully", "Pass");
			} else {
				reportStep("The In Progress Time column has not the clock icon as expected", "Fail");
			}
			// First Element In Progress Time
			String InProgressTimeFirstData = getElementText(
					getLocators("Workitem_Queue_Monitoring", "In_Progress_Time_FirstElement"));
			System.out.println("InProgressTimeFirstData :" + InProgressTimeFirstData);
			String InProgressTimeSplit = InProgressTimeFirstData.replace("sec", "").trim();
			System.out.println("InProgressTimeSplit: " + InProgressTimeSplit);

			// Check Green Code
			int InProgressTimeSplitInt = Integer.parseInt(InProgressTimeSplit);
			if (InProgressTimeSplitInt >= 5) {
				String ActualColour = getElementColour(
						getLocators("Workitem_Queue_Monitoring", "In_Progress_Time_FirstElement"));
				String GreenColor = "rgb(0, 128, 0)";
				if (ActualColour.equals(GreenColor)) {
					reportStep(
							"If the In Progress Time is less than or equal to 5, the expected color is correctly displayed.",
							"Pass");
				}
			} else {
				reportStep(
						"If the In Progress Time is less than or equal to 5, the expected color is not correctly displayed successfully.",
						"Fail");
			}
			// Check Yellow Code
			if (InProgressTimeSplitInt >= 10) {
				String ActualColour = getElementColour(
						getLocators("Workitem_Queue_Monitoring", "In_Progress_Time_FirstElement"));
				String yellowColour = "rgb(255, 255, 0)";
				if (ActualColour.equals(yellowColour)) {
					reportStep(
							"If the In Progress Time is less than or equal to 10, the expected color is correctly displayed.",
							"Pass");
				}
			} else {
				reportStep(
						"If the In Progress Time is less than or equal to 10, the expected color is not correctly displayed successfully.",
						"Fail");
			}

			// Check Red Code
			if (InProgressTimeSplitInt >= 15) {
				String ActualColour = getElementColour(
						getLocators("Workitem_Queue_Monitoring", "In_Progress_Time_FirstElement"));
				String redColour = "rgb(255, 0, 0)";
				if (ActualColour.equals(redColour)) {
					reportStep(
							"If the In Progress Time is less than or equal to 15, the expected color is correctly displayed.",
							"Pass");
				}
			} else {
				reportStep(
						"If the In Progress Time is less than or equal to 15, the expected color is not correctly displayed successfully.",
						"Fail");
			}
		} catch (NumberFormatException e) {
			reportStep("An error occurred while verifying the Clock symbol in the In Progress Time coloumn :" + e,
					"Fail");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Colour coding of the In Progress Time coloumn :" + e,
					"Fail");
		}  
	}
	
	/**
	 * This method is used to export the excel from the user management screen.
	 */
	public void verify_UserManagement_ExcelExport() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Workitem_Queue_Monitoring", "ExportIcon"));
			click_element("ExportIcon");

			waitUntilElementIsDisplayed(20, getLocators("Workitem_Queue_Monitoring", "Exported_Popup_Message"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("Workitem_Queue_Monitoring", "Exported_Popup_Message"));
			if (elementIsDisplayed) {
				reportStep("The record is downloaded successfully and a \"Date exported successfully!\" toast message is displayed to the user.", "Pass");
			} else {
				reportStep("The record is not downloaded successfully and a \"Date exported successfully!\" toast message is not displayed to the user.", "Fail");

			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying User Management excel export toast message. " + e, "Fail");
		}
	}
}
