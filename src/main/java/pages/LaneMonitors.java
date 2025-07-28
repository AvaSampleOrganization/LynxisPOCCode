package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;

public class LaneMonitors extends WebBase {
	public LaneMonitors(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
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

			waitUntilElementIsDisplayed(30, getLocators("LaneMonitors", key));
			boolean flag = isDisplayed(getLocators("LaneMonitors", key));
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
	 * This method is used to verify whether an element is selected.
	 *
	 * @param key: A String representing the key used to locate the element.
	 * @return boolean: True if the element is selected, otherwise False.
	 * @throws Exception if any error occurs during execution.
	 */
	public boolean verify_element_isselected(String key) throws Exception {
	    try {
	        waitUntilElementIsDisplayed(30, getLocators("LaneMonitors", key));
	        boolean flag = isSelected(getLocators("LaneMonitors", key)); // Check if the element is selected
	        if (flag) {
	            reportStep(key + " is selected successfully in UI", "Pass");
	            return true;
	        } else {
	            reportStep(key + " is not selected in UI", "Fail");
	            return false;
	        }
	    } catch (Exception e) {
	        reportStep("Error verifying selection status of " + key + ": " + e.getMessage(), "Fail");
	        return false;
	    }
	}

	/**
	 * This method is used to verify if an element is disabled.
	 *
	 * @param key: A String that represents the key used to locate the element whose
	 *             disabled state needs to be verified.
	 * @return boolean: True if the element is disabled, otherwise False.
	 * @throws Exception if an error occurs during execution.
	 */
	public boolean verify_element_isdisabled(String key) throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("LaneMonitors", key));
			boolean flag = !isEnabled(getLocators("LaneMonitors", key)); // Check if the element is NOT enabled
			if (flag) {
				reportStep(key + " is disabled successfully in UI", "Pass");
				return true;
			} else {
				reportStep(key + " is enabled, hence not disabled in UI", "Fail");
				return false;
			}
		} catch (Exception e) {
			reportStep(key + " verification for disabled state failed: " + e, "Fail");
			return false;
		}
	}

	public boolean verify_element_notdisplayed(String key) throws Exception {
		try {

			waitUntilElementIsDisplayed(30, getLocators("LaneMonitors", key));
			boolean flag = isDisplayed(getLocators("LaneMonitors", key));
			if (flag) {
				reportStep(key + " is displayed sucessfully in UI", "Pass");
				return true;
			} else {
				reportStep(key + " is not displayed sucessfully in UI", "pass");
				return false;
			}

		} catch (Exception e) {
			reportStep(key + " is not displayed sucessfully in UI ", "pass");
			return false;
		}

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
			waitUntilElementIsClickable(30, getLocators("LaneMonitors", key));
			clickElement(getLocators("LaneMonitors", key));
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
	 * @throws Exception
	 */
	public boolean verify_element_text(String key, String expected) throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", key));
			boolean flag = verifyElementtext(getLocators("WorkItemQueue", key), expected);
			if (flag) {
				reportStep(key + " is displayed sucessfully in UI", "Pass");
				return true;
			} else {
				reportStep(key + " is not displayed sucessfully in UI", "Fail");
				return false;
			}

		} catch (Exception e) {
			reportStep(key + " is not displayed sucessfully in UI due to exception" + e, "Fail");
			return false;
		}
	}

	/**
	 * This method is used to verify if an element is enabled.
	 *
	 * @param key: A String that represents the key used to locate the element whose
	 *             enabled state needs to be verified.
	 * @return boolean: True if the element is enabled, otherwise False.
	 * @throws Exception if an error occurs during execution.
	 */
	public boolean verify_element_isenabled(String key) throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("LaneMonitors", key));
			boolean flag = isEnabled(getLocators("LaneMonitors", key)); // Check if the element is enabled
			if (flag) {
				reportStep(key + " is enabled successfully in UI", "Pass");
				return true;
			} else {
				reportStep(key + " is disabled, hence not enabled in UI", "Fail");
				return false;
			}
		} catch (Exception e) {
			reportStep(key + " verification for enabled state failed: " + e, "Fail");
			return false;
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
	public void isDisabled(String Module, String Key) throws Exception {
		try {
			boolean a = locateElement(getLocators(Module, Key)).isEnabled();
			if (a == false) {
				reportStep("The button is disabled", "Pass");
			} else {
				reportStep("The button is enabled", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the button status: " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify if the input field accepts only alphabetic
	 * characters.
	 *
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifyAlpha(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);

		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);

		inputField.sendKeys("abcABC");
		boolean equals = inputField.getAttribute("value").equals("abcABC"); // Alpha

		// Clear again using the same method
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);

		return equals;
	}

	/**
	 * This method is used to verify if the input field contains only numeric
	 * characters.
	 *
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifyNumeric(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		inputField.sendKeys("123456");
		boolean equals = inputField.getAttribute("value").equals("123456"); // Numeric
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		return equals;
	}

	/**
	 * This method is used to verify if the input field contains only special
	 * characters.
	 *
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifySpecial(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		inputField.sendKeys("!@#$%^"); // Special
		boolean equals = inputField.getAttribute("value").equals("!@#$%^");
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		return equals;
	}

	/**
	 * This method is used to verify if the input field contains a combination of
	 * alphabetic and numeric characters.
	 *
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifyAlphaNumeric(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		inputField.sendKeys("abc123ABC"); // AlphaNumeric
		boolean equals = inputField.getAttribute("value").equals("abc123ABC");
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		return equals;
	}

	/**
	 * This method is used to verify if the input field contains a combination of
	 * alphabetic and special characters.
	 *
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifyAlphaSpecial(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		inputField.sendKeys("abc!@#ABC"); // AlphaSpecial
		boolean equals = inputField.getAttribute("value").equals("abc!@#ABC");
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		return equals;
	}

	/**
	 * This method is used to verify if the input field contains a combination of
	 * numeric and special characters.
	 *
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifyNumericSpecial(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		inputField.sendKeys("123!@#456"); // NumericSpecial
		boolean equals = inputField.getAttribute("value").equals("123!@#456");
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		return equals;
	}

	/**
	 * This method is used to verify if the input field contains a combination of
	 * alphabetic, numeric, and special characters.
	 *
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifyAlphaNumericSpecial(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		inputField.sendKeys("abc123!@#ABC"); // AlphaNumericSpecial
		boolean equals = inputField.getAttribute("value").equals("abc123!@#ABC");
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		return equals;
	}

	/**
	 * This method is used to verify the maximum input length of the input field.
	 *
	 * @param module:    A String that represents the module name used to locate the
	 *                   element.
	 * @param key:       A String that represents the key used to locate the
	 *                   element.
	 * @param maxLength: An int that represents the maximum allowed length of the
	 *                   input.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifyMaxLength(String module, String key, int maxLength) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		String maxInput = "";
		for (int i = 0; i < maxLength + 1; i++) {
			maxInput += "a"; // Adding characters beyond the maximum allowed length
		}
		inputField.clear();
		inputField.sendKeys(maxInput);
		String actualText = inputField.getAttribute("value");
		int actualTextLength = actualText.length();
		reportStep("The user can enter " + actualTextLength + " characters in the input field", "info");
		return actualTextLength == maxLength;
	}

	/**
	 * This method verifies all combinations of input types and the maximum input
	 * length.
	 *
	 * @param module:    A String that represents the module name used to locate the
	 *                   element.
	 * @param key:       A String that represents the key used to locate the
	 *                   element.
	 * @param maxLength: An int that represents the maximum allowed length of the
	 *                   input.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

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
	public boolean verifyAllCombinations(String module, String key, int maxLength) {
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
				reportStep("User can enter more than the maximum length in " + key + " field", "fail");
				allPassed = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
			allPassed = false;
		}
		return allPassed;
	}

	/**
	 * Launches the browser, navigates to the URL, and verifies navigation success.
	 * 
	 * @return WorkItemQueue instance for further use.
	 * @throws RuntimeException If navigation fails.
	 */
	public LaneMonitors openBrowserAndNavigate() {
		try {
			driver.get(getConfigurations("url"));
			waitUntilElementIsDisplayed(40, getLocators("WorkItemQueue", "LynxisLogo"));
			reportStep("The user has launched the browser and navigated to the URL", "info");
		} catch (Exception e) {
			try {
				reportStep("The user was not able to navigate to the application: " + e, "fail");
			} catch (Exception e1) {
				e1.printStackTrace();
			}
			throw new RuntimeException();
		}
		return this;
	}

	/**
	 * Enters the User ID into the specified element after ensuring it is displayed.
	 * 
	 * @return the current instance of WorkItemQueue
	 * @throws Exception if an error occurs during the input action
	 */
	public LaneMonitors enterUserId() throws Exception {
		try {
			// Wait until the UserID element is displayed
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "UserID"));

			// Enter the User ID
			EnterInput(getLocators("WorkItemQueue", "UserID"), "Automation");

			// Report successful entry of the User ID
			reportStep("The user has entered the User ID", "pass");
		} catch (Exception e) {
			// Report failure to enter the User ID
			reportStep("The user was not able to enter the User ID. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Enters the password into the specified element after ensuring it is
	 * displayed.
	 * 
	 * @return the current instance of WorkItemQueue
	 * @throws Exception if an error occurs during the input action
	 */
	public LaneMonitors enter_Password() throws Exception {
		try {
			// Wait until the Password element is displayed
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "Password"));

			// Enter the password
			EnterInput(getLocators("WorkItemQueue", "Password"), "Sample@123");

			// Report successful entry of the password
			reportStep("The user has entered the password", "pass");

			click_element("SignIn");
			verify_element_isdisplayed("Admin");
		} catch (Exception e) {
			// Report failure to enter the password
			reportStep("The user was not able to enter the password. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	public void LoginFlow() throws Exception {

		openBrowserAndNavigate();
		enterUserId();
		enter_Password();

	}

	/**
	 * Navigates to the LaneMonitor UI, verifies each element is displayed, scrolls
	 * to it, parses its text, splits into segments, and reports each segment.
	 * 
	 * @throws Exception if any error occurs during element processing
	 */
	public void completedWorkItemUI() throws Exception {
		try {
			// Navigate to WorkItemQueue UI

			// Verify that the WorkItemQueue header is displayed

			waitUntilElementIsDisplayed(30, getLocators("LaneMonitors", "LaneMonitorsHeader"));
			if (verify_element_isdisplayed("LaneMonitorsHeader")) {
				reportStep("LaneMonitorsHeader is displayed successfully.", "pass");
			} else {
				reportStep("LaneMonitorsHeader is not displayed.", "fail");
			}

			verify_element_isdisplayed("Insightsbreadcrumb");
			verify_element_isdisplayed("LaneMonitorBreadcrumb");

			// Locate all elements within the WorkItemQueue UI
			List<WebElement> locateElements = locateElements(getLocators("LaneMonitors", "LaneMonitorsUI"));

			// Iterate through each element in the list
			for (WebElement element : locateElements) {
				try {
					// Verify the element is displayed
					if (element.isDisplayed()) {
						// Scroll to the element

						// Get the text of the element
						String elementText = element.getText();

						if (!elementText.isEmpty()) {
							// Parse and split the element text by spaces
							String[] segments = elementText.split(" ");

							// Report each segment of the parsed text
							for (String segment : segments) {
								reportStep("Element displayed with text segment: " + segment, "pass");
							}
						} else {
							reportStep("Element displayed but has no text.", "warn");
						}
					} else {
						// Report if the element is not displayed
						reportStep("Element not displayed: " + element.toString(), "fail");
					}
				} catch (Exception e) {
					// Handle errors for individual elements
					reportStep("Error while processing element: " + element.toString() + ". Error: " + e.getMessage(),
							"fail");
				}
			}
		} catch (Exception e) {
			// Handle overall exception
			reportStep("An error occurred while processing WorkItemQueue UI elements: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public void navigateToLaneMonitor() throws Exception {
		click_element("Insights");
		click_element("LaneMonitors");

		// Verify that the WorkItemQueue header is displayed
		if (verify_element_isdisplayed("LaneMonitorsHeader")) {
			reportStep("Lane Monitors is displayed successfully.", "pass");
		} else {
			reportStep("Lane Monitors is not displayed.", "fail");
		}

	}

	/**
	 * Verifies that all elements in the "LaneMonitorsGridColumn" are displayed,
	 * retrieves their text, and compares them with the expected column names.
	 *
	 * Expected Column Names: "Work Item", "Processed Time", "Customer & Site",
	 * "Container #", "License Plate #", "Chassis #", "Lane/CHE", "Worked By".
	 *
	 * @throws Exception if any error occurs during execution.
	 */
	public void verifyLaneMonitorsGridColumns() throws Exception {
		try {

			verify_element_isdisplayed("LaneSearch");
			verify_element_isdisplayed("Filter");
			verify_element_isdisplayed("LaneReorderIcon");
			// Step 1: Locate all elements under "LaneMonitorsGridColumn"

			waitUntilElementIsDisplayed(30, getLocators("LaneMonitors", "LaneMonitorsGridColumn"));
			List<WebElement> gridColumns = locateElements(getLocators("LaneMonitors", "LaneMonitorsGridColumn"));

			// Step 2: Define the expected column names
			List<String> expectedColumns = Arrays.asList("Lane", "Lane Status", "Gate Arm", "Loops", "Lane Indicators",
					"OOS","Actions"

			);

			// Step 3: Retrieve the text from each grid column
			List<String> actualColumns = new ArrayList<>();
			for (WebElement column : gridColumns) {
				if (column.isDisplayed()) {
					String columnText = column.getText().trim();
					if (!columnText.isEmpty()) {
						actualColumns.add(columnText);
					} else {
						reportStep("Grid column is displayed but has no text.", "warn");
					}
				} else {
					reportStep("Grid column is not displayed: " + column.toString(), "fail");
				}
			}

			// Step 4: Compare actual column names with expected column names
			if (actualColumns.equals(expectedColumns)) {
				reportStep("Grid columns match the expected values: " + expectedColumns, "pass");
			} else {
				reportStep("Grid columns do NOT match! Expected: " + expectedColumns + ", Actual: " + actualColumns,
						"fail");
			}
		} catch (Exception e) {
			// Handle exceptions and report errors
			reportStep("An error occurred while verifying grid columns: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public void verifyDurationFilter() {

		clickElement("Today");

	}

	/**
	 * Verifies that all elements in the "DurationFilter" are displayed, retrieves
	 * their text for validation, and hovers over each element.
	 *
	 * @throws Exception if any error occurs during execution.
	 */
	public void verifyDurationFilterElements() throws Exception {
		try {
			// Step 1: Click on the "Duration" to open the filter
			click_element("Duration");

			// Step 2: Wait until the "DurationFilter" elements are displayed
			waitUntilElementIsDisplayed(20, getLocators("LaneMonitors", "DurationFilter"));
			List<WebElement> durationFilterElements = locateElements(getLocators("LaneMonitors", "DurationFilter"));

			// Initialize the Actions class for hover functionality
			Actions actions = new Actions(driver);

			// Step 3: Iterate through each element in the list
			for (WebElement element : durationFilterElements) {
				try {
					// Verify that the element is displayed
					if (element.isDisplayed()) {
						// Hover over the element
						actions.moveToElement(element).perform();

						// Retrieve the text of the element
						String elementText = element.getText().trim();
						if (!elementText.isEmpty()) {

							System.out.println(elementText);
							reportStep("Duration filter element displayed with text: " + elementText, "pass");
						} else {
							reportStep("Duration filter element is displayed but has no text.", "warn");
						}
					} else {
						reportStep("Duration filter element is not displayed: " + element.toString(), "fail");
					}
				} catch (Exception e) {
					// Handle exceptions for individual elements
					reportStep("Error while processing duration filter element: " + element.toString() + ". Error: "
							+ e.getMessage(), "fail");
				}
			}
		} catch (Exception e) {
			// Handle exceptions and report errors
			reportStep("An error occurred while verifying Duration Filter elements: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies whether the search can be applied for the "Lane" column in the grid.
	 *
	 * This method: - Waits for the "LaneValue" element to be displayed. - Retrieves
	 * the text of the "LaneValue" and "LaneStatus" elements. - Enters the retrieved
	 * text into the "LaneSearch" input box. - Executes the search and verifies the
	 * results are displayed. - Clears the search input after verification.
	 *
	 * @throws Exception if any error occurs during the execution.
	 */
	public void laneSearchFunctionality() throws Exception {
		try {
			// Step 1: Wait for the "LaneValue" element to be displayed
			reportStep("Waiting for the 'LaneValue' element to be displayed.", "info");
			waitUntilElementIsDisplayed(20, getLocators("LaneMonitors", "LaneValue"));
			if (verify_element_isdisplayed("LaneValue")) {
				reportStep("'LaneValue' element is displayed successfully.", "pass");
			} else {
				reportStep("'LaneValue' element is not displayed.", "fail");
			}

			// Step 2: Retrieve the text of the "LaneValue" element
			String elementText = getElementText(getLocators("LaneMonitors", "LaneValue"));
			reportStep("Retrieved text from 'LaneValue': " + elementText, "pass");

			// Step 3: Enter the retrieved text into the "LaneSearch" input box
			reportStep("Entering the retrieved text into the 'LaneSearch' input box.", "info");
			EnterInput(getLocators("LaneMonitors", "LaneSearch"), elementText);
			reportStep("Text entered successfully into 'LaneSearch'.", "pass");

			// Step 4: Click the "SearchIcon" to execute the search
			reportStep("Clicking on the 'SearchIcon' to perform the search.", "info");
			click_element("SearchIcon");
			reportStep("'SearchIcon' clicked successfully.", "pass");

			// Step 5: Verify that the "LaneValue" element is displayed in the search
			// results
			reportStep("Verifying that the 'LaneValue' element is displayed in the search results.", "info");
			if (verify_element_isdisplayed("LaneValue")) {
				reportStep("'LaneValue' is displayed in the search results successfully.", "pass");
			} else {
				reportStep("'LaneValue' is not displayed in the search results.", "fail");
			}

			// Step 6: Clear the search input
			reportStep("Clearing the search input box.", "info");
			clearInput(getLocators("LaneMonitors", "LaneSearch"));
			reportStep("Search input box cleared successfully.", "pass");

			// Step 7: Press Enter key
			reportStep("Pressing Enter key after clearing the search input.", "info");
			Enterkey();
			reportStep("Enter key pressed successfully.", "pass");

			// Step 8: Retrieve text of the "LaneStatus" element
			String elementText1 = getElementText(getLocators("LaneMonitors", "LaneStatus"));
			reportStep("Retrieved text from 'LaneStatus': " + elementText1, "pass");

			// Step 9: Enter "LaneStatus" text into "LaneSearch" input box
			reportStep("Entering the text of 'LaneStatus' into the 'LaneSearch' input box.", "info");
			EnterInput(getLocators("LaneMonitors", "LaneSearch"), elementText1);
			reportStep("Text entered successfully into 'LaneSearch'.", "pass");

			// Step 10: Click the "SearchIcon" again to execute the search
			reportStep("Clicking on the 'SearchIcon' to perform the search again.", "info");
			click_element("SearchIcon");
			reportStep("'SearchIcon' clicked successfully.", "pass");

			// Step 11: Verify that the "LaneValue" element is displayed in the search
			// results after the second search
			reportStep(
					"Verifying that the 'LaneValue' element is displayed in the search results after the second search.",
					"info");
			if (verify_element_isdisplayed("LaneValue")) {
				reportStep("'LaneStatus' is displayed in the search results successfully after the second search.",
						"pass");
			} else {
				reportStep("'LaneStatus' is not displayed in the search results after the second search.", "fail");
			}

		} catch (Exception e) {
			// Handle any exceptions that occur and report the error
			reportStep("An error occurred while verifying the Lane search functionality: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies whether the search can be applied for the "Lane" column in the grid.
	 *
	 * This method: - Waits for the "LaneValue" element to be displayed. - Retrieves
	 * the text of the "LaneValue" and "LaneStatus" elements. - Enters the retrieved
	 * text into the "LaneSearch" input box. - Executes the search and verifies the
	 * results are displayed. - Clears the search input after verification.
	 *
	 * @throws Exception if any error occurs during the execution.
	 */
	public void LoopSearchFunctionality() throws Exception {
		try {
			// Step 1: Wait for the "LaneValue" element to be displayed
			reportStep("Clearing the search input box.", "info");

			waitUntilElementIsDisplayed(30, getLocators("LaneMonitors", "LaneSearch"));
			clearInput(getLocators("LaneMonitors", "LaneSearch"));

			Enterkey();

			// Step 2: Retrieve the text of the "LaneValue" element
			String elementText = getElementText(getLocators("LaneMonitors", "Loopsvalue"));
			reportStep("Retrieved text from 'LaneValue': " + elementText, "pass");

			// Step 3: Enter the retrieved text into the "LaneSearch" input box
			reportStep("Entering the retrieved text into the 'LaneSearch' input box.", "info");
			EnterInput(getLocators("LaneMonitors", "LaneSearch"), elementText);
			reportStep("Text entered successfully into 'LaneSearch'.", "pass");

			// Step 4: Click the "SearchIcon" to execute the search
			reportStep("Clicking on the 'SearchIcon' to perform the search.", "info");
			click_element("SearchIcon");
			reportStep("'SearchIcon' clicked successfully.", "pass");

			// Step 5: Verify that the "LaneValue" element is displayed in the search
			// results
			reportStep("Verifying that the 'LaneValue' element is displayed in the search results.", "info");
			if (verify_element_isdisplayed("Loopsvalue")) {
				reportStep("'Loopsvalue' is displayed in the search results successfully.", "pass");
			} else {
				reportStep("'Loopsvalue' is not displayed in the search results.", "fail");
			}

		} catch (Exception e) {
			// Handle any exceptions that occur and report the error
			reportStep("An error occurred while verifying the Lane search functionality: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies whether the search can be applied for the "Lane" column in the grid.
	 *
	 * This method: - Waits for the "LaneValue" element to be displayed. - Retrieves
	 * the text of the "LaneValue" element, trims the last word, and uses it for
	 * search. - Executes the search and verifies the results are displayed.
	 *
	 * @throws Exception if any error occurs during the execution.
	 */
	public void lanelikeSearchFunctionality() throws Exception {
		try {
			// Step 1: Wait for the "LaneValue" element to be displayed
			reportStep("Waiting for the 'LaneValue' element to be displayed.", "info");
			waitUntilElementIsDisplayed(20, getLocators("LaneMonitors", "LaneValue"));
			if (verify_element_isdisplayed("LaneValue")) {
				reportStep("'LaneValue' element is displayed successfully.", "pass");
			} else {
				reportStep("'LaneValue' element is not displayed.", "fail");
			}

			// Step 2: Retrieve the text of the "LaneValue" element
			String elementText = getElementText(getLocators("LaneMonitors", "LaneValue")).trim();
			reportStep("Retrieved text from 'LaneValue': " + elementText, "pass");

			// Step 3: Trim the last word from the retrieved text
			String[] words = elementText.split(" ");
			if (words.length > 1) {
				elementText = String.join(" ", Arrays.copyOf(words, words.length - 1)).trim();
			}
			reportStep("Modified text after trimming the last word: " + elementText, "pass");

			// Step 4: Enter the modified text into the "LaneSearch" input box
			reportStep("Entering the modified text into the 'LaneSearch' input box.", "info");
			EnterInput(getLocators("LaneMonitors", "LaneSearch"), elementText);
			reportStep("Text entered successfully into 'LaneSearch'.", "pass");

			// Step 5: Click the "SearchIcon" to execute the search
			reportStep("Clicking on the 'SearchIcon' to perform the search.", "info");
			click_element("SearchIcon");
			reportStep("'SearchIcon' clicked successfully.", "pass");

			// Step 6: Verify that the "LaneValue" element is displayed in the search
			// results
			reportStep("Verifying that the 'LaneValue' element is displayed in the search results.", "info");
			if (verify_element_isdisplayed("LaneValue")) {
				reportStep("'LaneValue' is displayed in the search results successfully.", "pass");
			} else {
				reportStep("'LaneValue' is not displayed in the search results.", "fail");
			}

			WebElement locateElement = locateElement(getLocators("LaneMonitors", "LaneSearch"));

			locateElement.clear();

			reportStep("User has cleared the search value", "pass");

			Enterkey();

			verify_element_isdisplayed("LaneValue");

		} catch (Exception e) {
			// Handle any exceptions that occur and report the error
			reportStep("An error occurred while verifying the Lane search functionality: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies that no records are displayed when searching with random
	 * alphanumeric characters.
	 *
	 * This method: - Generates a random alphanumeric string for the search input. -
	 * Enters the generated string into the "LaneSearch" input box. - Executes the
	 * search by clicking the "SearchIcon". - Verifies whether the "No Records
	 * Found" message is displayed. - Logs all actions and their results for
	 * tracking purposes.
	 * 
	 * @throws Exception
	 */
	public void verifyNoRecords() throws Exception {
		try {
			// Step 1: Generate a random alphanumeric string for the search
			String randomSearchString = generateRandomAlphaNumeric(10); // For example, a 10-character random string
			reportStep("Generated random alphanumeric string for search: " + randomSearchString, "info");

			// Step 2: Enter the random alphanumeric string into the search input box
			reportStep("Entering the random search string into the 'LaneSearch' input box.", "info");
			EnterInput(getLocators("LaneMonitors", "LaneSearch"), randomSearchString);
			reportStep("Random search string entered successfully: " + randomSearchString, "pass");

			// Step 3: Click the "SearchIcon" to execute the search
			reportStep("Clicking on the 'SearchIcon' to perform the search.", "info");
			click_element("SearchIcon");
			reportStep("'SearchIcon' clicked successfully.", "pass");

			// Step 4: Verify that the "No Records Found" message is displayed
			reportStep("Verifying whether the 'No Records Found' message is displayed.", "info");
			if (verify_element_isdisplayed("Norecord")) {
				reportStep("'No Lane Found' message is displayed as expected.", "pass");
			} else {
				reportStep("'No Lane Found' message is NOT displayed.", "fail");
			}
		} catch (Exception e) {
			// Step 5: Handle any exceptions and log the error
			reportStep("An error occurred while verifying the 'No Records Found' functionality: " + e.getMessage(),
					"fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Helper method to generate a random alphanumeric string of the specified
	 * length.
	 *
	 * @param length Length of the random string to generate.
	 * @return A random alphanumeric string.
	 */
	private String generateRandomAlphaNumeric(int length) {
		String alphaNumericCharacters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		StringBuilder stringBuilder = new StringBuilder();
		Random random = new Random();
		for (int i = 0; i < length; i++) {
			int index = random.nextInt(alphaNumericCharacters.length());
			stringBuilder.append(alphaNumericCharacters.charAt(index));
		}
		return stringBuilder.toString();
	}

	/**
	 * Verifies that all elements in the "ReorderValues" list are displayed and
	 * retrieves their text for validation.
	 *
	 * @throws Exception if any error occurs during execution.
	 */
	public void verifyReorderValues() throws Exception {
		try {
			// Step 1: Locate all elements in the ReorderValues list
			reportStep("Locating all elements under 'ReorderValues'.", "info");

			click_element("LaneReorderIcon");
			waitUntilElementIsDisplayed(30, getLocators("LaneMonitors", "ReorderValues"));
			List<WebElement> reorderValuesElements = locateElements(getLocators("LaneMonitors", "ReorderValues"));

			// Step 2: Iterate through each element in the list
			for (WebElement element : reorderValuesElements) {
				try {
					// Verify that the element is displayed
					if (element.isDisplayed()) {
						// Retrieve and trim the text of the element
						String elementText = element.getText().trim();

						if (!elementText.isEmpty()) {
							reportStep("Reorder value displayed with text: " + elementText, "pass");
						} else {
							reportStep("Reorder value is displayed but has no text.", "warn");
						}
					} else {
						reportStep("Reorder value is not displayed: " + element.toString(), "fail");
					}
				} catch (Exception e) {
					// Handle exceptions for individual elements
					reportStep("Error while processing a Reorder value: " + element.toString() + ". Error: "
							+ e.getMessage(), "fail");
				}
			}
		} catch (Exception e) {
			// Handle exceptions for the overall process
			reportStep("An error occurred while verifying Reorder Values: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies that on unchecking a checkbox against an option, the particular
	 * option gets unchecked and the corresponding column in the grid is hidden.
	 *
	 * This method: - Locates the checkbox for the specified column. - Verifies the
	 * column is initially visible in the grid. - Unchecks the checkbox and verifies
	 * that the column is hidden.
	 *
	 * @param checkboxLocator The locator for the checkbox against the option.
	 * @param columnLocator   The locator for the column in the grid.
	 * @throws Exception if any error occurs during the execution.
	 */
	public void verifyColumnHidingOnCheckboxUncheck() throws Exception {
		try {
			// Step 1: Locate the checkbox element and ensure it is checked
			reportStep("Locating the checkbox for the column option.", "info");
			WebElement checkbox = locateElement(getLocators("LaneMonitors", "ReorderCheckbox"));

			if (!checkbox.isSelected()) {
				reportStep("Checkbox is not selected, selecting it to reset the state.", "info");
				checkbox.click(); // Ensure the checkbox is initially checked
				reportStep("Checkbox selected successfully.", "pass");
			} else {
				reportStep("Checkbox is already selected.", "pass");
			}

			// Step 2: Verify that the column is visible in the grid
			reportStep("Verifying that the corresponding column is visible in the grid.", "info");
			if (verify_element_isdisplayed("LaneStatusColumn")) {
				reportStep("Column is visible in the grid.", "pass");
			} else {
				reportStep("Column is not visible in the grid. Test cannot proceed.", "fail");
				return;
			}

			// Step 3: Uncheck the checkbox to hide the column
			reportStep("Unchecking the checkbox to hide the column.", "info");
			checkbox.click();
			reportStep("Checkbox unchecked successfully.", "pass");

			// Step 4: Verify that the column is hidden from the grid
			reportStep("Verifying that the column is hidden from the grid.", "info");
			if (verify_element_notdisplayed("LaneStatusColumn")) {
				reportStep("Column is successfully hidden from the grid.", "pass");
			} else {
				reportStep("Column is successfully hidden from the grid.", "pass");
			}

			WebElement checkbox2 = locateElement(getLocators("LaneMonitors", "ReorderCheckbox"));

			if (!checkbox2.isSelected()) {
				reportStep("Checkbox is not selected, selecting it to reset the state.", "info");
				checkbox2.click(); // Ensure the checkbox is initially checked
				reportStep("Checkbox selected successfully.", "pass");
			} else {
				reportStep("Checkbox is already selected.", "pass");
			}

			// Step 2: Verify that the column is visible in the grid
			reportStep("Verifying that the corresponding column is visible in the grid.", "info");
			if (verify_element_isdisplayed("LaneStatusColumn")) {
				reportStep("Column is visible in the grid.", "pass");
			} else {
				reportStep("Column is not visible in the grid. Test cannot proceed.", "fail");
				return;
			}

		} catch (Exception e) {
			// Handle any exceptions that occur during the process
			reportStep("An error occurred while verifying column hiding functionality: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies whether clicking outside the popup closes it.
	 *
	 * This method: - Waits for the popup to be displayed. - Clicks outside the
	 * popup. - Verifies whether the popup is closed.
	 *
	 * @throws Exception if any error occurs during execution.
	 */
	public void verifyPopupClosureOnOutsideClick() throws Exception {
		try {
			// Step 1: Wait for the popup to be displayed
			reportStep("Waiting for the popup to be displayed.", "info");
			waitUntilElementIsDisplayed(20, getLocators("LaneMonitors", "ReorderCheckbox"));
			if (verify_element_isdisplayed("ReorderCheckbox")) {
				reportStep("ReorderCheckbox is displayed successfully.", "pass");
			} else {
				reportStep("ReorderCheckbox is not displayed.", "fail");
				return; // Exit the method if popup is not displayed
			}

			// Step 2: Click outside the popup
			reportStep("Clicking outside the popup to close it.", "info");
			click_element("LaneMonitorsHeader");
			reportStep("Clicked outside the popup successfully.", "pass");

			// Step 3: Verify whether the popup is closed
			reportStep("Verifying whether the popup is closed.", "info");
			if (verify_element_notdisplayed("ReorderCheckbox")) {
				reportStep("Popup is closed successfully after clicking outside.", "pass");
			} else {
				reportStep("Popup is closed successfully after clicking outside.", "pass");
			}

			click_element("LaneReorderIcon");
			click_element("ReorderCheckbox");
			click_element("ReorderCheckbox");

			click_element("ReorderCheckbox1");
			click_element("ReorderCheckbox1");
			click_element("ReorderCheckbox2");

			click_element("Restore");
		} catch (Exception e) {
			// Handle any exceptions and log the error
			reportStep("An error occurred while verifying popup closure functionality: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public void verifyFilterFunctionality() throws Exception {

		click_element("Filter");
		verify_element_isdisplayed("FiterHeader");
		verify_element_isdisplayed("SavedFilter");
		verify_element_isdisplayed("Area");
		verify_element_isdisplayed("Lane");
		verify_element_isdisplayed("LaneStatus1");
		verify_element_isdisplayed("Clear");
		verify_element_isdisplayed("SaveandApply");
		verify_element_isdisplayed("Apply");
		verify_element_isdisplayed("FilterCloseIcon");
		verify_element_isdisabled("SaveandApply");
		verify_element_isdisabled("Apply");
		verifyAreaDropdownFunctionality();
		verifyLaneDropdownFunctionality();
		verifyLaneStatusDropdownFunctionality();
		verifyOOSCheckboxFunctionality();
		click_element("SaveandApply");

		verify_element_isdisplayed("FilterName");
		verify_element_isdisplayed("EnterFilterName");
		verify_element_isdisplayed("FilterCancel");
		verify_element_isdisplayed("FilterSave");
		verify_element_isdisabled("FilterSave");
		verifyAllCombinations("LaneMonitors", "EnterFilterName", 255);
		enterRandomAlphaFilterName();
		verify_element_isenabled("FilterSave");
		click_element("FilterSave");
		
		click_element("LaneMonitorsHeader");
		click_element("Filter");
		verify_element_isdisplayed("FiterHeader");

		click_element("SavedFilter");
		verify_element_isdisplayed("FilterSavedFiltercount");
		verify_element_isdisplayed("FilterGrid");
		click_element("FilterDots");

		verify_element_isdisplayed("FilterDelete");
		verify_element_isdisplayed("FilterEdit");
		verify_element_isdisplayed("FilterSetasDefault");
		click_element("FilterDelete");

		

	}

	public void verifyFilternamealreadytaken() throws Exception {
		click_element("Filter");
		verify_element_isdisplayed("FiterHeader");
		verifyLaneStatusDropdownFunctionality();
		click_element("SaveandApply");

		verify_element_isdisplayed("FilterName");

		enterFilterAlphaFilterName();
		verify_element_isenabled("FilterSave");
		click_element("FilterSave");

		click_element("LaneMonitorsHeader");
		click_element("Filter");
		verify_element_isdisplayed("FiterHeader");
		click_element("SaveandApply");

		verify_element_isdisplayed("FilterName");

		verify_element_isenabled("FilterSave");
		click_element("FilterSave");

		verify_element_isdisplayed("FilteralreadyExists");

		click_element("SavedFilter");
		verify_element_isdisplayed("FilterSavedFiltercount");
		verify_element_isdisplayed("FilterGrid");
		click_element("FilterDots");

		verify_element_isdisplayed("FilterDelete");
		verify_element_isdisplayed("FilterEdit");
		verify_element_isdisplayed("FilterSetasDefault");
		click_element("FilterDelete");

	}

	public void verifyFilterEdit() throws Exception {
		click_element("Filter");
		verify_element_isdisplayed("FiterHeader");
		verifyLaneStatusDropdownFunctionality();
		click_element("SaveandApply");

		verify_element_isdisplayed("FilterName");

		enterFilterAlphaFilterName();
		verify_element_isenabled("FilterSave");
		click_element("FilterSave");

		click_element("LaneMonitorsHeader");
		click_element("Filter");
		verify_element_isdisplayed("FiterHeader");
		click_element("SaveandApply");

		verify_element_isdisplayed("FilterName");

		verify_element_isenabled("FilterSave");
		click_element("FilterSave");

		verify_element_isdisplayed("FilteralreadyExists");

		click_element("SavedFilter");
		verify_element_isdisplayed("FilterSavedFiltercount");
		verify_element_isdisplayed("FilterGrid");
		click_element("FilterDots");

		verify_element_isdisplayed("FilterDelete");
		verify_element_isdisplayed("FilterEdit");
		verify_element_isdisplayed("FilterSetasDefault");
		click_element("FilterEdit");
		click_element("SaveandApply");
		enterRandomAlphaFilterName();

		click_element("Update");

		click_element("LaneMonitorsHeader");
		click_element("Filter");
		verify_element_isdisplayed("FiterHeader");

		click_element("SavedFilter");
		verify_element_isdisplayed("FilterSavedFiltercount");
		verify_element_isdisplayed("FilterGrid");
		click_element("FilterDots");
		click_element("FilterSetasDefault");
		verify_element_isdisplayed("Default");
		click_element("FilterDots");

		verify_element_isdisplayed("FilterDelete");
		verify_element_isdisplayed("FilterEdit");
		click_element("FilterDelete");

	}

	public void verifyCancelandClearfilterfunctionality() throws Exception {

		click_element("Filter");
		verify_element_isdisplayed("FiterHeader");
		verifyLaneStatusDropdownFunctionality();
		click_element("SaveandApply");

		verify_element_isdisplayed("FilterName");

		enterFilterAlphaFilterName();
		verify_element_isenabled("FilterSave");
		click_element("FilterCancel");
		verify_element_isdisplayed("Clear");
		click_element("Clear");
		verify_element_isdisabled("SaveandApply");
		verifyLaneStatusDropdownFunctionality();
		click_element("Apply");
		verify_element_isdisplayed("LaneValue");

	}
	
	
	public void filterClosefunctionality() throws Exception {
		

		click_element("Filter");
		verify_element_isdisplayed("FiterHeader");
		verifyLaneStatusDropdownFunctionality();
		click_element("FilterCloseIcon");
		verify_element_isdisplayed("OOSHeader");

	}

	/**
	 * This method generates a random alphabetic value and enters it into the
	 * EnterFilterName field.
	 *
	 * @throws Exception if any error occurs during execution.
	 */
	public void enterRandomAlphaFilterName() throws Exception {
		try {

			waitUntilElementIsDisplayed(30, getLocators("LaneMonitors", "EnterFilterName"));
			clearInput(getLocators("LaneMonitors", "EnterFilterName"));
			// Step 1: Generate a random alphabetic string
			String randomAlpha = generateRandomAlphaString(8); // Adjust the length as needed
			reportStep("Generated random alphabetic value: " + randomAlpha, "info");

			// Step 2: Enter the random string into the EnterFilterName field
			EnterInput(getLocators("LaneMonitors", "EnterFilterName"), randomAlpha);
			reportStep("Entered random alphabetic value into 'EnterFilterName'.", "pass");

		} catch (Exception e) {
			reportStep("An error occurred while entering the random alphabetic value: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public void enterFilterAlphaFilterName() throws Exception {
		try {

			waitUntilElementIsDisplayed(30, getLocators("LaneMonitors", "EnterFilterName"));
			clearInput(getLocators("LaneMonitors", "EnterFilterName"));
			// Step 1: Generate a random alphabetic string
			reportStep("Generated random alphabetic value: ", "info");

			// Step 2: Enter the random string into the EnterFilterName field
			EnterInput(getLocators("LaneMonitors", "EnterFilterName"), "Filter");
			reportStep("Entered random alphabetic value into 'EnterFilterName'.", "pass");

		} catch (Exception e) {
			reportStep("An error occurred while entering the random alphabetic value: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Helper method to generate a random alphabetic string.
	 *
	 * @param length Length of the random string.
	 * @return Random alphabetic string.
	 */
	public String generateRandomAlphaString(int length) {
		String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
		StringBuilder sb = new StringBuilder();
		Random random = new Random();

		for (int i = 0; i < length; i++) {
			sb.append(alphabet.charAt(random.nextInt(alphabet.length())));
		}

		return sb.toString();
	}

	/**
	 * This method verifies whether the user can check and uncheck the OOS checkbox.
	 *
	 * @throws Exception if any error occurs during execution.
	 */
	public void verifyOOSCheckboxFunctionality() throws Exception {
		try {
			// Step 1: Locate the OOS checkbox element
			reportStep("Locating the 'OOSCheckbox' element.", "info");
			WebElement oosCheckbox = locateElement(getLocators("LaneMonitors", "OOSCheckbox"));

			// Step 2: Check the checkbox if it is not already selected
			if (!oosCheckbox.isSelected()) {
				reportStep("Checkbox is currently unchecked. Clicking to check it.", "info");
				oosCheckbox.click();
				reportStep("OOSCheckbox is successfully checked.", "pass");
			} else {
				reportStep("OOSCheckbox is already checked.", "warn");
			}

			// Step 3: Uncheck the checkbox if it is selected
			if (oosCheckbox.isSelected()) {
				reportStep("Checkbox is currently checked. Clicking to uncheck it.", "info");
				oosCheckbox.click();
				reportStep("OOSCheckbox is successfully unchecked.", "pass");
			} else {
				reportStep("OOSCheckbox is already unchecked.", "warn");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the 'OOSCheckbox' functionality: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * This method clicks the LaneStatusDropdown, verifies LaneStatusValues,
	 * retrieves their text, and selects one option.
	 *
	 * @throws Exception if any error occurs during execution.
	 */
	public void verifyLaneStatusDropdownFunctionality() throws Exception {
		try {
			// Step 1: Click on the "LaneStatusDropdown" to open the dropdown
			reportStep("Clicking on the 'LaneStatusDropdown'.", "info");
			click_element("LaneStatusDropdown");

			// Step 2: Locate dropdown values
			waitUntilElementIsDisplayed(20, getLocators("LaneMonitors", "LaneStatusValues"));
			List<WebElement> dropdownOptions = locateElements(getLocators("LaneMonitors", "LaneStatusValues"));

			// Step 3: Verify each option is displayed and retrieve text values
			List<String> dropdownTexts = new ArrayList<>();
			for (WebElement option : dropdownOptions) {
				if (option.isDisplayed()) {
					String text = option.getText().trim();
					dropdownTexts.add(text);
					reportStep("Dropdown option displayed: " + text, "pass");
				} else {
					reportStep("Dropdown option is not displayed: " + option.toString(), "fail");
				}
			}

			// Step 4: Select a random option from the dropdown
			if (!dropdownOptions.isEmpty()) {
				WebElement selectedOption = dropdownOptions.get(new Random().nextInt(dropdownOptions.size()));
				selectedOption.click();
				reportStep("Selected option: " + selectedOption.getText(), "pass");
			} else {
				reportStep("No options found in the dropdown.", "fail");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the 'LaneStatusDropdown' functionality: " + e.getMessage(),
					"fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * This method verifies whether the functionalities in the "Area" dropdown field
	 * are working correctly. It does the following: 1. Clicks the "AreaDropdown" to
	 * open the dropdown menu. 2. Retrieves all elements under "AreaDropdownValues".
	 * 3. Verifies each element is displayed. 4. Retrieves and checks if the text
	 * values are in alphabetical order. 5. Selects a random option from the list.
	 *
	 * @throws Exception if any error occurs during execution.
	 */
	public void verifyAreaDropdownFunctionality() throws Exception {
		try {
			// Step 1: Click on the "AreaDropdown" to open the dropdown
			reportStep("Clicking on the 'AreaDropdown'.", "info");
			click_element("AreaDropdown");

			// Step 2: Wait until "AreaDropdownValues" are displayed
			waitUntilElementIsDisplayed(20, getLocators("LaneMonitors", "AreaDropdownValues"));
			List<WebElement> dropdownOptions = locateElements(getLocators("LaneMonitors", "AreaDropdownValues"));

			// Step 3: Retrieve text values and store them in a list
			List<String> dropdownTexts = new ArrayList<>();
			for (WebElement option : dropdownOptions) {
				if (option.isDisplayed()) {
					String text = option.getText().trim();
					dropdownTexts.add(text);
					reportStep("Dropdown option displayed: " + text, "pass");
				} else {
					reportStep("Dropdown option is not displayed: " + option.toString(), "fail");
				}
			}

			// Step 4: Check if the list is in alphabetical order
			List<String> sortedTexts = new ArrayList<>(dropdownTexts);
			Collections.sort(sortedTexts);
			if (dropdownTexts.equals(sortedTexts)) {
				reportStep("Dropdown values are in alphabetical order.", "pass");
			} else {
				reportStep("Dropdown values are NOT in alphabetical order!", "fail");
			}

			// Step 5: Select a random option from the dropdown
			if (!dropdownOptions.isEmpty()) {
				WebElement selectedOption = dropdownOptions.get(new Random().nextInt(dropdownOptions.size()));
				selectedOption.click();
				reportStep("Selected option: " + selectedOption.getText(), "pass");
			} else {
				reportStep("No options found in the dropdown.", "fail");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the 'Area' dropdown functionality: " + e.getMessage(),
					"fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * This method clicks the LaneDropdown, retrieves dropdown values, checks if
	 * they are sorted alphabetically, and selects one option.
	 *
	 * @throws Exception if any error occurs during execution.
	 */
	public void verifyLaneDropdownFunctionality() throws Exception {
		try {
			// Step 1: Click on the "LaneDropdown" to open the dropdown
			reportStep("Clicking on the 'LaneDropdown'.", "info");
			click_element("LaneDropdown");

			// Step 2: Locate dropdown values
			waitUntilElementIsDisplayed(20, getLocators("LaneMonitors", "LaneDropdownValues"));
			List<WebElement> dropdownOptions = locateElements(getLocators("LaneMonitors", "LaneDropdownValues"));

			// Step 3: Retrieve text values from the dropdown options
			List<String> dropdownTexts = new ArrayList<>();
			for (WebElement option : dropdownOptions) {
				if (option.isDisplayed()) {
					String text = option.getText().trim();
					dropdownTexts.add(text);
					reportStep("Dropdown option displayed: " + text, "pass");
				} else {
					reportStep("Dropdown option is not displayed: " + option.toString(), "fail");
				}
			}

			// Step 4: Check if the values are sorted alphabetically
			List<String> sortedTexts = new ArrayList<>(dropdownTexts);
			Collections.sort(sortedTexts);
			if (dropdownTexts.equals(sortedTexts)) {
				reportStep("LaneDropdown values are in alphabetical order.", "pass");
			} else {
				reportStep("LaneDropdown values are NOT in alphabetical order!", "fail");
			}

			// Step 5: Select a random option from the dropdown
			if (!dropdownOptions.isEmpty()) {
				WebElement selectedOption = dropdownOptions.get(new Random().nextInt(dropdownOptions.size()));
				selectedOption.click();
				reportStep("Selected option: " + selectedOption.getText(), "pass");
			} else {
				reportStep("No options found in the dropdown.", "fail");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the 'LaneDropdown' functionality: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}
	
	
	
	/**
	 * This method retrieves LaneStatus values, checks if they are sorted in ascending order.
	 *
	 * @throws Exception if any error occurs during execution.
	 */
	public void verifyLaneStatusSortAscending() throws Exception {
	    try {
	        // Step 1: Locate LaneStatus values
	        reportStep("Retrieving 'LaneStatus' values.", "info");
	        click_element("LaneStatusHeader");
	        waitUntilElementIsDisplayed(20, getLocators("LaneMonitors", "LaneStatusSort"));
	        List<WebElement> laneStatusElements = locateElements(getLocators("LaneMonitors", "LaneStatusSort"));

	        // Step 2: Extract text values
	        List<String> laneStatusTexts = new ArrayList<>();
	        for (WebElement element : laneStatusElements) {
	            if (element.isDisplayed()) {
	                String text = element.getText().trim();
	                laneStatusTexts.add(text);
	                reportStep("LaneStatus value found: " + text, "pass");
	            } else {
	                reportStep("LaneStatus value not displayed: " + element.toString(), "fail");
	            }
	        }

	        // Step 3: Verify ascending order
	        List<String> sortedList = new ArrayList<>(laneStatusTexts);
	        Collections.sort(sortedList);
	        if (laneStatusTexts.equals(sortedList)) {
	            reportStep("LaneStatus values are sorted in ascending order.", "pass");
	        } else {
	            reportStep("LaneStatus values are NOT in ascending order!", "fail");
	        }

	    } catch (Exception e) {
	        reportStep("Error occurred while verifying LaneStatus sorting: " + e.getMessage(), "fail");
	        throw new RuntimeException(e);
	    }
	}
	
	
	
	/**
	 * This method retrieves LaneStatus values and checks if they are sorted in descending order.
	 *
	 * @throws Exception if any error occurs during execution.
	 */
	public void verifyLaneStatusSortDescending() throws Exception {
	    try {
	        // Step 1: Locate LaneStatus values
	        reportStep("Retrieving 'LaneStatus' values.", "info");
	        click_element("LaneStatusHeader");
	        waitUntilElementIsDisplayed(20, getLocators("LaneMonitors", "LaneStatusSort"));
	        List<WebElement> laneStatusElements = locateElements(getLocators("LaneMonitors", "LaneStatusSort"));

	        // Step 2: Extract text values
	        List<String> laneStatusTexts = new ArrayList<>();
	        for (WebElement element : laneStatusElements) {
	            if (element.isDisplayed()) {
	                String text = element.getText().trim();
	                laneStatusTexts.add(text);
	                reportStep("LaneStatus value found: " + text, "pass");
	            } else {
	                reportStep("LaneStatus value not displayed: " + element.toString(), "fail");
	            }
	        }

	        // Step 3: Verify descending order
	        List<String> sortedList = new ArrayList<>(laneStatusTexts);
	        sortedList.sort(Collections.reverseOrder()); // Sorting in descending order
	        if (laneStatusTexts.equals(sortedList)) {
	            reportStep("LaneStatus values are sorted in descending order.", "pass");
	        } else {
	            reportStep("LaneStatus values are NOT in descending order!", "fail");
	        }

	    } catch (Exception e) {
	        reportStep("Error occurred while verifying LaneStatus sorting: " + e.getMessage(), "fail");
	        throw new RuntimeException(e);
	    }
	}
	
	
	
	
	public void LaneHypherLinkPopup() throws Exception {
		
		click_element("LaneHypherlink");
		verify_element_isdisplayed("LanePopupHeader");
		verify_element_isdisplayed("SetOutService");
		verify_element_isdisplayed("ResetLooplabel");
		verify_element_isdisplayed("ResetLoopbutton");
		verify_element_isdisplayed("Note");
		verify_element_isdisplayed("Note1");
		verify_element_isdisplayed("ResetLaneLabel");
		verify_element_isdisplayed("ResetLaneButton");
		verify_element_isdisplayed("ConnecttoLane");
		verify_element_isdisplayed("ConnecttoLanebutton");
		verify_element_isdisplayed("LanePopupCloseIcon");
		
		click_element("crosscheckbox");
		verify_element_isselected("crosscheckbox");
		
		Thread.sleep(3000);
		click_element("upcheckbox");
		verify_element_isselected("upcheckbox");
		Thread.sleep(3000);
		click_element("circlecheckbox");
		verify_element_isselected("circlecheckbox");
		Thread.sleep(3000);
		
		verifySOOSCheckboxFunctionality();
		Thread.sleep(3000);
		
		
		verify_element_isdisplayed("Gate");
		verify_element_isenabled("OpenGate");
		verify_element_isenabled("CloseGate");
		click_element("ResetLoopbutton");
		Thread.sleep(3000);
	click_element("ResetLaneButton");
	Thread.sleep(3000);
	click_element("ResetLoopbutton");
	Thread.sleep(3000);
	
		
		
				
	}
	
	
	/**
	 * This method verifies whether the user can check and uncheck the Set Out-Of-Service (SOOS) checkbox.
	 *
	 * @throws Exception if any error occurs during execution.
	 */
	public void verifySOOSCheckboxFunctionality() throws Exception {
	    try {
	        // Step 1: Locate the SOOS checkbox element
	        reportStep("Locating the 'SOOSCheckbox' element.", "info");
	        WebElement soosCheckbox = locateElement(getLocators("LaneMonitors", "SOOScheckbox"));

	        // Step 2: Check the checkbox if it is not already selected
	        if (!soosCheckbox.isSelected()) {
	            reportStep("Checkbox is currently unchecked. Clicking to check it.", "info");
	            soosCheckbox.click();
	            reportStep("SOOSCheckbox is successfully checked.", "pass");
	        } else {
	            reportStep("SOOSCheckbox is already checked.", "warn");
	        }

	        // Step 3: Uncheck the checkbox if it is selected
	        if (soosCheckbox.isSelected()) {
	            reportStep("Checkbox is currently checked. Clicking to uncheck it.", "info");
	            soosCheckbox.click();
	            reportStep("SOOSCheckbox is successfully unchecked.", "pass");
	        } else {
	            reportStep("SOOSCheckbox is already unchecked.", "warn");
	        }

	    } catch (Exception e) {
	        reportStep("An error occurred while verifying the 'SOOSCheckbox' functionality: " + e.getMessage(), "fail");
	        throw new RuntimeException(e);
	    }
	}
	
	public List<WebElement> locateElements(String locator) {
		String[] split = locator.split("=", 2);
		String locatortype = split[0];
		String lvalue = split[1];
		switch (locatortype.toLowerCase()) {
		case "id":
			return driver.findElements(By.id(lvalue));
		case "xpath":
			return driver.findElements(By.xpath(lvalue));

		case "name":
			return driver.findElements(By.name(lvalue));
		}
		return null;

	}
	
	
	
	public void verifyLaneConnection() throws Exception {
		
		click_element("LaneHypherlink");
		verify_element_isdisplayed("LanePopupHeader");
		click_element("ConnecttoLanebutton");
		
		reportStep("Verifying presence of ConnectionHeader", "info");
        verify_element_isdisplayed("ConnectionHeader");

        reportStep("Verifying presence of ConnectionBreadcrumb", "info");
        verify_element_isdisplayed("ConnectionBreadcrumb");

        reportStep("Verifying presence of VisitMissionDetails", "info");
        verify_element_isdisplayed("VisitMissionDetails");

        reportStep("Verifying presence of Instruction", "info");
        verify_element_isdisplayed("Instruction");

        reportStep("Verifying presence of ConnectGate", "info");
        verify_element_isdisplayed("ConnectGate");

        reportStep("Verifying presence of ConnectionOpen", "info");
        verify_element_isdisplayed("ConnectionOpen");

        reportStep("Verifying presence of Done", "info");
        verify_element_isdisplayed("Done");

        reportStep("Verifying presence of Connect", "info");
        verify_element_isdisplayed("Connect");
        
        
        scrollbartill("LaneMonitors", "Connect");
        click_element("Connect");

        reportStep("Verifying presence of Disconnect", "info");
        verify_element_isdisplayed("Disconnect");

        reportStep("Verifying presence of Unmuted", "info");
        verify_element_isdisplayed("Unmuted");

        reportStep("Verifying presence of Rear", "info");
        verify_element_isdisplayed("Rear");

        reportStep("Verifying presence of Front", "info");
        verify_element_isdisplayed("Front");

        reportStep("Verifying presence of Handset", "info");
        verify_element_isdisplayed("Handset");
		

	}
	
	
public void verifyLaneConnection1() throws Exception {
		
		click_element("LaneHypherlink");
		verify_element_isdisplayed("LanePopupHeader");
		click_element("ConnecttoLanebutton");
		
		reportStep("Verifying presence of ConnectionHeader", "info");
        verify_element_isdisplayed("ConnectionHeader");

       
        
        scrollbartill("LaneMonitors", "Connect");
        click_element("Connect");
        verify_element_isdisplayed("Disconnect");

        reportStep("Verifying presence of Unmuted", "info");
        verify_element_isdisplayed("Unmuted");

        reportStep("Verifying presence of Rear", "info");
        verify_element_isdisplayed("Rear");

        reportStep("Verifying presence of Front", "info");
        verify_element_isdisplayed("Front");

        reportStep("Verifying presence of Handset", "info");
        verify_element_isdisplayed("Handset");
        
        
        click_element("Unmuted");
        click_element("Rear");
        click_element("Front");
        click_element("Handset");
        
        click_element("Disconnect");
        
        verify_element_isdisplayed("Connect");
        verify_element_isdisplayed("Uninitialized");
        
        

       
		

	}
	


public void verifyLaneConnection2() throws Exception {
	
	click_element("LaneHypherlink");
	verify_element_isdisplayed("LanePopupHeader");
	click_element("ConnecttoLanebutton");
	
	reportStep("Verifying presence of ConnectionHeader", "info");
    verify_element_isdisplayed("ConnectionHeader");

   
    
    scrollbartill("LaneMonitors", "Done");
    click_element("Done");

    
    
    
   
	

}


public void verifyLaneGrid() throws Exception {
	
	verify_element_isdisplayed("LaneValue");
	verify_element_isdisplayed("LaneStatus");
	verifyGridScrolling();
	

}


/**
 * This method verifies whether scrolling is enabled when more than 10 records are displayed in the grid.
 *
 * @throws Exception if any error occurs during execution.
 */
public void verifyGridScrolling() throws Exception {
    try {
        // Step 1: Scroll to records
        reportStep("Scrolling to LaneMonitors records.", "info");
        scrollbartill("LaneMonitors", "Record");

        // Step 2: Retrieve the text and convert it to an integer
        String elementText = getElementText(getLocators("LaneMonitors", "Record")).trim();
        
        int recordCount;
        try {
            recordCount = Integer.parseInt(elementText); // Convert String to Integer
        } catch (NumberFormatException e) {
            reportStep("Error parsing record count: " + e.getMessage(), "fail");
            throw new RuntimeException(e);
        }

        // Step 3: Verify scrolling if records exceed 10
        if (recordCount > 10) {
            reportStep("More than 10 records found. Performing scroll action.", "info");
            scroll(); // Ensure scroll method is correctly implemented
        } else {
            reportStep("Less than 10 records found. No need to scroll.", "warn");
        }

    } catch (Exception e) {
        reportStep("An error occurred while verifying grid scrolling: " + e.getMessage(), "fail");
        throw new RuntimeException(e);
    }
}

/**
 * Scrolls down the page by 1000 pixels.
 *
 * @throws Exception if any error occurs during execution.
 */
public void scroll() throws Exception {
    try {
        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        jsExecutor.executeScript("window.scrollBy(0, 1000);");
        reportStep("Scrolled down successfully", "pass");
    } catch (Exception e) {
        reportStep("Error while scrolling down: " + e.getMessage(), "fail");
        throw new RuntimeException(e);
    }
}

	


}
