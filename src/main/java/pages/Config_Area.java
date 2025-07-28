package pages;

import java.util.Random;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;

public class Config_Area extends WebBase {
	public Config_Area(RemoteWebDriver driver, ExtentTest node) {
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
	
				clickElement(getLocators("Config_Area", key));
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
			boolean flag = verifyElementtext(getLocators("Config_Area", key), expected);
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
			boolean flag = isDisplayed(getLocators("Config_Area", key));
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
	 * This method verifies the navigation to the Configuration Area.
	 * 
	 * @param adminTabLocator       Locator for the Admin Tab.
	 * @param manageSitesTabLocator Locator for the Manage Sites Tab.
	 * @param firstAreaLocator      Locator for the First Area.
	 * @param configAreaLocator     Locator for the Configuration Area.
	 * @param configTitleLocator    Locator for the Configuration Title.
	 * @throws Exception if an error occurs during verification.
	 */
	public void ConfigurationAreaNavigation() throws Exception {
		try {
			// Wait for the Admin Tab to be displayed and click it
			Thread.sleep(5000);
			waitUntilElementIsDisplayed(30, getLocators("Config_Area", "AdminTab"));
			click_element("AdminTab");
			reportStep("Admin Tab clicked successfully.", "Pass");

			// Click on Manage Sites Tab
			click_element("ManageSitesTab");
			reportStep("Manage Sites Tab clicked successfully.", "Pass");

			// Wait for the first area to be displayed and click it
			waitUntilElementIsDisplayed(10, getLocators("Config_Area", "FirstArea"));
			click_element("FirstArea");
			reportStep("First Area clicked successfully.", "Pass");

			// Click on Configuration Area
			click_element("Config_Area");
			reportStep("Clicked on Configuration Area successfully.", "Pass");

			// Wait for the Configuration Title to be displayed
			waitUntilElementIsDisplayed(10, getLocators("Config_Area", "ConfigurationTitle"));
			// Verify if the Configuration Title is displayed
			boolean isAreaConfigurationTitleDisplayed = verify_element_isdisplayed("ConfigurationTitle");

			// Report based on verification result
			if (isAreaConfigurationTitleDisplayed) {
				reportStep("The user was able to navigate to the Configuration Area Screen successfully.", "Pass");
			} else {
				reportStep("The user was not able to navigate to the Configuration Area Screen as expected.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Configuration Area Screen Navigation: " + e.getMessage(),
					"Fail");
		}
	}



	/**
	 * This method verifies the UI elements on the Config Screen.
	 * 
	 * @param keyGridTitleLocator     Locator for the Key Grid Title.
	 * @param valueGridTitleLocator   Locator for the Value Grid Title.
	 * @param actionsGridTitleLocator Locator for the Actions Grid Title.
	 * @param saveButtonLocator       Locator for the Save Button.
	 * @param cancelButtonLocator     Locator for the Cancel Button.
	 * @throws Exception if an error occurs during UI verification.
	 */
	public void VerifyUIConfigScreen() throws Exception {
		try {
			// Wait for the Key Grid Title to be displayed
			waitUntilElementIsDisplayed(30, getLocators("Config_Area", "KeyGridTitle"));

			// Verify each UI element and store the results
			boolean isKeyGridDisplayed = verify_element_isdisplayed("KeyGridTitle");
			boolean isValueDisplayed = verify_element_isdisplayed("ValueGridTitle");
			boolean isActionsDisplayed = verify_element_isdisplayed("ActionsGridTitle");
			boolean isSaveDisplayed = verify_element_isdisplayed("SaveButton");
			boolean isCancelDisplayed = verify_element_isdisplayed("CancelButton");
			// Log results for individual elements
			reportStep("Key Grid Displayed: " + isKeyGridDisplayed, isKeyGridDisplayed ? "Pass" : "Fail");
			reportStep("Value Grid Displayed: " + isValueDisplayed, isValueDisplayed ? "Pass" : "Fail");
			reportStep("Actions Grid Displayed: " + isActionsDisplayed, isActionsDisplayed ? "Pass" : "Fail");
			reportStep("Save Button Displayed: " + isSaveDisplayed, isSaveDisplayed ? "Pass" : "Fail");
			reportStep("Cancel Button Displayed: " + isCancelDisplayed, isCancelDisplayed ? "Pass" : "Fail");
			// Overall verification result
			if (isKeyGridDisplayed && isValueDisplayed && isActionsDisplayed && isSaveDisplayed && isCancelDisplayed) {
				reportStep("All UI elements are displayed successfully on the Config Screen.", "Pass");
			} else {
				reportStep("One or more UI elements are not displayed as expected on the Config Screen.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Config UI: " + e.getMessage(), "Fail");
		}
	}

	/**
	 * This method verifies all combinations for a specified field in the Config
	 * Area.
	 * 
	 * @param fieldName The name of the field to verify combinations for.
	 * @throws Exception if an error occurs while verifying field combinations.
	 */
	public void VerifyFunctionalitiesInFields(String FieldName) throws Exception {
		try {
			verifyAllCombinations("Config_Area", FieldName, 200);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Functionalities : " + FieldName, "Pass");
		}
	}

	/**
	 * This method verifies the functionality of the close icon.
	 * 
	 * @param cancelIconLocator Locator for the Cancel Icon.
	 * @param laneTitleLocator Locator for the Lane Title.
	 * @throws Exception if an error occurs while verifying the close function.
	 */
	public void CloseIconFunction() throws Exception {
		try {
			// Click the Cancel Icon
			click_element("CancelIcon");
			reportStep("Clicked on the Cancel Icon successfully.", "Pass");

			// Wait for the Lane Title to be displayed
			waitUntilElementIsDisplayed(10, getLocators("Config_Area", "LaneTitle"));

			// Verify if the Lane Title is displayed
			boolean isLaneTitleDisplayed = verify_element_isdisplayed("LaneTitle");

			// Report based on verification result
			if (isLaneTitleDisplayed) {
				reportStep("The user successfully navigated to the Lane screen after clicking the Close icon.", "Pass");
			} else {
				reportStep("The user did not navigate to the Lane screen as expected after clicking the Close icon.",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the close icon function:" + e.getMessage(), "Fail");
		}
	}

	/**
	 * This method verifies the enablement of the Save button in the Config screen.
	 * 
	 * @param saveButtonLocator Locator for the Save Button.
	 * @param keyFieldLocator   Locator for the Key Field.
	 * @param valueFieldLocator Locator for the Value Field.
	 * @param plusButtonLocator Locator for the Plus Button.
	 * @throws Exception if an error occurs while verifying the Save button
	 *                   functionality.
	 */
	public void SaveButtonEnable() throws Exception {
		try {
			// Check if the Save button is initially disabled
			boolean isSaveButtonInitiallyDisabled = isDisabled("Config_Area", "SaveButton");
			if (isSaveButtonInitiallyDisabled) {
				reportStep("The Save button is disabled as expected without filling the mandatory fields", "Pass");
			} else {
				reportStep("The Save button is not disabled as expected without filling the mandatory fields.", "Fail");
			}

			// Fill in mandatory fields
			EnterInput(getLocators("Config_Area", "KeyField"), "Test3");
			reportStep("Entered value 'Test3' into Key Field.", "Pass");

			EnterInput(getLocators("Config_Area", "ValueField"), "007");
			reportStep("Entered value '007' into Value Field.", "Pass");

			// Click the Plus button to add the entry
			click_element("PlusButton");
			reportStep("Clicked on Plus Button successfully.", "Pass");

			// Check if the Save button is now enabled
			boolean isSaveButtonEnabled = isEnabled(getLocators("Config_Area", "SaveButton"));
			if (isSaveButtonEnabled) {
				reportStep("The Save button is enabled successfully after filling the mandatory fields.", "Pass");
			} else {
				reportStep("The Save button is not enabled as expected after filling the mandatory fields.", "Fail");
			}
		} catch (Exception e) {
			reportStep("Error verifying Save button enablement: " + e.getMessage(), "Fail");
		}
	}
	
	
	/**
	 * This method verifies the enablement of the Save button in the Config screen.
	 * 
	 * @param saveButtonLocator Locator for the Save Button.
	 * @param keyFieldLocator   Locator for the Key Field.
	 * @param valueFieldLocator Locator for the Value Field.
	 * @param plusButtonLocator Locator for the Plus Button.
	 * @throws Exception if an error occurs while verifying the Save button
	 *                   functionality.
	 */
	public void SaveButtonEnable2() throws Exception {
		try {
			// Check if the Save button is initially disabled
			boolean isSaveButtonInitiallyDisabled = isDisabled("Config_Area", "SaveButton");
			if (isSaveButtonInitiallyDisabled) {
				reportStep("The Save button is disabled as expected without filling the mandatory fields", "Pass");
			} else {
				reportStep("The Save button is not disabled as expected without filling the mandatory fields.", "Fail");
			}

			// Fill in mandatory fields
			EnterInput(getLocators("Config_Area", "KeyField"), "Test3" + generateRandomNumber());
			reportStep("Entered value typed into Key Field.", "Pass");

			EnterInput(getLocators("Config_Area", "ValueField"), "007");
			reportStep("Entered value '007' into Value Field.", "Pass");

			// Click the Plus button to add the entry
			click_element("PlusButton");
			reportStep("Clicked on Plus Button successfully.", "Pass");

			// Check if the Save button is now enabled
			boolean isSaveButtonEnabled = isEnabled(getLocators("Config_Area", "SaveButton"));
			
			if (isSaveButtonEnabled) {
				reportStep("The Save button is enabled successfully after filling the mandatory fields.", "Pass");
			} else {
				reportStep("The Save button is not enabled as expected after filling the mandatory fields.", "Fail");
			}
		} catch (Exception e) {
			reportStep("Error verifying Save button enablement: " + e.getMessage(), "Fail");
		}
	}
	
	
	//This method is used to delete the saved config
	public void DeleteSavedConfig() throws Exception {
		try {
			
			waitUntilElementIsDisplayed(20, getLocators("Config_Area", "DeleteIcon"));
			click_element("DeleteIcon");
			//click_element("SaveButton");

		} catch (Exception e) {
			reportStep("Error verifying Save button enablement: " + e.getMessage(), "Fail");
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
	 * This method verifies the save functionality in the Config screen.
	 * 
	 * @param keyFieldLocator      Locator for the Key Field.
	 * @param valueFieldLocator    Locator for the Value Field.
	 * @param plusButtonLocator    Locator for the Plus Button.
	 * @param saveButtonLocator    Locator for the Save Button.
	 * @param firstKeyValueLocator Locator for the First Key Value.
	 * @param laneTitleLocator     Locator for the Lane Title.
	 * @throws Exception if an error occurs while verifying the save functionality.
	 */
	public void SaveFunctions() throws Exception {
		try {
			// Define the expected value for verification
			String expectedValue = "Test3";

			// Enter values into the Key and Value fields
			EnterInput(getLocators("Config_Area", "KeyField"), expectedValue);
			reportStep("Entered value " + expectedValue + "' into Key Field.", "Pass");

			EnterInput(getLocators("Config_Area", "ValueField"), "007");
			reportStep("Entered value '007' into Value Field.", "Pass");

			// Click the Plus button to add the entry
			click_element("PlusButton");
			Thread.sleep(2000);
			reportStep("Clicked on Plus Button successfully.", "Pass");

			// Get the actual value from the grid and verify it
			String actualValue = getElementText(getLocators("Config_Area", "FirstKeyValue"));
			if (expectedValue.equals(actualValue)) {
				reportStep("The saved configuration is displayed in the grid successfully.", "Pass");
			} else {
				reportStep("The saved configuration is not displayed in the grid as expected. Expected: '"
						+ expectedValue + "', Actual: '" + actualValue + "'", "Fail");
			}

			// Click the Save button
			click_element("SaveButton");
			reportStep("Clicked on Save Button successfully.", "Pass");

			// Verify if the Lane Title is displayed after saving
			boolean isLaneTitleDisplayed = verify_element_isdisplayed("LaneTitle");
			if (isLaneTitleDisplayed) {
				reportStep(
						"The user is able to view the Lane screen after saving the configuration in the grid successfully.",
						"Pass");
			} else {
				reportStep(
						"The user is not able to view the Lane screen after saving configuration in the grid as expected.",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the save button functions: " + e.getMessage(), "Fail");
		}
	}
	
	
	/**
	 * This method verifies the save functionality in the Config screen.
	 * 
	 * @param keyFieldLocator      Locator for the Key Field.
	 * @param valueFieldLocator    Locator for the Value Field.
	 * @param plusButtonLocator    Locator for the Plus Button.
	 * @param saveButtonLocator    Locator for the Save Button.
	 * @param firstKeyValueLocator Locator for the First Key Value.
	 * @param laneTitleLocator     Locator for the Lane Title.
	 * @throws Exception if an error occurs while verifying the save functionality.
	 */
	public void SaveFunctions2() throws Exception {
		try {
			// Define the expected value for verification
			String expectedValue = "Test003";

			// Enter values into the Key and Value fields
			EnterInput(getLocators("Config_Area", "KeyField"), expectedValue);
			
			reportStep("Entered value " + expectedValue + "' into Key Field.", "Pass");

			EnterInput(getLocators("Config_Area", "ValueField"), "007");
			reportStep("Entered value '007' into Value Field.", "Pass");

			// Click the Plus button to add the entry
			click_element("PlusButton");
			Thread.sleep(2000);
			reportStep("Clicked on Plus Button successfully.", "Pass");

			// Get the actual value from the grid and verify it
			String actualValue = getElementText(getLocators("Config_Area", "FirstKeyValue"));
			if (expectedValue.equals(actualValue)) {
				reportStep("The saved configuration is displayed in the grid successfully.", "Pass");
			} else {
				reportStep("The saved configuration is not displayed in the grid as expected. Expected: '"
						+ expectedValue + "', Actual: '" + actualValue + "'", "Fail");
			}

			// Click the Save button
			click_element("SaveButton");
			reportStep("Clicked on Save Button successfully.", "Pass");

			// Verify if the Lane Title is displayed after saving
			boolean isLaneTitleDisplayed = verify_element_isdisplayed("LaneTitle");
			if (isLaneTitleDisplayed) {
				reportStep(
						"The user is able to view the Lane screen after saving the configuration in the grid successfully.",
						"Pass");
			} else {
				reportStep(
						"The user is not able to view the Lane screen after saving configuration in the grid as expected.",
						"Fail");
			} 
		} catch (Exception e) {
			reportStep("An error occurred while verifying the save button functions: " + e.getMessage(), "Fail");
		}
	}

	/**
	 * This method verifies the edit functionality in the Config screen.
	 * 
	 * @param keyFieldLocator       Locator for the Key Field.
	 * @param valueFieldLocator     Locator for the Value Field.
	 * @param plusButtonLocator     Locator for the Plus Button.
	 * @param editIconLocator       Locator for the Edit Icon.
	 * @param editKeyFieldLocator   Locator for the Edit Key Field.
	 * @param editValueFieldLocator Locator for the Edit Value Field.
	 * @param greenButtonLocator    Locator for the Green Button.
	 * @param firstKeyValueLocator  Locator for the First Key Value.
	 * @throws Exception if an error occurs while verifying the edit functionality.
	 */
	public void EditFunctions() throws Exception {
		try {
			// Define expected values for verification
			String expectedValue = "Test3";
			String expectedValueAfterSave = "Test5";

			// Enter values into the Key and Value fields
			EnterInput(getLocators("Config_Area", "KeyField"), expectedValue);
			reportStep("Entered value '" + expectedValue + "' into Key Field.", "Pass");

			EnterInput(getLocators("Config_Area", "ValueField"), "007");
			reportStep("Entered value '007' into Value Field.", "Pass");

			// Click the Plus button to add the entry
			click_element("PlusButton");
			reportStep("Clicked on Plus Button successfully.", "Pass");

			// Get the actual value from the grid and verify it
			String actualValue = getElementText(getLocators("Config_Area", "FirstKeyValue"));
			if (expectedValue.equals(actualValue)) {
				reportStep("The saved configuration is displayed in the grid successfully.", "Pass");
			} else {
				reportStep("The user is not able to view the saved configuration in the grid as expected. Expected: '"
						+ expectedValue + "', Actual: '" + actualValue + "'", "Fail");
			}

			// Click on the Edit icon to modify the entry
			click_element("EditIcon");
			reportStep("Clicked on Edit Icon successfully.", "Pass");

			// Enter new values into the Edit Key and Value fields
			EnterInput(getLocators("Config_Area", "EditKeyField"), expectedValueAfterSave);
			reportStep("Entered new value '" + expectedValueAfterSave + "' into Edit Key Field.", "Pass");

			EnterInput(getLocators("Config_Area", "EditValueField"), "009");
			reportStep("Entered new value '009' into Edit Value Field.", "Pass");

			// Click the Green button to save changes
			click_element("GreenButton");
			reportStep("Clicked on Green Button successfully.", "Pass");

			// Get the actual value after edit and verify it
			String actualValueAfterEdit = getElementText(getLocators("Config_Area", "FirstKeyValue"));
			if (expectedValueAfterSave.equals(actualValueAfterEdit)) {
				reportStep("The user is able to view the updated configuration in the grid successfully.", "Pass");
			} else {
				reportStep("The user is not able to view the updated configuration in the grid as expected. Expected: '"
						+ expectedValueAfterSave + "', Actual: '" + actualValueAfterEdit + "'", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the edit functions: " + e.getMessage(), "Fail");
		}
	}

	/**
	 * This method verifies the Cancel button functionality.
	 * 
	 * @param cancelButtonLocator Locator for the Cancel Button.
	 * @param laneTitleLocator    Locator for the Lane Title.
	 * @throws Exception if an error occurs while verifying the Cancel button
	 *                   functionality.
	 */
	public void CancelFunction() throws Exception {
		try {
			// Click the Cancel button
			click_element("CancelButton");
			reportStep("Clicked on Cancel Button successfully.", "Pass");

			// Wait for the Lane Title to be displayed
			waitUntilElementIsDisplayed(10, getLocators("Config_Area", "LaneTitle"));

			// Verify if the Lane Title is displayed
			boolean isLaneTitleDisplayed = verify_element_isdisplayed("LaneTitle");

			// Report based on verification result
			if (isLaneTitleDisplayed) {
				reportStep("The user is able to click the Cancel button and navigated to the Lane screen successfully.",
						"Pass");
			} else {
				reportStep(
						"The user is not able to click the Cancel button and did not navigate to the Lane screen as expected.",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Cancel button functionality: " + e.getMessage(), "Fail");
		}
	}

}