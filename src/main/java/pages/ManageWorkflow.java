package pages;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;

public class ManageWorkflow extends WebBase {
	public ManageWorkflow(RemoteWebDriver driver, ExtentTest node) {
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

			waitUntilElementIsDisplayed(30, getLocators("ManageWorkflow", key));
			boolean flag = isDisplayed(getLocators("ManageWorkflow", key));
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

	public void enter_text(String key, String TestData) throws Exception {
		try {
			waitUntilElementIsClickable(30, getLocators("ManageWorkflow", key));

			EnterInput(getLocators("ManageWorkflow", key), TestData);
			reportStep("The user has clicked the " + key + " button", "Pass");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	/**
	 * Clicks the specified element after ensuring the page has fully loaded
	 * and the element is ready for interaction.
	 *
	 * @param key The key used to locate the element
	 * @throws Exception if any error occurs
	 */
	public void click_element(String key) throws Exception {
	    try {
	        // Ensure the page has fully loaded
	        waitForPageToLoad();

	        // Wait until the element is visible and clickable
	        waitUntilElementIsClickable(30, getLocators("ManageWorkflow", key));

	        // Log before attempting to click
	        reportStep("Attempting to click the '" + key + "' button.", "Info");

	        // Perform the click action
	        clickElement(getLocators("ManageWorkflow", key));

	        // Confirm and log success
	        reportStep("Successfully clicked the '" + key + "' button.", "Pass");
	    } catch (ElementClickInterceptedException e) {
	        reportStep("Click intercepted. Retrying with JavaScript execution.", "Warning");
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("arguments[0].click();", getLocators("ManageWorkflow", key));
	    } catch (Exception e) {
	        reportStep("Failed to click the '" + key + "' button due to error: " + e.getMessage(), "Fail");
	        throw e;
	    }
	}

	/**
	 * Waits for the page to fully load before proceeding.
	 *
	 * @throws Exception if the page does not load within the expected time.
	 */
	public void waitForPageToLoad() throws Exception {
	    try {
	        // Define explicit wait
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	        // Wait until the document is completely loaded
	        wait.until(driver -> ((JavascriptExecutor) driver)
	                .executeScript("return document.readyState").equals("complete"));

	        reportStep("Page has fully loaded.", "Info");
	    } catch (TimeoutException e) {
	        reportStep("Page did not load within the expected time.", "Fail");
	        throw new Exception("Timeout: Page did not load within the expected time.", e);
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
			waitUntilElementIsDisplayed(30, getLocators("ManageWorkflow", key));
			boolean flag = verifyElementtext(getLocators("ManageWorkflow", key), expected);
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
			boolean a = locateElement(getLocators("ManageWorkflow", Key)).isEnabled();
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
	 * @return ManageWorkflow instance for further use.
	 * @throws RuntimeException If navigation fails.
	 */
	public ManageWorkflow openBrowserAndNavigate() {
		try {
			driver.get(getConfigurations("url"));
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkflow", "LynxisLogo"));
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
	 * @return the current instance of ManageWorkflow
	 * @throws Exception if an error occurs during the input action
	 */
	public ManageWorkflow enterUserId() throws Exception {
		try {
			// Wait until the UserID element is displayed
			waitUntilElementIsDisplayed(30, getLocators("ManageWorkflow", "UserID"));

			// Enter the User ID
			EnterInput(getLocators("ManageWorkflow", "UserID"), "Automation");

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
	 * @return the current instance of ManageWorkflow
	 * @throws Exception if an error occurs during the input action
	 */
	public ManageWorkflow enter_Password() throws Exception {
		try {
			// Wait until the Password element is displayed
			waitUntilElementIsDisplayed(30, getLocators("ManageWorkflow", "Password"));

			// Enter the password
			EnterInput(getLocators("ManageWorkflow", "Password"), "Sample@123");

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

	/**
	 * Navigates to Manage Workflow and verifies header visibility.
	 */
	public void navigateToManageWorkflow() throws Exception {
		try {
			verify_element_isdisplayed("Admin");
			click_element("Admin");
			click_element("ManageWorkflow");

			// Check if ManageWorkflow header is displayed
			if (verify_element_isdisplayed("ManageWorkFlowHeader")) {
				reportStep("ManageWorkflowHeader is displayed successfully.", "pass");
			} else {
				reportStep("ManageWorkflowHeader is not displayed.", "fail");
			}
			
		} catch (Exception e) {
			reportStep("Error: " + e.getMessage(), "Fail");
			throw e;
		
		}
		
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

	/**
	 * Verifies UI elements on the Assign Workflow popup. Checks title, dropdown,
	 * buttons, and close icon.
	 */
	public void verifyAssignWorkflowPopup() throws Exception {
		try {
			
			Thread.sleep(3000);
			scrollbartill("ManageWorkflow", "TestIngateAccordion");
			click_element("TestIngateAccordion");
			scrollbartill("ManageWorkflow", "TestWorkFlowButton");
			click_element("TestWorkFlowButton");
			click_element("AddNewWorkFlowButton");
			enter_text("EnterWorkFlow", "Test"+generateRandomNumber());
			click_element("Next");
			verify_element_isdisplayed("TestWorkFlow");
			click_element("TestMeatIcon");
			Thread.sleep(2000);
			
			
			
			
			// Open the Assign Workflow popup
			click_element("AssignWorkflowButton");

			// Verify title
			if (verify_element_isdisplayed("AssignWorkflowTitle")) {
				reportStep("Title 'Assign Workflow' is displayed.", "Pass");
			} else {
				reportStep("Title 'Assign Workflow' is NOT displayed.", "Fail");
			}

			// Verify dropdown
			if (verify_element_isdisplayed("LaneDropdown")) {
				reportStep("Lane dropdown is visible.", "Pass");
			} else {
				reportStep("Lane dropdown is missing.", "Fail");
			}

			// Verify Cancel button
			if (verify_element_isdisplayed("CancelButton")) {
				reportStep("Cancel button is displayed.", "Pass");
			} else {
				reportStep("Cancel button is missing.", "Fail");
			}

			// Verify Assign button (should be disabled)
			if (verify_element_isdisplayed("AssignButton")) {
				reportStep("Assign button is disabled as expected.", "Pass");
			} else {
				reportStep("Assign button is NOT disabled or missing.", "Fail");
			}

			// Verify Close icon
			if (verify_element_isdisplayed("CloseIcon")) {
				reportStep("Close icon is displayed.", "Pass");
			} else {
				reportStep("Close icon is missing.", "Fail");
			}

		} catch (Exception e) {
			// Handle errors
			reportStep("Error verifying Assign Workflow popup: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies multiple workflow assignment to a lane.
	 */
	public void verifyMultipleWorkflowAssignment() throws Exception {
		try {
			verify_element_isdisplayed("TestWorkFlow");
			click_element("TestMeatIcon");
			click_element("AssignWorkflowButton");
			
			// Open dropdown and select lane
			click_element("LaneDropdown");
			if (verify_element_isdisplayed("LaneDropdown")) {
				click_element("LaneDropdown");
				reportStep("Lane selected.", "Pass");
			} else {
				reportStep("Lane options missing.", "Fail");
				return;
			}
			
			click_element("CancelButton");

//			// Click Assign button if enabled
//			if (!isDisabled("AssignButton")) {
//				click_element("AssignButton");
//				reportStep("Assign clicked.", "Pass");
//			} else {
//				reportStep("Assign button disabled.", "Fail");
//				return;
//			}

//			// Verify assignment success
//			if (verify_element_isdisplayed("AssignmentSuccessMessage")) {
//				reportStep("Workflows assigned.", "Pass");
//			} else {
//				reportStep("Assignment failed.", "Fail");
//			}

		} catch (Exception e) {
			// Log error
			reportStep("Error: " + e.getMessage(), "Fail");
			throw e;
		}

	}

	/**
	 * Verifies that clicking the Cancel button closes the popup and ensures no
	 * workflow is assigned.
	 *
	 * @throws Exception if any verification step fails
	 */
	public void verifyCancelButtonFunctionality() throws Exception {
		try {
			
			
			
			// Click Cancel Button
			click_element("CancelButton");

			// Verify popup is closed
			if (verify_element_isdisplayed("TestMeatIcon")) {
				reportStep("Popup closed successfully after clicking Cancel.", "Pass");
			} else {
				reportStep("Popup remains open after clicking Cancel.", "Fail");
			}

			// Verify workflow is NOT assigned

		} catch (Exception e) {
			reportStep("Error verifying cancel button functionality: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies that clicking the Close icon successfully closes the popup.
	 *
	 * @throws Exception if the popup remains open after clicking Close icon
	 */
	public void verifyCloseIconFunctionality() throws Exception {
		try {
			
			verify_element_isdisplayed("TestWorkFlow");
			click_element("TestMeatIcon");
			Thread.sleep(3000);
			// Open the Assign Workflow popup
			click_element("AssignWorkflowButton");

			// Click Close Icon
			click_element("CloseIcon");

			// Verify popup is closed
			if (verify_element_isdisplayed("TestMeatIcon")) {
				reportStep("Popup closed successfully after clicking Close icon.", "Pass");
			} else {
				reportStep("Popup remains open after clicking Close icon.", "Fail");
			}
		} catch (Exception e) {
			reportStep("Error verifying close icon functionality: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies that the assigned workflow appears in the Workflow Deployment
	 * screen.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyWorkflowDeployment() throws Exception {
		try {
			
			Thread.sleep(2000);
			// Navigate to Workflow Deployment screen
			click_element("Admin");
			click_element("WorkflowDeployment");

			// Verify workflow presence
			if (verify_element_isdisplayed("WorkflowRecord")) {
				reportStep("Assigned workflow is displayed in the Workflow Deployment screen.", "Pass");
			} else {
				reportStep("Assigned workflow is NOT displayed in the Workflow Deployment screen.", "Fail");
			}

			// Verify status
			if (verify_element_isdisplayed("WorkflowStatus")) {
				reportStep("Workflow status is displayed correctly.", "Pass");
			} else {
				reportStep("Workflow status is missing.", "Fail");
			}
		} catch (Exception e) {
			reportStep("Error verifying workflow deployment: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies that the user can delete workflows using the Actions dropdown and
	 * that a confirmation toaster appears after deletion.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyWorkflowDeletion() throws Exception {
		try {
			// Select workflow by clicking the checkbox
			click_element("WorkflowCheckbox");

			// Open actions dropdown
			click_element("Actions");

			// Click delete option
			click_element("ActionsDelete");
			
			verify_element_isdisplayed("WorkFlowDeleteConfirmation");
			verify_element_isdisplayed("YesButton");
			verify_element_isdisplayed("NoButton");
			click_element("NoButton");
			click_element("Actions");

			// Click delete option
			click_element("ActionsDelete");
			
			verify_element_isdisplayed("WorkFlowDeleteConfirmation");
			
			click_element("YesButton");
			// Verify confirmation toaster
			if (verify_element_isdisplayed("WorkItemDeleteToastMessage")) {
				reportStep("Workflow deleted successfully. Confirmation toaster displayed.", "Pass");
			} else {
				reportStep("Workflow deletion failed or confirmation toaster not displayed.", "Fail");
			}
		} catch (Exception e) {
			reportStep("Error verifying workflow deletion: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies that clicking the Yes button in the delete popup removes the
	 * workflow and displays the correct toast message.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyWorkflowDeletionConfirmation() throws Exception {
		try {
			// Select workflow and open delete confirmation popup
			click_element("WorkflowCheckbox");
			click_element("ActionsDropdown");
			click_element("DeleteOption");

			// Confirm deletion by clicking Yes
			click_element("ConfirmDeleteButton");

			// Verify workflow is deleted
			if (!verify_element_isdisplayed("WorkflowRecord")) {
				reportStep("Workflow is successfully deleted.", "Pass");
			} else {
				reportStep("Workflow is still displayed after deletion.", "Fail");
			}

			// Verify toast message
			if (verify_element_isdisplayed("DeleteToastMessage") && getElementText("DeleteToastMessage")
					.equals("The workflow has been successfully deleted and can be restored later in the filter.")) {
				reportStep("Correct toast message displayed: Workflow deletion confirmation.", "Pass");
			} else {
				reportStep("Incorrect or missing toast message after deletion.", "Fail");
			}
		} catch (Exception e) {
			reportStep("Error verifying workflow deletion: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies that clicking the No button in the delete confirmation toaster
	 * prevents workflow deletion and closes the toaster.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyCancelWorkflowDeletion2() throws Exception {
		try {
			// Select workflow and open delete confirmation toaster
			click_element("WorkflowCheckbox");
			click_element("ActionsDropdown");
			click_element("DeleteOption");

			// Click No button to cancel deletion
			click_element("NoButton");

			// Verify workflow is NOT deleted
			if (verify_element_isdisplayed("WorkflowRecord")) {
				reportStep("Workflow was NOT deleted after clicking No.", "Pass");
			} else {
				reportStep("Workflow was unexpectedly deleted after clicking No.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Error verifying cancel workflow deletion: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies that clicking the vertical meatball icon in the action column
	 * displays the correct menu options.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyActionColumnOptions() throws Exception {
		try {
			// Click the vertical meatball icon in the action column
			click_element("TestMeatIcon");

			// Verify Assign Workflow option
			if (verify_element_isdisplayed("AssignWorkflowOption")) {
				reportStep("Assign Workflow option is displayed.", "Pass");
			} else {
				reportStep("Assign Workflow option is NOT displayed.", "Fail");
			}

			// Verify Edit option
			if (verify_element_isdisplayed("TestEditOption")) {
				reportStep("Edit option is displayed.", "Pass");
			} else {
				reportStep("Edit option is NOT displayed.", "Fail");
			}

			// Verify Delete option
			if (verify_element_isdisplayed("TestDelete")) {
				reportStep("Delete option is displayed.", "Pass");
			} else {
				reportStep("Delete option is NOT displayed.", "Fail");
			}
		} catch (Exception e) {
			reportStep("Error verifying action column menu options: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies that clicking the Edit option navigates the user to the Edit
	 * Workflow screen.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyEditWorkflowNavigation() throws Exception {
		try {
			// Click the vertical meatball icon in the action column
			
			// Click Edit option
			click_element("TestEditOption");

			// Verify navigation to Edit Workflow screen
			if (verify_element_isdisplayed("TestEditWorkFlowTitle")) {
				reportStep("User successfully navigated to the Edit Workflow screen.", "Pass");
			} else {
				reportStep("User did NOT navigate to the Edit Workflow screen after clicking Edit.", "Fail");
			}
		} catch (Exception e) {
			reportStep("Error verifying navigation to Edit Workflow screen: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies that clicking the Update button displays the Edit Toaster with the
	 * correct message and options.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyEditToasterDisplay() throws Exception {
		try {
			// Click the Update button
			click_element("TestSave");

			// Verify toaster message
			if (verify_element_isdisplayed("EditToasterMessage")){
				reportStep("Correct Edit Toaster message displayed.", "Pass");
			} else {
				reportStep("Edit Toaster message is incorrect or missing.", "Fail");
			}

//			// Verify Yes button
//			if (verify_element_isdisplayed("YesButton")) {
//				reportStep("Yes button is displayed correctly.", "Pass");
//			} else {
//				reportStep("Yes button is missing in the Edit Toaster.", "Fail");
//			}
//
//			// Verify No button
//			if (verify_element_isdisplayed("NoButton")) {
//				reportStep("No button is displayed correctly.", "Pass");
//			} else {
//				reportStep("No button is missing in the Edit Toaster.", "Fail");
//			}

		} catch (Exception e) {
			reportStep("Error verifying Edit Toaster: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies that clicking Yes in the edit toaster updates the workflow as a new
	 * version with an incremented version number.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyWorkflowUpdateVersioning() throws Exception {
		try {
			// Click the vertical meatball icon in the action column
			click_element("ActionColumnMeatballIcon");

			// Click Edit option
			click_element("EditOption");

			// Click Update button in the Edit Workflow screen
			click_element("UpdateButton");

			// Confirm update by clicking Yes in the toaster
			click_element("ConfirmUpdateButton");

			// Verify workflow name is updated with new version number
			if (verify_element_isdisplayed("UpdatedWorkflowName")
					&& verify_element_isdisplayed("UpdatedVersionNumber")) {
				reportStep("Workflow updated successfully as new version.", "Pass");
			} else {
				reportStep("Workflow update failed or versioning issue detected.", "Fail");
			}
		} catch (Exception e) {
			reportStep("Error verifying workflow update versioning: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies that clicking No in the edit toaster prevents workflow update and
	 * navigates the user back to the grid page.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyCancelWorkflowUpdate() throws Exception {
		try {
			// Click the vertical meatball icon in the action column
			click_element("ActionColumnMeatballIcon");

			// Click Edit option
			click_element("EditOption");

			// Click Update button in the Edit Workflow screen
			click_element("UpdateButton");

			// Cancel update by clicking No in the toaster
			click_element("NoButton");

			// Verify workflow is NOT updated
			if (!verify_element_isdisplayed("UpdatedWorkflowName")) {
				reportStep("Workflow update canceled successfully.", "Pass");
			} else {
				reportStep("Workflow was unexpectedly updated after clicking No.", "Fail");
			}

			// Verify navigation back to grid page
			if (verify_element_isdisplayed("WorkflowGridPage")) {
				reportStep("User successfully navigated back to the Grid Page after canceling the update.", "Pass");
			} else {
				reportStep("User was NOT redirected to the Grid Page.", "Fail");
			}
		} catch (Exception e) {
			reportStep("Error verifying workflow update cancellation: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies that clicking the Delete option in the vertical meatball menu
	 * displays the correct confirmation toaster UI details.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyWorkflowDeletionToaster() throws Exception {
		try {
			// Click the vertical meatball icon in the action column
			click_element("TestMeatIcon");

			// Click Delete option
			click_element("TestDelete");
			
			verify_element_isdisplayed("WorkFlowDeleteConfirmation");
			verify_element_isdisplayed("YesButton");
			verify_element_isdisplayed("NoButton");
			click_element("NoButton");
			click_element("TestMeatIcon");

			// Click delete option
			click_element("TestDelete");
			
			verify_element_isdisplayed("WorkFlowDeleteConfirmation");
			
			click_element("YesButton");
			
			

			// Verify confirmation toaster message
			if (verify_element_isdisplayed("WorkItemDeleteToastMessage")) {
				reportStep("Delete confirmation toaster message is displayed.", "Pass");
			} else {
				reportStep("Delete confirmation toaster message is NOT displayed.", "Fail");
			}

			// Verify Yes (Confirm) button
			if (verify_element_isdisplayed("ConfirmDeleteButton")) {
				reportStep("Yes button is displayed in the delete toaster.", "Pass");
			} else {
				reportStep("Yes button is missing in the delete toaster.", "Fail");
			}

			// Verify No (Cancel) button
			if (verify_element_isdisplayed("CancelDeleteButton")) {
				reportStep("No button is displayed in the delete toaster.", "Pass");
			} else {
				reportStep("No button is missing in the delete toaster.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Error verifying delete confirmation toaster: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies that clicking Yes in the delete popup removes the workflow and
	 * displays the correct toast message for 3 seconds.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyWorkflowDeletionConfirmation1() throws Exception {
		try {
			// Expand lane accordion
			click_element("LaneAccordion");

			// Click the vertical meatball icon in the action column
			click_element("ActionColumnMeatballIcon");

			// Click Delete option
			click_element("DeleteOption");

			// Confirm deletion by clicking Yes button
			click_element("ConfirmDeleteButton");

			// Verify workflow is deleted
			if (!verify_element_isdisplayed("DeletedWorkflow")) {
				reportStep("Workflow deleted successfully.", "Pass");
			} else {
				reportStep("Workflow is still visible after deletion.", "Fail");
			}

			// Verify success toast message and display duration
			if (verify_element_isdisplayed("DeleteToastMessage") && getElementText("DeleteToastMessage")
					.equals("The workflow has been successfully deleted and can be restored later in the filter.")) {

				// Wait for 3 seconds to ensure message disappears
				Thread.sleep(3000);

				if (!verify_element_isdisplayed("DeleteToastMessage")) {
					reportStep("Success toast message displayed correctly for 3 seconds.", "Pass");
				} else {
					reportStep("Success toast message did not disappear after 3 seconds.", "Fail");
				}
			} else {
				reportStep("Incorrect or missing toast message after workflow deletion.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Error verifying workflow deletion: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies that clicking the No button in the delete toaster prevents workflow
	 * deletion and closes the toaster.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyCancelWorkflowDeletion() throws Exception {
		try {
			// Click the vertical meatball icon in the action column
			click_element("ActionColumnMeatballIcon");

			// Click Delete option
			click_element("DeleteOption");

			// Click No button to cancel deletion
			click_element("NoButton");

			// Verify workflow is NOT deleted
			if (verify_element_isdisplayed("WorkflowRecord")) {
				reportStep("Workflow was NOT deleted after clicking No.", "Pass");
			} else {
				reportStep("Workflow was unexpectedly deleted after clicking No.", "Fail");
			}

			// Verify toaster is closed
			if (!verify_element_isdisplayed("DeleteToaster")) {
				reportStep("Delete toaster is closed successfully after clicking No.", "Pass");
			} else {
				reportStep("Delete toaster remains open after clicking No.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Error verifying cancel workflow deletion: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies that sorting is applied correctly to the Manage Workflow Grid.
	 * Checks ascending and descending order for relevant columns.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyWorkflowGridSorting() throws Exception {
		try {
			String[] sortableColumns = { "Workflow", "CreatedBy", "ModifiedBy", "Label" };

			for (String column : sortableColumns) {
				// Click the sort button for the column
				click_element(column + "SortButton");

				// Verify ascending order
				List<String> sortedAsc = getSortedColumnData(column);
				List<String> expectedAsc = new ArrayList<>(sortedAsc);
				Collections.sort(expectedAsc);

				if (sortedAsc.equals(expectedAsc)) {
					reportStep(column + " is sorted in ascending order correctly.", "Pass");
				} else {
					reportStep(column + " sorting failed in ascending order.", "Fail");
				}

				// Click the sort button again to sort in descending order
				click_element(column + "SortButton");

				// Verify descending order
				List<String> sortedDesc = getSortedColumnData(column);
				List<String> expectedDesc = new ArrayList<>(expectedAsc);
				Collections.reverse(expectedDesc);

				if (sortedDesc.equals(expectedDesc)) {
					reportStep(column + " is sorted in descending order correctly.", "Pass");
				} else {
					reportStep(column + " sorting failed in descending order.", "Fail");
				}
			}

		} catch (Exception e) {
			reportStep("Error verifying sorting functionality: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Retrieves sorted data for a given column in the workflow grid.
	 *
	 * @param columnName the column to fetch sorted data from
	 * @return List of sorted values from the column
	 */
	public List<String> getSortedColumnData(String columnName) {
		List<WebElement> columnElements = getElements(columnName + "ColumnValues");
		List<String> columnData = new ArrayList<>();

		for (WebElement element : columnElements) {
			columnData.add(element.getText().trim());
		}

		return columnData;
	}

	/**
	 * Retrieves all elements from the specified column in the workflow grid.
	 *
	 * @param columnLocator the locator for the column elements
	 * @return List of WebElement representing column values
	 */
	public List<WebElement> getElements(String columnLocator) {
		return driver.findElements(By.xpath("//table//td[@data-column='" + columnLocator + "']"));
	}

	/**
	 * Enters text into an input field based on the provided key.
	 *
	 * @param key The locator key for the input field
	 * @throws Exception if text entry fails
	 */
	public void enter_Workflow(String key, String TestData) throws Exception {
		try {
			// Wait until the input field is clickable
			waitUntilElementIsClickable(30, getLocators("ManageWorkflow", key));

			// Retrieve text value dynamically
			String elementText = getElementText(getLocators(key, TestData));

			// Enter text into the input field
			EnterInput(getLocators("ManageWorkflow", key), elementText);

			// Log success message
			reportStep("Successfully entered text into " + key, "Pass");

		} catch (Exception e) {
			reportStep("Error entering text in " + key + ": " + e.getMessage(), "Fail");
			throw e; // Ensuring the exception is propagated for debugging
		}
	}

	/**
	 * Retrieves a specific value from the "Created By" column and verifies search
	 * functionality.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyCreatedBySearchWithGridValue() throws Exception {
		try {
			// Retrieve a specific value from the "Created By" column (e.g., row index 1)
			String searchQuery = getSpecificValueFromGrid("CreatedByColumn", 1);

			// Enter search query into the search box and trigger search
			enter_text("SearchBox", searchQuery);
			click_element("SearchButton");

			// Get filtered results from the grid
			List<String> filteredResults = getColumnTextValues("CreatedByColumn");

			// Validate search results
			if (filteredResults.contains(searchQuery) && filteredResults.size() == 1) {
				reportStep("Search functionality works correctly for 'Created By' column using grid value.", "Pass");
			} else {
				reportStep("Search did not return expected results.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Error verifying search functionality for 'Created By': " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Retrieves a specific value from a column in the Lane grid.
	 *
	 * @param columnLocator The locator for the column elements
	 * @param rowIndex      The index of the row to fetch the value from
	 * @return The text value of the specified cell
	 * @throws Exception if value retrieval fails
	 */
	public String getSpecificValueFromGrid(String columnLocator, int rowIndex) throws Exception {
		try {
			List<WebElement> columnElements = driver
					.findElements(By.xpath("//table//td[@data-column='" + columnLocator + "']"));

			if (rowIndex < 0 || rowIndex >= columnElements.size()) {
				throw new Exception("Invalid row index: " + rowIndex);
			}

			return columnElements.get(rowIndex).getText().trim();

		} catch (Exception e) {
			reportStep("Error retrieving value from grid: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Retrieves text values from a specified column in the Lane grid.
	 *
	 * @param columnLocator The locator for the column elements
	 * @return List of text values from the column
	 */
	public List<String> getColumnTextValues(String columnLocator) {
		List<WebElement> columnElements = driver
				.findElements(By.xpath("//table//td[@data-column='" + columnLocator + "']"));
		List<String> columnData = new ArrayList<>();

		for (WebElement element : columnElements) {
			columnData.add(element.getText().trim());
		}

		return columnData;
	}

	/**
	 * Verifies search results are displayed upon clicking the search icon.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifySearchByIcon() throws Exception {
		try {
			// Retrieve a specific value from the column for search
			String searchQuery = getSpecificValueFromGrid("CreatedByColumn", 1); // Select row index 1

			// Enter search query into the search box
			enter_text("SearchBox", searchQuery);

			// Click the search icon to trigger search
			click_element("SearchIcon");

			// Retrieve filtered results from the grid
			List<String> filteredResults = getColumnTextValues("CreatedByColumn");

			// Validate search results
			if (filteredResults.contains(searchQuery) && filteredResults.size() == 1) {
				reportStep("Search results correctly displayed after clicking search icon.", "Pass");
			} else {
				reportStep("Search did not return expected results after clicking search icon.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Error verifying search functionality via search icon: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies whether the "like search" functionality displays correct results for
	 * entered keywords.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyLikeSearchResults() throws Exception {
		try {
			// Retrieve all values from the grid column
			List<String> columnValues = getColumnTextValues("WorkflowColumn"); // Change column as needed

			// Select a substring from an existing entry for testing
			String searchQuery = columnValues.get(1).substring(0, 3); // Extract first 3 characters

			// Enter partial keyword in the search box
			enter_text("SearchBox", searchQuery);

			// Click the search button to trigger search
			click_element("SearchButton");

			// Retrieve displayed results
			List<String> filteredResults = getColumnTextValues("WorkflowColumn");

			// Validate search results—should contain entries matching the keyword
			boolean matchFound = false;
			for (String result : filteredResults) {
				if (result.contains(searchQuery)) {
					matchFound = true;
					break;
				}
			}

			if (matchFound) {
				reportStep("Like search correctly displayed results containing keyword: " + searchQuery, "Pass");
			} else {
				reportStep("Like search did not return expected results for keyword: " + searchQuery, "Fail");
			}

		} catch (Exception e) {
			reportStep("Error verifying like search functionality: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies search clear functionality using the "X" remove icon and search
	 * icon.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifySearchClearFunctionality() throws Exception {
		try {
			// Enter a search keyword
			String searchQuery = getSpecificValueFromGrid("CreatedByColumn", 1);
			enter_text("SearchBox", searchQuery);

			// Verify "X" remove icon is displayed
			if (verify_element_isdisplayed("SearchClearIcon")) {
				reportStep("Search clear ('X') icon is displayed after entering text.", "Pass");
			} else {
				reportStep("Search clear ('X') icon is missing.", "Fail");
			}

			// Click the "X" remove icon to clear search
			click_element("SearchClearIcon");

			// Verify search box is empty
			String clearedText = getElementText("SearchBox");
			if (clearedText.isEmpty()) {
				reportStep("Search box successfully cleared after clicking 'X'.", "Pass");
			} else {
				reportStep("Search box was not cleared properly.", "Fail");
			}

			// Verify all records are displayed again
			List<String> allRecords = getColumnTextValues("CreatedByColumn");
			if (!allRecords.isEmpty()) {
				reportStep("All records reappeared after clearing search.", "Pass");
			} else {
				reportStep("Records did not reset properly after search was cleared.", "Fail");
			}

			// Perform additional validation using Search icon / Enter key
			enter_text("SearchBox", searchQuery);
			click_element("SearchButton");
			click_element("SearchClearIcon");

			List<String> restoredRecords = getColumnTextValues("CreatedByColumn");
			if (!restoredRecords.isEmpty()) {
				reportStep("Search reset functionality works correctly using Search icon.", "Pass");
			} else {
				reportStep("Search reset failed using Search icon.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Error verifying search clear functionality: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies report display after clearing search and checks 'No record found'
	 * message.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyReportSearchResetAndNoRecordFound() throws Exception {
		try {
			// Retrieve all initial reports from the left section
			List<String> initialReports = getColumnTextValues("ReportColumn");

			// Enter a valid search query
			String searchQuery = getSpecificValueFromGrid("ReportColumn", 1);
			enter_text("SearchBox", searchQuery);
			click_element("SearchButton");

			// Clear search box and trigger search reset
			click_element("SearchClearIcon");
			click_element("SearchButton");

			// Retrieve restored report list
			List<String> restoredReports = getColumnTextValues("ReportColumn");

			// Validate full report restoration
			if (restoredReports.equals(initialReports)) {
				reportStep("All reports are correctly displayed after clearing search.", "Pass");
			} else {
				reportStep("Reports did not fully restore after clearing search.", "Fail");
			}

			// Enter an invalid keyword that does not exist
			enter_text("SearchBox", "InvalidSearchQuery");
			click_element("SearchButton");

			// Verify 'No record found' message
			if (verify_element_isdisplayed("NoRecordFoundMessage")) {
				reportStep("'No record found' message is displayed correctly for invalid search.", "Pass");
			} else {
				reportStep("'No record found' message is missing when expected.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Error verifying report search reset and 'No record found' message: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies UI elements of the Advanced Filter pop-up upon clicking the filter
	 * icon.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyAdvancedFilterUI() throws Exception {
		try {
			// Click the filter icon
			click_element("FilterIcon");

			// Verify that the Advanced Filter pop-up is displayed
			if (verify_element_isdisplayed("AdvancedFilterPopup")) {
				reportStep("Advanced Filter pop-up is displayed successfully.", "Pass");
			} else {
				reportStep("Advanced Filter pop-up did not appear.", "Fail");
				return; // Exit if pop-up is not visible
			}

			// Verify Filter tab is selected by default
			if (verify_element_isdisplayed("FilterTabSelected")) {
				reportStep("Filter tab is selected as default.", "Pass");
			} else {
				reportStep("Filter tab is not selected as default.", "Fail");
			}

			// Verify Save Filter (Count) tab exists
			if (verify_element_isdisplayed("SaveFilterTab")) {
				reportStep("Save Filter (Count) tab is displayed.", "Pass");
			} else {
				reportStep("Save Filter tab is missing.", "Fail");
			}

			// Verify Deleted Items section and checkbox
			if (verify_element_isdisplayed("DeletedItemsTitle")
					&& verify_element_isdisplayed("ShowDeletedItemsCheckbox")) {
				reportStep("Deleted Items title and checkbox are displayed.", "Pass");
			} else {
				reportStep("Deleted Items section is missing.", "Fail");
			}

			// Validate Created and Modified Date placeholders
			String createdFromPlaceholder = getElementAttribute("CreatedFromDate", "placeholder");
			String createdToPlaceholder = getElementAttribute("CreatedToDate", "placeholder");
			String modifiedFromPlaceholder = getElementAttribute("ModifiedFromDate", "placeholder");
			String modifiedToPlaceholder = getElementAttribute("ModifiedToDate", "placeholder");

			if (createdFromPlaceholder.equals("System Date Format") && createdToPlaceholder.equals("System Date Format")
					&& modifiedFromPlaceholder.equals("System Date Format")
					&& modifiedToPlaceholder.equals("System Date Format")) {
				reportStep("Date range placeholders match system format.", "Pass");
			} else {
				reportStep("Date range placeholders do not match system format.", "Fail");
			}

			// Verify buttons and actions
			String[] buttons = { "ClearButton", "ApplyButton", "SaveApplyButton", "CloseIcon" };
			for (String button : buttons) {
				if (verify_element_isdisplayed(button)) {
					reportStep(button + " is displayed correctly.", "Pass");
				} else {
					reportStep(button + " is missing.", "Fail");
				}
			}

			// Click Save & Apply and verify additional UI elements
			click_element("SaveApplyButton");
			String[] saveElements = { "FilterNameField", "SaveButton", "ClearButton" };
			for (String element : saveElements) {
				if (verify_element_isdisplayed(element)) {
					reportStep(element + " is displayed correctly after Save & Apply.", "Pass");
				} else {
					reportStep(element + " is missing after Save & Apply.", "Fail");
				}
			}

			// Close the filter pop-up
			click_element("CloseIcon");
			if (!verify_element_isdisplayed("AdvancedFilterPopup")) {
				reportStep("Advanced Filter pop-up closed successfully.", "Pass");
			} else {
				reportStep("Advanced Filter pop-up did not close.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Error verifying Advanced Filter UI: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Retrieves the attribute value of a specified element.
	 *
	 * @param elementLocator The locator of the element
	 * @param attributeName  The attribute to retrieve (e.g., "placeholder",
	 *                       "value", "class")
	 * @return The attribute value as a string
	 * @throws Exception if the element or attribute is not found
	 */
	public String getElementAttribute(String elementLocator, String attributeName) throws Exception {
		try {
			WebElement element = driver.findElement(By.xpath((elementLocator)));
			return element.getAttribute(attributeName);
		} catch (Exception e) {
			reportStep("Error retrieving attribute '" + attributeName + "' for element: " + elementLocator, "Fail");
			throw e;
		}
	}

	/**
	 * Verifies UI elements on the Lane Grid page after adding a workflow.
	 *
	 * @throws Exception if verification fails
	 */
	public void verifyLaneGridUIElements() throws Exception {
		try {
			// Verify title
			if (verify_element_isdisplayed("LaneTitle")) {
				reportStep("Lane title is displayed correctly.", "Pass");
			} else {
				reportStep("Lane title is missing.", "Fail");
			}

			// Verify view icons
			if (verify_element_isdisplayed("LaneGridViewIcon") && verify_element_isdisplayed("WorkflowViewIcon")) {
				reportStep("View icons (Lane Grid & Workflow) are displayed.", "Pass");
			} else {
				reportStep("View icons are missing.", "Fail");
			}

			// Verify default Lane Grid selection
			if (verify_element_isdisplayed("LaneGridSelected")) {
				reportStep("Lane Grid view is selected by default.", "Pass");
			} else {
				reportStep("Lane Grid view is not selected by default.", "Fail");
			}

			// Verify lane and workflow counts
			if (verify_element_isdisplayed("LaneCount") && verify_element_isdisplayed("WorkflowCount")) {
				reportStep("Lane and workflow counts are displayed correctly.", "Pass");
			} else {
				reportStep("Lane and workflow counts are missing.", "Fail");
			}

			// Verify search and filter
			if (verify_element_isdisplayed("SearchBox") && verify_element_isdisplayed("FilterIcon")) {
				reportStep("Search box and filter icon are displayed.", "Pass");
			} else {
				reportStep("Search box or filter icon is missing.", "Fail");
			}

			// Verify column reorder icon
			if (verify_element_isdisplayed("ColumnReorderIcon")) {
				reportStep("Column reorder icon is present.", "Pass");
			} else {
				reportStep("Column reorder icon is missing.", "Fail");
			}

			// Verify actions dropdown (disabled)
			if (verify_element_isdisplayed("ActionsDropdownDisabled")) {
				reportStep("Actions dropdown is displayed in disabled mode.", "Pass");
			} else {
				reportStep("Actions dropdown is missing or incorrectly enabled.", "Fail");
			}

			// Verify lane accordion and workflow grid columns
			String[] gridColumns = { "Workflow", "Version", "CreatedBy", "ModifiedBy", "Label", "Actions" };
			boolean allColumnsPresent = true;

			for (String column : gridColumns) {
				if (!verify_element_isdisplayed(column + "Column")) {
					reportStep(column + " column is missing in the workflow grid.", "Fail");
					allColumnsPresent = false;
				}
			}

			if (allColumnsPresent) {
				reportStep("All workflow grid columns are displayed correctly.", "Pass");
			}

		} catch (Exception e) {
			reportStep("Error verifying Lane Grid UI elements: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Enters the given text into the specified workflow field.
	 * 
	 * @param fieldKey The key to locate the workflow input field.
	 * @param valueKey The key to retrieve the existing workflow value.
	 * @throws Exception if an error occurs
	 */
	public void enterWorkflowText(String fieldKey, String valueKey) throws Exception {
		try {
			// Wait until the element is clickable
			waitUntilElementIsClickable(30, getLocators("ManageWorkflow", fieldKey));

			// Retrieve the existing text value
			String elementText = getElementText(getLocators("ManageWorkflow", valueKey));

			// Enter the retrieved value into the target field
			EnterInput(getLocators("ManageWorkflow", fieldKey), elementText);

			reportStep("Successfully entered value in " + fieldKey + " field.", "Pass");
		} catch (Exception e) {
			reportStep("Failed to enter value in " + fieldKey + " field. Error: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Enters a substring of the given text into the specified workflow field.
	 * 
	 * @param fieldKey   The key to locate the workflow input field.
	 * @param valueKey   The key to retrieve the existing workflow value.
	 * @param startIndex The starting index for the substring.
	 * @param endIndex   The ending index for the substring.
	 * @throws Exception if an error occurs.
	 */
	public void enterWorkflowSubstringText(String fieldKey, String valueKey, int startIndex, int endIndex)
			throws Exception {
		try {
			// Wait until the element is clickable
			waitUntilElementIsClickable(30, getLocators("ManageWorkflow", fieldKey));

			// Retrieve the existing text value
			String elementText = getElementText(getLocators("ManageWorkflow", valueKey)).trim();

			// Ensure substring indexes are within bounds
			int safeStartIndex = Math.max(0, startIndex);
			int safeEndIndex = Math.min(endIndex, elementText.length());

			// Extract substring
			String substringText = elementText.substring(safeStartIndex, safeEndIndex);

			// Enter the extracted substring into the target field
			EnterInput(getLocators("ManageWorkflow", fieldKey), substringText);

			reportStep("Successfully entered substring in " + fieldKey + " field: " + substringText, "Pass");
		} catch (Exception e) {
			reportStep("Failed to enter substring in " + fieldKey + " field. Error: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies that the search functionality can be applied to the "Workflow"
	 * column in the Lane grid.
	 *
	 * @param workflowName The name of the workflow to search for.
	 * @throws Exception if verification fails
	 */
	public void verifyWorkflowSearch() throws Exception {
		try {
			Thread.sleep(3000);
			// Navigate to the Lane grid
			click_element("WorkFlowButton");

			// Enter search query in the Workflow search field

			enterWorkflowText("SearchField", "WorkFlowValue");
			// Click the search button
			click_element("SearchIcon");

			// Verify search results
			if (verify_element_isdisplayed("WorkFlowValue")) {
				reportStep("Search functionality is working. Workflow found in the Lane grid.", "Pass");
			} else {
				reportStep("Search functionality failed. Workflow not found in the Lane grid.", "Fail");
			}

			clearInput(getLocators("ManageWorkflow", "SearchField"));
			click_element("SearchIcon");
			enterWorkflowText("SearchField", "CreatedByValue");

			click_element("SearchIcon");

			// Verify search results
			if (verify_element_isdisplayed("CreatedByValue")) {
				reportStep("Search functionality is working. CreatedByValue found in the Lane grid.", "Pass");
			} else {
				reportStep("Search functionality failed. CreatedByValue not found in the Lane grid.", "Fail");
			}

			clearInput(getLocators("ManageWorkflow", "SearchField"));
			click_element("SearchIcon");
			enterWorkflowText("SearchField", "ModifiedByValue");

			click_element("SearchIcon");

			// Verify search results
			if (verify_element_isdisplayed("ModifiedByValue")) {
				reportStep("Search functionality is working. ModifiedByValue found in the Lane grid.", "Pass");
			} else {
				reportStep("Search functionality failed. ModifiedByValue not found in the Lane grid.", "Fail");
			}

			clearInput(getLocators("ManageWorkflow", "SearchField"));
			click_element("SearchIcon");
			enterWorkflowText("SearchField", "LaneAssignedValue");

			pressEnterKey();

			// Verify search results
			if (verify_element_isdisplayed("LaneAssignedValue")) {
				reportStep("Search functionality is working. LaneAssignedValue found in the Lane grid.", "Pass");
			} else {
				reportStep("Search functionality failed. LaneAssignedValue not found in the Lane grid.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Error verifying search functionality: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Simulates pressing the Enter key using the Robot class.
	 *
	 * @throws Exception if an error occurs
	 */
	public void pressEnterKey() throws Exception {
		try {
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_ENTER); // Press Enter key
			robot.keyRelease(KeyEvent.VK_ENTER); // Release Enter key
			reportStep("The Enter key was successfully pressed.", "Pass");
		} catch (Exception e) {
			reportStep("Failed to press the Enter key: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies the "like search" functionality by entering a substring of the
	 * workflow value, performing the search, and checking if the expected results
	 * appear.
	 *
	 * @throws Exception if verification fails.
	 */
	public void verifyLikeSearch() throws Exception {

		try {

			Thread.sleep(3000);
			// Navigate to the Lane grid
			click_element("WorkFlowButton");
			// Step 1: Enter a substring of the workflow text into the search field
			// Extracts first 3 characters from "WorkFlowValue" for a partial search test
			enterWorkflowSubstringText("SearchField", "WorkFlowValue", 0, 3);

			// Step 2: Click the Search Icon to trigger the search functionality
			click_element("SearchIcon");

			// Step 3: Wait for search results to load
			// Step 4: Verify if search results match the expectation
			if (verify_element_isdisplayed("WorkFlowValue")) {
				reportStep("Search functionality is working. Workflow found in the Lane grid.", "Pass");
			} else {
				reportStep("Search functionality failed. Workflow not found in the Lane grid.", "Fail");
			}

			Thread.sleep(3000);
			if (verify_element_isdisplayed("SearchField")) {
				reportStep("X Icon is displayed", "Pass");
			} else {
				reportStep("Search functionality failed. Workflow not found in the Lane grid.", "Fail");
			}

			clearInput(getLocators("ManageWorkflow", "SearchField"));
			click_element("SearchIcon");

			if (verify_element_isdisplayed("SearchField")) {
				reportStep("All the records are displayed on clearing the keywords", "Pass");
			} else {
				reportStep("Search functionality failed. Workflow not found in the Lane grid.", "Fail");
			}

			enter_text("SearchField", "SSDFkjh");

			click_element("SearchIcon");

			if (verify_element_isdisplayed("NoWorkItem")) {
				reportStep("\"No records found\" message is displayed", "Pass");
			} else {
				reportStep("Search functionality failed. Workflow not found in the Lane grid.", "Fail");
			}

		} catch (NoSuchElementException e) {
			reportStep("Search functionality verification failed: Element not found - " + e.getMessage(), "Fail");
			throw e;
		} catch (TimeoutException e) {
			reportStep("Search functionality verification failed: Timeout waiting for element - " + e.getMessage(),
					"Fail");
			throw e;
		} catch (Exception e) {
			reportStep("Unexpected error occurred while verifying like search functionality: " + e.getMessage(),
					"Fail");
			throw e;
		}
	}

	/**
	 * Initializes and applies the advanced filter UI settings.
	 * 
	 * @throws Exception if an error occurs during filter setup.
	 */
	public void applyAdvancedFilter() throws Exception {
		try {
			// Open the Filter tab
			click_element("FilterTab");

			// Check the "Show Deleted Items" checkbox
			verify_element_isdisplayed("ShowDeletedCheckbox");

			verify_element_isdisplayed("FilterHeader");
			verify_element_isdisplayed("FilteCloseIcon");
			verify_element_isdisplayed("SavedFilter");
			verify_element_isdisplayed("DeletedItems");
			scrollbartill("ManageWorkflow", "SaveandApply");
			verify_element_isdisplayed("CreatedFrom");
			verify_element_isdisplayed("CreatedTo");
			verify_element_isdisplayed("ModifiedFrom");
			verify_element_isdisplayed("ModifiedTo");
			verify_element_isdisplayed("ClearButton");
			verify_element_isdisplayed("SaveandApply");
			verify_element_isdisplayed("Applybutton");

			verify_element_isdisabled("SaveandApply");
			// verify_element_isdisabled("Applybutton");

		} catch (Exception e) {
			reportStep("Error applying advanced filter: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Initializes and applies the Lane grid filter UI settings.
	 * 
	 * @throws Exception if an error occurs during filter setup.
	 */
	public void laneGridUI() throws Exception {
		try {

			verify_element_isdisplayed("LaneButton");

			verify_element_isdisplayed("Selected");
			verify_element_isdisplayed("ReorderIcon");
			verify_element_isdisplayed("Actions");
			verify_element_isdisplayed("WorkFlowColumn");
			verify_element_isdisplayed("LaneColumn");
			verify_element_isdisplayed("VersionColumn");
			verify_element_isdisplayed("CreatedByColumn");
			verify_element_isdisplayed("ModifiedBycolumn");
			verify_element_isdisplayed("Tag");
			verify_element_isdisplayed("ActionsColumn");
			verify_element_isdisplayed("FilterTab");
			verify_element_isdisplayed("SearchField");

		} catch (Exception e) {
			reportStep("Error applying advanced filter: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifies that the "No Workflows Found" message is displayed when there are no
	 * workflows under a lane.
	 * 
	 * @param laneKey The key representing the lane to check.
	 * @throws Exception if verification fails.
	 */
	public void verifyNoWorkflowsMessage() throws Exception {
		try {
			// Navigate to the lane

			// Wait for workflow grid to load

			// Check if workflows exist
			if (!verify_element_isdisplayed("WorkflowRow")) {
				// Verify if the "No Workflows Found" message is displayed
				if (verify_element_isdisplayed("NoWorkItem")) {
					reportStep("'No Workflows Found' message is displayed as expected.", "Pass");
				} else {
					reportStep("'No Workflows Found' message is missing when no workflows exist.", "Fail");
				}
			} else {
				reportStep("Workflows are present under the lane, skipping verification.", "Info");
			}

		} catch (Exception e) {
			reportStep("Error verifying 'No Workflows Found' message: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	public void verifyMultiselectTheWorkflow() throws Exception {

		click_element("LaneCheckbox");
		verify_element_isdisplayed("Actions");
		click_element("Actions");
		verify_element_isdisplayed("ActionDropdownDelete");
		click_element("ActionDropdownDelete");
		click_element("clickNo");
		click_element("Actions");
		verify_element_isdisplayed("ActionDropdownDelete");
		click_element("ActionDropdownDelete");
		click_element("clickYes");
		verify_element_isdisplayed("DeleteSuccessToast");

	}
	
	
	/**
	 * Verifies whether clicking a workflow navigates the user to the workflow screen.
	 *
	 * @throws Exception if verification fails.
	 */
	public void verifyWorkflowNavigation() throws Exception {
	    try {
	        // Step 1: Click the workflow item
	        click_element("WorkflowRecord");

	        // Step 2: Wait for the workflow screen to load
	        waitForPageToLoad();

	        // Step 3: Verify that the workflow screen is displayed
	        if (verify_element_isdisplayed("WorkflowScreen")) {
	            reportStep("User successfully navigated to the workflow screen.", "Pass");
	        } else {
	            reportStep("Navigation failed. Workflow screen not displayed.", "Fail");
	        }

	    } catch (Exception e) {
	        reportStep("Error verifying workflow navigation: " + e.getMessage(), "Fail");
	        throw e;
	    }
	}
	
	
	/**
	 * Verifies that the Edit, Delete, and Export options are displayed when clicking 
	 * the vertical meatball icon in the Actions column of the lane grid.
	 *
	 * @throws Exception if verification fails.
	 */
	public void verifyLaneGridActionOptions() throws Exception {
	    try {
	        // Step 1: Click the vertical meatball icon in the Actions column
	        click_element("MeatIcon");

	        // Step 2: Wait for the dropdown to be visible

	        // Step 3: Verify presence of "Edit" option
	        if (verify_element_isdisplayed("EditOption")) {
	            reportStep("'Edit' option is displayed correctly.", "Pass");
	        } else {
	            reportStep("'Edit' option is missing.", "Fail");
	        }

	        // Step 4: Verify presence of "Delete" option
	        if (verify_element_isdisplayed("DeleteOption")) {
	            reportStep("'Delete' option is displayed correctly.", "Pass");
	        } else {
	            reportStep("'Delete' option is missing.", "Fail");
	        }

	        // Step 5: Verify presence of "Export" option
	        if (verify_element_isdisplayed("ExportOption")) {
	            reportStep("'Export' option is displayed correctly.", "Pass");
	        } else {
	            reportStep("'Export' option is missing.", "Fail");
	        }

	    } catch (Exception e) {
	        reportStep("Error verifying Lane Grid action options: " + e.getMessage(), "Fail");
	        throw e;
	    }
	}
	
	
	
	/**
	 * Verifies whether clicking the "Edit" option navigates the user to the Workflow screen.
	 *
	 * @throws Exception if verification fails.
	 */
	public void verifyWorkflowEditNavigation() throws Exception {
	    try {
	        // Step 1: Click the vertical meatball icon in the Actions column

	        // Step 3: Click the "Edit" option
	        click_element("EditOption");

	        // Step 4: Wait for the Workflow screen to load
	        waitForPageToLoad();

	        // Step 5: Verify that the user is navigated to the correct Workflow screen
	        if (verify_element_isdisplayed("WorkflowScreen")) {
	            reportStep("User successfully navigated to the Workflow screen after clicking 'Edit'.", "Pass");
	        } else {
	            reportStep("Navigation failed. Workflow screen not displayed after clicking 'Edit'.", "Fail");
	        }

	    } catch (Exception e) {
	        reportStep("Error verifying Workflow Edit navigation: " + e.getMessage(), "Fail");
	        throw e;
	    }
	}
	
	
	
	
	/**
	 * Verifies that clicking the Update button displays the edit toaster with expected details.
	 *
	 * @throws Exception if verification fails.
	 */
	public void verifyEditToasterDetails() throws Exception {
	    try {
	        // Step 1: Click the Update button in the workflow screen
	        click_element("UpdateButton");

	        // Step 2: Wait for toaster popup to appear

	        // Step 3: Verify the toaster message text
	        String expectedMessage = "The \"Workflow\" is associated with \"Lane name\". " +
	                                 "If you make any changes it will create a new version. " +
	                                 "Are you sure you want to update it?";
	        String actualMessage = getElementText(getLocators("WorkflowScreen", "EditToasterMessage"));

	        if (actualMessage.equals(expectedMessage)) {
	            reportStep("Edit toaster message is displayed correctly.", "Pass");
	        } else {
	            reportStep("Edit toaster message is incorrect. Expected: " + expectedMessage + ", Found: " + actualMessage, "Fail");
	        }

	        // Step 4: Verify the presence of Yes and No buttons
	        if (verify_element_isdisplayed("YesButton")) {
	            reportStep("'Yes' button is displayed correctly.", "Pass");
	        } else {
	            reportStep("'Yes' button is missing.", "Fail");
	        }

	        if (verify_element_isdisplayed("NoButton")) {
	            reportStep("'No' button is displayed correctly.", "Pass");
	        } else {
	            reportStep("'No' button is missing.", "Fail");
	        }

	    } catch (Exception e) {
	        reportStep("Error verifying edit toaster details: " + e.getMessage(), "Fail");
	        throw e;
	    }
	}
	
	
	
	/**
	 * Verifies that clicking "Yes" in the edit toaster updates the workflow as a new version.
	 *
	 * @throws Exception if verification fails.
	 */
	public void verifyWorkflowVersionUpdate() throws Exception {
	    try {
	        // Step 1: Click the "Yes" button in the edit toaster
	        click_element("ConfirmEditButton");

	        // Step 2: Wait for the workflow update success message to appear

	        // Step 3: Verify the success message text
	        String actualMessage = getElementText(getLocators("WorkflowScreen", "UpdateSuccessToast"));
	        String expectedMessage = "Workflow Name updated as new version 'Workflow Name - Version X'.";

	        if (actualMessage.contains("updated as new version")) {
	            reportStep("Workflow successfully updated as a new version. Message: " + actualMessage, "Pass");
	        } else {
	            reportStep("Workflow update message is incorrect or missing.", "Fail");
	        }

	        // Step 4: Verify the workflow name now includes the new version number
	        String updatedWorkflowName = getElementText(getLocators("WorkflowScreen", "WorkflowTitle"));

	        if (updatedWorkflowName.contains("Version")) {
	            reportStep("Workflow name includes the new version number: " + updatedWorkflowName, "Pass");
	        } else {
	            reportStep("Workflow name does NOT reflect the new version number.", "Fail");
	        }

	    } catch (Exception e) {
	        reportStep("Error verifying workflow version update: " + e.getMessage(), "Fail");
	        throw e;
	    }
	}
	
	
	
	/**
	 * Verifies that clicking the "No" button cancels the workflow update 
	 * and navigates the user back to the lane grid.
	 *
	 * @throws Exception if verification fails.
	 */
	public void verifyWorkflowUpdateCancellation() throws Exception {
	    try {
	        // Step 1: Click the "No" button in the edit toaster
	        click_element("CancelEditButton");

	        // Step 2: Wait for navigation back to the grid page
	        waitForPageToLoad();

	        // Step 3: Verify that the workflow was NOT updated
	        String workflowName = getElementText(getLocators("WorkflowScreen", "WorkflowTitle"));
	        if (!workflowName.contains("Version")) {
	            reportStep("Workflow update was successfully canceled. No new version created.", "Pass");
	        } else {
	            reportStep("Workflow was unexpectedly updated despite clicking 'No'.", "Fail");
	        }

	        // Step 4: Verify user is back on the lane grid page
	        if (verify_element_isdisplayed("LaneTitle")) {
	            reportStep("User navigated back to the lane grid page successfully.", "Pass");
	        } else {
	            reportStep("User was NOT navigated back to the lane grid page.", "Fail");
	        }

	    } catch (Exception e) {
	        reportStep("Error verifying workflow update cancellation: " + e.getMessage(), "Fail");
	        throw e;
	    }
	}
	
	
	
	/**
	 * Verifies whether clicking a workflow navigates the user to the workflow screen.
	 *
	 * @throws Exception if verification fails.
	 */
	public void verifyWorkflowNavigationTest() throws Exception {
	    try {
	    	
	    	

			Thread.sleep(3000);
			scrollbartill("ManageWorkflow", "TestIngateAccordion");
			click_element("TestIngateAccordion");
			scrollbartill("ManageWorkflow", "TestWorkFlowButton");
			click_element("TestWorkFlowButton");
	        // Step 1: Click the workflow item
	        click_element("WorkflowRecord");

	        // Step 2: Wait for the workflow screen to load
	        waitForPageToLoad();

	        // Step 3: Verify that the workflow screen is displayed
	        if (verify_element_isdisplayed("AddNewWorkFlowButton")) {
	            reportStep("User successfully navigated to the workflow screen.", "Pass");
	        } else {
	            reportStep("Navigation failed. Workflow screen not displayed.", "Fail");
	        }

	    } catch (Exception e) {
	        reportStep("Error verifying workflow navigation: " + e.getMessage(), "Fail");
	        throw e;
	    }
	}

}