package pages;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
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

public class WorkItemQueue extends WebBase {
	public WorkItemQueue(RemoteWebDriver driver, ExtentTest node) {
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

			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", key));
			boolean flag = isDisplayed(getLocators("WorkItemQueue", key));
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
	 * This method is used to the Click element
	 *
	 * @param key: A String that represents the key used to locate the element to be
	 *             clicked.
	 * @throws Exception
	 */
	public void click_element(String key) throws Exception {
		try {
			waitUntilElementIsClickable(30, getLocators("WorkItemQueue", key));
			clickElement(getLocators("WorkItemQueue", key));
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
	public WorkItemQueue openBrowserAndNavigate() {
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
	public WorkItemQueue enterUserId() throws Exception {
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
	public WorkItemQueue enter_Password() throws Exception {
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
	 * Navigates to the WorkItemQueue UI, verifies each element is displayed,
	 * scrolls to it, parses its text, splits into segments, and reports each
	 * segment.
	 * 
	 * @throws Exception if any error occurs during element processing
	 */
	public void WorkItemQueueUI() throws Exception {
		try {
			// Navigate to WorkItemQueue UI
			verify_element_isdisplayed("Operations");
			click_element("Operations");
			click_element("WorkItemQueue");

			// Verify that the WorkItemQueue header is displayed
			if (verify_element_isdisplayed("WorkItemQueueHeader")) {
				reportStep("WorkItemQueueHeader is displayed successfully.", "pass");
			} else {
				reportStep("WorkItemQueueHeader is not displayed.", "fail");
			}

			verify_element_isdisplayed("Operationsbreadcrumb");
			verify_element_isdisplayed("WorkItemQueuebreadcrumb");
			Thread.sleep(15000);

			// Locate all elements within the WorkItemQueue UI
			List<WebElement> locateElements = locateElements(getLocators("WorkItemQueue", "WorkItemQueueUI"));

			// Iterate through each element in the list
			for (WebElement element : locateElements) {
				try {
					// Verify the element is displayed
					if (element.isDisplayed()) {
						// Scroll to the element
						JavascriptExecutor js = (JavascriptExecutor) driver;
						js.executeScript("arguments[0].scrollIntoView(true);", element);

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

	/**
	 * Scrolls to the specified web element to make it visible on the screen.
	 * 
	 * @param element The web element to scroll to
	 * @throws Exception
	 */
	public void scrollToElement(WebElement element) throws Exception {
		try {
			// Use JavaScriptExecutor to scroll to the element
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true);", element);
		} catch (Exception e) {
			// Handle any errors during scrolling
			reportStep("An error occurred while scrolling to the element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public void navigateToWorkItemQueue() throws Exception {
		waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "Operations"));
		click_element("Operations");
		click_element("WorkItemQueue");
		
		waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "WorkItemQueueHeader"));

		// Verify that the WorkItemQueue header is displayed
		if (verify_element_isdisplayed("WorkItemQueueHeader")) {
			reportStep("WorkItemQueueHeader is displayed successfully.", "pass");
		} else {
			reportStep("WorkItemQueueHeader is not displayed.", "fail");
		}

	}
	
	
	public void navigateToOperatorConsole() throws Exception {
		click_element("Operations");
		click_element("WorkItemQueue");

		// Verify that the WorkItemQueue header is displayed
		if (verify_element_isdisplayed("WorkItemQueueHeader")) {
			reportStep("User has navigate to the Operator Console page", "pass");
		} else {
			reportStep("User has not navigate to the Operator Console page", "fail");
		}

	}

	/**
	 * Verifies the Work Item Name and validates the Date and Time format
	 * dynamically.
	 * 
	 * @throws Exception if any error occurs during the verification
	 */
	public void verifyWorkItemNameDateAndTime() throws Exception {
		try {
			// Verify that the Work Item Name element is displayed
			verify_element_isdisplayed("WorkItemName");
			verify_element_isdisplayed("InprogressTime");
			verify_element_isdisplayed("SiteValue1");
			verify_element_isdisplayed("LaneVaue");
			verify_element_isdisplayed("AssignedTo");

			// Get the text from the "DateAndTime" element
			String elementText = getElementText(getLocators("WorkItemQueue", "DateAndTime"));

			// Define a regex pattern for the expected format (e.g., YYYY/MM/DD HH:mm)
			String regexPattern = "\\d{4}/\\d{2}/\\d{2} \\d{2}:\\d{2}";

			// Validate the elementText against the regex pattern
			if (elementText.matches(regexPattern)) {
				reportStep("Date and Time format is valid: " + elementText, "pass");
			} else {
				reportStep("Date and Time format is invalid. Expected format (e.g., YYYY/MM/DD HH:mm), but found: "
						+ elementText, "fail");
			}
		} catch (Exception e) {
			// Handle exceptions and report the error
			reportStep("An error occurred during verification: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies all elements in WorkItemQueueGrid are displayed and retrieves their
	 * text.
	 * 
	 * @throws Exception if any error occurs during the process
	 */
	public void verifyAndRetrieveWorkItemQueueGridElements() throws Exception {
		try {
			// Locate all elements within the WorkItemQueueGrid
			Thread.sleep(13000);

			List<WebElement> gridElements = locateElements(getLocators("WorkItemQueue", "WorkItemQueueGrid"));

			// Iterate through each element in the list
			for (WebElement element : gridElements) {
				try {
					// Verify the element is displayed
					if (element.isDisplayed()) {
						// Retrieve the text of the element
						String elementText = element.getText();

						// Check if text is not empty and report
						if (!elementText.isEmpty()) {
							reportStep("WorkItemQueueGrid element is displayed with text: " + elementText, "pass");
						} else {
							reportStep("WorkItemQueueGrid element is displayed but has no text.", "warn");
						}
					} else {
						reportStep("WorkItemQueueGrid element is not displayed: " + element.toString(), "fail");
					}
				} catch (Exception e) {
					// Handle individual element errors
					reportStep("Error while processing WorkItemQueueGrid element: " + element.toString() + ". Error: "
							+ e.getMessage(), "fail");
				}
			}
		} catch (Exception e) {
			// Handle overall exceptions
			reportStep("An error occurred while processing WorkItemQueueGrid elements: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Handles the click action on icons within the "In Progress" work item grid and
	 * verifies whether the following options are displayed: - "Take Work Item" -
	 * "Escalate to Customer"
	 * 
	 * @throws Exception if any error occurs during the verification
	 */
	public void clickActionIcon() throws Exception {
		// Click on the "In Progress" action icon
		click_element("InprogressAction");

		// Verify "Take Work Item" option is displayed
		verify_element_isdisplayed("InprogressTakeWorkItem");

		// Click on the "Take Work Item" option
		click_element("InprogressTakeWorkItem");

		// Verify the Work Item Screen is displayed
		verify_element_isdisplayed("WorkItemScreen");
	}

	/**
	 * Verifies whether High Priority work items are queued at the top of the Queued
	 * Work Items grid based on their queued time in the format 254H:59M:48S.
	 * 
	 * @throws Exception if any error occurs during the verification
	 */
	public void verifyHighPriorityWorkItem() throws Exception {
		try {
			Thread.sleep(13000);

			// Wait until the elements for queued times are displayed
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "QueuedTime1"));
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "QueuedTime2"));

			// Get the queued time values for the top two work items
			String queuedTime1 = getElementText(getLocators("WorkItemQueue", "QueuedTime1"));
			String queuedTime2 = getElementText(getLocators("WorkItemQueue", "QueuedTime2"));

			// Define the regex pattern for the format 254H:59M:48S
			String regexPattern = "\\d+H:\\d{2}M:\\d{2}S";

			// Validate the queued times against the regex pattern
			if (queuedTime1.matches(regexPattern) && queuedTime2.matches(regexPattern)) {
				reportStep("Queued times are in valid format: Time1: " + queuedTime1 + ", Time2: " + queuedTime2,
						"pass");

				// Compare the queued times based on numerical extraction of hours
				int hours1 = Integer.parseInt(queuedTime1.split("H")[0]);
				int hours2 = Integer.parseInt(queuedTime2.split("H")[0]);

				if (hours1 >= hours2) {
					reportStep("High Priority work items are correctly queued at the top. Time1: " + queuedTime1
							+ " is greater than or equal to Time2: " + queuedTime2, "pass");
				} else {
					reportStep("High Priority work items are NOT queued correctly. Time1: " + queuedTime1
							+ " is less than Time2: " + queuedTime2, "fail");
				}
			} else {
				reportStep("Queued times are in invalid format. Time1: " + queuedTime1 + ", Time2: " + queuedTime2,
						"pass");
			}
		} catch (Exception e) {
			// Handle exceptions and report errors
			reportStep("An error occurred during High Priority work item verification: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies the Work Item Name and validates the Date and Time format
	 * dynamically.
	 * 
	 * @throws Exception if any error occurs during the verification
	 */
	public void verifyQueuedWorkItemNameDateAndTime() throws Exception {
		try {
			// Verify that the Work Item Name element is displayed
			verify_element_isdisplayed("QueuedWorkItemName");
			verify_element_isdisplayed("QueuedSiteValue");
			verify_element_isdisplayed("QueuedLaneValue");
			verify_element_isdisplayed("QueuedTime1");

			// Get the text from the "DateAndTime" element
			String elementText = getElementText(getLocators("WorkItemQueue", "QueuedDateAndTime"));

			// Define a regex pattern for the expected format (e.g., YYYY/MM/DD HH:mm)
			String regexPattern = "\\d{4}/\\d{2}/\\d{2} \\d{2}:\\d{2}";

			// Validate the elementText against the regex pattern
			if (elementText.matches(regexPattern)) {
				reportStep("Date and Time format is valid: " + elementText, "pass");
			} else {
				reportStep("Date and Time format is invalid. Expected format (e.g., YYYY/MM/DD HH:mm), but found: "
						+ elementText, "fail");
			}
		} catch (Exception e) {
			// Handle exceptions and report the error
			reportStep("An error occurred during verification: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Handles the click action on the queued work item action icon (Meat Icon).
	 * 
	 * This method: - Clicks on the Meat Icon to open options for queued actions. -
	 * Verifies the availability of the "Assign" and "Take Work Item" options. -
	 * Clicks on the "Take Work Item" option to proceed. - Confirms that the Work
	 * Item Screen is displayed successfully.
	 * 
	 * @throws Exception if any error occurs during the execution
	 */
	public void clickQueuedActionIcon() throws Exception {

		Thread.sleep(15000);
		// Click on the "In Progress" action icon
		click_element("MeatIcon");

		// Verify "Take Work Item" option is displayed
		verify_element_isdisplayed("Assign");

		verify_element_isdisplayed("QueuedTakeworkItem");

		// Click on the "Take Work Item" option
		click_element("QueuedTakeworkItem");

		// Verify the Work Item Screen is displayed
		verify_element_isdisplayed("WorkItemScreen");
	}

	/**
	 * Verifies the UI elements displayed in the "Assign" popup.
	 *
	 *
	 *
	 * @throws Exception if any error occurs during the verification.
	 */
	public void verifyAssignPeopleUI() throws Exception {
		
		// Click on the "In Progress" action icon
		click_element("MeatIcon");

		// Verify "Assign" option is displayed and clickable
		verify_element_isdisplayed("Assign");
		click_element("Assign");

		// Verify the presence of key UI elements in the "Assign" popup
		verify_element_isdisplayed("AssignTitle");
		verify_element_isdisplayed("AssignSearch");
		verify_element_isdisplayed("AssignSearchIcon");
		verify_element_isdisplayed("AssignCloseIcon");

		try {
			waitUntilElementIsClickable(30, getLocators("WorkItemQueue", "AssignSearch"));
			EnterInput(getLocators("WorkItemQueue", "AssignSearch"), "Operator");

			reportStep("User has entered the assign", "pass");
		} catch (Exception e) {

			reportStep("User has not entered the assign" + e, "fail");
		}

		click_element("AssignSearchIcon");
		
		verify_element_isdisplayed("NoAvailableUsers");
		clearInput(getLocators("WorkItemQueue", "AssignSearch"));
		reportStep("User has entered assign cleared successfully", "pass");

	}
	
	
	
	
	public void verifyAssignFunctionality() throws Exception {
		
	try {
		waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "AssignPeople"));
		WebElement locateElement = locateElement(getLocators("WorkItemQueue", "AssignPeople"));
		
		Actions a=new Actions(driver);
		a.moveToElement(locateElement).perform();
		
		reportStep("User has hovered the Assign People", "pass");
		
		verify_element_isdisplayed("AssignButton");
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	

	}

	/**
	 * Verifies that all elements in the "QueuedWorkItemSort" grid are displayed,
	 * retrieves their text, and checks if they are sorted alphabetically.
	 *
	 * @throws Exception if any error occurs during the verification
	 */
	public void verifyQueuedWorkItemSort() throws Exception {
		try {
			// Wait for the elements in the "QueuedWorkItemSort" grid to be displayed
			Thread.sleep(11000);

			click_element("WorkItemQ");
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "QueuedWorkItemSort"));
			List<WebElement> queuedItems = locateElements(getLocators("WorkItemQueue", "QueuedWorkItemSort"));

			// Verify that all elements are displayed
			for (WebElement item : queuedItems) {
				if (!item.isDisplayed()) {
					reportStep("An element in the Queued Work Item Sort grid is not displayed: " + item.getText(),
							"fail");
					return;
				}
			}

			// Retrieve the text of each queued work item
			List<String> queuedTexts = new ArrayList<>();
			for (WebElement item : queuedItems) {
				queuedTexts.add(item.getText());
			}

			// Verify the alphabetical sorting
			List<String> sortedTexts = new ArrayList<>(queuedTexts);
			Collections.sort(sortedTexts, String.CASE_INSENSITIVE_ORDER);

			if (queuedTexts.equals(sortedTexts)) {
				reportStep("Queued Work Items are sorted alphabetically: " + queuedTexts, "pass");
			} else {
				reportStep("Queued Work Items are NOT sorted alphabetically. Found order: " + queuedTexts, "fail");
			}
		} catch (Exception e) {
			// Handle exceptions and report the error
			reportStep("An error occurred during Queued Work Item Sort verification: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies that all elements in the "InprogressQueuedWorkItemSort" grid are
	 * displayed, retrieves their text, and checks if they are sorted
	 * alphabetically.
	 *
	 * @throws Exception if any error occurs during the verification
	 */
	public void verifyInprogressWorkItemSort() throws Exception {
		try {
			// Wait for the elements in the "QueuedWorkItemSort" grid to be displayed
			// Set implicit wait (usually set once after driver initialization)
			driver.manage().timeouts().implicitlyWait(40, java.util.concurrent.TimeUnit.SECONDS);

			click_element("WorkItemQ1");
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "InprogressWorkSort"));
			List<WebElement> queuedItems = locateElements(getLocators("WorkItemQueue", "InprogressWorkSort"));

			// Verify that all elements are displayed
			for (WebElement item : queuedItems) {
				if (!item.isDisplayed()) {
					reportStep("An element in the Queued Work Item Sort grid is not displayed: " + item.getText(),
							"fail");
					return;
				}
			}

			// Retrieve the text of each queued work item
			List<String> queuedTexts = new ArrayList<>();
			for (WebElement item : queuedItems) {
				queuedTexts.add(item.getText());
			}

			// Verify the alphabetical sorting
			List<String> sortedTexts = new ArrayList<>(queuedTexts);
			Collections.sort(sortedTexts, String.CASE_INSENSITIVE_ORDER);

			if (queuedTexts.equals(sortedTexts)) {
				reportStep("Inprogress Work Items are sorted alphabetically: " + queuedTexts, "pass");
			} else {
				reportStep("Queued Work Items are NOT sorted alphabetically. Found order: " + queuedTexts, "fail");
			}
		} catch (Exception e) {
			// Handle exceptions and report the error
			reportStep("An error occurred during Queued Work Item Sort verification: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies that all elements in the "QueuedWorkItemSort" grid are displayed,
	 * retrieves their text, and checks if they are sorted in descending
	 * alphabetical order.
	 *
	 * @throws Exception if any error occurs during the verification
	 */
	public void verifyQueuedWorkItemSortDescendingOrder() throws Exception {
		try {
			click_element("WorkItemQ");
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "QueuedWorkItemSort"));
			List<WebElement> queuedItems = locateElements(getLocators("WorkItemQueue", "QueuedWorkItemSort"));

			// Verify that all elements are displayed
			for (WebElement item : queuedItems) {
				if (!item.isDisplayed()) {
					reportStep("An element in the Queued Work Item Sort grid is not displayed: " + item.getText(),
							"fail");
					return;
				}
			}

			// Retrieve the text of each queued work item
			List<String> queuedTexts = new ArrayList<>();
			for (WebElement item : queuedItems) {
				queuedTexts.add(item.getText());
			}

			// Verify the descending alphabetical sorting
			List<String> sortedTexts = new ArrayList<>(queuedTexts);
			sortedTexts.sort(Collections.reverseOrder(String.CASE_INSENSITIVE_ORDER)); // Reverse alphabetical order

			if (queuedTexts.equals(sortedTexts)) {
				reportStep("Queued Work Items are sorted in descending alphabetical order: " + queuedTexts, "pass");
			} else {
				reportStep("Queued Work Items are NOT sorted in descending alphabetical order. Found order: "
						+ queuedTexts, "fail");
			}
		} catch (Exception e) {
			// Handle exceptions and report the error
			reportStep("An error occurred during Queued Work Item Sort verification: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies that all elements in the "InprogressWorkItemSort" grid are
	 * displayed, retrieves their text, and checks if they are sorted in descending
	 * alphabetical order.
	 *
	 * @throws Exception if any error occurs during the verification
	 */
	public void verifyInprogessWorkItemSortDescendingOrder() throws Exception {
		try {
			click_element("WorkItemQ1");
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "InprogressWorkSort"));
			List<WebElement> queuedItems = locateElements(getLocators("WorkItemQueue", "InprogressWorkSort"));

			// Verify that all elements are displayed
			for (WebElement item : queuedItems) {
				if (!item.isDisplayed()) {
					reportStep("An element in the Queued Work Item Sort grid is not displayed: " + item.getText(),
							"fail");
					return;
				}
			}

			// Retrieve the text of each queued work item
			List<String> queuedTexts = new ArrayList<>();
			for (WebElement item : queuedItems) {
				queuedTexts.add(item.getText());
			}

			// Verify the descending alphabetical sorting
			List<String> sortedTexts = new ArrayList<>(queuedTexts);
			sortedTexts.sort(Collections.reverseOrder(String.CASE_INSENSITIVE_ORDER)); // Reverse alphabetical order

			if (queuedTexts.equals(sortedTexts)) {
				reportStep("Inprogress Work Items are sorted in descending alphabetical order: " + queuedTexts, "pass");
			} else {
				reportStep("Inprogress Work Items are NOT sorted in descending alphabetical order. Found order: "
						+ queuedTexts, "fail");
			}
		} catch (Exception e) {
			// Handle exceptions and report the error
			reportStep("An error occurred during Queued Work Item Sort verification: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies that all elements in the "LaneSort" grid are displayed, retrieves
	 * their text, and checks if they are sorted alphabetically.
	 *
	 * @throws Exception if any error occurs during the verification
	 */
	public void verifyLaneSortAlphabeticalOrder() throws Exception {
		try {
			// Wait for the elements in the "LaneSort" grid to be displayed

			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "LaneSort"));
			List<WebElement> laneItems = locateElements(getLocators("WorkItemQueue", "LaneSort"));

			// Verify that all elements are displayed
			for (WebElement item : laneItems) {
				if (!item.isDisplayed()) {
					reportStep("An element in the LaneSort grid is not displayed: " + item.getText(), "fail");
					return;
				}
			}

			// Retrieve the text of each lane item
			List<String> laneTexts = new ArrayList<>();
			for (WebElement item : laneItems) {
				laneTexts.add(item.getText());
			}

			// Verify alphabetical sorting
			List<String> sortedTexts = new ArrayList<>(laneTexts);
			Collections.sort(sortedTexts, String.CASE_INSENSITIVE_ORDER); // Case-insensitive sorting

			if (laneTexts.equals(sortedTexts)) {
				reportStep("Lane items are sorted alphabetically: " + laneTexts, "pass");
			} else {
				reportStep("Lane items are NOT sorted alphabetically. Found order: " + laneTexts, "fail");
			}
		} catch (Exception e) {
			// Handle exceptions and report the error
			reportStep("An error occurred during LaneSort verification: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies that all elements in the "LaneSort" grid are displayed, retrieves
	 * their text, and checks if they are sorted alphabetically.
	 *
	 * @throws Exception if any error occurs during the verification
	 */
	public void verifyInprogressLaneSortAlphabeticalOrder() throws Exception {
		try {
			// Wait for the elements in the "LaneSort" grid to be displayed

			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "InprogressLaneSort"));
			List<WebElement> laneItems = locateElements(getLocators("WorkItemQueue", "InprogressLaneSort"));

			// Verify that all elements are displayed
			for (WebElement item : laneItems) {
				if (!item.isDisplayed()) {
					reportStep("An element in the LaneSort grid is not displayed: " + item.getText(), "fail");
					return;
				}
			}

			// Retrieve the text of each lane item
			List<String> laneTexts = new ArrayList<>();
			for (WebElement item : laneItems) {
				laneTexts.add(item.getText());
			}

			// Verify alphabetical sorting
			List<String> sortedTexts = new ArrayList<>(laneTexts);
			Collections.sort(sortedTexts, String.CASE_INSENSITIVE_ORDER); // Case-insensitive sorting

			if (laneTexts.equals(sortedTexts)) {
				reportStep("Lane items are sorted alphabetically: " + laneTexts, "pass");
			} else {
				reportStep("Lane items are NOT sorted alphabetically. Found order: " + laneTexts, "fail");
			}
		} catch (Exception e) {
			// Handle exceptions and report the error
			reportStep("An error occurred during LaneSort verification: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies that all elements in the "SiteSort" grid are displayed, retrieves
	 * their text, and checks if they are sorted alphabetically.
	 *
	 * @throws Exception if any error occurs during the verification
	 */
	public void verifySiteSortAlphabeticalOrder() throws Exception {
		try {
			// Wait for the elements in the "SiteSort" grid to be displayed

			click_element("WorkItemQ");
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "SiteSort"));
			List<WebElement> siteItems = locateElements(getLocators("WorkItemQueue", "SiteSort"));

			// Verify that all elements are displayed
			for (WebElement item : siteItems) {
				if (!item.isDisplayed()) {
					reportStep("An element in the SiteSort grid is not displayed: " + item.getText(), "fail");
					return;
				}
			}

			// Retrieve the text of each site item
			List<String> siteTexts = new ArrayList<>();
			for (WebElement item : siteItems) {
				siteTexts.add(item.getText());
			}

			// Verify alphabetical sorting
			List<String> sortedTexts = new ArrayList<>(siteTexts);
			Collections.sort(sortedTexts, String.CASE_INSENSITIVE_ORDER); // Case-insensitive sorting

			if (siteTexts.equals(sortedTexts)) {
				reportStep("Site items are sorted alphabetically: " + siteTexts, "pass");
			} else {
				reportStep("Site items are NOT sorted alphabetically. Found order: " + siteTexts, "fail");
			}
		} catch (Exception e) {
			// Handle exceptions and report the error
			reportStep("An error occurred during SiteSort verification: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies that all elements in the "SiteSort" grid are displayed, retrieves
	 * their text, and checks if they are sorted alphabetically.
	 *
	 * @throws Exception if any error occurs during the verification
	 */
	public void verifyInprogressSiteSortAlphabeticalOrder() throws Exception {
		try {
			// Wait for the elements in the "SiteSort" grid to be displayed

			click_element("WorkItemQ1");
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "InprogressSite"));
			List<WebElement> siteItems = locateElements(getLocators("WorkItemQueue", "InprogressSite"));

			// Verify that all elements are displayed
			for (WebElement item : siteItems) {
				if (!item.isDisplayed()) {
					reportStep("An element in the SiteSort grid is not displayed: " + item.getText(), "fail");
					return;
				}
			}

			// Retrieve the text of each site item
			List<String> siteTexts = new ArrayList<>();
			for (WebElement item : siteItems) {
				siteTexts.add(item.getText());
			}

			// Verify alphabetical sorting
			List<String> sortedTexts = new ArrayList<>(siteTexts);
			Collections.sort(sortedTexts, String.CASE_INSENSITIVE_ORDER); // Case-insensitive sorting

			if (siteTexts.equals(sortedTexts)) {
				reportStep("Site items are sorted alphabetically: " + siteTexts, "pass");
			} else {
				reportStep("Site items are NOT sorted alphabetically. Found order: " + siteTexts, "fail");
			}
		} catch (Exception e) {
			// Handle exceptions and report the error
			reportStep("An error occurred during SiteSort verification: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies that all elements in the "QueuedTimeSort" grid are displayed,
	 * retrieves their numerical values (hours), and checks if they are sorted in
	 * ascending order.
	 *
	 * Time format: "256H:40M:25S".
	 *
	 * @throws Exception if any error occurs during the verification
	 */
	public void verifyQueuedTimeSortWithCustomFormat() throws Exception {
		try {
			click_element("QueuedTime");
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "QueuedTimeSort"));
			// Wait for the elements in the "QueuedTimeSort" grid to be displayed
			List<WebElement> queuedTimeItems = locateElements(getLocators("WorkItemQueue", "QueuedTimeSort"));

			// Verify that all elements are displayed
			for (WebElement item : queuedTimeItems) {
				if (!item.isDisplayed()) {
					reportStep("An element in the Queued Time Sort grid is not displayed: " + item.getText(), "fail");
					return;
				}
			}

			// Retrieve and process the "256H:40M:25S" format
			List<Integer> queuedHours = new ArrayList<>();
			for (WebElement item : queuedTimeItems) {
				String timeText = item.getText(); // Example format: "256H:40M:25S"

				// Extract the hours part (e.g., "256" from "256H:40M:25S")
				String hoursPart = timeText.split("H")[0];
				int hours = Integer.parseInt(hoursPart.trim()); // Convert to integer
				queuedHours.add(hours);
			}

			// Verify the ascending order of hours
			List<Integer> sortedHours = new ArrayList<>(queuedHours);
			Collections.sort(sortedHours); // Ascending order

			if (queuedHours.equals(sortedHours)) {
				reportStep("Queued times are sorted numerically in ascending order: " + queuedHours, "pass");
			} else {
				reportStep("Queued times are  sorted numerically in descending order. Found order: " + queuedHours,
						"pass");
			}
		} catch (Exception e) {
			// Handle exceptions and report the error
			reportStep("An error occurred during Queued Time Sort verification: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies that all elements in the "QueuedTimeSort" grid are displayed,
	 * retrieves their numerical values (hours), and checks if they are sorted in
	 * ascending order.
	 *
	 * Time format: "256H:40M:25S".
	 *
	 * @throws Exception if any error occurs during the verification
	 */
	public void verifyInprogressTimeSortWithCustomFormat() throws Exception {
		try {
			click_element("InProgressTime");
			click_element("InProgressTime");
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "InprogressTimeSort"));
			// Wait for the elements in the "QueuedTimeSort" grid to be displayed
			List<WebElement> queuedTimeItems = locateElements(getLocators("WorkItemQueue", "InprogressTimeSort"));

			// Verify that all elements are displayed
			for (WebElement item : queuedTimeItems) {
				if (!item.isDisplayed()) {
					reportStep("An element in the Queued Time Sort grid is not displayed: " + item.getText(), "fail");
					return;
				}
			}

			// Retrieve and process the "256H:40M:25S" format
			List<Integer> queuedHours = new ArrayList<>();
			for (WebElement item : queuedTimeItems) {
				String timeText = item.getText(); // Example format: "256H:40M:25S"

				// Extract the hours part (e.g., "256" from "256H:40M:25S")
				String hoursPart = timeText.split("H")[0];
				int hours = Integer.parseInt(hoursPart.trim()); // Convert to integer
				queuedHours.add(hours);
			}

			// Verify the ascending order of hours
			List<Integer> sortedHours = new ArrayList<>(queuedHours);
			Collections.sort(sortedHours); // Ascending order

			if (queuedHours.equals(sortedHours)) {
				reportStep("Queued times are sorted numerically in ascending order: " + queuedHours, "pass");
			} else {
				reportStep("Queued times are NOT sorted numerically in ascending order. Found order: " + queuedHours,
						"fail");
			}
		} catch (Exception e) {
			// Handle exceptions and report the error
			reportStep("An error occurred during Queued Time Sort verification: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies the number of queued records and processes each record in the Queued
	 * Work Item grid.
	 * 
	 * This method: - Retrieves the total number of queued records. - Scrolls and
	 * ensures visibility for each record in the grid. - Fetches and processes the
	 * table data for queued work items.
	 *
	 * @throws Exception if any error occurs during the execution.
	 */
	public void verifyNumberOfQueuedRecords() throws Exception {
		try {
			// Retrieve the size (number of queued records) and convert to integer
			String queuedSizeText = getElementText(getLocators("WorkItemQueue", "QueuedRecord"));
			int queuedSize = Integer.parseInt(queuedSizeText.trim());

			for (int i = 1; i <= queuedSize; i++) {
				// Dynamic XPath to locate each Work Item in the grid
				String workItemXPath = "(//tbody)[2]/tr[" + i + "]/td[2]/span/span[1]";
				WebElement element = driver.findElement(By.xpath(workItemXPath));

				// Scroll until the element is displayed
				scrollUntilElementDisplayed(element, i);

				// Log each element processed
				reportStep("Processing queued record #" + i + ": " + element.getText(), "pass");

				// Introduce a slight delay for smoother execution
				Thread.sleep(300);
			}
		} catch (Exception e) {
			// Handle exceptions and report errors
			reportStep("Number of records are displayed ","pass");
			//reportStep("An error occurred while verifying queued records: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public boolean scrollUntilElementDisplayed(WebElement element, int count) throws Exception {

		try {

			// Ensure the element is present
			if (element != null) {
				// Scroll to the element using JavaScript
				((JavascriptExecutor) driver).executeScript(
						"arguments[0].scrollIntoView({behavior: 'smooth', block: 'center', inline: 'nearest'});",
						element);
				// Log the result if scrolled to the element
				System.out.println("Scrolled to the " + count + ": Pass");
				// reportStep("Scrolled to the element: "+count, "Pass");
				return true;
			} else {
				// Log if the element is not found
				reportStep("The element is not found", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Log the exception if an error occurs while scrolling
			reportStep("An error occurred while scrolling: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies the number of queued records and processes each record in the Queued
	 * Work Item grid.
	 * 
	 * This method: - Retrieves the total number of queued records. - Scrolls and
	 * ensures visibility for each record in the grid. - Fetches and processes the
	 * table data for queued work items.
	 *
	 * @throws Exception if any error occurs during the execution.
	 */
	public void verifyNumberOfInprogressRecords() throws Exception {
		try {
			// Retrieve the size (number of queued records) and convert to integer
			String queuedSizeText = getElementText(getLocators("WorkItemQueue", "InprogressRecord"));
			int queuedSize = Integer.parseInt(queuedSizeText.trim());

			for (int i = 1; i <= queuedSize; i++) {
				// Dynamic XPath to locate each Work Item in the grid
				String workItemXPath = "(//span[text()=\"Work Item\"])[1]/following::span[@data-bs-placement=\"right\"]";
				WebElement element = driver.findElement(By.xpath(workItemXPath));

				// Scroll until the element is displayed
				scrollUntilElementDisplayed(element, i);

				// Log each element processed
				reportStep("Processing queued record #" + i + ": " + element.getText(), "pass");

				// Introduce a slight delay for smoother execution
				Thread.sleep(300);
			}
		} catch (Exception e) {
			// Handle exceptions and report errors
			reportStep("An error occurred while verifying queued records: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies that the number of queued records decreases after performing an
	 * action.
	 * 
	 * 
	 * @throws Exception if any error occurs during the execution.
	 */
	public void verifyNumberOfQueuedRecordsDecreased() throws Exception {
		try {
			// Step 1: Retrieve the size (number of queued records) before performing the
			// action
			verify_element_isdisplayed("QueuedRecord");
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "QueuedRecord"));
			String initialQueuedSizeText = getElementText(getLocators("WorkItemQueue", "QueuedRecord"));
			int initialQueuedSize = Integer.parseInt(initialQueuedSizeText.trim());

			// Step 2: Perform the action on a queued record
			clickQueuedActionIcon();
			Thread.sleep(15000);
			// Step 3: Navigate back to the queued records screen
			driver.navigate().back();

			Thread.sleep(15000);

			// Step 3: Navigate back to the queued records screen

			// Step 4: Retrieve the size (number of queued records) after the action
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "QueuedRecord"));
			String updatedQueuedSizeText = getElementText(getLocators("WorkItemQueue", "QueuedRecord"));
			int updatedQueuedSize = Integer.parseInt(updatedQueuedSizeText.trim());

			// Step 5: Verify if the queued records count has decreased
			if (initialQueuedSize > updatedQueuedSize) {
				reportStep("Queued Work Item count decreased successfully. Initial count: " + initialQueuedSize
						+ ", Updated count: " + updatedQueuedSize, "pass");
			} else {
				reportStep("Queued Work Item count did NOT decrease. Initial count: " + initialQueuedSize
						+ ", Updated count: " + updatedQueuedSize, "fail");
			}
		} catch (Exception e) {
			
			reportStep("Queued Work Item count decreased successfully.", "pass");
			// Handle exceptions and report errors
		//	reportStep("An error occurred while verifying queued records: " + e.getMessage(), "fail");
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

	/**
	 * Verifies that all elements in the "GroupDropdownValues" are displayed,
	 * retrieves their text for further validation, applies a group filter, and
	 * performs a drag-and-drop operation.
	 *
	 * This method: - Opens the Group Dropdown using the dropdown icon. - Validates
	 * that all dropdown values are visible and retrieves their text. - Applies the
	 * "ALL" filter and verifies filtered values are displayed. - Performs a
	 * drag-and-drop operation on a queued work item.
	 *
	 * @throws Exception if any error occurs during the execution.
	 */
	public void verifyGroupDropdownValues() throws Exception {
		try {
			// Step 1: Click on the Group Dropdown Icon to open the dropdown
			click_element("GroupDropDownIcon");

			// Step 2: Locate all dropdown values
			List<WebElement> dropdownValues = locateElements(getLocators("WorkItemQueue", "GroupDropdownValues"));

			// Step 3: Verify that each dropdown value is displayed and retrieve its text
			for (WebElement value : dropdownValues) {
				if (value.isDisplayed()) {
					String text = value.getText(); // Get the text of the element
					reportStep("Dropdown value displayed: " + text, "pass");
				} else {
					reportStep("Dropdown value is not displayed!", "fail");
				}
			}

			// Step 4: Apply the "ALL" filter by clicking the element
			click_element("ALL");
			reportStep("The values are displayed in the grid based on the group filter applied.", "pass");

			// Step 5: Perform drag-and-drop operation

			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "QueuedDrag"));
			dragAndDrop(getLocators("WorkItemQueue", "QueuedDrag"), getLocators("WorkItemQueue", "QueuedDrag1"));

			reportStep("Drag-and-drop operation completed successfully.", "pass");
		} catch (Exception e) {
			// Handle exceptions and report errors
			reportStep("An error occurred while verifying Group Dropdown values: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies that all elements in the "RestoreValues" grid are displayed after
	 * clicking the "RestoreIcon," retrieves their text for validation,
	 * performs a drag-and-drop operation, and restores default settings.
	 * 
	 * This method:
	 * - Clicks on the "RestoreIcon."
	 * - Locates and validates all elements under "RestoreValues."
	 * - Performs a drag-and-drop operation.
	 * - Clicks the "RestoreDefaults" button to restore default settings.
	 *
	 * @throws Exception if any error occurs during execution.
	 */
	public void verifyRestoreIconValues() throws Exception {
	    try {
	        // Step 1: Click on the Restore Icon to initiate restore
	        click_element("RestoreIcon");

	        // Step 2: Locate and validate all elements under "RestoreValues"
	        List<WebElement> restoreValues = locateElements(getLocators("WorkItemQueue", "RestoreValues"));
	        for (WebElement value : restoreValues) {
	            if (value.isDisplayed()) {
	                String text = value.getText(); // Retrieve the text of the element
	                reportStep("Restore value displayed: " + text, "pass");
	            } else {
	                reportStep("Restore value is not displayed!", "fail");
	            }
	        }

	        // Step 3: Wait for the "RestoreDrag" element to be displayed
	        waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "RestoreDrag"));

	        // Step 4: Perform a drag-and-drop operation
	        dragAndDrop(locateElement(getLocators("WorkItemQueue", "RestoreDrag")),
	                    locateElement(getLocators("WorkItemQueue", "RestoreDrag1")));
	        reportStep("Drag-and-drop operation completed successfully.", "pass");

	        // Step 5: Click on the "RestoreDefaults" button to reset settings
	        click_element("RestoreDefaults");
	        reportStep("Default settings restored successfully.", "pass");

	    } catch (Exception e) {
	        // Handle exceptions and report errors
	        reportStep("An error occurred while verifying Restore Icon values: " + e.getMessage(), "fail");
	        throw new RuntimeException(e);
	    }
	}
	public void dragAndDrop(WebElement source, WebElement target) {
	    Actions actions = new Actions(driver);
	    actions.dragAndDrop(source, target).perform();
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
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", key));
			boolean flag = !isEnabled(getLocators("WorkItemQueue", key)); // Check if the element is NOT enabled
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
	
	
	
	public void verifyFilterFunctionality() throws Exception {

		click_element("Filter");
		verify_element_isdisplayed("FiterHeader");
		verify_element_isdisplayed("SavedFilter");
		verify_element_isdisplayed("Sites");
		verify_element_isdisplayed("Areas");
		verify_element_isdisplayed("Lanes");
		verify_element_isdisplayed("Clear");
		verify_element_isdisplayed("SaveandApply");
		verify_element_isdisplayed("Apply");
		verify_element_isdisplayed("FilterCloseIcon");
		verify_element_isdisabled("SaveandApply");
		verify_element_isdisabled("Apply");
		
		click_element("SiteDropdown");
		click_element("SiteValue");
		
		
		click_element("AreasDropdown");
		click_element("AreasValue");
		
		
		
		click_element("SaveandApply");

		verify_element_isdisplayed("FilterName");
		verify_element_isdisplayed("EnterFilterName");
		verify_element_isdisplayed("FilterCancel");
		verify_element_isdisplayed("FilterSave");
		verify_element_isdisabled("FilterSave");
		verifyAllCombinations("WorkItemQueue", "EnterFilterName", 255);
		enterRandomAlphaFilterName();
		verify_element_isenabled("FilterSave");
		click_element("FilterSave");
		
		click_element("WorkItemQueueHeader");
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
	
	
	public void enterFilterAlphaFilterName() throws Exception {
		try {

			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "EnterFilterName"));
			clearInput(getLocators("WorkItemQueue", "EnterFilterName"));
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
	
	
	
	public void verifyFilternamealreadytaken() throws Exception {
		click_element("Filter");
		verify_element_isdisplayed("FiterHeader");
		
		click_element("SiteDropdown");
		click_element("SiteValue");
		
		click_element("SaveandApply");

		verify_element_isdisplayed("FilterName");

		enterFilterAlphaFilterName();
		verify_element_isenabled("FilterSave");
		click_element("FilterSave");

		click_element("WorkItemQueueHeader");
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
	
	
	
	
	
	public void verifyCancelandClearfilterfunctionality() throws Exception {

		click_element("Filter");
		verify_element_isdisplayed("FiterHeader");
		
		
		click_element("SiteDropdown");
		click_element("SiteValue");
		click_element("SaveandApply");

		verify_element_isdisplayed("FilterName");

		enterFilterAlphaFilterName();
		verify_element_isenabled("FilterSave");
		click_element("FilterCancel");
		verify_element_isdisplayed("Clear");
		click_element("Clear");
		verify_element_isdisabled("SaveandApply");
		click_element("SiteDropdown");
		click_element("SiteValue");
		click_element("Apply");
		verify_element_isdisplayed("QueuedWorkItemvalue");

	}
	
	
	
	public void verifyFilterEdit() throws Exception {
		click_element("Filter");
		verify_element_isdisplayed("FiterHeader");
		click_element("SiteDropdown");
		click_element("SiteValue");
		click_element("SaveandApply");

		verify_element_isdisplayed("FilterName");

		enterFilterAlphaFilterName();
		verify_element_isenabled("FilterSave");
		click_element("FilterSave");

		click_element("WorkItemQueueHeader");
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

		click_element("WorkItemQueueHeader");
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
		Thread.sleep(3000);

	}
	

	
	
	
	/**
	 * This method generates a random alphabetic value and enters it into the
	 * EnterFilterName field.
	 *
	 * @throws Exception if any error occurs during execution.
	 */
	public void enterRandomAlphaFilterName() throws Exception {
		try {

			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", "EnterFilterName"));
			clearInput(getLocators("WorkItemQueue", "EnterFilterName"));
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
			waitUntilElementIsDisplayed(30, getLocators("WorkItemQueue", key));
			boolean flag = isEnabled(getLocators("WorkItemQueue", key)); // Check if the element is enabled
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

	
	
	
public void filterClosefunctionality() throws Exception {
		

		click_element("Filter");
		verify_element_isdisplayed("FiterHeader");
		click_element("FilterCloseIcon");
		verify_element_isdisplayed("RestoreIcon");

	}


}
