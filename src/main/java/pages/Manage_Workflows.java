package pages;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;
import net.bytebuddy.agent.builder.AgentBuilder.InitializationStrategy.SelfInjection.Split;

public class Manage_Workflows extends WebBase {
	public Manage_Workflows(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	public void login_as_local() throws Exception {
		Login_Gate obj = new Login_Gate(driver, node);
		obj.launch_webbrowser1();
		obj.verify_valid_Local_login();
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
			waitUntilElementIsDisplayed(10, getLocators("Manage_Workflows", key));
			Scroll(getLocators("Manage_Workflows", key));
			clickElement(getLocators("Manage_Workflows", key));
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
			waitUntilElementIsDisplayed(10, getLocators("Manage_Workflows", key));
			boolean flag = verifyElementtext(getLocators("Manage_Workflows", key), expected);
			if (flag == true) {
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
			waitUntilElementIsDisplayed(10, getLocators("Manage_Workflows", key));
			boolean flag = isDisplayed(getLocators("Manage_Workflows", key));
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
	 * This method is used to verify if a button is disabled.
	 *
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean isDisabled(String Key) throws Exception {
		try {
			waitUntilElementIsDisplayed(10, getLocators("Manage_Workflows", Key));
			boolean a = locateElement(getLocators("Manage_Workflows", Key)).isEnabled();
			if (a == false) {
				reportStep("The " + Key + " button is disabled", "Pass");
				return true;
			} else {
				reportStep("The " + Key + "  is enabled", "Fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the button status: " + e, "Fail");
			return false;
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
				reportStep("User can enter the maximum length in the " + key + " field", "pass");
			} else {
				reportStep("User is able to enter more than the maximum length in the " + key + " field", "fail");
				allPassed = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
			allPassed = false; // This line is fine; it sets allPassed to false during an exception
		}
	}

	// return allPassed;

	// To verify that the element is not displayed
	public boolean ElementIsNotDisplayed(String Module, String Key) throws Exception {
		boolean flag = false;
		try {
			boolean elementIsDisplayed = elementIsDisplayed(getLocators(Module, Key));
			if (elementIsDisplayed == false) {
				flag = true;
				reportStep("The element " + Key + "is not displayed", "Pass");
			} else {
				flag = false;
				reportStep("The element " + Key + "is displayed", "Fail");
			}
		} catch (Exception e) {
			String Exception = e.getMessage();
			System.out.println(Exception);
			try {
				if (Exception.contains("no such element")) {
					flag = true;
					reportStep("The element " + Key + "is not displayed", "Pass");
				} else {
					flag = false;
					reportStep("An exception occured while verifying the element " + Key + "and the exception is:" + e,
							"Fail");
				}
			} catch (Exception e2) {
				reportStep("An exception occured while verifying the element " + Key + "and the exception is:" + e2,
						"Fail");
			}
		}
		return flag;
	}

	/**
	 * The Method verifies that a web element is enabled
	 *
	 * @param Key: A String that represents the key used to locate the specific
	 *             field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the element's enabled state.
	 */
	public void Verify_Element_Enabled(String key) throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Manage_Workflows", key));
			Boolean enabled = isEnabled(getLocators("Manage_Workflows", key));
			if (enabled == true) {
				reportStep("The element is enabled sucessfully", "Pass");
			} else {
				reportStep("The element is not enabled sucessfully", "Fail");
			}
		} catch (Exception e) {
			reportStep("The element is not enabled sucessfully" + e, "Fail");
		}
	}

	/**
	 * This Method passes the input in web element
	 *
	 * @param Key: A String that represents the key used to locate the specific
	 *             field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while performing Send Keys.
	 */
	public void enter_input_in_field(String key, String value) throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Manage_Workflows", key));
			EnterInput(getLocators("Manage_Workflows", key), value);
			reportStep("The user has entered " + value + " in " + key, "Pass");
		} catch (Exception e) {
			reportStep("The user has not entered " + value + " in " + key + e, "Fail");
		}
	}

