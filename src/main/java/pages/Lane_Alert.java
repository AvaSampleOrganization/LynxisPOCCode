package pages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;

public class Lane_Alert extends WebBase {
	public Lane_Alert(RemoteWebDriver driver, ExtentTest node) {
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
			waitUntilElementIsDisplayed(20, getLocators("Lane_Alert", key));
			clickElement(getLocators("Lane_Alert", key));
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
			boolean flag = verifyElementtext(getLocators("Lane_Alert", key), expected);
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
			boolean flag = isDisplayed(getLocators("Lane_Alert", key));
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
	public boolean isDisabled(String Module, String Key) throws Exception {
		try {
			boolean a = locateElement(getLocators(Module, Key)).isEnabled();
			if (a == false) {
				reportStep("The " + Key + " is disabled", "Pass");
				return true;
			} else {
				reportStep("The " + Key + " is enabled", "Fail");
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

	// To verify that the element is not displayed
	public boolean ElementIsNotDisplayed(String Module, String Key) throws Exception {
		boolean flag = false;
		try {
			boolean elementIsDisplayed = elementIsDisplayed(getLocators(Module, Key));
			if (elementIsDisplayed == false) {
				flag = true;
				reportStep("The element " + Key + " is not displayed", "Pass");
			} else {
				flag = false;
				reportStep("The element " + Key + " is displayed", "Fail");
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
	}

	/**
	 * This method generates a random integer number within the range 1 to 2000
	 * (inclusive).
	 *
	 * @return int A random integer between 1 and 2000.
	 * @throws None This method does not throw any checked exceptions.
	 */
	public int generateRandomNumber() {
		Random random = new Random();
		return random.nextInt(200) + 1; // Generates a number from 0 to 999, then adds 1 to make it 1 to 1000
	}

	/**
	 * This method compares two string values: expected and actual. It reports a
	 * pass if both values match exactly, otherwise reports a fail.
	 *
	 * @param expected A String representing the expected value to compare.
	 * @param actual   A String representing the actual value to compare.
	 * @throws Exception Throws Exception if any error occurs during reporting.
	 */

	public void compareValues(String expected, String actual) throws Exception {
		if (actual.equals(expected)) {
			reportStep("The Expected Value '" + expected + "' matches the  Value '" + actual + "' successfully",
					"Pass");
		} else {
			reportStep("The Expected Value '" + expected + "' does not match the  Value '" + actual + "' as expected",
					"Fail");
		}
	}

	/**
	 * Utility method to assert and report element display status.
	 */
	public void assertElementIsDisplayed(String key, String elementName) throws Exception {
		if (elementIsDisplayed(getLocators("Lane_Alert", key))) {
			reportStep(elementName + " is displayed successfully.", "Pass");
		} else {
			reportStep(elementName + " is NOT displayed.", "Fail");
		}
	}

	/**
	 * This method navigates to the Lane Alert screen and verifies the navigation.
	 *
	 * @throws Exception Throws Exception if any error occurs during navigation or
	 *                   verification.
	 */

	public void Navigate_Lane_Alert() throws Exception {
		try {
			// Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("Lane_Alert", "Workitem_GridTitle"));
			click_element("Insights_Tab");
			click_element("Lane_Alert_Tab");
			waitUntilElementIsDisplayed(20, getLocators("Lane_Alert", "Lane_Grid_Title"));
			assertElementIsDisplayed("Lane_Grid_Title", "User is navigated to the Lane Alert screen and Lane GridS");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Lane alert navigation" + e, "Fail");
		}
	}

	/**
	 * This method verifies the UI elements of the Lane Alert screen.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_UI_Lane_Alert() throws Exception {
		try {
			assertElementIsDisplayed("Insights_Breadcrumbs", "Insight Breadcrumb");
			assertElementIsDisplayed("LaneAlerts_Breadcrumbs", "Lane Alert Breadcrumb");
			assertElementIsDisplayed("Lane_Alert_Title", "Lane Alert Title");
			assertElementIsDisplayed("Search_Field", "Search Field");
			assertElementIsDisplayed("Filter_Button", "Filter Button");
			assertElementIsDisplayed("Reorder_Button", "Re order Button");
			assertElementIsDisplayed("Lane_Grid_Title", "Lane Grid Title");
			assertElementIsDisplayed("Lane_Status_Grid_Title", "Lane Status Grid Title");
			assertElementIsDisplayed("CDL_Grid_Title", "CDL Grid Title");
			assertElementIsDisplayed("LicensePlate_Grid_Title", "License Plate Grid Title");
			assertElementIsDisplayed("WorkItem_Grid_Title", "Workitem Grid Title");
			assertElementIsDisplayed("WorkItem_Status_Grid_Title", "Workitem Status Grid Title");
			assertElementIsDisplayed("Operator_Grid_Title", "Operator Grid Title");
			assertElementIsDisplayed("Duration_Grid_Title", "Duration Grid Title");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the UI of Lane Alert " + e, "Fail");
		}
	}

	/**
	 * This method verifies the breadcrumbs on the Lane Alert screen.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_Breadcrumbs() throws Exception {
		try {
			assertElementIsDisplayed("Insights_Breadcrumbs", "Insight Breadcrumb");
			assertElementIsDisplayed("LaneAlerts_Breadcrumbs", "Lane Alert Breadcrumb");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Lane Alert Breadcrumbs" + e, "Fail");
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
			waitUntilElementIsDisplayed(20, getLocators("Lane_Alert", key));
			EnterInput(getLocators("Lane_Alert", key), value);
			reportStep("The user has entered " + value + " in " + key, "Pass");
		} catch (Exception e) {
			reportStep("The user has not entered " + value + " in " + key + e, "Fail");
		}
	}

	/**
	 * This method enters a value into the search field and performs a search.
	 *
	 * @param value A String representing the value to enter into the search field.
	 * @throws Exception Throws Exception if any error occurs during the search
	 *                   process.
	 */

	public void Enter_and_Search(String value) throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Lane_Alert", "Search_Field"));
			click_element("Search_Field");
			enter_input_in_field("Search_Field", value);
			click_element("Search_Box_Icon");
			Thread.sleep(3000);
		} catch (Exception e) {
			reportStep("The execution failed since" + e, "Fail");
		}
	}

	/**
	 * This method verifies the search functionality by comparing two elements.
	 *
	 * @param SecondElement A String representing the locator of the second element
	 *                      to compare.
	 * @param FirstElement  A String representing the locator of the first element
	 *                      to compare.
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_Search(String SecondElement, String FirstElement) throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("Lane_Alert", SecondElement));
			String ExpectedElement = getElementText(getLocators("Lane_Alert", SecondElement));
			System.out.println("ExpectedElement :" + ExpectedElement);

			// Split at "..." and take the first part
			if (ExpectedElement.contains("...")) {
				ExpectedElement = ExpectedElement.split("\\.\\.\\.", 2)[0].trim();
			}
			System.out.println("Processed ExpectedElement: " + ExpectedElement);

			Enter_and_Search(ExpectedElement);

			String ActualElement = getElementText(getLocators("Lane_Alert", FirstElement));
			System.out.println("ActualElement :" + ActualElement);

			if (ActualElement.contains("...")) {
				ActualElement = ActualElement.split("\\.\\.\\.", 2)[0].trim();
			}
			System.out.println("Processed ActualElement: " + ActualElement);

			if (ExpectedElement.contains(ActualElement)) {
				reportStep("The Expected Value '" + ExpectedElement + "' matches the  Value '" + ActualElement
						+ "' successfully", "Pass");
			} else {
				reportStep("The Expected Value '" + ExpectedElement + "' does not match the  Value '" + ActualElement
						+ "' as expected", "Fail");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the Search" + e, "Fail");
		}
	}

	/**
	 * This method enters a value into the search field and performs a search using
	 * the Enter key.
	 *
	 * @param value A String representing the value to enter into the search field.
	 * @throws Exception Throws Exception if any error occurs during the search
	 *                   process.
	 */

	public void Enter_and_Search_Enterkey(String value) throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Lane_Alert", "Search_Field"));
			click_element("Search_Field");
			enter_input_in_field("Search_Field", value);
			Enterkey();

			reportStep("The User has pressed the enter key", "Pass");
			Thread.sleep(3000);
		} catch (Exception e) {
			reportStep("The execution failed since user was not able to press enter key" + e, "Fail");
		}
	}

	/**
	 * This method verifies the UI elements of the Reorder screen.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_Reorder_UI() throws Exception {
		try {
			click_element("Reorder_Button");
			assertElementIsDisplayed("Lane_Status_Reorder_Title", "Lane Status in Re order ");
			assertElementIsDisplayed("CDL_Reorder_Title", "CDL in Re order ");
			assertElementIsDisplayed("License_Reorder_Title", "License in Re order ");
			assertElementIsDisplayed("WorkItem_Reorder_Title", "Workitem in Re order ");
			assertElementIsDisplayed("WorkItem_Status_Reorder_Title", "Workitem Status in Re order ");
			assertElementIsDisplayed("Operator_Reorder_Title", "Operator in Re order ");
			assertElementIsDisplayed("Duration_Reorder_Title", "Duration in Re order ");
			assertElementIsDisplayed("Restore_Default_Button", "Restore to Default Button ");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the UI elements of the Re order" + e, "Fail");
		}
	}

	/**
	 * This method verifies that all columns are selected by default in the Reorder
	 * screen.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_Initially_Column_Selected() throws Exception {
		try {
			click_element("Reorder_Button");
			Boolean LaneStatusSelected = isSelected(getLocators("Lane_Alert", "Lane_Status_CheckBox"));
			Boolean CDLSelected = isSelected(getLocators("Lane_Alert", "CDL_CheckBox"));
			Boolean LicenseSelected = isSelected(getLocators("Lane_Alert", "License_CheckBox"));
			Boolean WorkitemSelected = isSelected(getLocators("Lane_Alert", "WorkItem_CheckBox"));
			Boolean WorkitemStatusSelected = isSelected(getLocators("Lane_Alert", "WorkItem_Status_CheckBox"));
			Boolean OperatorSelected = isSelected(getLocators("Lane_Alert", "Operator_CheckBox"));
			Boolean DurationSelected = isSelected(getLocators("Lane_Alert", "Duration_CheckBox"));

			if (LaneStatusSelected && CDLSelected && LicenseSelected && WorkitemSelected && WorkitemStatusSelected
					&& OperatorSelected && DurationSelected) {
				reportStep("By Default all the Checkbox in reorder is selected initally", "Pass");
			} else {
				reportStep("By default the" + LaneStatusSelected + " is not selected in the re order", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the By default status of the Re order" + e, "Fail");
		}
	}

	/**
	 * This method verifies that unchecked columns are hidden in the Reorder screen.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_Unchecked_Columns_Hidden() throws Exception {
		try {
			click_element("Reorder_Button");
			Boolean CDLSelected = isSelected(getLocators("Lane_Alert", "CDL_CheckBox"));
			if (CDLSelected) {
				reportStep("By Default all the CDL Checkbox in reorder is selected initally", "Pass");
			} else {
				reportStep("By default the CDL is not selected in the re order", "Fail");
			}

			click_element("CDL_Reorder_Title");
			boolean CDLDisplayed = ElementIsNotDisplayed("Lane_Alert", "CDL_Grid_Title");
			if (CDLDisplayed) {
				reportStep("CDL Grid Title is not displayed successfully after clicking the CDL Re order button",
						"Pass");
			} else {
				reportStep("CDL Grid Title is displayed after clicking the CDL re order button", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Unchecked Columns hidden" + e, "Fail");
		}
	}

	/**
	 * This method verifies that checked columns are displayed in the Reorder
	 * screen.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_Checked_Columns_Displayed() throws Exception {
		try {
			click_element("Reorder_Button");
			ElementIsNotDisplayed("Lane_Alert", "CDL_Grid_Title");

			Boolean CDLNotSelected = isNotSelected(getLocators("Lane_Alert", "CDL_CheckBox"));
			if (CDLNotSelected != null && CDLNotSelected) {
				reportStep("The CDL Checkbox in reorder is not selected as expected", "Pass");
			} else if (CDLNotSelected != null && !CDLNotSelected) {
				reportStep("The CDL Checkbox selected in the reorder", "Fail");
			} else {
				reportStep("Could not determine the CDL Checkbox state in reorder", "Fail");
			}

			click_element("CDL_CheckBox");
			Boolean CDLSelected = isSelected(getLocators("Lane_Alert", "CDL_CheckBox"));
			if (CDLSelected != null && CDLSelected) {
				reportStep("The CDL Checkbox in reorder is selected successfully after clicking the Checkbox", "Pass");
			} else if (CDLSelected != null && !CDLSelected) {
				reportStep("The CDL is not selected in the reorder after clicking the Checkbox", "Fail");
			} else {
				reportStep("Could not determine the CDL Checkbox state after clicking", "Fail");
			}

			verify_element_isdisplayed("CDL_Grid_Title");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Unchecked Columns hidden: " + e, "Fail");
		}
	}

	/**
	 * This method verifies that the reorder popup can be closed by clicking outside
	 * of it.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void verifyPopupClose() throws Exception {
		try {
			click_element("Reorder_Button");
			assertElementIsDisplayed("Lane_Status_CheckBox", "Lane Status CheckBox");
			click_element("Search_Field");
			boolean ReorderDropdown = ElementIsNotDisplayed("Lane_Alert", "Reorder_Dropdown");
			if (ReorderDropdown) {
				reportStep("The reorder popup can be closed by clicking outside of it.", "Pass");
			} else {
				reportStep("The reorder popup does not close when clicking outside of it.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while clicking outside the reorder popup" + e, "Fail");
		}

	}

	/**
	 * This method navigates to the Filter screen and verifies the navigation.
	 *
	 * @throws Exception Throws Exception if any error occurs during navigation or
	 *                   verification.
	 */

	public void Filter_Navigation() throws Exception {
		try {
			click_element("Filter_Button");
			waitUntilElementIsDisplayed(20, getLocators("Lane_Alert", "Filter_Tab"));
			assertElementIsDisplayed("Filter_Tab", "Filter Tab");
		} catch (Exception e) {
			reportStep("An error occurred while verifying Filter Navigation" + e, "Fail");
		}
	}

	/**
	 * This method verifies the UI elements of the Filter screen.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Filter_UI() throws Exception {
		assertElementIsDisplayed("Filter_Tab", "Filter Tab");
		assertElementIsDisplayed("Saved_Filter", "Saved Filter Tab");
		assertElementIsDisplayed("Area_FieldName", "Area Field Name");
		assertElementIsDisplayed("Lane_FieldName", "Lane Field Name");
		assertElementIsDisplayed("Lane_StatusFieldName", "Lane Status Field Name");
		assertElementIsDisplayed("WorkItem_StatusFieldName", "Workitem Status Field Name");
		assertElementIsDisplayed("Clear_Filter", "Clear Button");
		assertElementIsDisplayed("Save_Apply_Filter", "Save and Apply Button");
		assertElementIsDisplayed("Apply_Filter", "Apply Filter Button");
		assertElementIsDisplayed("Close_Icon_Filter", "Close Icon");
	}

	/**
	 * This method verifies the values in the Area dropdown.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_AreaDropdown() throws Exception {
		try {
			click_element("Area_Dropdown");
			List<WebElement> gridRows = driver
					.findElements(By.xpath("((//label[text() = 'Area']/following::button)[1]/following::span)[1]"));
			List<String> Handles = new ArrayList<>();

			// Store text of each row in Handles list
			for (WebElement row : gridRows) {
				Handles.add(row.getText());
			}

			// Get the total count of rows
			int totalRowCount = Handles.size();

			// Print the total row count
			System.out.println("Total Options Count in the dropdown: " + totalRowCount);
			reportStep("The " + totalRowCount + " is displayed in the queue name dropdown", "Pass");

			// Print each row's data
			for (String handle : Handles) {
				System.out.println("Row Data: " + handle);
				reportStep("The " + handle + " is displayed in the Area dropdown", "Pass");
			}

			List<String> sortedHandles = new ArrayList<>(Handles);
			Collections.sort(sortedHandles, String.CASE_INSENSITIVE_ORDER);
			if (Handles.equals(sortedHandles)) {
				reportStep("The items in the Lane dropdown are displayed in alphabetical order.", "Pass");
			} else {
				reportStep("The items in the Lane dropdown are NOT in alphabetical order.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Area Dropdown Values" + e, "Fail");
		}
	}

	/**
	 * This method verifies the values in the Lane dropdown.
	 *
	 * @param Field A String representing the locator of the dropdown field to
	 *              click.
	 * @param xpath A String representing the XPath to locate the dropdown options.
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_LaneDropdown(String Field, String xpath) throws Exception {
		try {
			click_element(Field);
			List<WebElement> gridRows = driver.findElements(By.xpath(xpath));
			List<String> Handles = new ArrayList<>();

			// Store text of each row in Handles list
			for (WebElement row : gridRows) {
				Handles.add(row.getText());
			}

			// Get the total count of rows
			int totalRowCount = Handles.size();

			// Print the total row count
			System.out.println("Total Options Count in the dropdown: " + totalRowCount);
			reportStep("The " + totalRowCount + " is displayed in the queue name dropdown", "Pass");

			// Print each row's data
			for (String handle : Handles) {
				System.out.println("Row Data: " + handle);
				reportStep("The " + handle + " is displayed in the Lane dropdown", "Pass");
			}

			List<String> sortedHandles = new ArrayList<>(Handles);
			Collections.sort(sortedHandles, String.CASE_INSENSITIVE_ORDER);
			if (Handles.equals(sortedHandles)) {
				reportStep("The items in the Lane dropdown are displayed in alphabetical order.", "Pass");
			} else {
				reportStep("The items in the Lane dropdown are NOT in alphabetical order.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Lane Dropdown Values" + e, "Fail");
		}
	}

	/**
	 * This method verifies the values in the Workitems Status dropdown.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_WorkitemsStatus_Dropdown() throws Exception {
		try {
			click_element("Workitems_Dropdown");
			List<WebElement> gridRows = driver.findElements(
					By.xpath("(((//label[text() = 'Work Item Status'])[1]/following::button)[1]/following::span)[1]"));
			List<String> Handles = new ArrayList<>();

			// Store text of each row in Handles list
			for (WebElement row : gridRows) {
				Handles.add(row.getText());
			}

			// Get the total count of rows
			int totalRowCount = Handles.size();

			// Print the total row count
			System.out.println("Total Options Count in the dropdown: " + totalRowCount);
			reportStep("The " + totalRowCount + " is displayed in the queue name dropdown", "Pass");

			// Print each row's data
			for (String handle : Handles) {
				System.out.println("Row Data: " + handle);
				reportStep("The " + handle + " is displayed in the Lane dropdown", "Pass");

				String[] ExpectedValues = { "Select", "QUEUED", "IN PROGRESS" };
				String expectedString = String.join(", ", ExpectedValues);

				if (expectedString.contains(handle)) {
					reportStep("The " + expectedString + " Matches the " + handle + " successfully", "Pass");
				} else {
					reportStep("The " + expectedString + "  does not match the " + handle + " as expected", "Fail");
				}

				// compareValues(handle, expectedString);

				List<String> sortedHandles = new ArrayList<>(Handles);
				Collections.sort(sortedHandles, String.CASE_INSENSITIVE_ORDER);
				if (Handles.equals(sortedHandles)) {
					reportStep("The items in the Lane dropdown are displayed in alphabetical order.", "Pass");
				} else {
					reportStep("The items in the Lane dropdown are NOT in alphabetical order.", "Fail");
				}
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Workitems Dropdown Values" + e, "Fail");
		}
	}

	/**
	 * This method verifies the Save and Apply functions in the Filter screen.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void verifySaveAndApplyFunctions() throws Exception {
		try {
			isDisabled("Lane_Alert", "Save_Apply_Filter");
			click_element("Area_Dropdown");
			click_element("Area_Dropdown_Values");
			click_element("Lane_Dropdown");
			click_element("LaneDropdown_Values");
			Boolean SaveAndApply = isEnabled(getLocators("Lane_Alert", "Save_Apply_Filter"));
			if (SaveAndApply) {
				reportStep(
						"The Save and Apply button becomes enabled after all mandatory dropdown values are successfully selected. ",
						"Pass");
			} else {
				reportStep(
						"The Save and Apply button remains disabled even after all mandatory dropdown values are selected as expected. ",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Save and Apply functions in the Filter" + e, "Fail");
		}

	}

	/**
	 * This method verifies the Filter Name field in the Filter screen.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void VerifyFilterNameField() throws Exception {
		try {
			click_element("Save_Apply_Filter");
			verify_element_isdisplayed("Filter_Name");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Filter Name Field" + e, "Fail");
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
			verifyAllCombinations("Lane_Alert", FieldName, Length);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Functionalities : " + FieldName, "Pass");
		}
	}

	/**
	 * This method verifies the Saved Filter tab and returns the name of the saved
	 * filter.
	 *
	 * @return A String representing the name of the saved filter.
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public String Verify_Saved_FilterTab() throws Exception {
		try {
			click_element("Saved_Filter");
			String SavedFilter = getElementText(getLocators("Lane_Alert", "Saved_Filter_Name"));
			System.out.println("SavedFilter :" + SavedFilter);
			return SavedFilter;
		} catch (Exception e) {
			reportStep("An error occurred while verifying te Saved filter tab" + e, "Fail");
			throw e;
		}

	}

	/**
	 * This method verifies the validation for existing filter names.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_ExistingFilter_Validation() throws Exception {
		try {
			click_element("Saved_Filter");
			String SavedFilterName = getElementText(getLocators("Lane_Alert", "Saved_Filter_Name"));
			System.out.println("SavedFilterName :" + SavedFilterName);

			click_element("Filter_Tab");
			click_element("Area_Dropdown");
			click_element("Area_Dropdown_Values");
			click_element("Lane_Dropdown");
			click_element("LaneDropdown_Values");
			click_element("Save_Apply_Filter");
			enter_input_in_field("Filter_Name", SavedFilterName);

			click_element("Save_Button");

			verify_element_text("Existing_Name_Validation", "Filter name already exists");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Existing Name Validation" + e, "Fail");
		}
	}

	/**
	 * This method verifies that a saved filter is displayed in the grid.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void verifySavedFilterIsDisplayedInGrid() throws Exception {

		click_element("Area_Dropdown");
		click_element("Area_Dropdown_Values");

		click_element("Lane_Dropdown");

		String ExpectedFilter = getElementText(getLocators("Lane_Alert", "LaneDropdown_Values"));
		System.out.println("ExpectedFilter :" + ExpectedFilter);

		click_element("LaneDropdown_Values");

		click_element("Save_Apply_Filter");

		String ExpectedFilterName = "Test" + generateRandomNumber();

		enter_input_in_field("Filter_Name", ExpectedFilterName);
		click_element("Save_Button");
		Thread.sleep(4000);
		waitUntilElementIsDisplayed(40, getLocators("Lane_Alert", "Lane_FirstElement"));

		String FilterResult = getElementText(getLocators("Lane_Alert", "Lane_FirstElement"));
		System.out.println("FilterResult :" + FilterResult);

		compareValues(ExpectedFilter, FilterResult);

		click_element("Filter_Button");
		click_element("Saved_Filter");
		String ActualFilterName = getElementText(getLocators("Lane_Alert", "First_Saved_Filter"));
		System.out.println("ActualFilterName :" + ActualFilterName);
		compareValues(ExpectedFilterName, ActualFilterName);

	}

	/**
	 * This method verifies the cancel functionality in the filter screen.
	 *
	 * @param Close A String representing the locator of the close button.
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void VerifyFilterCancel(String Close) throws Exception {
		try {
			String ExpectedLane = getElementText(getLocators("Lane_Alert", "Lane_FirstElement"));
			System.out.println("ExpectedLane :" + ExpectedLane);

			click_element("Area_Dropdown");
			click_element("Area_Dropdown_Values");
			click_element("Lane_Dropdown");
			click_element("LaneDropdown_Values");

			click_element(Close);
			ElementIsNotDisplayed("Lane_Alert", "Filter_Popup");

			String ActualLane = getElementText(getLocators("Lane_Alert", "Lane_FirstElement"));
			compareValues(ExpectedLane, ActualLane);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Cancel button" + e, "Fail");
		}
	}

	/**
	 * This method verifies the Clear Filter functionality.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_Clear_Filter() throws Exception {
		try {
			click_element("Area_Dropdown");
			click_element("Area_Dropdown_Values");
			click_element("Lane_Dropdown");
			click_element("LaneDropdown_Values");
			click_element("Apply_Filter");
			waitUntilElementIsDisplayed(30, getLocators("Lane_Alert", "Lane_FirstElement"));
			String AfterFilter = getElementText(getLocators("Lane_Alert", "Lane_FirstElement"));
			System.out.println("AfterFilter :" + AfterFilter);

			click_element("Filter_Button");
			click_element("Clear_Filter");
			isDisabled("Lane_Alert", "Save_Apply_Filter");
			isDisabled("Lane_Alert", "Apply_Filter");

			waitUntilElementIsDisplayed(30, getLocators("Lane_Alert", "Lane_FirstElement"));
			String BeforeFilter = getElementText(getLocators("Lane_Alert", "Lane_FirstElement"));
			System.out.println("BeforeFilter :" + BeforeFilter);

			if (AfterFilter.equals(BeforeFilter)) {
				reportStep("The " + AfterFilter + " is not equal once the filter is cleared", "Pass");
			} else {
				reportStep("The " + AfterFilter + " is equal once the filter is cleared", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Clear function" + e, "Fail");
		}
	}

	/**
	 * This method verifies the No Records message in the filter screen.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_NoRecords_Filter() throws Exception {
		try {
			click_element("Area_Dropdown");
			click_element("Area_Second_Value");
			click_element("Apply_Filter");
			Thread.sleep(4000);
			waitUntilElementIsDisplayed(30, getLocators("Lane_Alert", "GridContent"));

			String gridContent = getElementText(getLocators("Lane_Alert", "GridContent"));
			System.out.println("Grid Content: " + gridContent);

			if (gridContent.equalsIgnoreCase("No Lane Found")) {
				reportStep("No records found message is displayed as expected.", "Pass");
			} else {
				reportStep("Unexpected grid content: " + gridContent, "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the No Records in filter" + e, "Fail");
		}
	}

	/**
	 * This method verifies the count of saved filters.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_SavedFilters_Count() throws Exception {
		try {
			click_element("Saved_Filter");

			// Get all saved filter rows in the grid
			List<WebElement> filterRows = driver
					.findElements(By.xpath("(//button[text() = 'Saved Filters']/following::div)[1]/div/div"));
			int displayedFilterCount = filterRows.size();
			String displayedFilterCountStr = String.valueOf(displayedFilterCount);

			// Print and report the displayed count
			System.out.println("Displayed Saved Filter Count: " + displayedFilterCount);
			reportStep("There are " + displayedFilterCount + " saved filters displayed in the grid.", "Pass");

			String SavedFilterCount = getElementText(getLocators("Lane_Alert", "Saved_Filter_Count"));
			System.out.println("SavedFilterCount :" + SavedFilterCount);

			compareValues(displayedFilterCountStr, SavedFilterCount);

			click_element("Filter_Tab");
			click_element("Area_Dropdown");
			click_element("Area_Dropdown_Values");
			click_element("Lane_Dropdown");
			click_element("LaneDropdown_Values");
			click_element("Save_Apply_Filter");
			enter_input_in_field("Filter_Name", "T" + generateRandomNumber());
			click_element("Save_Button");

			waitUntilElementIsDisplayed(30, getLocators("Lane_Alert", "Filter_Button"));
			click_element("Filter_Button");
			click_element("Saved_Filter");

			String UpdatedSavedFilterCount = getElementText(getLocators("Lane_Alert", "Saved_Filter_Count"));
			System.out.println("UpdatedSavedFilterCount :" + UpdatedSavedFilterCount);

			compareValues(displayedFilterCountStr, UpdatedSavedFilterCount);

		} catch (Exception e) {
			reportStep("An error occurred while verifying the Saved filter count" + e, "Fail");
		}
	}

	/**
	 * This method verifies the UI elements of the Saved Filter screen.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_Saved_Filter_UI() throws Exception {
		try {
			click_element("Saved_Filter");
			click_element("SavedFilter_Action_Button");
			assertElementIsDisplayed("Edit_Saved_Filter", "Edit Button");
			assertElementIsDisplayed("Delete_Saved_Filter", "Delete Button");
			assertElementIsDisplayed("SetAsDefault_Saved_Filter", "Set As Default Button");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Saved Filter UI" + e, "Fail");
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
	public boolean VerifyDataEntered(String Module, String Key) throws Exception {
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
			boolean flag = !Text.isEmpty();
			if (flag) {
				// Log the result if the data is entered by default
				reportStep("The " + Text + " data is entered by default in the " + Key + " field.", "Pass");
			} else {
				// Log the result if the data is not entered by default
				reportStep("The data is not entered by default in the " + Key + " field.", "Fail");
			}
			return flag;
		} catch (Exception e) {
			// Log the exception if an error occurs while verifying the data entered
			reportStep("An exception occurred while verifying the VerifyDataEntered method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * This method verifies the edit functionality of a saved filter.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_Saved_Filter_Edit() throws Exception {
		try {
			click_element("Saved_Filter");
			click_element("SavedFilter_Action_Button");
			click_element("Edit_Saved_Filter");
			verify_element_isdisplayed("Area_Dropdown");
			click_element("Lane_Dropdown");
			click_element("LaneDropdown_Second_Values");
			click_element("Save_Apply_Filter");
			VerifyDataEntered("Lane_Alert", "Filter_Name");

			String ExpectedFilterName = "Test" + generateRandomNumber();
			enter_input_in_field("Filter_Name", ExpectedFilterName);
			click_element("Update_Button");

			waitUntilElementIsDisplayed(30, getLocators("Lane_Alert", "Filter_Button"));
			click_element("Filter_Button");
			click_element("Saved_Filter");

			Thread.sleep(4000);

			waitUntilElementIsDisplayed(20, getLocators("Lane_Alert", "Saved_Filter_Name"));
			String ActualFilterName = getElementText(getLocators("Lane_Alert", "Saved_Filter_Name"));
			System.out.println("ActualFilterName :" + ActualFilterName);

			compareValues(ExpectedFilterName, ActualFilterName);

		} catch (Exception e) {
			reportStep("An error occurred while verifying the Saved Filter Edit" + e, "Fail");
		}

	}

	/**
	 * This method verifies the delete functionality of a saved filter.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_SavedFilter_Delete() throws Exception {
		try {
			// Step 1: Get initial count from grid and UI
			click_element("Saved_Filter");
			List<WebElement> filterRows = driver
					.findElements(By.xpath("(//button[text() = 'Saved Filters']/following::div)[1]/div/div"));
			int initialGridCount = filterRows.size();

			String initialUICountStr = getElementText(getLocators("Lane_Alert", "Saved_Filter_Count"));
			int initialUICount = Integer.parseInt(initialUICountStr);

			System.out.println("Initial Grid Count: " + initialGridCount);
			System.out.println("Initial UI Count: " + initialUICount);

			// Step 2: Delete a saved filter
			click_element("SavedFilter_Action_Button");
			click_element("Delete_Saved_Filter");

			Thread.sleep(3000);

			// waitUntilElementIsDisplayed(20, getLocators("Lane_Alert",
			// "SavedFilter_Action_Button"));

			// Step 3: Get updated count from grid and UI
			List<WebElement> updatedFilterRows = driver
					.findElements(By.xpath("(//button[text() = 'Saved Filters']/following::div)[1]/div/div"));
			int updatedGridCount = updatedFilterRows.size();

			String updatedUICountStr = getElementText(getLocators("Lane_Alert", "Saved_Filter_Count"));
			int updatedUICount = Integer.parseInt(updatedUICountStr);

			System.out.println("Updated Grid Count: " + updatedGridCount);
			System.out.println("Updated UI Count: " + updatedUICount);

			// Step 4: Verify both counts decreased by 1
			if (updatedGridCount == initialGridCount - 1 && updatedUICount == initialUICount - 1) {
				reportStep("Saved filter deleted successfully and the count decreased correctly in both grid and UI.",
						"Pass");
			} else {
				reportStep("Saved filter count did not decrease as expected.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying saved filter count after deletion: " + e, "Fail");
		}
	}

	/**
	 * This method verifies the Set As Default functionality for a saved filter.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_SetAsDefault_SavedFilter() throws Exception {
		try {
			click_element("Saved_Filter");
			click_element("SavedFilter_Action_Button");
			click_element("SetAsDefault_Saved_Filter");
			waitUntilElementIsDisplayed(20, getLocators("Lane_Alert", "Default_Tag"));
			assertElementIsDisplayed("Default_Tag", "Default Tag");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the default tag" + e, "Fail");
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
			click_element(LanecodeGridTitle);
			Thread.sleep(5000);

			// Wait until the sorted column text is updated
			waitUntilElementIsDisplayed(30, getLocators("Lane_Alert", FirstElementAftersort));
			String descendingText = getElementText(getLocators("Lane_Alert", FirstElementAftersort));
			System.out.println("DescendingText: " + descendingText);

			// Click the up sort icon for ascending order
			click_element(LanecodeGridTitle);
			Thread.sleep(5000);

			// Wait until the sorted column text is updated again
			waitUntilElementIsDisplayed(30, getLocators("WorkFlow_Configuration", FirstElementAftersort));

			String ascendingText = getElementText(getLocators("WorkFlow_Configuration", FirstElementAftersort));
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

	/**
	 * This method verifies the Close functionality of the Filter screen.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_Filter_Close() throws Exception {
		try {
			click_element("Close_Icon_Filter");
			waitUntilElementIsDisplayed(20, getLocators("Lane_Alert", "Operator_Grid_Title"));
			ElementIsNotDisplayed("Lane_Alert", "Filter_Tab");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Close Icon" + e, "Fail");
		}
	}

	/**
	 * This method verifies the Lane Alert popup.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_LaneAlert_popup() throws Exception {
		try {
			click_element("Lane_FirstElement");
			waitUntilElementIsDisplayed(20, getLocators("Lane_Alert", "Lane_Alert_Popup"));
			assertElementIsDisplayed("Lane_Alert_Popup", "Lane Alert Pop up");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Lane Alert pop up" + e, "Fail");
		}
	}

	/**
	 * This method verifies the UI elements of the Lane Alert popup.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */

	public void Verify_LaneAlert_UI() throws Exception {
		try {
			assertElementIsDisplayed("Visit_Id_Label", "Vist Id Title");
			assertElementIsDisplayed("Site_Label", "Site Title");
			assertElementIsDisplayed("Close_Icon", "Close Icon");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Close Icon" + e, "Fail");
		}
	}

}
