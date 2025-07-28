package pages;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.github.fge.jsonschema.main.cli.Main;

import ProjectSpecificBase.WebBase;

public class Delete_Lane extends WebBase {
	public Delete_Lane(RemoteWebDriver driver, ExtentTest node) {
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

			clickElement(getLocators("Delete_Lane", key));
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
			boolean flag = verifyElementtext(getLocators("Delete_Lane", key), expected);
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
			boolean flag = isDisplayed(getLocators("Delete_Lane", key));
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
	 * This method verifies the navigation to the Delete Area.
	 * 
	 * @param adminTabLocator                 Locator for the Admin Tab.
	 * @param manageSitesTabLocator           Locator for the Manage Sites Tab.
	 * @param firstAreaLocator                Locator for the First Area.
	 * @param firstLaneOptionsLocator         Locator for the First Lane Options.
	 * @param deleteTabLocator                Locator for the Delete Tab.
	 * @param confirmationDeleteButtonLocator Locator for the Confirmation Delete
	 *                                        Button.
	 * @throws Exception if an error occurs while verifying the Delete Area
	 *                   navigation.
	 */
	public void DeleteAreaNavigation() throws Exception {
		try {
			Thread.sleep(5000);
			waitUntilElementIsDisplayed(30, getLocators("Delete_Lane", "AdminTab"));
			click_element("AdminTab");
			click_element("ManageSitesTab");
			waitUntilElementIsDisplayed(10, getLocators("Delete_Lane", "FirstArea"));
			click_element("FirstLane");
			Thread.sleep(3000);
			click_element("FirstLaneOptions");
			click_element("DeleteTab");
			waitUntilElementIsDisplayed(10, getLocators("Delete_Lane", "ConfirmationDeleteButton"));
			boolean DeletePopupDisplayed = verify_element_isdisplayed("ConfirmationDeleteButton");
			if (DeletePopupDisplayed) {
				reportStep(
						"The user is able to Navigate to the Delete Lane tab and is displayed with the pop up successfully",
						"Pass");  
			} else {
				reportStep(
						"The user is not able to Navigate to the Delete Lane tab and is not displayed with the pop up as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Delete Area Navigation :" + e, "Fail");
		}
	}
	public void Enterkey() {
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.DOWN).perform();
    }

	/**
	 * This method is used to verify delete functionality.
	 *
	 * @param Delete        The locator for the Delete button.
	 * @param DeleteMessage The locator for the delete confirmation message.
	 * @param YesButton     The locator for the Yes button in the confirmation
	 *                      dialog.
	 * @param DeleteConfirm The locator for the delete confirmation message after
	 *                      deletion.
	 * @throws Exception if an error occurs while verifying delete functionality.
	 */
	public void DeleteFunctionality(String YesButton) throws Exception {
		try {
			String ToBeDeleted = getElementText(getLocators("Delete_Lane", "First_Lane_Text"));

			click_element(YesButton);
			Thread.sleep(3000);
			EnterInput(getLocators("Delete_Lane", "Search_Field"), ToBeDeleted);
			Enterkey();
			//Thread.sleep(3000);
			waitUntilElementIsDisplayed(10, getLocators("Delete_Lane", "No_RecordsFound"));
			boolean NoRecordsDisplayed = verify_element_isdisplayed("No_RecordsFound");
			
			// boolean verify_element_text = verify_element_text(IsEnabled, "Disabled");
			if (NoRecordsDisplayed) {
				reportStep("The user is able to click" + "Delete"
						+ "button and displayed with No Records status successfully", "Pass");
				System.out.println("The user is able to click" + "Delete"
						+ "button and displayed with disabled status successfully :Pass");
			} else {
				reportStep("The user is not able to click" + "Delete"
						+ "button and not displayed with No Records status as expected", "Fail");
				System.out.println("The user is not able to click" + "Delete"
						+ "button and not displayed with disabled status as expected :Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + "Delete" + "button" + e, "Fail");
		}
	}

	/**
	 * This method verifies that clicking the No button does not cancel the Delete
	 * pop-up.
	 * 
	 * @param adminTabLocator                 Locator for the Admin Tab.
	 * @param manageSitesTabLocator           Locator for the Manage Sites Tab.
	 * @param firstAreaLocator                Locator for the First Area.
	 * @param firstLaneOptionsLocator         Locator for the First Lane Options.
	 * @param deleteTabLocator                Locator for the Delete Tab.
	 * @param confirmationDeleteButtonLocator Locator for the Confirmation Delete
	 *                                        Button.
	 * @param noButtonLocator                 Locator for the No Button.
	 * @param enabledStatusLocator            Locator for the Enabled Status.
	 * @param expectedStatus                  The expected status after clicking No
	 *                                        (e.g., "Enabled").
	 * @throws Exception if an error occurs while verifying the No button
	 *                   functionality.
	 */
	public void ClickNoButton(String NoButton) throws Exception {
		try {
			String ToBeDeleted = getElementText(getLocators("Delete_Lane", "First_Lane_Text"));

			click_element(NoButton);
			Thread.sleep(3000);
			EnterInput(getLocators("Delete_Lane", "Search_Field"), ToBeDeleted);
			waitUntilElementIsDisplayed(10, getLocators("Delete_Lane", "First_Result"));
			String ActualText = getElementText(getLocators("Delete_Lane", "First_Result"));
			
			// boolean verify_element_text = verify_element_text(IsEnabled, "Disabled");
			if (ActualText.equals(ToBeDeleted)) {
				reportStep("The user is able to click" + "No"
						+ "button and displayed with " + ToBeDeleted +" successfully", "Pass");
				System.out.println("The user is able to click" + "Delete"
						+ "button and displayed with disabled status successfully :Pass");
			} else {
				reportStep("The user is not able to click" + "No"
						+ "button and not displayed with " + ToBeDeleted +" as expected", "Fail");
				System.out.println("The user is not able to click" + "Delete"
						+ "button and not displayed with disabled status as expected :Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + "No" + "button" + e, "Fail");
		}
	}
}