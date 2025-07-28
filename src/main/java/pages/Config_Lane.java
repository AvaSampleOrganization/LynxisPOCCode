package pages;

import java.util.Random;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;

public class Config_Lane extends WebBase {
	public Config_Lane(RemoteWebDriver driver, ExtentTest node) {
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

			clickElement(getLocators("Config_Lane", key));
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
			boolean flag = verifyElementtext(getLocators("Config_Lane", key), expected);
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
			boolean flag = isDisplayed(getLocators("Config_Lane", key));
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
	 * This method verifies the navigation to the Configuration Lane.
	 * 
	 * @param adminTabLocator           Locator for the Admin Tab.
	 * @param manageSitesTabLocator     Locator for the Manage Sites Tab.
	 * @param firstSiteLocator          Locator for the First Site.
	 * @param firstLaneLocator          Locator for the First Lane.
	 * @param firstLaneOptionsLocator   Locator for the First Lane Options.
	 * @param configLaneLocator         Locator for the Configuration Lane.
	 * @param configurationTitleLocator Locator for the Configuration Title.
	 * @throws Exception if an error occurs while verifying the Configuration Lane
	 *                   navigation.
	 */
	public void ConfigurationLaneNavigation() throws Exception {
		try {
			// Wait for the Admin Tab to be displayed and click it
			Thread.sleep(5000);
			waitUntilElementIsDisplayed(30, getLocators("Config_Lane", "AdminTab"));
			click_element("AdminTab");
			reportStep("Clicked on Admin Tab successfully.", "Pass");

			// Click on Manage Sites Tab
			click_element("ManageSitesTab");
			reportStep("Clicked on Manage Sites Tab successfully.", "Pass");

			// Wait for the first site to be displayed and click it
			waitUntilElementIsDisplayed(20, getLocators("Config_Lane", "FirstSite"));
			click_element("FirstLane");
			reportStep("Clicked on First Lane successfully.", "Pass");

			// Wait briefly to ensure UI elements are ready (consider replacing with a
			// dynamic wait)
			Thread.sleep(2000); // Note: Consider using a more dynamic wait instead of Thread.sleep()

			// Click on the options for the first lane
			click_element("FirstLaneOptions");
			reportStep("Clicked on First Lane Options successfully.", "Pass");

			// Click on Configuration Lane
			click_element("Config_Lane");
			reportStep("Clicked on Configuration Lane successfully.", "Pass");

			// Wait for the Configuration Title to be displayed
			waitUntilElementIsDisplayed(10, getLocators("Config_Lane", "ConfigurationTitle"));

			// Verify if the Configuration Title is displayed
			boolean isAreaConfigurationTitleDisplayed = verify_element_isdisplayed("ConfigurationTitle");

			// Report based on verification result
			if (isAreaConfigurationTitleDisplayed) {
				reportStep("The user is able to navigate to the Configuration Lane Screen successfully.", "Pass");
			} else {
				reportStep("The user is not able to navigate to the Configuration Lane Screen as expected.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Configuration Lane Screen Navigation: " + e.getMessage(),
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
			waitUntilElementIsDisplayed(30, getLocators("Config_Lane", "KeyGridTitle"));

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
	 * Screen.
	 * 
	 * @param fieldName       The name of the field to verify combinations for.
	 * @param maxCombinations The maximum number of combinations to verify.
	 * @throws Exception if an error occurs while verifying field combinations.
	 */
	public void VerifyFunctionalitiesInFields(String FieldName) throws Exception {
		try {
			reportStep("Starting verification of all combinations for field: " + FieldName, "Info");
			verifyAllCombinations("Config_Lane", FieldName, 200);
			reportStep("Successfully verified all combinations for field: " + FieldName, "Pass");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the functionalities for field " + FieldName + ": "
					+ e.getMessage(), "Fail");
		}
	}

	/**
	 * This method verifies the functionality of the close icon.
	 * 
	 * @param cancelIconLocator Locator for the Cancel Icon.
	 * @param laneTitleLocator  Locator for the Lane Title.
	 * @throws Exception if an error occurs while verifying the close function.
	 */
	public void CloseIconFunction() throws Exception {
		try {
			click_element("CancelIcon");
			waitUntilElementIsDisplayed(10, getLocators("Config_Lane", "LaneTitle"));
			boolean LaneTitleDisplayed = verify_element_isdisplayed("LaneTitle");
			if (LaneTitleDisplayed) {
				reportStep("The user Is able to click the Close icon and Navigated to the Lane screen successfully",
						"Pass");
			} else {
				reportStep(
						"The user Is not able to click the Close icon and not Navigated to the Lane screen as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the close function :" + e, "Fail");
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
			boolean SaveButtonInitially = isDisabled("Config_Lane", "SaveButton");
			if (SaveButtonInitially) {
				reportStep("The Save button is disabled successfully without filling the Mandatory fields", "Pass");
			} else {
				reportStep("The Save button is not disabled as expected without filling the Mandatory fields", "Fail");
			}
			EnterInput(getLocators("Config_Lane", "KeyField"), "Test" + generateRandomNumber());
			EnterInput(getLocators("Config_Lane", "ValueField"), "007");
			click_element("PlusButton");
			Boolean SaveButtonFinal = isEnabled(getLocators("Config_Lane", "SaveButton"));
			if (SaveButtonFinal) {
				reportStep("The Save button is enabled successfully after filling the Mandatory fields", "Pass");
			} else {
				reportStep("The Save button is not enabled as ecpected after filling the Mandatory fields", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Save button :" + e, "Fail");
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
	public void SaveFunctions() throws Exception {
		try {
			String ExpectedValue = "Test3";
			EnterInput(getLocators("Config_Lane", "KeyField"), "Test3");
			EnterInput(getLocators("Config_Lane", "ValueField"), "007");
			click_element("PlusButton");
			String ActualValue = getElementText(getLocators("Config_Lane", "FirstKeyValue"));
			if (ExpectedValue.equals(ActualValue)) {
				reportStep("The User is able to view the Saved Configuration in the Grid successfully", "Pass");
			} else {
				reportStep("The User is not able to view the Saved Configuration in the Grid as expected", "Fail");
			}
			click_element("SaveButton");
			boolean LaneTitleDisplayed = verify_element_isdisplayed("LaneTitle");
			if (LaneTitleDisplayed) {
				reportStep(
						"The User is able to view the Lane screen after saving the Configuration in the Grid successfully",
						"Pass");
			} else {
				reportStep(
						"The User is not able to view the Lane screen after saving Configuration in the Grid as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Save button Functions :" + e, "Fail");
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
		String ExpectedValue = "Test5";
		EnterInput(getLocators("Config_Lane", "KeyField"), ExpectedValue);
		EnterInput(getLocators("Config_Lane", "ValueField"), "007");
		click_element("PlusButton");
		Thread.sleep(2000);
		String ActualValue = getElementText(getLocators("Config_Lane", "FirstKeyValue"));
		if (ExpectedValue.equals(ActualValue)) {
			reportStep("The User is able to view the Saved Configuration in the Grid successfully", "Pass");
		} else {
			reportStep("The User is not able to view the Saved Configuration in the Grid as expected", "Fail");
		}
		String ExpectedValueAfterSave = "Test6";
		click_element("EditIcon");
		EnterInput(getLocators("Config_Lane", "EditKeyField"), "Test6");
		EnterInput(getLocators("Config_Lane", "EditValueField"), "009");
		click_element("GreenButton");
		String ActualValueAfterEdit = getElementText(getLocators("Config_Lane", "FirstKeyValue"));
		if (ExpectedValueAfterSave.equals(ActualValueAfterEdit)) {
			reportStep("The User is able to view the Saved Configuration in the Grid successfully", "Pass");
		} else {
			reportStep("The User is not able to view the Saved Configuration in the Grid as expected", "Fail");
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
			click_element("CancelButton");
			waitUntilElementIsDisplayed(10, getLocators("Config_Lane", "LaneTitle"));
			boolean LaneTitleDisplayed = verify_element_isdisplayed("LaneTitle");
			if (LaneTitleDisplayed) {
				reportStep("The user Is able to click the Close icon and Navigated to the Lane screen successfully",
						"Pass");
			} else {
				reportStep(
						"The user Is not able to click the Close icon and not Navigated to the Lane screen as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the close function :" + e, "Fail");
		}
	}
}