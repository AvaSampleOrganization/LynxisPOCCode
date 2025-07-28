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

public class WorkFlow_Configuration extends WebBase {
	public WorkFlow_Configuration(RemoteWebDriver driver, ExtentTest node) {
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
			waitUntilElementIsDisplayed(10, getLocators("WorkFlow_Configuration", key));
			Scroll(getLocators("WorkFlow_Configuration", key));
			clickElement(getLocators("WorkFlow_Configuration", key));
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
			waitUntilElementIsDisplayed(10, getLocators("WorkFlow_Configuration", key));
			boolean flag = verifyElementtext(getLocators("WorkFlow_Configuration", key), expected);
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
			waitUntilElementIsDisplayed(10, getLocators("WorkFlow_Configuration", key));
			boolean flag = isDisplayed(getLocators("WorkFlow_Configuration", key));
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
			waitUntilElementIsDisplayed(10, getLocators("WorkFlow_Configuration", Key));
			boolean a = locateElement(getLocators("WorkFlow_Configuration", Key)).isSelected();
			System.out.println(a);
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

	public void WorkFlow_Configuration_Navigation() throws Exception {
		try {
			Thread.sleep(5000);
			// Wait for the Admin Tab to be displayed and click it
			waitUntilElementIsDisplayed(30, getLocators("WorkFlow_Configuration", "AdminTab"));
			click_element("AdminTab");
			reportStep("Admin Tab clicked successfully.", "Pass");

			// Click on Manage Sites Tab
			click_element("WorkFlowConfigurationTab");
			reportStep("WorkFlow Configuration Tab clicked successfully.", "Info");

			// Wait for the first site to be displayed and click it
			waitUntilElementIsDisplayed(10, getLocators("WorkFlow_Configuration", "I/O_GridTitle"));

			// Verify if the WorkFlow Configuration Title is displayed
			boolean isWorkFlowConfigTitleDisplayed = verify_element_isdisplayed("I/O_GridTitle");

			// Report based on verification result
			if (isWorkFlowConfigTitleDisplayed) {
				reportStep("Successfully navigated to the WorkFlow Config and displayed with WorkFlow Config title.",
						"Pass");
			} else {
				reportStep(
						"Failed to navigate to the WorkFlow Config and not displayed with WorkFlow Config title as expected.",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Add Area Navigation: " + e, "Fail");
		}

	}

	public void Verify_UI_Elements() throws Exception {
		try {
			boolean verify_element_isdisplayed1 = verify_element_isdisplayed("Filter");
			boolean verify_element_isdisplayed2 = verify_element_isdisplayed("ReOrder");
			boolean verify_element_isdisplayed3 = verify_element_isdisplayed("SearchField");
			boolean verify_element_isdisplayed4 = verify_element_isdisplayed("Input/OutputTab");
			boolean verify_element_isdisplayed5 = verify_element_isdisplayed("ProcessTab");
			boolean verify_element_isdisplayed6 = verify_element_isdisplayed("ConnectorTab");
			if (verify_element_isdisplayed1 && verify_element_isdisplayed2 && verify_element_isdisplayed3
					&& verify_element_isdisplayed4 && verify_element_isdisplayed5 && verify_element_isdisplayed6) {
				reportStep("The User is able to verify the UI elements in the WorkFlow Configuration screen", "Pass");
			} else {
				reportStep(
						"The User is not able to verify the UI elements in the WorkFlow Configuration screen as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the UI elements in the Workflow Config screen" + e, "Fail");
		}
	}

	public void Verify__InputOuput_UI_Elements() throws Exception {
		try {
			boolean verify_element_isdisplayed1 = verify_element_isdisplayed("I/O_GridTitle");
			boolean verify_element_isdisplayed2 = verify_element_isdisplayed("Version_GridTitle");
			boolean verify_element_isdisplayed3 = verify_element_isdisplayed("Type_GridTitle");
			boolean verify_element_isdisplayed4 = verify_element_isdisplayed("DeviceAlias_GridTitle");
			boolean verify_element_isdisplayed5 = verify_element_isdisplayed("AssociatedWorkflow_GridTitle");
			boolean verify_element_isdisplayed6 = verify_element_isdisplayed("CreatedBy_GridTitle");
			boolean verify_element_isdisplayed7 = verify_element_isdisplayed("ModifiedBy_GridTitle");
			if (verify_element_isdisplayed1 && verify_element_isdisplayed2 && verify_element_isdisplayed3
					&& verify_element_isdisplayed4 && verify_element_isdisplayed5 && verify_element_isdisplayed6
					&& verify_element_isdisplayed7) {
				reportStep("The User is able to verify the UI elements in the Input/Output screen", "Pass");
			} else {
				reportStep("The User is not able to verify the UI elements in the Input/Output screen as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the UI elements in the Input/Output screen" + e, "Fail");
		}
	}

	public void Search_Function(String Search) throws Exception {
		try {
			String SecondElement = getElementText(getLocators("WorkFlow_Configuration", "IOSecondElement"));
			EnterInput(getLocators("WorkFlow_Configuration", "SearchField"), SecondElement);

			click_element(Search);
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(10, getLocators("WorkFlow_Configuration", "IOFirstElement"));
			String FirtsElement = getElementText(getLocators("WorkFlow_Configuration", "IOFirstElement"));
			System.out.println();

			if (SecondElement.equals(FirtsElement)) {
				reportStep("The Searched element-" + " " + SecondElement
						+ " is visible in the I/O grid after clicking search icon successfully", "Pass");
			} else {
				reportStep("The Searched element" + SecondElement
						+ " is not visible in the I/O grid after clicking search icon as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Search Function in the Input/Output screen" + e, "Fail");
		}
	}

	public void Filter_UI() throws Exception {
		try {
			click_element("Filter");
			boolean verify_element_isdisplayed = verify_element_isdisplayed("Show_DeletedItems");
			boolean verify_element_isdisplayed2 = verify_element_isdisplayed("Created_DateRange");
			boolean verify_element_isdisplayed3 = verify_element_isdisplayed("Modified_DateRange");
			boolean verify_element_isdisplayed4 = verify_element_isdisplayed("Save_ApplyButton");
			boolean verify_element_isdisplayed5 = verify_element_isdisplayed("Clear_ApplyButton");
			boolean verify_element_isdisplayed6 = verify_element_isdisplayed("Created_FromDate");
			boolean verify_element_isdisplayed7 = verify_element_isdisplayed("Created_ToDate");
			boolean verify_element_isdisplayed8 = verify_element_isdisplayed("Modified_FromDate");
			boolean verify_element_isdisplayed9 = verify_element_isdisplayed("Modified_ToDate");
			boolean verify_element_isdisplayed10 = verify_element_isdisplayed("Apply_Filter");
			boolean verify_element_isdisplayed11 = verify_element_isdisplayed("Saved_Filter");
			boolean verify_element_isdisplayed12 = verify_element_isdisplayed("EditFirstIcon");
			boolean verify_element_isdisplayed13 = verify_element_isdisplayed("DeleteFirstIcon");
			boolean verify_element_isdisplayed14 = verify_element_isdisplayed("New_IO_Button");
			if (verify_element_isdisplayed && verify_element_isdisplayed2 && verify_element_isdisplayed3
					&& verify_element_isdisplayed4 && verify_element_isdisplayed5 && verify_element_isdisplayed6
					&& verify_element_isdisplayed7 && verify_element_isdisplayed8 && verify_element_isdisplayed9
					&& verify_element_isdisplayed10 && verify_element_isdisplayed11 && verify_element_isdisplayed12
					&& verify_element_isdisplayed13 && verify_element_isdisplayed14) {
				reportStep("The user is able to verify the UI in Filter Component successfully", "Pass");
			} else {
				reportStep("The user is not able to verify the UI in Filter Component as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the UI elements in the Filter Component" + e, "Fail");
		}

	}

	// Press Enter Key
	public void PressEnterKey() throws Exception {
		// To print the Indented Page in the Report Step
		String IntentedPage = "verifying pressing the enter key";
		try {
			Actions Action = new Actions(driver);
			Action.sendKeys(org.openqa.selenium.Keys.ENTER).perform();
			reportStep("The enter key is pressed successfully.", "Pass");
		} catch (Exception e) {
			reportStep("An exception occured while" + IntentedPage + "and the exception is" + e, "Fail");
		}
	}
	
	// Press Enter Key
		public void PressTabKey() throws Exception {
			// To print the Indented Page in the Report Step
			String IntentedPage = "verifying pressing the enter key";
			try {
				Actions Action = new Actions(driver);
				Action.sendKeys(org.openqa.selenium.Keys.TAB).perform();
				reportStep("The tab key is pressed successfully.", "Pass");
			} catch (Exception e) {
				reportStep("An exception occured while" + IntentedPage + "and the exception is" + e, "Fail");
			}
		}

	// Press Enter Key
	public void PressDownKey() throws Exception {
		// To print the Indented Page in the Report Step
		String IntentedPage = "verifying pressing the Down Arrow key";
		try {
			Actions Action = new Actions(driver);
			Action.sendKeys(org.openqa.selenium.Keys.DOWN).perform();
			reportStep("The Down Arrow key is pressed successfully.", "Pass");
		} catch (Exception e) {
			reportStep("An exception occured while" + IntentedPage + "and the exception is" + e, "Fail");
		}
	}

	public void PressLeftKey() throws Exception {
		// To print the Indented Page in the Report Step
		String IntentedPage = "verifying pressing the Left Arrow key";
		try {
			Actions Action = new Actions(driver);
			Action.sendKeys(org.openqa.selenium.Keys.LEFT).perform();
			reportStep("The Down Arrow key is pressed successfully.", "Pass");
		} catch (Exception e) {
			reportStep("An exception occured while" + IntentedPage + "and the exception is" + e, "Fail");
		}
	}

	public void Filter_Function() throws Exception {
		try {
			click_element("EditFirstIcon");
			Thread.sleep(1500);
			EnterInput(getLocators("WorkFlow_Configuration", "DescriptionField"), "Testing");
			
			for (int i = 0; i < 5; i++) {
				PressTabKey();
			}
			PressEnterKey();
			
			//click_element("EditPage_UpdateButton");
			Thread.sleep(2000);
			String ExpectedData = getElementText(getLocators("WorkFlow_Configuration", "Before_Filter_CreatedByDate"));
			click_element("Filter");
			click_element("Created_FromDate");
			PressEnterKey();

			click_element("Created_ToDate");
			PressEnterKey();
			click_element("Apply_Filter");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "After_Filter_CreatedByDate"));
			String ActualData = getElementText(getLocators("WorkFlow_Configuration", "After_Filter_CreatedByDate"));
			if (ExpectedData.equals(ActualData)) {
				reportStep("After clicking 'Apply', the filter" + ExpectedData + "is correctly displayed in the grid.",
						"Pass");
			} else {
				reportStep("After clicking 'Apply', the filter" + ExpectedData
						+ "is not correctly displayed in the grid as expected.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Filter function" + e, "Fail");
		}
	}

	// To generate Random Numbers
	public int generateRandomNumber() {
		Random random = new Random();
		return random.nextInt(2000) + 1; // Generates a number from 0 to 999, then adds 1 to make it 1 to 1000
	}

	public void Saved_Filter_Functions() throws Exception {
		click_element("Saved_Filter");

	}

	public void AddIO() throws Exception {
		try {
			waitUntilElementIsDisplayed(10, getLocators("WorkFlow_Configuration", "New_IO_Button"));
			click_element("New_IO_Button");
			waitUntilElementIsDisplayed(10, getLocators("WorkFlow_Configuration", "IO_NameField"));

			String IONameField = "Sample" + generateRandomNumber();
			EnterInput(getLocators("WorkFlow_Configuration", "IO_NameField"), IONameField);
			EnterInput(getLocators("WorkFlow_Configuration", "DescriptionField"), "TestDevice for TestSample");
			// click_element("Screen_IO");
			
			selectDropDownByValue(getLocators("WorkFlow_Configuration", "Field_Type"), "Number");
			//selectDropdownByindex(getLocators("WorkFlow_Configuration", "Field_Type"), 1);
			EnterInput(getLocators("WorkFlow_Configuration", "Mapping_Field"), "Field" + generateRandomNumber());
			EnterInput(getLocators("WorkFlow_Configuration", "Default_Value"), "2" + generateRandomNumber());
			scrollbartill("WorkFlow_Configuration", "Plus_Button");
			click_element("Plus_Button");
			click_element("Add_Button");
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "IO_FirstElement"));
			
			String ActualText = getElementText(getLocators("WorkFlow_Configuration", "IO_FirstElement"));
			
			System.out.println("IOName: "+ IONameField);
			System.out.println("ActualText: "+ ActualText);
			
			
			if (IONameField.equals(ActualText)) {
				reportStep("The added " + IONameField + " is added in the I/O grid successfully", "Pass");
			} else {
				reportStep("The added " + IONameField + " is not added in the I/O grid as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying New Add I/O" + e, "Fail");
		}
	}

	public void Verify_Input_Output_Breadcrumb() throws Exception {
		try {
			waitUntilElementIsDisplayed(10, getLocators("WorkFlow_Configuration", "New_IO_Button"));
			click_element("New_IO_Button");
			click_element("Input_Output_Breadcrumb");
			waitUntilElementIsDisplayed(10, getLocators("WorkFlow_Configuration", "New_IO_Button"));
			boolean WorkFlowTitleDisplayed = verify_element_isdisplayed("WorkFlow_ConfigTitle");
			if (WorkFlowTitleDisplayed) {
				reportStep(
						"The user is navigated to the Workflow Configuration Screen by clicking the Input/Output Breadcrumbs successfully",
						"Pass");
			} else {
				reportStep(
						"The user is not navigated to the Workflow Configuration Screen by clicking the Input/Output Breadcrumbs as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Input/Output Breadcrumb" + e, "Fail");
		}
	}

	/**
	 * Utility method to assert and report element display status.
	 */
	public void assertElementIsDisplayed(String key, String elementName) throws Exception {
		if (elementIsDisplayed(getLocators("WorkFlow_Configuration", key))) {
			reportStep(elementName + " is displayed successfully.", "Pass");
		} else {
			reportStep(elementName + " is NOT displayed.", "Fail");
		}
	}

	public void Navigate_IO_Screen() throws Exception {
		try {
			waitUntilElementIsDisplayed(10, getLocators("WorkFlow_Configuration", "New_IO_Button"));
			click_element("New_IO_Button");
			waitUntilElementIsDisplayed(10, getLocators("WorkFlow_Configuration", "IO_NameField"));
			assertElementIsDisplayed("IO_NameField", "IO Name Field");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Navigation of IO Screen" + e, "Fail");
		}
	}

	public void IOTypes() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "Device_IO"));
			assertElementIsDisplayed("Device_IO", "Device I/O");
			click_element("Device_IO");
			assertElementIsDisplayed("Queue_Name_Dropdown", "Queue Name");
			assertElementIsDisplayed("Screen_IO", "Screen I/O");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the IO Types" + e, "Fail");
		}
	}

	public void QueueName_DropdownValues() throws Exception {
		try {
			Thread.sleep(2000);
			waitUntilElementIsClickable(20, getLocators("WorkFlow_Configuration", "Device_IO"));
			// waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration",
			// "Device_IO"));
			click_element("Device_IO");
			assertElementIsDisplayed("Queue_Name_Dropdown", "Queue Name");
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "Queue_Name_Dropdown"));
			click_element("Queue_Name_Dropdown");
			// Locate all rows in the grid
			List<WebElement> gridRows = driver.findElements(By.xpath("(//span[text() = 'Select'])[2]/parent::span"));
			List<String> Handles = new ArrayList<>();

			// Store text of each row in Handles list
			for (WebElement row : gridRows) {
				Handles.add(row.getText());
			}

			// Get the total count of rows
			int totalRowCount = Handles.size();

			// Print the total row count
			System.out.println("Total Row Count in the Grid: " + totalRowCount);
			reportStep("The " + totalRowCount + " is displayed in the queue name dropdown", "Pass");

			// Print each row's data
			for (String handle : Handles) {
				System.out.println("Row Data: " + handle);
				reportStep("The " + handle + " is displayed in the queue name dropdown", "Pass");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Queue Name Dropdpwn" + e, "Fail");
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
			verifyAllCombinations("WorkFlow_Configuration", FieldName, Length);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Functionalities : " + FieldName, "Pass");
		}
	}

	public void FieldMapping_UI(String key, String ExpectedName) throws Exception {
		try {
			assertElementIsDisplayed(key, ExpectedName);
		} catch (Exception e) {
			reportStep("An error occurred while verifying" + ExpectedName + "UI :" + e, "Pass");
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

	public void FieldType_DropdownValues() throws Exception {
		try {
			// Expected dropdown values
			String[] expectedOptions = { "String", "Number", "Array", "Object" };

			// Click to display dropdown options
			click_element("Field_Type");

			// Get actual dropdown values
			String[] actualOptions = new String[4];
			actualOptions[0] = getElementText(getLocators("WorkFlow_Configuration", "Option_String"));
			actualOptions[1] = getElementText(getLocators("WorkFlow_Configuration", "Option_Number"));
			actualOptions[2] = getElementText(getLocators("WorkFlow_Configuration", "Option_Array"));
			actualOptions[3] = getElementText(getLocators("WorkFlow_Configuration", "Option_Object"));

			// Print actual options
			for (int i = 0; i < actualOptions.length; i++) {
				System.out.println("Option" + (i + 1) + " :" + actualOptions[i]);
			}

			// Compare each expected option with the actual option
			for (int i = 0; i < expectedOptions.length; i++) {
				compareValues(expectedOptions[i], actualOptions[i]);
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Field Dropdown values: " + e.getMessage(), "Fail");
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

	public void PlusButton_DisabledInitially() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "Plus_Button"));
			VerifyNoDataEntered("WorkFlow_Configuration", "Mapping_Field");
			boolean IsDisabled = isDisabled("Plus_Button");
			if (IsDisabled) {
				reportStep(
						"The Plus Button is disabled initially without filling any details in the fields successfully",
						"Pass");
			} else {
				reportStep(
						"The Plus Button is not disabled initially without filling any details in the fields as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Plus button" + e, "Fail");
		}
	}

	public void PlusButton_Enabled() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "Plus_Button"));

			selectDropdownByindex(getLocators("WorkFlow_Configuration", "Field_Type"), 1);
			EnterInput(getLocators("WorkFlow_Configuration", "Mapping_Field"), "Field" + generateRandomNumber());
			EnterInput(getLocators("WorkFlow_Configuration", "Default_Value"), "2" + generateRandomNumber());
			VerifyDataEntered("WorkFlow_Configuration", "Mapping_Field");

			boolean IsEnabled = isEnabled(getLocators("WorkFlow_Configuration", "Plus_Button"));
			if (IsEnabled) {
				reportStep("The Plus Button is enabled after filling Field type, Field, and Default value successfully",
						"Pass");
			} else {
				reportStep(
						"The Plus Button is not enabled after filling Field type, Field, and Default value as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Plus button" + e, "Fail");
		}
	}

