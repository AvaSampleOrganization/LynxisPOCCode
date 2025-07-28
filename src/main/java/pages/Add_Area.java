package pages;

import java.util.Random;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;

public class Add_Area extends WebBase {
	public Add_Area(RemoteWebDriver driver, ExtentTest node) {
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

			clickElement(getLocators("Add_Area", key));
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
			boolean flag = verifyElementtext(getLocators("Add_Area", key), expected);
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
			boolean flag = isDisplayed(getLocators("Add_Area", key));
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
	 * This method is used to verify Add Area Navigation.
	 * 
	 * @throws Exception if an error occurs while verifying the Add Area navigation.
	 */
	public void AddAreaNavigation() throws Exception {
		try {
			// Wait for the Admin Tab to be displayed and click it
			waitUntilElementIsDisplayed(30, getLocators("Add_Area", "AdminTab"));
			click_element("AdminTab");
			reportStep("Admin Tab clicked successfully.", "Pass");

			// Click on Manage Sites Tab
			click_element("ManageSitesTab");
			reportStep("Manage Sites Tab clicked successfully.", "Pass");

			// Wait for the first site to be displayed and click it
			waitUntilElementIsDisplayed(10, getLocators("Add_Area", "FirstSite"));
			click_element("FirstSite");
			reportStep("First Site clicked successfully.", "Pass");

			// Click on Add Area
			click_element("AddArea");
			reportStep("Add Area button clicked successfully.", "Pass");

			// Wait for the Add Area Title to be displayed
			waitUntilElementIsDisplayed(10, getLocators("Add_Area", "AddAreaTitle"));

			// Verify if the Add Area Title is displayed
			boolean isAddAreaTitleDisplayed = verify_element_isdisplayed("AddAreaTitle");

			// Report based on verification result
			if (isAddAreaTitleDisplayed) {
				reportStep("Successfully navigated to the Add Area title.", "Pass");
			} else {
				reportStep("Failed to navigate to the Add Area title as expected.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Add Area Navigation: " + e.getMessage(), "Fail");
		}
	}

	// To generate Random Numbers
	public int generateRandomNumber() {
		Random random = new Random();
		return random.nextInt(2000) + 1; // Generates a number from 0 to 999, then adds 1 to make it 1 to 1000
	}

	/**
	 * This method is used to navigate to add Area.
	 *
	 * @param AreaName     The name of the area to be added.
	 * @param Description  A brief description of the area.
	 * @param Areacode     The code associated with the area.
	 * @param AddButton    The locator for the Add button.
	 * @param SearchField  The locator for the search input field.
	 * @param FirstElement The locator for the first element in the search results.
	 * @throws Exception if an error occurs while adding the area.
	 */
	public void AddArea(String AreaName, String Description, String Areacode, String AddButton, String SearchField,
			String FirstElement) throws Exception {
		try {
			// Wait for the Area Name field to be displayed and enter data
			waitUntilElementIsDisplayed(10, getLocators("Add_Area", AreaName));
			String ActualData = "TestRoute" + generateRandomNumber();
			System.out.println("ActualData: " + ActualData);
			EnterInput(getLocators("Add_Area", AreaName), ActualData);
			reportStep("Entered Area Name: " + ActualData, "Pass");

			// Enter description
			String testDescription = "Testing Sample Description" + generateRandomNumber();
			EnterInput(getLocators("Add_Area", Description), testDescription);
			reportStep("Entered Description: " + testDescription, "Pass");

			// Enter area code
			String areaCode = "1" + generateRandomNumber();
			EnterInput(getLocators("Add_Area", Areacode), areaCode);
			reportStep("Entered Area Code: " + areaCode, "Pass");

			// Wait for the Add button to be clickable and click it
			waitUntilElementIsClickable(10, getLocators("Add_Area", AddButton));
			click_element(AddButton);
			reportStep("Clicked on Add Button successfully.", "Pass");

			// Wait and enter search input
			Thread.sleep(3000); // Consider using a more dynamic wait instead of Thread.sleep
			EnterInput(getLocators("Add_Area", SearchField), ActualData);
			Enterkey();
			reportStep("Entered search input: " + ActualData, "Pass");

			// Wait for search results and verify
			Thread.sleep(3000); // Consider using a more dynamic wait instead of Thread.sleep
			waitUntilElementIsDisplayed(10, getLocators("Add_Area", FirstElement));

			String ExpectedSearch = getElementText(getLocators("Add_Area", FirstElement));
			System.out.println("ExpectedSearch: " + ExpectedSearch);

			// Verify if the added area is displayed in search results
			if (ActualData.equals(ExpectedSearch)) {
				reportStep("The user was able to add site '" + AreaName + "' successfully.", "Pass");
			} else {
				reportStep("The user was not able to add site '" + AreaName + "' as expected.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while adding the area: " + e.getMessage(), "Fail");
		}
	}

	/**
	 * This method is used to verify the cancel button functionality.
	 *
	 * @param Cancel    The locator for the Cancel button.
	 * @param LaneTitle The locator for the Site Title element.
	 * @throws Exception if an error occurs while verifying cancel button
	 *                   functionality.
	 */
	public void CancelButtonFunctionality(String Cancel, String LaneTitle) throws Exception {
		try {
			waitUntilElementIsDisplayed(10, getLocators("Add_Area", Cancel));
			click_element(Cancel);
			waitUntilElementIsDisplayed(10, getLocators("Add_Area", LaneTitle));
			boolean SiteTitleDisplayedAfterCancel = verify_element_isdisplayed(LaneTitle);
			if (SiteTitleDisplayedAfterCancel) {
				reportStep("The user is able to navaigate to the " + LaneTitle + "By clicking" + Cancel
						+ "button successfully", "Pass");
			} else {
				reportStep("The user is not able to navaigate to the " + LaneTitle + "By clicking" + Cancel
						+ "button as expected", "Fail");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + Cancel + "function :" + e, "Fail");
		}
	}

	/**
	 * This method is used to verify if the Add button is enabled based on mandatory
	 * fields.
	 *
	 * @param AreaName    The name of the area to be added.
	 * @param Description A brief description of the area.
	 * @param Areacode    The code associated with the area.
	 * @param AddButton   The locator for the Add button.
	 * @throws Exception if an error occurs while checking the Add button status.
	 */
	public void AddButtonEnableCheck(String AreaName, String Description, String Areacode, String AddButton)
			throws Exception {
		try {
			waitUntilElementIsDisplayed(10, getLocators("Add_Area", AddButton));
			boolean Adddisabled = isDisabled("Add_Area", AddButton);
			if (Adddisabled) {
				reportStep("The" + AddButton + "is disabled without filling Mandatory fields as expected", "Pass");
			} else {
				reportStep("The" + AddButton + "is not disabled without filling Mandatory fields as expected", "Fail");
			}
			EnterInput(getLocators("Add_Area", AreaName), "Test");
			EnterInput(getLocators("Add_Area", Description), "Testing Purpose");
			EnterInput(getLocators("Add_Area", Areacode), "007");
			Boolean Addenabled = isEnabled(getLocators("Add_Area", AddButton));
			if (Addenabled) {
				reportStep("The" + AddButton + "is enabled after filling Mandatory fields as expected", "Pass");
			} else {
				reportStep("The" + AddButton + "is not enabled after filling Mandatory fields as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying" + AddButton + e, "Fail");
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
			verifyAllCombinations("Add_Area", FieldName, Length);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Functionalities : " + FieldName, "Pass");
		}
	}

	/**
	 * This method is used to verify the Back Icon Navigation.
	 * 
	 * @param BackIcon  The locator for the Back Icon.
	 * @param LaneTitle The title of the lane to verify navigation.
	 * @throws Exception if an error occurs while verifying the Back Icon
	 *                   navigation.
	 */
	public void VerifyBackIconNavigation(String BackIcon, String LaneTitle) throws Exception {
		try {
			// Wait for the Back Icon to be clickable and click it
			waitUntilElementIsClickable(10, getLocators("Add_Area", BackIcon));
			click_element(BackIcon);
			reportStep("Clicked on the Back Icon successfully.", "Pass");

			// Wait for the Lane Title to be displayed
			waitUntilElementIsDisplayed(10, getLocators("Add_Area", LaneTitle));

			// Verify if the Lane Title is displayed
			boolean isLaneTitleDisplayed = verify_element_isdisplayed(LaneTitle);

			// Report based on verification result
			if (isLaneTitleDisplayed) {
				reportStep("The user was able to navigate to '" + LaneTitle + "' by clicking the '" + BackIcon
						+ "' successfully.", "Pass");
			} else {
				reportStep("The user was not able to navigate to '" + LaneTitle + "' by clicking the '" + BackIcon
						+ "' as expected.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Back Icon navigation: " + e.getMessage(), "Fail");
		}
	}

	/**
	 * This method is used to verify the validation messages.
	 *
	 * @param AreaName    The locator for the Area Name field.
	 * @param Description The locator for the Description field.
	 * @param Areacode    The locator for the Area Code field.
	 * @param AddButton   The locator for the Add button.
	 * @throws Exception if an error occurs while verifying validation messages.
	 */
	public void ValidationMessageCheck(String AreaName, String Description, String Areacode, String AddButton)
			throws Exception {
		try {
			// Enter invalid data into the Area Name field
			String invalidAreaName = "1" + generateRandomNumber();
			EnterInput(getLocators("Add_Area", AreaName), invalidAreaName);
			reportStep("Entered invalid Area Name: " + invalidAreaName, "Pass");

			// Enter invalid data into the Description field
			String invalidDescription = "0000";
			EnterInput(getLocators("Add_Area", Description), invalidDescription);
			reportStep("Entered invalid Description: " + invalidDescription, "Pass");

			// Enter invalid data into the Area Code field
			String invalidAreaCode = "AAAA";
			EnterInput(getLocators("Add_Area", Areacode), invalidAreaCode);
			reportStep("Entered invalid Area Code: " + invalidAreaCode, "Pass");

			// Click on the Add button
			click_element(AddButton);
			reportStep("Clicked on Add button successfully.", "Pass");
			Thread.sleep(2000);

			// Wait for validation message to be displayed
			waitUntilElementIsDisplayed(10, getLocators("Add_Area", "AreaCodeValidation"));

			// Verify if the validation message is displayed
			boolean isValidationDisplayed = verify_element_isdisplayed("AreaCodeValidation");

			// Report based on verification result
			if (isValidationDisplayed) {
				reportStep(
						"The user was displayed with the validation message successfully after entering invalid data.",
						"Pass");
			} else {
				reportStep(
						"The user was not displayed with the validation message as expected after entering invalid data.",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the validation message: " + e.getMessage(), "Fail");
		}
	}

}