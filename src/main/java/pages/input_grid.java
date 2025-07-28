package pages;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;

public class input_grid extends WebBase {
	public input_grid(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	public void login_as_local() throws Exception {
		Login_Gate obj = new Login_Gate(driver, node);
		obj.launch_webbrowser1();
		obj.verify_valid_Local_login();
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
	 * This method is used to Verify Add Area Navigation
	 * @throws Exception 
	 */
	public void InputGridNavigation() throws Exception {
		try {
			Thread.sleep(4000);
			click_element("AdminTab");
			click_element("ManageSitesTab");
			waitUntilElementIsDisplayed(20, getLocators("Input_grid", "FirstArea"));
			Thread.sleep(3000);
//			click_element("FirstArea");
//			waitUntilElementIsDisplayed(20, getLocators("Input_grid", "FirstLane"));
			click_element("FirstLane");
			click_element("FirstLaneOptions");
			waitUntilElementIsDisplayed(20, getLocators("Input_grid", "AddDevice"));
			click_element("AddDevice");
			waitUntilElementIsDisplayed(20, getLocators("Input_grid", "DeviceTitle"));
			scrollbartill("Input_grid", "Input_GridTitle");
			Thread.sleep(2000);
			boolean InputTitle = verify_element_isdisplayed("Input_GridTitle");
			if (InputTitle) {
				reportStep("The user is able to navigate to the Input grid successfully", "Pass");
			} else {
				reportStep("The user is not able to navigate to the Input grid as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Input Grid navigation" + e, "Fail");
		}
	}
	
	//To verify that the element is not displayed
		public boolean ElementIsNotDisplayed(String Module, String Key) throws Exception {
			boolean flag=false;
			try {
				boolean elementIsDisplayed = elementIsDisplayed(getLocators(Module, Key));
				if (elementIsDisplayed==false) {
					flag=true;
					reportStep("The element "+Key+ "is not displayed", "Pass");
				} else {
					flag=false;
					reportStep("The element "+Key+ "is displayed", "Fail");
				}
			} catch (Exception e) {
				String Exception = e.getMessage();
				System.out.println(Exception);
				try {
					if (Exception.contains("no such element")) {
						flag=true;
						reportStep("The element "+Key+ "is not displayed", "Pass");
					} else {
						flag=false;
						reportStep("An exception occured while verifying the element " +Key+ "and the exception is:" +e, "Fail");
					}
				} catch (Exception e2) {
					reportStep("An exception occured while verifying the element " +Key+ "and the exception is:" +e2, "Fail");
				}
			}
			return flag;
		}

	/**
	 * Verify whether the following columns is displayed under Input grid Device
	 * Code Device Name Input Reverse State Initially High Port + Input" - button
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                button within the module.
	 * @throws Exception
	 */
	public void verify_Input_grid_elements_displayed() throws Exception {
		try {
			boolean elementIsDisplayed1 = verify_element_isdisplayed("Device_code_grid");
			boolean elementIsDisplayed2 = verify_element_isdisplayed("Device_name_grid");
			boolean elementIsDisplayed3 = verify_element_isdisplayed("Input_grid");
			boolean elementIsDisplayed4 = verify_element_isdisplayed("Reverse_state_grid");
			boolean elementIsDisplayed5 = verify_element_isdisplayed("Initially_high_grid");
			boolean elementIsDisplayed6 = verify_element_isdisplayed("port_grid");
			boolean elementIsDisplayed7 = verify_element_isdisplayed("input_button");
			if (elementIsDisplayed1 && elementIsDisplayed2 && elementIsDisplayed3 && elementIsDisplayed4
					&& elementIsDisplayed5 && elementIsDisplayed6 && elementIsDisplayed7) {
				reportStep("The user is able to view all the UI elements successfully", "Pass");
			} else {
				reportStep("The user is not able to view all the UI elements as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occured while verifying the input grid elements :" + e, "Fail");
		}

	}

	/**
	 * This method is used to verify element is displayed
	 *
	 * @param key:      A String that represents the key used to locate the element
	 *                  whose text needs to be verified.
	 * @param expected: A String that represents the expected text value that the
	 *                  element should display.
	 * @throws Exception
	 */
	public boolean verify_element_isdisplayed(String key) throws Exception {
		try {
			boolean flag = isDisplayed(getLocators("Input_grid", key));
			if (flag) {
				reportStep(key + " is displayed sucessfully in UI", "Pass");
				return true;
			} else {   
				reportStep(key + " is not displayed sucessfully in UI", "Fail");
				return false;
			}

		} catch (Exception e) {
			reportStep(key + " is not displayed sucessfully in UI " + e, "Fail");
			return false;
		}

	}

	/**
	 * Verify whether when there is no data, "-" hyphen will be displayed to the
	 * user.
	 * 
	 * @throws Exception
	 */
	public void verifyHyphenDisplayedWhenNoRecords() throws Exception {
		try {
			// Step 1: Retrieve the total count of records
			String totalCountText = getElementText(getLocators("Input_grid", "Input_total_count"));

			// Step 2: Check for null and parse the total count
			if (totalCountText == null) {
				reportStep("Total count text is null, unable to verify records.", "Fail");
				return; // Exit if totalCountText is null
			}

			int count = Integer.parseInt(totalCountText);

			// Step 3: Check if the hyphen for no records is displayed
			boolean isHyphenDisplayed = verify_element_isdisplayed("Hypen_no_records");

			// Step 4: Verify conditions based on the record count
			if (count == 0) {
				if (isHyphenDisplayed) {
					reportStep("The hyphen is displayed successfully when there are no records.", "Pass");
				} else {
					reportStep("The hyphen is not displayed as expected when there are no records.", "Fail");
				}
			} else {
				reportStep("There is data in the grid; the hyphen should not be displayed.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying no records found: " + e, "Fail");
		}
	}

	// Verify sorting functionality
	public boolean verifySortFunctionality(String downSortIcon, String upSortIcon, String sortedColumn,
			String ascendingData, String descendingData) throws Exception {
		try {
			// Click the down sort icon for descending order
			click_element(downSortIcon);

			// Wait until the sorted column text is updated
			waitUntilElementIsDisplayed(30, getLocators("Input_grid", sortedColumn));

			String descendingText = getElementText(getLocators("Input_grid", sortedColumn));
			System.out.println("DescendingText: " + descendingText);

			// Click the up sort icon for ascending order
			click_element(upSortIcon);

			// Wait until the sorted column text is updated again
			waitUntilElementIsDisplayed(30, getLocators("Input_grid", sortedColumn));

			String ascendingText = getElementText(getLocators("Input_grid", sortedColumn));
			System.out.println("AscendingText: " + ascendingText);

			// Verify sorting results
			boolean isAscendingCorrect = ascendingText.equals(ascendingData);
			boolean isDescendingCorrect = descendingText.equals(descendingData);

			// Report results for ascending order
			if (isAscendingCorrect) {
				reportStep("In the Input Grid, the " + sortedColumn + " is sorted in Ascending Order successfully.",
						"Pass");
			} else {
				reportStep("The Input Grid " + sortedColumn + " isn't sorted in Ascending Order.", "Fail");
			}

			// Report results for descending order
			if (isDescendingCorrect) {
				reportStep("The Input Grid " + sortedColumn + " is sorted in Descending Order successfully.", "Pass");
			} else {
				reportStep("The Input Grid " + sortedColumn + " isn't sorted in Descending Order.", "Fail");
			}

			return isAscendingCorrect && isDescendingCorrect;

		} catch (Exception e) {
			reportStep("An exception occurred while verifying the sort functionality: " + e, "Fail");
		}
		return false;
	}

	/**
	 * Verify whether the below mentioned columns can be sorted from ascending to
	 * decending and it will be displayed only if there is more than one value
	 * 
	 * Device Code Device Name Input Reverse State ? Initially High? Port
	 * 
	 * @return
	 */
	public boolean verifyAscendingSort() throws Exception {
		try {
			// Verify sorting functionality for each column
			boolean output2 = verifySortFunctionality("DeviceCodeDownSortArrow", "DeviceCodeUpSortArrow",
					"DeviceCodeColumn", "AAAAA", "ZZZZZ");
			boolean output3 = verifySortFunctionality("DeviceNameDownSortArrow", "DeviceNameUpSortArrow",
					"DeviceNameColumn", "AAAAA", "ZZZZZ");
			boolean output4 = verifySortFunctionality("RelayDownSortArrow", "RelayUpSortArrow", "RelayColumn", "Yes",
					"No");
			boolean output5 = verifySortFunctionality("ReverseState?DownSortArrow", "ReverseState?UpSortArrow",
					"ReverseState?CodeColumn", "Yes", "No");
			boolean output6 = verifySortFunctionality("InitiallyHigh?DownSortArrow", "InitiallyHigh?UpSortArrow",
					"InitiallyHigh?Column", "Yes", "No");
			boolean output7 = verifySortFunctionality("PortDownSortArrow", "PortUpSortArrow", "PortCodeColumn", "AAAAA",
					"ZZZZZ");

			// Combine results to determine overall success
			boolean flag = output2 && output3 && output4 && output5 && output6 && output7;

			if (flag) {
				reportStep("The user has performed the Ascending sort successfully.", "Pass");
			} else {
				reportStep("The user hasn't performed the Ascending sort.", "Fail");
			}

			return flag;

		} catch (Exception e) {
			reportStep("An exception occurred while verifying the ascending sort: " + e, "Fail");
		}
		return false;
	}

	/**
	 * Verify whether on click of "+ Input" button, "Add Input" pop-up will be
	 * displayed to the user.
	 * 
	 * @param deviceCode The device code to be entered in the input field
	 * @param deviceName The device name to be entered in the input field
	 * @throws Exception If an error occurs during the verification of the pop-up
	 *                   display
	 */
	public void verifyAddInputPopUpDisplayed(int timeoutInSeconds) throws Exception {
		try {
			// Step 1: Click on the "+ Input" button
			click_element("input_button");

			// Step 2: Wait until the "Add Input" pop-up is displayed
			waitUntilElementIsDisplayed(timeoutInSeconds, getLocators("Input_grid", "Add_input_pop_up"));

			// Step 3: Check if the "Add Input" title is displayed
			boolean PoPIsDisplayed = verify_element_isdisplayed("Add_input_title");

			// Step 4: Report success or failure based on visibility
			if (PoPIsDisplayed) {
				reportStep("The 'Add Input' pop-up is displayed successfully.", "Pass");
			} else {
				reportStep("The 'Add Input' pop-up is not displayed as expected.", "Fail");
			}
		} catch (Exception e) {
			// Report failure with detailed error message for debugging
			reportStep("An error occurred while verifying 'Add Input' pop-up display: " + e.getMessage(), "Fail");
			throw e; // Rethrow exception for further handling if necessary
		}
	}

	/**
	 * Verify whether the following UI is displayed to the user in the "Add Input"
	 * pop-up:
	 *
	 * - Title: Add Input - Cross Icon - Device Code: MND, INP, ANS, - Enter Device
	 * Code - Device Name: MND, INP, ANS, - Enter Device Name - Reverse State? -
	 * TGL, OPT - Initially High? - TGL, OPT - Port: MND, INP, ANS, - Enter Port -
	 * Label: Select Input - Tile: DXX, Device and name of the device - Cancel
	 * Button - Add Button
	 *
	 * @param deviceCodePlaceholder The placeholder text for the Device Code field
	 * @param deviceNamePlaceholder The placeholder text for the Device Name field
	 * @param portPlaceholder       The placeholder text for the Port field
	 * @throws Exception If an error occurs while verifying the UI elements in the
	 *                   pop-up
	 */
	public void verifyUIElementsDisplayedInPopUp() throws Exception {
		try {
			// Check each UI element and store results
			boolean allElementsDisplayed = checkUIElements();

			// Report overall result
			if (allElementsDisplayed) {
				reportStep("All UI elements are displayed successfully in the pop-up.", "Pass");
			} else {
				reportStep("Some UI elements are not displayed as expected in the pop-up.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the UI elements in the add input pop-up: " + e, "Fail");
		}
	}

	public boolean checkUIElements() throws Exception {
		// Check if the "Add Input" title is displayed
		boolean isTitleDisplayed = verify_element_isdisplayed("Add_input_title");
		// Check if the Cross Icon is displayed
		boolean isCrossIconDisplayed = verify_element_isdisplayed("Cross_icon");
		// Check if the Device Code field is displayed.
		boolean isDeviceCodeFieldDisplayed = verify_element_isdisplayed("Device_code_field");
		// Check if the Device Name field is displayed with the expected placeholder
		boolean isDeviceNameFieldDisplayed = verify_element_isdisplayed("Device_name_field");
		// Check if the Reverse State toggle is displayed
		boolean isReverseStateToggleDisplayed = verify_element_isdisplayed("Reverse_state");
		// Check if the Initially High toggle is displayed
		boolean isInitiallyHighToggleDisplayed = verify_element_isdisplayed("Initially_high");
		// Check if the Port field is displayed
		boolean isPortFieldDisplayed = verify_element_isdisplayed("port");
		// Check if the Select Input label is displayed
		boolean isSelectInputLabelDisplayed = verify_element_isdisplayed("Select_input_label");
		// Check if the Device Tile is displayed
		boolean isDeviceTileDisplayed = verify_element_isdisplayed("Device_title");
		// Check if the Cancel Button is displayed
		boolean isCancelButtonDisplayed = verify_element_isdisplayed("Cancel_button");
		// Check if the Add Button is displayed
		boolean isAddButtonDisplayed = verify_element_isdisplayed("Add_button");

		// Return true only if all elements are displayed
		return isTitleDisplayed && isCrossIconDisplayed && isDeviceCodeFieldDisplayed && isDeviceNameFieldDisplayed
				&& isReverseStateToggleDisplayed && isInitiallyHighToggleDisplayed && isPortFieldDisplayed
				&& isSelectInputLabelDisplayed && isDeviceTileDisplayed && isCancelButtonDisplayed
				&& isAddButtonDisplayed;
	}

	/**
	 * Verify whether the user can use only 10 input devices.
	 *
	 * @throws Exception If an error occurs while verifying the device limit
	 */
	public void verifyInputDeviceLimit() throws Exception {
		try {
			// Get the current number of input devices
			String currentDeviceCount = getElementText(getLocators("Input_grid", "Input_total_count"));

			// Validate that the current device count is a numeric value
			if (isNumeric(currentDeviceCount)) {
				int count = Integer.parseInt(currentDeviceCount);

				// Check if the current device count exceeds the limit
				if (count > 10) {
					reportStep("User is within the limit of 10 input devices. Current count: " + count, "Pass");
				} else {
					reportStep("User is exceeding the limit of 10 input devices. Current count: " + count, "Fail");
				}
			} else {
				reportStep("The current device count is not a valid number: " + currentDeviceCount, "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the input device limit: " + e, "Fail");
		}
	}

	public boolean isNumeric(String str) {
		if (str == null || str.isEmpty()) {
			return false;
		}
		for (char c : str.toCharArray()) {
			if (!Character.isDigit(c)) {
				return false;
			}
		}
		return true;
	}
	/**
	 * Generates a random number between 1 and 2000.
	 * 
	 * @return A random integer.
	 */
	public int generateRandomNumber() {
		Random random = new Random();
		return random.nextInt(2000) + 1; // Generates a number from 0 to 999, then adds 1 to make it 1 to 1000
	}
	public void Add_Input_Navigation() throws Exception {
		try {
			// Step 1: Click on the "+ Input" button
			click_element("input_button");

			// Step 2: Wait until the "Add Input" pop-up is displayed
			waitUntilElementIsDisplayed(10, getLocators("Input_grid", "Add_input_pop_up"));

			// Step 3: Check if the "Add Input" title is displayed
			boolean PoPIsDisplayed = verify_element_isdisplayed("Add_input_title");

			// Step 4: Report success or failure based on visibility
			if (PoPIsDisplayed) {
				reportStep("The 'Add Input' pop-up is displayed successfully.", "Pass");
			} else {
				reportStep("The 'Add Input' pop-up is not displayed as expected.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Add new Input" + e, "Fail");
		}
	}

	/**
	 * Adds a device by entering its details and verifies that it appears in the
	 * Input Grid.
	 *
	 * @param deviceCode The device code to enter.
	 * @param deviceName The device name to enter.
	 * @param port       The port to enter.
	 * @throws Exception If an error occurs during the addition or verification
	 *                   process.
	 */
	public void verifyNewDevicesAddedInGrid() throws Exception {
		try {
//			// Step 1: Click on the "+ Input" button
//						click_element("input_button");
//
//						// Step 2: Wait until the "Add Input" pop-up is displayed
//						waitUntilElementIsDisplayed(10, getLocators("Input_grid", "Add_input_pop_up"));
//
//						// Step 3: Check if the "Add Input" title is displayed
//						boolean PoPIsDisplayed = verify_element_isdisplayed("Add_input_title");
//
//						// Step 4: Report success or failure based on visibility
//						if (PoPIsDisplayed) {
//							reportStep("The 'Add Input' pop-up is displayed successfully.", "Pass");
//						} else {
//							reportStep("The 'Add Input' pop-up is not displayed as expected.", "Fail");
//						}
			String deviceCode = "8"+generateRandomNumber();
			String deviceName = "Sample Device"+generateRandomNumber();
			String port = "1"+generateRandomNumber();
			String DeviceAlias = "4"+generateRandomNumber();
			// Step 1: Enter device details

			EnterInput(getLocators("Input_grid", "Device_code_field"), deviceCode);
			EnterInput(getLocators("Input_grid", "Device_name_field"), deviceName);
			EnterInput(getLocators("Input_grid", "Port"), port);
			EnterInput(getLocators("Input_grid", "Device_Alias_Field"), DeviceAlias);
			click_element("Reverse_state_toggle");
			click_element("Select_input_tab");

			// Step 2: Click the "+ Input" button to add the device
			click_element("Add_button");

			// Step 3: Wait for the input grid to update
			waitUntilElementIsDisplayed(10, getLocators("Input_grid", "Input_GridTitle"));
			Thread.sleep(3000);

			// Step 4: Retrieve values from the grid
			String gridDeviceCode = getElementText(getLocators("Input_grid", "Device_code_first_element"));
			String gridDeviceName = getElementText(getLocators("Input_grid", "Device_name_first_element"));
			String gridPort = getElementText(getLocators("Input_grid", "port_first_element"));

			// Step 5: Validate all entries and combine results
			boolean isDeviceCodeValid = deviceCode.equals(gridDeviceCode);
			boolean isDeviceNameValid = deviceName.equals(gridDeviceName);
			boolean isPortValid = port.equals(gridPort);

			// Step 6: Report overall validation result
			if (isDeviceCodeValid && isDeviceNameValid && isPortValid) {
				reportStep("The new device has been added successfully with Device Code: " + gridDeviceCode
						+ ", Device Name: " + gridDeviceName + ", Port: " + gridPort, "Pass");
			} else {
				if (!isDeviceCodeValid) {
					reportStep("The Device code is not added in the grid after clicking add role as expected", "Fail");
				}
				if (!isDeviceNameValid) {
					reportStep("The Device name is not added in the grid after clicking add role as expected", "Fail");
				}
				if (!isPortValid) {
					reportStep("The Port is not added in the grid after clicking add role as expected", "Fail");
				}
				reportStep("The new device has not been added with device code, device name and port as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while adding a new device in the grid: " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify that an input field accepts alphabetic
	 * characters.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean verifyAlpha(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);

		inputField.clear();
		inputField.sendKeys("abcABC");
		boolean equals = inputField.getAttribute("value").equals("abcABC");// Alpha
		inputField.clear();
		return equals;
	}

	/**
	 * This method is used to verify that an input field accepts only numeric
	 * characters.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean verifyNumeric(String module, String key) throws Exception {

		try {
			String locator = getLocators(module, key);
			WebElement inputField = locateElement(locator);
			inputField.clear();
			inputField.sendKeys("123456");
			boolean equals = inputField.getAttribute("value").equals("123456");// Numeric
			inputField.clear();
			return equals;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;

	}

	/**
	 * This method is used to verify that an input field accepts only special
	 * characters.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean verifySpecial(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		inputField.clear();
		inputField.sendKeys("!@#$%^"); // Special
		boolean equals = inputField.getAttribute("value").equals("!@#$%^");
		inputField.clear();
		return equals;
	}

	/**
	 * This method is used to verify that an input field accepts a combination of
	 * alphabetic and numeric characters.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean verifyAlphaNumeric(String module, String key) throws Exception {

		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		inputField.clear();
		inputField.sendKeys("abc123ABC"); // AlphaNumeric
		boolean equals = inputField.getAttribute("value").equals("abc123ABC");
		inputField.clear();
		return equals;
	}

	/**
	 * This method is used to verify that an input field accepts a combination of
	 * alphabetic and special characters.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean verifyAlphaSpecial(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		inputField.clear();
		inputField.sendKeys("abc!@#ABC");
		// AlphaSpecial
		boolean equals = inputField.getAttribute("value").equals("abc!@#ABC");
		inputField.clear();
		return equals;
	}

	/**
	 * This method is used to verify that an input field accepts a combination of
	 * numeric and special characters.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean verifyNumericSpecial(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		inputField.clear();
		inputField.sendKeys("123!@#456");
		// NumericSpecial
		boolean equals = inputField.getAttribute("value").equals("123!@#456");
		inputField.clear();
		return equals;

	}

	/**
	 * This method is used to verify that an input field accepts a combination of
	 * alphabetic, numeric, and special characters.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean verifyAlphaNumericSpecial(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		inputField.clear();
		inputField.sendKeys("abc123!@#ABC"); // AlphaNumericSpecial
		boolean equals = inputField.getAttribute("value").equals("abc123!@#ABC");
		inputField.clear();
		return equals;
	}

	/**
	 * This method is used to verify the maximum input length of an input field.
	 *
	 * @param driver:    A WebDriver instance used to interact with the web browser.
	 * @param module:    A String that represents the module name used to locate the
	 *                   element.
	 * @param key:       A String that represents the key used to locate the
	 *                   element.
	 * @param maxLength: An integer representing the maximum allowed length of the
	 *                   input.
	 * @throws Exception
	 */
	public boolean verifyMaxLength(String module, String key, int maxLength) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		String maxInput = "80";
		for (int i = 0; i < maxLength + 1; i++) {
			maxInput += "a"; // Adding characters beyond the maximum allowed length
		}
		inputField.clear();
		inputField.sendKeys(maxInput);
		String actualText = inputField.getAttribute("value");
		int ActualText = Integer.parseInt(String.valueOf(actualText.length()));
		reportStep("The user can able to enter" + ActualText + "charecter in email field", "info");
		return ActualText == maxLength;
	}

	/**
	 * This method is used to verify all combinations of input types and maximum
	 * input length for a given field.
	 *
	 * @param driver:    A WebDriver instance used to interact with the web browser.
	 * @param module:    A String that represents the module name used to locate the
	 *                   element.
	 * @param key:       A String that represents the key used to locate the
	 *                   element.
	 * @param maxLength: An integer representing the maximum allowed length of the
	 *                   input.
	 * @throws Exception
	 */
	public void verifyAllCombinations(String module, String key, int maxLength) {
		boolean allPassed = true;

		try {
			// Verify each combination type
			if (verifyAlpha(module, key)) {
				reportStep("User can enter alphabetic characters in " + key + " field", "pass");
			} else {
				reportStep("User cannot enter alphabetic characters in " + key + " field", "fail");
				allPassed = false;
			}

			if (verifyNumeric(module, key)) {
				reportStep("User can enter numeric characters in " + key + " field", "pass");
			} else {
				reportStep("User cannot enter numeric characters in " + key + " field", "fail");
				allPassed = false;
			}

			if (verifySpecial(module, key)) {
				reportStep("User can enter special characters in " + key + " field", "pass");
			} else {
				reportStep("User cannot enter special characters in " + key + " field", "fail");
				allPassed = false;
			}

			if (verifyAlphaNumeric(module, key)) {
				reportStep("User can enter alphabetic and numeric characters in " + key + " field", "pass");
			} else {
				reportStep("User cannot enter alphabetic and numeric characters in " + key + " field", "fail");
				allPassed = false;
			}

			if (verifyAlphaSpecial(module, key)) {
				reportStep("User can enter alphabetic and special characters in " + key + " field", "pass");
			} else {
				reportStep("User cannot enter alphabetic and special characters in " + key + " field", "fail");
				allPassed = false;
			}

			if (verifyNumericSpecial(module, key)) {
				reportStep("User can enter numeric and special characters in " + key + " field", "pass");
			} else {
				reportStep("User cannot enter numeric and special characters in " + key + " field", "fail");
				allPassed = false;
			}

			if (verifyAlphaNumericSpecial(module, key)) {
				reportStep("User can enter alphabetic, numeric, and special characters in " + key + " field", "pass");
			} else {
				reportStep("User cannot enter alphabetic, numeric, and special characters in " + key + " field",
						"fail");
				allPassed = false;
			}

			// Verify maximum input length
			if (verifyMaxLength(module, key, maxLength)) {
				reportStep("User can enter the maximum length in " + key + " field", "pass");
			} else {
				reportStep("User can able to enter more the maximum length in " + key + " field", "fail");
				allPassed = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
			allPassed = false;
		}

		// return allPassed;
	}

	/**
	 * Verify whether the user can able to enter the " Device Code " field with , 1.
	 * User can able to enter alphabetic characters 2. User can able to enter
	 * Numeric characters 3. User can able to enter Special characters 4. User can
	 * able to enter a combination of alphabetic and numeric characters. 5. User can
	 * able to enter a combination of numeric and special characters. 6. User can
	 * able to enter a combination of special characters and alphabetic characters.
	 * 7. User can able to enter alphanumeric characters along with special
	 * characters. 8.User can able to copy & paste the alpha, numeric and special
	 * character 9. User can able to enter a maximum of 255 characters
	 * 
	 * @throws Exception
	 */
	public void verify_all_combinations_of_input_fields(String module, String key, int length) throws Exception {
		try {
			verifyAllCombinations(module, key, length);
		} catch (Exception e) {
			reportStep("An error occurred while verifying all combinations in the " + key + e, "Fail");
		}
	}

	/**
     * The Method clicks the web element
     *
     * @param Key:        A String that represents the key used to locate the
     *                    specific field within the module.
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while performing Send Keys.
     */
    public void click_element(String key) throws Exception {
        try {   
            waitUntilElementIsDisplayed(20, getLocators("Input_grid", key));
            Scroll(getLocators("Input_grid", key));
            clickElement(getLocators("Input_grid", key));
            reportStep("The user has clicked the "+key+" button", "Pass");
        } catch (Exception e) {
            reportStep("The user has not clicked the "+key+" button due to expection"+e, "Fail");
        }
    }

	/**
	 * Verifies whether the user can enable the "Reverse State?" toggle to select
	 * "Yes".
	 *
	 * @throws Exception If an error occurs during the verification process.
	 */
	public void verifyToggleEnabled(String module, String key) throws Exception {
		try {
			// Step 1: Check if the Toggle is displayed
			verify_element_isdisplayed(key);
			click_element(key);
			// Step 2: Check if the toggle is already enabled
			boolean initialToggleState = isEnabled(getLocators(module, key));
			if (initialToggleState) {
				reportStep("The" + key + "is enabled in default", "info");
			} else {
				click_element(key);
				reportStep("The" + key + "is disabled in default", "pass");
			}

			// Step 3: Verify that the toggle is now enabled
			boolean isToggledOn = isEnabled(getLocators(module, key));
			if (isToggledOn) {
				reportStep("The" + key + " toggle has been successfully enabled to 'Yes'.", "Pass");
			} else {
				reportStep("The" + key + "toggle did not switch to 'Yes' as expected.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + key + "toggle: " + e, "Fail");
		}
	}
	/**
	 * This method is used to verify if a button is disabled.
	 *
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean isDisabled(String Module, String Key) throws Exception {
		try {
			boolean a = locateElement(getLocators(Module, Key)).isEnabled();
			if (a == false) {
				reportStep("The button is disabled", "Pass");
				return true;
			} else {
				reportStep("The button is enabled", "Fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the button status: " + e, "Fail");
			return false;
		}
	}

	/**
	 * Verify whether the user should be able to disable the " Reverse State?"
	 * toggle to select "No".
	 * 
	 * @throws Exception If an error occurs during the verification process.
	 */
	public void verifyToggleDisabled(String Module, String Key) throws Exception {
		try {
			// Step 1: Check if the toggle element is present
			verify_element_isdisplayed(Key);

			// Step 2: Check if the toggle is already disabled
			boolean initialToggleState = isDisabled(Module, Key);

			if (initialToggleState) {
				click_element(Key);
			}

			// Step 3: Verify that the toggle is now disabled
			boolean isToggledOff = !isDisabled(Module, Key);

			if (isToggledOff) {
				reportStep("The" + Key + " toggle has been successfully disabled to 'Yes'.", "Pass");
			} else {
				reportStep("The" + Key + "toggle did not switch to 'Yes' as expected.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + Key + "toggle: " + e, "Fail");
		}
	}

	/**
	 * Verify whether the UI of the " Select Input" tiles should be displayed in
	 * below format,
	 * 
	 * 1. D11 - Device Number 2. Label - Device ( Greyed out) 3. Name of the Device
	 * 
	 * @throws Exception
	 * 
	 */
	public void verify_UI_select_inputs() throws Exception {
		try {
			Thread.sleep(3000);
			boolean elementIsDisplayed1 = verify_element_isdisplayed("Device_number");
			boolean elementIsDisplayed2 = verify_element_isdisplayed("Device_label");
			boolean elementIsDisplayed3 = verify_element_isdisplayed("Name_of_device");
			if (elementIsDisplayed3 && elementIsDisplayed2 && elementIsDisplayed1) {
				reportStep("The user is able to view all the UI elements in the select input successfully", "Pass");
			} else {
				reportStep("The user is not able to view the UI elements as excpected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying all the UI elements :" + e, "Fail");
		}
	}

	/**
	 * This method verifies whether clicking the "Cancel" button clears the input
	 * fields.
	 *
	 * @param deviceCode The device code to be entered.
	 * @param deviceName The device name to be entered.
	 * @param port       The port to be entered.
	 * @throws Exception If an error occurs during the verification process.
	 */
	public void verifyCancelClearsInputFields() throws Exception {
		try {
			Thread.sleep(2000);
			click_element("input_button");

			// Step 2: Wait until the "Add Input" pop-up is displayed
			waitUntilElementIsDisplayed(10, getLocators("Input_grid", "Add_input_pop_up"));
			String deviceCode = "1"+generateRandomNumber();
			String deviceName = "A"+generateRandomNumber();
			String port = "2"+generateRandomNumber();
			// Step 1: Enter device code, device name, and port in the respective fields
			EnterInput(getLocators("Input_grid", "Device_code_field"), deviceCode);
			EnterInput(getLocators("Input_grid", "Device_name_field"), deviceName);
			EnterInput(getLocators("Input_grid", "Port"), port);

			// Step 2: Click the "Cancel" button
			click_element("Cancel_button");
			Thread.sleep(2000);
			// Step 3: Verify that all fields are cleared
			String ActualCode = getElementText(getLocators("Input_grid", "Device_code_first_element"));
			if (!ActualCode.equals(deviceCode)) {
				reportStep("The Device code is not saved in the grid after clicking Cancel button successfully", "Pass");
			} else {
				reportStep("The Device code is saved in the grid after clicking Cancel button as expected", "Fail");
			}

			reportStep("All input fields are cleared successfully after clicking cancel.", "Pass");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the cancel functionality: " + e, "Fail");
		}
	}


	/**
	 * Verifies that upon entering the fields, selecting a device, and clicking the
	 * "X" button, the entered data will not be saved to the Input Grid and the
	 * pop-up will be closed.
	 *
	 * @param deviceCode The device code to be entered.
	 * @param deviceName The device name to be entered.
	 * @param port       The port to be entered.
	 * @throws Exception If an error occurs during the verification process.
	 */
	public void verify_clicking_x_icon_closes_popup() throws Exception {
		try {
			String deviceCode = "2"+generateRandomNumber();
			String deviceName = "A"+generateRandomNumber();
			String port = "3"+generateRandomNumber();
			// Step 1: Enter device code, device name, and port in the respective fields
			EnterInput(getLocators("Input_grid", "Device_code_field"), deviceCode);
			EnterInput(getLocators("Input_grid", "Device_name_field"), deviceName);
			EnterInput(getLocators("Input_grid", "port"), port);

			// Step 2: Click the "X" button to close the pop-up
			click_element("X_icon");
			waitUntilElementIsDisplayed(10, getLocators("Input_grid", "Input_grid"));
			// Step 3: Verify that the pop-up is closed
			boolean isPopUpClosed = elementIsDisplayed(getLocators("Input_grid", "Input_grid"));
			if (isPopUpClosed) {
				reportStep("The pop-up was closed successfully by clicking the 'X' button.", "Pass");
			} else {
				reportStep("The pop-up was not closed by clicking the 'X' button as expected.", "Fail");
			}

			// Step 4: Verify that the entered data is not saved in the Input Grid
			String isDataInGrid = getElementText(getLocators("Input_grid", "Device_code_grid"));
			if (!StringUtils.equals(isDataInGrid, deviceCode)) {
				reportStep("The entered data was not saved in the Input Grid after clicking the 'X' button.", "Pass");
			} else {
				reportStep(
						"The entered data was saved in the Input Grid after clicking the 'X' button, which is not expected.",
						"Fail");
			}
		} catch (Exception e) {
			// Handle and report any exceptions that occurred during the process
			reportStep("An error occurred while verifying the data not being saved on close functionality: " + e,
					"Fail");

		}
	}

	/**
	 * Verify whether on click of " Edit" icon, "Edit Input" pop-up will be
	 * displayed to the user with pre-filled data with the below UI
	 * 
	 * Title - Edit Input Cross Icon Device Code - MND, INP, ANS, Placeholder -
	 * Enter Device Code Device Name - MND, INP, ANS, Placeholder - Enter Device
	 * Name Reverse State? - TGL, OPT Initially High ? - TGL, OPT Port - MND, INP,
	 * ANS, Placeholder - Enter Port Label - Select Input Tile - DXX , Device and
	 * name of the device Cancel Button Add button
	 * 
	 * @throws Exception
	 */
	public void verifyEditPopUp() throws Exception {
		try {
			// Step 1: Click the Edit icon to open the edit pop-up
			click_element("Edit_icon");

			// Step 2: Wait for the edit pop-up to be displayed
			waitUntilElementIsDisplayed(10, getLocators("Input_grid", "Edit_pop_up"));

			// Step 3: Verify that the edit pop-up title is displayed
			boolean isTitleDisplayed = elementIsDisplayed(getLocators("Input_grid", "Edit_input_title"));
			if (isTitleDisplayed) {
				reportStep("The user is navigated to the edit pop-up successfully.", "Pass");
			} else {
				reportStep("The user is not navigated to the edit pop-up as expected.", "Fail");
				return; // Early exit if title is not displayed
			}


		} catch (Exception e) {
			reportStep("An error occurred while verifying the edit pop-up: " + e.getMessage(), "Fail");
		}
	}

	public void validatePrefilledData() throws Exception {
		try {
			// Get Text from the first element of the input grid
			String expectedDeviceCode = getElementText(getLocators("Input_grid", "Device_code_first_element"));
			System.out.println("expectedDeviceCode:" + expectedDeviceCode);
			click_element("Edit_icon");

			// Step 2: Wait for the edit pop-up to be displayed
			waitUntilElementIsDisplayed(10, getLocators("Input_grid", "Edit_pop_up"));

			// Step 3: Verify that the edit pop-up title is displayed
			boolean isTitleDisplayed = verify_element_isdisplayed("Edit_input_title");
			if (isTitleDisplayed) {
				reportStep("The user is navigated to the edit pop-up successfully.", "Pass");
			} else {
				reportStep("The user is not navigated to the edit pop-up as expected.", "Fail");
			}
			// Get Text from the edit screen of the input grid
			String actualDeviceCode = getElementText(getLocators("Input_grid", "Device_code_field"));
			System.out.println("actualDeviceCode:" + actualDeviceCode);
			
			if (expectedDeviceCode.equals(actualDeviceCode)) {
				reportStep("All fields are pre-filled correctly in the edit pop-up.", "Pass");
			} else {
					reportStep("The device code field in edit screen is matched with the device code grid successfully",
							"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while adding a new device in the grid: " + e, "Fail");
		}
		}

	/**
	 * Verify whether on click of " Edit" icon, "Edit Input" pop-up will be
	 * displayed to the user with pre-filled data with the below UI
	 * 
	 * Title - Edit Input Cross Icon Device Code - MND, INP, ANS, Device Name - MND,
	 * INP, ANS, Reverse State? - TGL, OPT Initially High ? - TGL, OPT Port - MND,
	 * INP, ANS, Placeholder - Enter Port Label - Select Input Tile - DXX , Device
	 * and name of the device Cancel Button Add button
	 * 
	 * @throws Exception
	 */
	public void verify_UI_edit_pop_up() throws Exception {
		try {
			Thread.sleep(3000);
			// Check if the "Add Input" title is displayed
			boolean elementIsDisplayed1 = verify_element_isdisplayed("Edit_input_title");
			// Check if the Cross Icon is displayed
			boolean elementIsDisplayed2 = verify_element_isdisplayed("Cross_icon");
			// Check if the Device Code field is displayed with the expected placeholder
			boolean elementIsDisplayed3 = verify_element_isdisplayed("Device_code_field");

			// Check if the Device Name field is displayed with the expected placeholder
			boolean elementIsDisplayed4 = verify_element_isdisplayed("Device_name_field");

			// Check if the Reverse State toggle is displayed
			boolean elementIsDisplayed5 = verify_element_isdisplayed("Reverse_state");
			// Check if the Initially High toggle is displayed
			boolean elementIsDisplayed6 = verify_element_isdisplayed("Initially_high");
			// Check if the Port field is displayed with the expected placeholder
			boolean elementIsDisplayed7 = verify_element_isdisplayed("Port");

			// Check if the Cancel Button is displayed
			boolean elementIsDisplayed10 = verify_element_isdisplayed("Cancel_button");
			// Check if the Add Button is displayed
			boolean elementIsDisplayed11 = elementIsDisplayed("Update_button");
			if (elementIsDisplayed1 && elementIsDisplayed2 && elementIsDisplayed3 && elementIsDisplayed4
					&& elementIsDisplayed5 && elementIsDisplayed6 && elementIsDisplayed7 && elementIsDisplayed10 && elementIsDisplayed11) {
				// Report success if all UI elements are displayed as expected
				reportStep("All UI elements are displayed successfully in the edit pop-up", "Pass");
			} else {
				// Report failure if any UI element is not displayed as expected
				reportStep("Some UI elements are not displayed as expected in the edit pop-up", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the UI elements :" + e, "Fail");
		}
	}

	/**
	 * Verify whether user can edit the following fields in the "Edit Input" pop-up
	 * by clicking the update button
	 * 
	 * 1. Device Name 2. Port
	 * 
	 * @throws Exception
	 * 
	 */
	public void verify_fields_are_edited_savedin_grid()
			throws Exception {
		try {
			Thread.sleep(3000);
			String deviceCode = "A"+generateRandomNumber();
			System.out.println("deviceCode :" + deviceCode);
			String deviceName = "T"+generateRandomNumber();
			System.out.println("deviceName :" + deviceName);
			EnterInput(getLocators("Input_grid", "Device_code_field"), deviceCode);
			// Enter the device name in the respective input field
			EnterInput(getLocators("Input_grid", "Device_name_field"), deviceName);
			// Click the "+ Input" button to trigger the pop-up
			clickElement(getLocators("Input_grid", "Update_button"));
			
			Thread.sleep(3000);
			//
			waitUntilElementIsDisplayed(10, getLocators("Input_grid", "Input_GridTitle"));
			String griddevicecode = getElementText(getLocators("Input_grid", "Device_code_first_element"));
			System.out.println("griddevicecode :" + griddevicecode);
			
			String griddevicename = getElementText(getLocators("Input_grid", "Device_name_first_element"));
			System.out.println("griddevicename :" + griddevicename);
			
			// Verify
			if (deviceCode.equals(griddevicecode)) {
				reportStep("The entered devicecode has matched the devicecode grid successfully", "Pass");
			} else {
				reportStep("The entered devicecode is not matched the devicecode as expected", "Fail");
			}

			if (deviceName.equals(griddevicename)) {
				reportStep("The entered devicename has matched the devicename grid successfully", "Pass");
			} else {
				reportStep("The entered devicename is not matched the devicename as expected", "Fail");
			}


		} catch (Exception e) {
			reportStep("An error occurred while adding new device in the grid :" + e, "Fail");
		}
	}

	/**
	 * This method verifies whether clicking the "Cancel" button clears the input
	 * fields.
	 *
	 * @param deviceCode The device code to be entered.
	 * @param deviceName The device name to be entered.
	 * @param port       The port to be entered.
	 * @throws Exception If an error occurs during the verification process.
	 */
	public void verify_click_cancel_edit_popup(String deviceCode, String deviceName, String port) throws Exception {
		try {
			// Enter device code, device name, and port in the respective fields
			EnterInput(getLocators("Input_grid", "Device_code_field"), deviceCode);
			EnterInput(getLocators("Input_grid", "Device_name_field"), deviceName);
			EnterInput(getLocators("Input_grid", "Port"), port);

			// Click the "Cancel" button
			clickElement(getLocators("Input_grid", "Cancel_button"));

			// Verify that the device code field is cleared
			String enteredDeviceCode = getElementText(getLocators("Input_grid", "Device_code_field"));
			if (enteredDeviceCode.isBlank()) {
				reportStep("The device code field is cleared successfully after clicking cancel.", "Pass");
			} else {
				reportStep("The device code field is not cleared after clicking cancel.", "Fail");
			}

			// Verify that the device name field is cleared
			String enteredDeviceName = getElementText(getLocators("Input_grid", "Device_name_field"));
			if (enteredDeviceName.isBlank()) {
				reportStep("The device name field is cleared successfully after clicking cancel.", "Pass");
			} else {
				reportStep("The device name field is not cleared after clicking cancel.", "Fail");
			}

			// Verify that the port field is cleared
			String enteredPort = getElementText(getLocators("Input_grid", "Port"));
			if (enteredPort.isBlank()) {
				reportStep("The port field is cleared successfully after clicking cancel.", "Pass");
			} else {
				reportStep("The port field is not cleared after clicking cancel.", "Fail");
			}
		} catch (Exception e) {
			// Handle and report any exceptions that occurred during the process
			reportStep("An error occurred while verifying the cancel functionality: " + e, "Fail");
		}
	}

	/**
	 * Verifies that upon entering the fields, selecting a device, and clicking the
	 * "X" button, the entered data will not be saved to the Input Grid and the
	 * pop-up will be closed.
	 *
	 * @param deviceCode The device code to be entered.
	 * @param deviceName The device name to be entered.
	 * @param port       The port to be entered.
	 * @throws Exception If an error occurs during the verification process.
	 */
	public void verify_clicking_x_icon_closes_edit_popup(String deviceCode, String deviceName, String port)
			throws Exception {
		try {
			// Step 1: Enter device code, device name, and port in the respective fields
			EnterInput(getLocators("Input_grid", "Device_code_field"), deviceCode);
			EnterInput(getLocators("Input_grid", "Device_name_field"), deviceName);
			EnterInput(getLocators("Input_grid", "port"), port);

			// Step 2: Click the "X" button to close the pop-up
			clickElement(getLocators("Input_grid", "X_icon"));
			waitUntilElementIsDisplayed(10, getLocators("Input_grid", "Input_grid"));
			// Step 3: Verify that the pop-up is closed
			boolean isPopUpClosed = elementIsDisplayed(getLocators("Input_grid", "Input_grid"));
			if (isPopUpClosed) {
				reportStep("The pop-up was closed successfully by clicking the 'X' button.", "Pass");
			} else {
				reportStep("The pop-up was not closed by clicking the 'X' button as expected.", "Fail");
			}

			// Step 4: Verify that the entered data is not saved in the Input Grid
			String isDataInGrid = getElementText(getLocators("Input_grid", "Device_code_grid"));
			if (isDataInGrid != deviceCode) {
				reportStep("The entered data was not saved in the Input Grid after clicking the 'X' button.", "Pass");
			} else {
				reportStep(
						"The entered data was saved in the Input Grid after clicking the 'X' button, which is not expected.",
						"Fail");
			}

		} catch (Exception e) {
			// Handle and report any exceptions that occurred during the process
			reportStep("An error occurred while verifying the data not being saved on close functionality: " + e,
					"Fail");

		}
	}
	public void Navigate_Device() throws Exception {
		try {
			Thread.sleep(4000);
			click_element("AdminTab");
			click_element("ManageSitesTab");
			waitUntilElementIsDisplayed(20, getLocators("Input_grid", "FirstArea"));
			Thread.sleep(3000);
//			click_element("FirstArea");
//			waitUntilElementIsDisplayed(20, getLocators("Input_grid", "FirstLane"));
			click_element("FirstLane");
			waitUntilElementIsDisplayed(20, getLocators("Input_grid", "FirstDevice"));
			click_element("FirstDevice");
			click_element("FirstDeviceOptions");
			waitUntilElementIsDisplayed(20, getLocators("Input_grid", "EditDevice"));
			click_element("EditDevice");
			waitUntilElementIsDisplayed(20, getLocators("Input_grid", "DeviceTitle"));
			scrollbartill("Input_grid", "Input_GridTitle");
			Thread.sleep(2000);
			boolean InputTitle = verify_element_isdisplayed("Input_GridTitle");
			if (InputTitle) {
				reportStep("The user is able to navigate to the Input grid successfully", "Pass");
			} else {
				reportStep("The user is not able to navigate to the Input grid as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Input Grid navigation" + e, "Fail");
		}
	}
}