	/**
	 * The Method selects a dropdown element by visible text
	 *
	 * @param Key:          A String that represents the key used to locate the
	 *                      specific field within the module.
	 * @param visibileText: A String that represents the visible text to select in
	 *                      the dropdown.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while performing selection.
	 */
	public void select_element(String key, String visibileText) throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Manage_Workflows", key));
			selectDropDownByVisibleText(getLocators("Manage_Workflows", key), visibileText);
			reportStep("The user has selected the " + visibileText + " option in " + key, "Pass");
		} catch (Exception e) {
			reportStep("The user has not selected the " + visibileText + " option " + key + e, "Fail");
		}
	}

	/**
	 * The Method selects a dropdown element by index
	 *
	 * @param Key:   A String that represents the key used to locate the specific
	 *               field within the module.
	 * @param index: An int that represents the index to select in the dropdown.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while performing selection.
	 */
	public void select_element_index(String key, int index) throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Manage_Workflows", key));
			selectDropdownByindex(getLocators("Manage_Workflows", key), index);
			reportStep("The user has selected the option in index " + index, "Pass");
		} catch (Exception e) {
			reportStep("The user has selected the option in index " + index, "Fail");
		}
	}

	public void Enter_and_Search(String value) throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Manage_Workflows", "Search_Box"));
			click_element("Search_Box");
			enter_input_in_field("Search_Box", value);
			click_element("Search_Box_Icon");
			Thread.sleep(3000);
		} catch (Exception e) {
			reportStep("The execution failed since" + e, "Fail");
		}
	}

	// To generate Random Numbers
	public int generateRandomNumber() {
		Random random = new Random();
		return random.nextInt(2000) + 1; // Generates a number from 0 to 999, then adds 1 to make it 1 to 1000
	}

	/**
	 * Utility method to assert and report element display status.
	 */
	public void assertElementIsDisplayed(String key, String elementName) throws Exception {
		if (elementIsDisplayed(getLocators("Manage_Workflows", key))) {
			reportStep(elementName + " is displayed successfully.", "Pass");
		} else {
			reportStep(elementName + " is NOT displayed.", "Fail");
		}
	}

	public void compareValues(String expected, String actual) throws Exception {
		if (actual.equals(expected)) {
			reportStep("The Expected Value '" + expected + "' matches the  Value '" + actual + "' successfully",
					"Pass");
		} else {
			reportStep("The Expected Value '" + expected + "' does not match the  Value '" + actual + "' as expected",
					"Fail");
		}
	}

	// Press Enter Key
	public void PressDoubleClick(String LanecodeGridTitle) throws Exception {
		// To print the Indented Page in the Report Step
		String IntentedPage = "verifying pressing the enter key";
		try {
			WebElement element = locateElement(getLocators("Manage_Workflows", LanecodeGridTitle));
			Actions Action = new Actions(driver);
			Action.doubleClick(element).perform();
			reportStep("The double click is pressed successfully.", "Pass");
		} catch (Exception e) {
			reportStep("An exception occured while" + IntentedPage + "and the exception is" + e, "Fail");
		}
	}

	/**
	 * This method verifies the sorting functionality for a specified column.
	 * 
	 * @param columnHeaderLocator    Locator for the column header to sort.
	 * @param firstElementLocator    Locator for the first element in the sorted
	 *                               column.
	 * @param expectedAscendingText  Expected text for the first element in
	 *                               ascending order.
	 * @param expectedDescendingText Expected text for the first element in
	 *                               descending order.
	 * @throws Exception if an error occurs during verification.
	 */
	// Verify sorting functionality
	public boolean verifySortFunctionality(String LanecodeGridTitle, String FirstElementAftersort) throws Exception {
		try {

			// Click the down sort icon for descending order

			PressDoubleClick(LanecodeGridTitle);
			Thread.sleep(5000);

			// Wait until the sorted column text is updated
			waitUntilElementIsDisplayed(30, getLocators("Manage_Workflows", FirstElementAftersort));
			String descendingText = getElementText(getLocators("Manage_Workflows", FirstElementAftersort));
			System.out.println("DescendingText: " + descendingText);

			// Click the up sort icon for ascending order
			PressDoubleClick(LanecodeGridTitle);
			Thread.sleep(5000);

			// Wait until the sorted column text is updated again
			waitUntilElementIsDisplayed(30, getLocators("Manage_Workflows", FirstElementAftersort));

			String ascendingText = getElementText(getLocators("Manage_Workflows", FirstElementAftersort));
			System.out.println("AscendingText: " + ascendingText);

			// Verify sorting results
			if (!ascendingText.equals(descendingText)) {
				reportStep("The ascending and descending texts are not equal. Sorting is functioning correctly.",
						"Pass");
			} else {
				reportStep("The ascending and descending texts are equal. Sorting may not be functioning correctly.",
						"Fail");
			}

		} catch (Exception e) {
			reportStep("An exception occurred while verifying the sort functionality: " + e, "Fail");
		}
		return false;
	}

	public void Navigate_ManageWorkflow() throws Exception {
		try {
			click_element("AdminTab");
			click_element("Manage_Workflow_Tab");
			Thread.sleep(6000);
			waitUntilElementIsDisplayed(20, getLocators("Manage_Workflows", "WorkFlow_Grid_Title"));
			assertElementIsDisplayed("WorkFlow_Grid_Title", "Manage Workflow Title");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Manage Workflow Navigation" + e, "Fail");
		}
	}

	public void Verify_Delete_Displayed() throws Exception {
		click_element("First_ThreeDot_Button");
		click_element("First_Delete_Tab");
		boolean ActualText = verify_element_text("Delete_Confirmation",
				"Are you sure you want to delete this Work Flow?");
		if (ActualText) {
			reportStep("The User is displayed with the delete confirmation successfully", "Pass");
		} else {
			reportStep("The user is not displayed with the delete confirmation as expected", "Fail");
		}
	}

	public void Verify_DeleteFunction() throws Exception {
		try {
			String ExpectedDeleteElement = getElementText(getLocators("Manage_Workflows", "First_Lane"));
			System.out.println("ExpectedDeleteElement :" + ExpectedDeleteElement);

			click_element("First_ThreeDot_Button");
			click_element("First_Delete_Tab");
			assertElementIsDisplayed("Delete_Confirmation", "Delete Confirmation");
			click_element("Delete_Yes_Button");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(20, getLocators("Manage_Workflows", "First_WorkFlow"));

			String FirstData = getElementText(getLocators("Manage_Workflows", "First_Lane"));
			System.out.println("FirstData :" + FirstData);

			if (!ExpectedDeleteElement.equals(FirstData)) {
				reportStep("The" + ExpectedDeleteElement + " is deleted from the grid successfully", "Pass");
			} else {
				reportStep("The" + FirstData + " is not deleted from the grid as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Delete element" + e, "Fail");
		}

	}

	public void Verify_No_DeleteConfirmation() throws Exception {
		try {
			String ExpectedDeleteElement = getElementText(getLocators("Manage_Workflows", "First_Lane"));
			System.out.println("ExpectedDeleteElement :" + ExpectedDeleteElement);

			click_element("First_ThreeDot_Button");
			click_element("First_Delete_Tab");
			assertElementIsDisplayed("Delete_Confirmation", "Delete Confirmation");
			click_element("Delete_No_Button");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(20, getLocators("Manage_Workflows", "First_WorkFlow"));

			String FirstData = getElementText(getLocators("Manage_Workflows", "First_Lane"));
			System.out.println("FirstData :" + FirstData);

			if (ExpectedDeleteElement.equals(FirstData)) {
				reportStep("The" + ExpectedDeleteElement + " is deleted from the grid successfully", "Pass");
			} else {
				reportStep("The" + FirstData + " is not deleted from the grid as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the No delete confirmation", "Fail");
		}
	}

	public void Verify_Search_In_Grid(String SecondValue, String FirstValue) throws Exception {
		try {
			String ExpectedValue = getElementText(getLocators("Manage_Workflows", SecondValue));
			System.out.println("ExpectedValue :" + ExpectedValue);
			Enter_and_Search(ExpectedValue);

			String ActualValue = getElementText(getLocators("Manage_Workflows", FirstValue));
			System.out.println("ActualValue :" + ActualValue);
			compareValues(ExpectedValue, ActualValue);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Search in the grid" + e, "Fail");
		}
	}

	public void Enter_and_Search_In_Grid(String value) throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Manage_Workflows", "Search_Box"));
			click_element("Search_Box_Site");
			enter_input_in_field("Search_Box_Site", value);
			click_element("Search_Box_Icon_Site");
			Thread.sleep(3000);
		} catch (Exception e) {
			reportStep("The execution failed since" + e, "Fail");
		}
	}

	public void Verify_Search_in_Site(String SecondValue, String FirstValue) throws Exception {
		try {
			String ExpectedValue = getElementText(getLocators("Manage_Workflows", SecondValue));
			System.out.println("ExpectedValue :" + ExpectedValue);

			// String to be split
			String text = ExpectedValue;

			// Split the string at "..."
			String[] parts = text.split("...");

			// Print each part of the split string
			for (String part : parts) {
				System.out.println(part);
			}
			Enter_and_Search_In_Grid(ExpectedValue);

			String ActualValue = getElementText(getLocators("Manage_Workflows", FirstValue));
			System.out.println("ActualValue :" + ActualValue);
			compareValues(ExpectedValue, ActualValue);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Search in the grid" + e, "Fail");
		}
	}

	public void Filter_Navigation() throws Exception {
		try {
			click_element("Filter_Manage_Workflow");
			waitUntilElementIsDisplayed(20, getLocators("Manage_Workflows", "Filter_Title"));
			assertElementIsDisplayed("Filter_Title", "Filter Title");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Filter Navigation" + e, "Fail");
		}
	}

	public void Verify_Filter() throws Exception {
		try {
			assertElementIsDisplayed("Filter_Title", "Filter Title");
			assertElementIsDisplayed("Saved_Filter_Tab", "Saved Filter");
			assertElementIsDisplayed("Created_FromDate", "Created From Date");
			assertElementIsDisplayed("Created_ToDate", "Created To Date");
			assertElementIsDisplayed("Modified_FromDate", "Modified From Date");
			assertElementIsDisplayed("Modified_ToDate", "Modified To Date");
			assertElementIsDisplayed("Clear_Button", "Clear Button");
			assertElementIsDisplayed("Save_Apply_Button", "Save and Apply Button");
			assertElementIsDisplayed("Apply_Button", "Apply Button");
			assertElementIsDisplayed("Close_Icon", "Close Icon");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the UI of the Filter" + e, "Fail");
		}
	}

	/**
	 * This method is used to verify all combinations in the fields.
	 *
	 * @param FieldName The name of the field to verify combinations for.
	 * @throws Exception if an error occurs while verifying functionalities in
	 *                   fields.
	 */
	public void VerifyFunctionalitiesInFields(String FieldName, int Length) throws Exception {
		try {
			verifyAllCombinations("Manage_Workflows", FieldName, Length);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Functionalities : " + FieldName, "Pass");
		}
	}

	public void Verify_CreatedBy_Filter_Function(String SecondModified, String FirstModified) throws Exception {
		try {
			String ExpectedDate = getElementText(getLocators("Manage_Workflows", SecondModified));
			System.out.println("ExpectedDate :" + ExpectedDate);

			enter_input_in_field("Created_FromDate", ExpectedDate);
			enter_input_in_field("Created_ToDate", ExpectedDate);

			click_element("Apply_Button");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(20, getLocators("Manage_Workflows", FirstModified));

			String ActualDate = getElementText(getLocators("Manage_Workflows", FirstModified));
			System.out.println("ActualDate :" + ActualDate);

			compareValues(ExpectedDate, ActualDate);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Created By filter functions" + e, "Fail");
		}

	}

	public void Verify_Filter_Combination() throws Exception {
		try {
			String ExpectedDate = getElementText(getLocators("Manage_Workflows", "Second_Created_By_Date"));
			System.out.println("ExpectedDate :" + ExpectedDate);

			enter_input_in_field("Created_FromDate", ExpectedDate);
			enter_input_in_field("Created_ToDate", ExpectedDate);

			click_element("Save_Apply_Button");
			Thread.sleep(2000);
			VerifyFunctionalitiesInFields("Filter_Name", 255);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Filter Combination" + e, "Fail");
		}
	}

	public void Verify_Saved_Filter_Validation() throws Exception {
		try {
			click_element("Saved_Filter_Tab");
			String ExistingName = getElementText(getLocators("Manage_Workflows", "Saved_Filter_Name"));
			System.out.println("ExistingName :" + ExistingName);

			click_element("Filter_Tab");
			String ExpectedDate = getElementText(getLocators("Manage_Workflows", "Second_Created_By_Date"));
			System.out.println("ExpectedDate :" + ExpectedDate);

			enter_input_in_field("Created_FromDate", ExpectedDate);
			enter_input_in_field("Created_ToDate", ExpectedDate);

			click_element("Save_Apply_Button");
			Thread.sleep(2000);
			scrollbartill("Manage_Workflows", "Save_Button");
			enter_input_in_field("Filter_Name", ExistingName);
			click_element("Save_Button");

			assertElementIsDisplayed("Existing_Filter_Validation", "Existing Validation");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Error Validation" + e, "Fail");
		}
	}

	public void Verify_Saved_Filter_Count() throws Exception {
		try {
			click_element("Saved_Filter_Tab");
			List<WebElement> gridRows = driver.findElements(By.xpath("//div[@id = 'pills-tabcontent2']"));
			List<String> Handles = new ArrayList<>();

			// Store text of each row in Handles list
			for (WebElement row : gridRows) {
				Handles.add(row.getText());
			}

			// Get the total count of rows
			int totalRowCount = Handles.size();
			String totalRowCountStr = String.valueOf(totalRowCount);
			// Print the total row count
			System.out.println("Total Row Count in the Grid: " + totalRowCount);

			// Get the actual count from the UI
			String ActualCount = getElementText(getLocators("WorkFlow_Configuration", "SavedFilterCount"));
			System.out.println("Actual Count: " + ActualCount);

			compareValues(totalRowCountStr, ActualCount);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Filter Count" + e, "Fail");
		}
	}

	public void Verify_Saved_Filter() throws Exception {
		try {
			String ExpectedDate = getElementText(getLocators("Manage_Workflows", "Second_Created_By_Date"));
			System.out.println("ExpectedDate :" + ExpectedDate);

			enter_input_in_field("Created_FromDate", ExpectedDate);
			enter_input_in_field("Created_ToDate", ExpectedDate);

			click_element("Save_Apply_Button");
			Thread.sleep(2000);
			scrollbartill("Manage_Workflows", "Save_Button");
			String ExpectedName = "T" + generateRandomNumber();
			System.out.println("ExpectedName :" + ExpectedName);

			enter_input_in_field("Filter_Name", ExpectedName);
			click_element("Save_Button");

			click_element("Filter_Manage_Workflow");

			click_element("Saved_Filter_Tab");
			String ExistingName = getElementText(getLocators("Manage_Workflows", "Saved_Filter_Name"));
			System.out.println("ExistingName :" + ExistingName);
			compareValues(ExpectedName, ExistingName);

		} catch (Exception e) {
			reportStep("An error occurred while verifying the Saved Filter" + e, "Fail");
		}

	}

	public void Verify_Saved_Filter_Edit() throws Exception {
		try {
			click_element("Saved_Filter_Tab");
			click_element("First_Saved_Filter_Action_Button");
			click_element("First_Edit_Saved_Filter");
			waitUntilElementIsDisplayed(20, getLocators("Manage_Workflows", "Created_FromDate"));
			click_element("Save_Apply_Button");
			boolean IsDisabled = isDisabled("Update_Button");
			if (IsDisabled) {
				reportStep("The Update button is disabled successfully without updating the Filter Name", "Pass");
			} else {
				reportStep("The Update button is not disabled as expected without updating the Filter Name", "Fail");
			}
			String ExpectedFilter = "Y" + generateRandomNumber();
			System.out.println("ExpectedFilter :" + ExpectedFilter);

			enter_input_in_field("Filter_Name", ExpectedFilter);
			click_element("Update_Button");
			waitUntilElementIsDisplayed(20, getLocators("Manage_Workflows", "Filter_Manage_Workflow"));
			click_element("Filter_Manage_Workflow");
			click_element("Saved_Filter_Tab");
			Thread.sleep(2000);

			String ActualFilter = getElementText(getLocators("Manage_Workflows", "Saved_Filter_Name"));
			System.out.println("ActualFilter :" + ActualFilter);

			compareValues(ExpectedFilter, ActualFilter);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Saved Filter edit" + e, "Fail");
		}

	}

	public void Verify_Saved_Filter_SetDefault() throws Exception {
		try {
			click_element("Saved_Filter_Tab");
			click_element("First_Saved_Filter_Action_Button");
			click_element("First_Set_Default_Saved_Filter");

			waitUntilElementIsDisplayed(20, getLocators("Manage_Workflows", "Default_Tab"));
			assertElementIsDisplayed("Default_Tab", "Default Tab");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Default Tab" + e, "Fail");
		}

	}

	public void Verify_Saved_Filter_Delete() throws Exception {
		try {
			click_element("Saved_Filter_Tab");

			String ExpectedFilter = getElementText(getLocators("Manage_Workflows", "Saved_Filter_Name"));
			System.out.println("ExpectedFilter :" + ExpectedFilter);

			click_element("First_Saved_Filter_Action_Button");
			click_element("First_Delete_Saved_Filter");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(20, getLocators("Manage_Workflows", "Saved_Filter_Tab"));
			String ActualFilter = getElementText(getLocators("Manage_Workflows", "Saved_Filter_Name"));
			System.out.println("ActualFilter :" + ActualFilter);

			if (!ExpectedFilter.equals(ActualFilter)) {
				reportStep("The " + ExpectedFilter + " is deleted from the Saved filter grid successfully", "Pass");
			} else {
				reportStep("The " + ExpectedFilter + " is not deleted from the Saved filter grid as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Saved Filter Delete" + e, "Fail");
		}
	}

	public void Verify_Saved_Filter_UI() throws Exception {
		try {
			click_element("Saved_Filter_Tab");
			click_element("First_Saved_Filter_Action_Button");
			assertElementIsDisplayed("First_Edit_Saved_Filter", "Edit Button");
			assertElementIsDisplayed("First_Delete_Saved_Filter", "Delete Button");
			assertElementIsDisplayed("First_Set_Default_Saved_Filter", "Set Default Button");
		} catch (Exception e) {
			reportStep("An error occurred while verifyig the Saved Filter UI" + e, "Fail");
		}
	}

	/**
	 * Verify the data is already entered in the input field.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the data is already entered in the input
	 *                    field.
	 */
	public boolean VerifyNoDataEntered(String Module, String Key) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		if (Element == null) {
			// Log if the element is null
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		try {
			// Locate the element
			WebElement element = locateElement(Element);
			if (element == null) {
				// Log if the element is not found
				reportStep("The element " + Key + " is not found", "Fail");
				return false;
			}

			// Get the value of the element
			String Text = element.getAttribute("value");

			if (Text == null) {
				// Log if the value is null
				reportStep("The value is null.", "Fail");
				return false;
			}
			// Check if the value is not empty
			boolean flag = Text.isEmpty();
			if (flag) {
				// Log the result if the data is entered by default
				reportStep("The data is not entered by default in the " + Key + " field.", "Pass");
			} else {
				// Log the result if the data is not entered by default
				reportStep("The " + Text + " data is entered by default in the " + Key + " field.", "Fail");
			}
			return flag;
		} catch (Exception e) {
			// Log the exception if an error occurs while verifying the data entered
			reportStep("An exception occurred while verifying the VerifyDataEntered method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	public void Verify_Filter_Clear() throws Exception {
		try {
			enter_input_in_field("Created_FromDate", "2025/03/10");
			click_element("Clear_Button");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(20, getLocators("Manage_Workflows", "Created_FromDate"));
			VerifyNoDataEntered("Manage_Workflows", "Created_FromDate");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Clear Function in Filter" + e, "Fail");
		}
	}

	public void Verify_Close_Icon() throws Exception {
		try {
			click_element("Close_Icon");
			ElementIsNotDisplayed("Manage_Workflows", "Filter_PopUp");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Close icon in the Filter pop up" + e, "Fail");
		}

	}

}