	public void AddedDetailsDisplayed() throws Exception {

		try {
			String ExpectedFieldData = "Field" + generateRandomNumber();
			String ExpectedDefaultData = "2" + generateRandomNumber();

			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "Plus_Button"));

			selectDropdownByindex(getLocators("WorkFlow_Configuration", "Field_Type"), 1);
			EnterInput(getLocators("WorkFlow_Configuration", "Mapping_Field"), ExpectedFieldData);
			EnterInput(getLocators("WorkFlow_Configuration", "Default_Value"), ExpectedDefaultData);
			click_element("Plus_Button");

			String ActualFieldData = getElementText(getLocators("WorkFlow_Configuration", "Field_FirstElement"));
			String ActualDefaultData = getElementText(getLocators("WorkFlow_Configuration", "Default_FirstElement"));

			compareValues(ExpectedFieldData, ActualFieldData);
			compareValues(ExpectedDefaultData, ActualDefaultData);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Added details in the Field Mapping" + e, "Fail");
		}
	}
	
	public void AddedDetailsDisplayed1() throws Exception {

		try {
			String ExpectedFieldData = "Field" + generateRandomNumber();
			String ExpectedDefaultData = "2" + generateRandomNumber();

			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "Plus_Button"));

			selectDropdownByindex(getLocators("WorkFlow_Configuration", "Field_Type"), 1);
			EnterInput(getLocators("WorkFlow_Configuration", "Mapping_Field"), ExpectedFieldData);
			EnterInput(getLocators("WorkFlow_Configuration", "Default_Value"), ExpectedDefaultData);
			click_element("Plus_Button");

			String ActualFieldData = getElementText(getLocators("WorkFlow_Configuration", "Field_FirstElement"));
			String ActualDefaultData = getElementText(getLocators("WorkFlow_Configuration", "Default_FirstElement"));

			compareValues(ExpectedFieldData, ActualFieldData);
			compareValues(ExpectedDefaultData, ActualDefaultData);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Added details in the Field Mapping" + e, "Fail");
		}
	}

	public void Edit_FieldMapping() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "Plus_Button"));
			AddedDetailsDisplayed();
			assertElementIsDisplayed("Edit_FieldMapping", "Edit Icon");
			click_element("Edit_FieldMapping");

			String ExpectedFieldName = "Field" + generateRandomNumber();
			String ExpectedDefaultName = "2" + generateRandomNumber();

			EnterInput(getLocators("WorkFlow_Configuration", "Edit_FirstFieldElement"), ExpectedFieldName);
			EnterInput(getLocators("WorkFlow_Configuration", "Edit_FirstDefaultElement"), ExpectedDefaultName);
			click_element("Edit_GreenButton");

			String ActualFieldData = getElementText(getLocators("WorkFlow_Configuration", "Field_FirstElement"));
			compareValues(ExpectedFieldName, ActualFieldData);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Edit Field Mapping" + e, "Fail");
		}

	}

	public void Delete_FieldMapping() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "Plus_Button"));
			AddedDetailsDisplayed();
			assertElementIsDisplayed("Field_FirstElement", "Field First Element");
			assertElementIsDisplayed("Delete_FieldMapping", "Delete Icon");
			click_element("Delete_FieldMapping");

			boolean IsDeleted = ElementIsNotDisplayed("WorkFlow_Configuration", "Field_FirstElement");
			if (IsDeleted) {
				reportStep("The Added Field Mapping has been successfully deleted by clicking the delete icon.",
						"Pass");
			} else {
				reportStep("The Added Field Mapping has not been deleted by clicking the delete icon as expected.",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Delete in Field Mapping" + e, "Fail");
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
			waitUntilElementIsDisplayed(30, getLocators("WorkFlow_Configuration", FirstElementAftersort));
			String descendingText = getElementText(getLocators("WorkFlow_Configuration", FirstElementAftersort));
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

	public void Cancel_Function(String Cancel) throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "Cancel_Button"));

			String IONameField = "Sample" + generateRandomNumber();
			EnterInput(getLocators("WorkFlow_Configuration", "IO_NameField"), IONameField);
			EnterInput(getLocators("WorkFlow_Configuration", "DescriptionField"), "TestDevice for TestSample");
			
			for (int i = 0; i < 4; i++) {
				PressTabKey();				
			}
			
			PressEnterKey();

			//click_element(Cancel);
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "WorkFlow_ConfigTitle"));
			assertElementIsDisplayed("WorkFlow_ConfigTitle", "WorkFlow Title");

			String FirstElement = getElementText(getLocators("WorkFlow_Configuration", "IO_FirstElement"));
			System.out.println("FirstElement :" + FirstElement);

			if (!IONameField.equals(FirstElement)) {
				reportStep(
						"The User is navigated to the I/O screen by clicking the cancel button and Field details is not saved in the Grid",
						"Pass");
			} else {
				reportStep("The User is not navigated to the I/O screen by clicking the cancel button.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the cancel button" + e, "Fail");
		}
	}

	public void Verify_WorkFlowBreadcrumbs() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "Workflow_Breadcrumbs"));
			assertElementIsDisplayed("Admin_BreadCrumb", "Admin");
			isDisabled("Admin_BreadCrumb");

			assertElementIsDisplayed("Workflow_Breadcrumbs", "WorkFlow Configuration");
			isDisabled("Workflow_Breadcrumbs");

		} catch (Exception e) {
			reportStep("An error occurred while verifying the Workflow Breadcrumbs" + e, "Fail");
		}
	}

	public void Search_EnterKeyFunction() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "IOSecondElement"));
			String SecondElement = getElementText(getLocators("WorkFlow_Configuration", "IOSecondElement"));
			System.out.println("SecondElement:" + SecondElement);
			EnterInput(getLocators("WorkFlow_Configuration", "SearchField"), SecondElement);

			Enterkey();
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(10, getLocators("WorkFlow_Configuration", "IOFirstElement"));
			String FirtsElement = getElementText(getLocators("WorkFlow_Configuration", "IOFirstElement"));
			System.out.println();

			if (SecondElement.equals(FirtsElement)) {
				reportStep("The Searched element" + SecondElement
						+ " is visible in the I/O grid after clicking search icon successfully", "Pass");
			} else {
				reportStep("The Searched element" + SecondElement
						+ " is not visible in the I/O grid after clicking search icon as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Search Function in the Input/Output screen" + e, "Fail");
		}
	}

	public void VerifyNoRecordsDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "SearchField"));
			EnterInput(getLocators("WorkFlow_Configuration", "SearchField"), "1" + generateRandomNumber());

			Enterkey();

			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "No_DetailsFound"));
			assertElementIsDisplayed("No_DetailsFound", "No Records Found");
		} catch (Exception e) {
			reportStep("An error occurred while verifying No records found" + e, "Fail");
		}
	}

	public void Verify_FilterFields() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "Filter"));
			String ExpectedFilterDate = getElementText(
					getLocators("WorkFlow_Configuration", "Before_Filter_CreatedByDate"));
			System.out.println("ExpectedFilterDate :" + ExpectedFilterDate);

			click_element("Filter");
			EnterInput(getLocators("WorkFlow_Configuration", "Created_FromDate"), ExpectedFilterDate);
			EnterInput(getLocators("WorkFlow_Configuration", "Created_ToDate"), ExpectedFilterDate);
			EnterInput(getLocators("WorkFlow_Configuration", "Modified_FromDate"), ExpectedFilterDate);
			EnterInput(getLocators("WorkFlow_Configuration", "Modified_ToDate"), ExpectedFilterDate);

			click_element("Apply_Filter");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "After_Filter_CreatedByDate"));
			String ActualFilterDate = getElementText(
					getLocators("WorkFlow_Configuration", "After_Filter_CreatedByDate"));
			System.out.println("ActualFilterDate :" + ActualFilterDate);

			compareValues(ExpectedFilterDate, ActualFilterDate);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Filter Fields" + e, "Fail");
		}
	}

	public void Verify_FilterRestriction() throws Exception {
		try {
			click_element("Filter");
			EnterInput(getLocators("WorkFlow_Configuration", "Created_FromDate"), "3000" + generateRandomNumber());
			EnterInput(getLocators("WorkFlow_Configuration", "Created_ToDate"), "3000" + generateRandomNumber());
			EnterInput(getLocators("WorkFlow_Configuration", "Modified_FromDate"), "3000" + generateRandomNumber());
			EnterInput(getLocators("WorkFlow_Configuration", "Modified_ToDate"), "3000" + generateRandomNumber());
			reportStep("Date fields failed to restrict invalid future dates", "Fail");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Filter fields" + e, "Fail");
		}
	}

	public void Verify_ClearFilter() throws Exception {
		try {
			click_element("Filter");
			EnterInput(getLocators("WorkFlow_Configuration", "Created_FromDate"), "3/2/2025");
			EnterInput(getLocators("WorkFlow_Configuration", "Created_ToDate"), "3/2/2025");
			click_element("Clear_Filter");
			Thread.sleep(3000);
			isDisabled("Apply_Filter");

			isDisabled("Save_ApplyButton");

			VerifyNoDataEntered("WorkFlow_Configuration", "Created_FromDate");

		} catch (Exception e) {
			reportStep("An error occurred while verifying the Clear Function" + e, "Fail");
		}
	}

	public void SavedFilter_UI() throws Exception {
		try {
			click_element("Filter");

			EnterInput(getLocators("WorkFlow_Configuration", "Created_FromDate"), "2025/2/3");
			EnterInput(getLocators("WorkFlow_Configuration", "Created_ToDate"), "2025/2/3");
			click_element("Save_ApplyButton");

			assertElementIsDisplayed("FilterName", "Filter Name");
			assertElementIsDisplayed("CancelButton", "Cancel Button");
			assertElementIsDisplayed("SaveButton", "Save Button");

			String ExpectedFilterName = "Test" + generateRandomNumber();
			EnterInput(getLocators("WorkFlow_Configuration", "FilterName"), ExpectedFilterName);

			click_element("SaveButton");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "Filter"));
			click_element("Filter");
			click_element("SavedFilterTab");
			String ActualFilterName = getElementText(getLocators("WorkFlow_Configuration", "SavedFilterFirstElement"));
			System.out.println("ActualFilterName :" + ActualFilterName);

			compareValues(ExpectedFilterName, ActualFilterName);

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
			reportStep("An error occurred while verifying the Saved filter" + e, "Fail");
		}
	}

	public void VerifyFilterNameCombination() throws Exception {
		try {
			String ExpectedFilterDate = getElementText(
					getLocators("WorkFlow_Configuration", "Before_Filter_CreatedByDate"));
			System.out.println("ExpectedFilterDate :" + ExpectedFilterDate);
			click_element("Filter");

			EnterInput(getLocators("WorkFlow_Configuration", "Created_FromDate"), ExpectedFilterDate);
			EnterInput(getLocators("WorkFlow_Configuration", "Created_ToDate"), ExpectedFilterDate);
			click_element("Save_ApplyButton");

			VerifyFunctionalitiesInFields("FilterName", 255);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Filter Name Combinations :" + e, "Fail");
		}

	}

	public void SavedFilterDefaultSettings() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "Filter"));
			click_element("Filter");
			click_element("SavedFilterTab");
			Thread.sleep(3000);
			click_element("SavedFilterFirstOption");
			click_element("SetAsDefault");
			Thread.sleep(2000);
			assertElementIsDisplayed("DefaultStatus", "Default Status");
			String ActualStatus = getElementText(getLocators("WorkFlow_Configuration", "DefaultStatus"));
			System.out.println("ActualStatus :" + ActualStatus);

			String ExpectedStatus = "Default";
			System.out.println("ExpectedStatus :" + ExpectedStatus);

			compareValues(ActualStatus, ExpectedStatus);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Saved Filter Default Status" + e, "Fail");
		}
	}

	public void Verify_SavedFilterEdit() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("WorkFlow_Configuration", "Filter"));
			click_element("Filter");
			click_element("SavedFilterTab");
			Thread.sleep(3000);
			click_element("SavedFilterFirstOption");
			click_element("");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void Verify_Reorder_Navigation() throws Exception {
		click_element("");
	}
	
}
