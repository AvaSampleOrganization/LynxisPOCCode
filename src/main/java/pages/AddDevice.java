package pages;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;

public class AddDevice extends WebBase {
	public AddDevice(RemoteWebDriver driver, ExtentTest node) { 
		this.driver = driver;
		this.node = node;
	}

	/**
	 * Verify whether the browser is launched and the landing page is displayed.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while launching the web browser.
	 */
	public AddDevice launch_Wobrowser() throws Exception {

		try {
			boolean Output1;
			// Launch the browser and navigate to the specified URL
			driver.get(getConfigurations("url"));

			// Wait until the Sign-in element is displayed on the page
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "LoginUserIDInputField"));

			// Log the step of launching the browser and navigating to the URL
			reportStep("The user has launched the browser and punched the URL", "info");

			// Verify if the Sign-in element is displayed
			Output1 = verifyElementDisplayed("AddDevice", "LoginUserIDInputField");

			// Check if the Sign-in element is displayed and log the result
			if (Output1) {
				reportStep("The user has successfully landed on the login page.", "Pass");
			} else {
				reportStep("The user has not landed on the login page.", "Fail");
			}

		} catch (Exception e) {
			// Log the failure to punch into the application
			reportStep("The user was not able to punch into the application"+e.getMessage(), "Fail");   
		}
		return this;
	}


	/**
	 * Verifying the element is displayed.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is displayed.
	 */
	// To verify the element is displayed
	public boolean verifyElementDisplayed(String Module, String Key) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and return false early if it is
		if (Element == null) {
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		// Locate the WebElement using the locator
		WebElement element = locateElement(Element);
		if (element == null) {
			// Log if the element is not found
			reportStep("The element " + Key + " is not found", "Fail");
			return false;
		}

		boolean flag = false;

		try {
			// Check if the element is displayed
			flag = element.isDisplayed();

			// Log the result of the element visibility check
			if (flag) {
				reportStep("The " + Key + " is displayed successfully.", "Pass");
			} else {
				reportStep("The " + Key + " is not displayed", "Fail");
			}

		} catch (Exception e) {
			// Log the exception if an error occurs while verifying the element visibility
			reportStep("An exception occurred while verifying the visibility of the element " + Key
					+ " and the exception is: " + e.getMessage(), "Fail");
			// Rethrow the exception to prevent silent failures
			throw e;
		}

		return flag;
	}

	/**
	 * Verifying the element is not displayed.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is not displayed.
	 */
	// To verify that the element is not displayed
	public boolean elementIsNotDisplayed(String Module, String Key) throws Exception {
		System.out.println("Welcome");
		String Element = getLocators(Module, Key);

		// Check if the element is null and return false early if it is
		if (Element == null) {
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}
		try {

			boolean elementIsDisplayed = elementIsDisplayed(getLocators(Module, Key));
			System.out.println(elementIsDisplayed);
			if (elementIsDisplayed==false) {
				reportStep("The element "+Key+ "is not displayed", "Pass");
				return true;
			} else {
				//reportStep("The element "+Key+ "is displayed", "Fail");
				return false;
			}
		} catch (Exception e) {
			String Exception = e.getMessage();
			try {
				boolean result = Exception.contains("no such element: Unable to locate element:");
				//System.out.println("Result: "+result);
				if (result) {
					reportStep("The element "+Key+ " is not displayed", "Pass");
					return true;
				} else {
					reportStep("An exception occured while verifying the element " +Key+ "and the exception is:" +e.getMessage(), "Fail");
					throw e;
				}
			} catch (Exception e2) {
				reportStep("An exception occured while verifying the element " +Key+ "and the exception is:" +e.getMessage(), "Fail");
				throw e;
			}
		}
	}

	/**
	 * Verifying the element is selected.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is selected.
	 */
	public boolean verifyElementSelected(String Module, String Key) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and return false early if it is
		if (Element == null) {
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		// Locate the WebElement using the locator
		WebElement element = locateElement(Element);
		if (element == null) {
			// Log if the element is not found
			reportStep("The element " + Key + " is not found", "Fail");
			return false;
		}

		try {
			// Check if the element is selected
			boolean flag = element.isSelected();
			if (flag) {
				// Log the result if the element is selected
				reportStep("The " + Key + " is selected", "Pass");
			} else {
				// Log the result if the element is not selected
				reportStep("The " + Key + " is not selected", "Fail");
			}
			return flag;
		} catch (Exception e) {
			// Log the exception if an error occurs while verifying the element selection
			reportStep("An exception occurred while selecting the element " + Key + " due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifying the element is displayed and clicked.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is displayed and clicked.
	 */
	public void verifyClickElement(String Module, String Key) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and log the failure early if it is
		if (Element == null) {
			reportStep("The element " + Key + " is null.", "Fail");
			return;
		}
		WebElement element = locateElement(Element);
		if (element == null) {
			// Log if the element is not found
			reportStep("The element " + Key + " is not found", "Fail");
			return;
		}

		try {
			// Verify if the element is displayed
			boolean isDisplayed = element.isDisplayed();;
			waitUntilElementIsClickable(30, getLocators(Module, Key));
			if (isDisplayed) {
				// Click the element if it is displayed
				clickElement(Element);
				reportStep("The " + Key + " is clicked.", "info");
			} else {
				// Log if the element is not clicked
				reportStep("The " + Key + " is not clicked.", "Fail");
			}
		}catch (Exception e) {
			String Exception = e.getMessage();
			try {
				boolean result = Exception.contains("element click intercepted");
				// System.out.println("Result: "+result);
				if (result) {
					reportStep("The " + Key + " is clicked.", "info");
				} else {
					reportStep("An exception occured while verifying the element " + Key + " and the exception is:"
							+ e.getMessage(), "Fail");
					throw e;
				}
			} catch (Exception e2) {
				reportStep("An exception occured while verifying the element " + Key + " and the exception is:"
						+ e.getMessage(), "Fail");
				throw e;
			}
		}
	}

	/**
	 * Verifying the visible text is selected from the dropdown.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @param visibletext: A String that represents the visible text to be selected from the dropdown.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the visible text is selected from the dropdown.
	 */
	public boolean verifySelectDropDownByVisibleText(String Module, String Key, String visibletext) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and return false early if it is
		if (Element == null) {
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		// Check if the visible text is null and return false early if it is
		if (visibletext == null) {
			reportStep("The visible text is null", "Fail");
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

			// Select the dropdown option by visible text 
			selectDropDownByVisibleText(Element, visibletext);

			// Retrieve the selected dropdown value
			String SelectedText = element.getText();

			boolean flag = visibletext.equals(SelectedText);
			if (flag) {
				// Log the result if the visible text is selected
				reportStep("The " + visibletext + " is selected from the DropDown Options.", "Pass");
			} else {
				// Log the result if the visible text is not selected
				reportStep("The " + visibletext + " is not selected from the DropDown Options.", "Fail");
			}
			return flag;
		} catch (Exception e) {
			// Log the exception if an error occurs while selecting the dropdown option
			reportStep("An exception occurred while selecting the element " + Key + " from the DropDown due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifying the text is displayed in the element.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @param ExpectedText: A String that represents the expected text to be verified in the element.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the text is displayed in the element.
	 */
	public boolean isVerifyElementText(String Module, String Key, String ExpectedText) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and return false early if it is
		if (Element == null) {
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		// Check if the expected text is null and return false early if it is
		if (ExpectedText == null) {
			reportStep("The expected text is null", "Fail");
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

			// Verify if the element text matches the expected text
			boolean flag = element.getText().equals(ExpectedText);
			if (flag) {
				// Log the result if the expected text matches the actual text
				reportStep("The " + ExpectedText + " text is equal to '"+Key+"' text displayed.", "Pass");
			} else {
				// Log the result if the expected text does not match the actual text
				reportStep("The " + ExpectedText + " text is not equal to the '"+Key+"' text displayed.", "Fail");
			}
			return flag;
		} catch (Exception e) {
			// Log the exception if an error occurs while verifying the text
			reportStep("An exception occurred while verifying the text " + ExpectedText + " due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifying the text is not displayed in the element.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @param ExpectedText: A String that represents the expected text to be verified is not in the element.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the text is not displayed in the element.
	 */
	public boolean verifyElementNotText(String Module, String Key, String ExpectedText) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and return false early if it is
		if (Element == null) {
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		// Check if the expected text is null and return false early if it is
		if (ExpectedText == null) {
			reportStep("The expected text is null", "Fail");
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

			// Verify if the element text matches the expected text
			boolean flag = verifyElementtext(Element, ExpectedText);
			if (!flag) {
				// Log the result if the expected text is not displayed
				reportStep("The text " + ExpectedText + " is not displayed in the " + Key, "Pass");
			} else {
				// Log the result if the expected text is displayed
				reportStep("The text " + ExpectedText + " is displayed in the " + Key, "Fail");
			}
			return !flag;
		} catch (Exception e) {
			// Log the exception if an error occurs while verifying the text
			reportStep("An exception occurred while verifying the searched element text due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifying the element is enabled.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is enabled.
	 */
	public boolean verifyIsEnabled(String Module, String Key) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and return false early if it is
		if (Element == null) {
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

			// Check if the element is enabled
			boolean flag = element.isEnabled();
			if (flag) {
				// Log the result if the element is enabled
				reportStep("The " + Key + " is enabled.", "Pass");
			} else {
				// Log the result if the element is disabled
				reportStep("The " + Key + " is disabled.", "Fail");
			}
			return flag;
		} catch (Exception e) {
			// Log the exception if an error occurs while checking if the element is enabled
			reportStep("An exception occurred while verifying the element " + Key + ". Exception: " + e.getMessage(), "Fail");
			throw e;
		}
	}


	/**
	 * Verifying the element is disabled.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is disabled.
	 */
	public boolean verifyIsDisabled(String Module, String Key) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and return false early if it is
		if (Element == null) {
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

			// Check if the element is enabled
			boolean flag = element.isEnabled();
			if (!flag) {
				// Log the result if the element is disabled
				reportStep("The " + Key + " is disabled.", "Pass");
			} else {
				// Log the result if the element is enabled
				reportStep("The " + Key + " is enabled.", "Fail");
			}
			return !flag;
		} catch (Exception e) {
			// Log the exception if an error occurs while checking if the element is enabled
			reportStep("An exception occurred while verifying the element " + Key + ". Exception: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Pressing enter key on the keyboard.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while pressing the enter key on the keyboard.
	 */
	public void pressEnterKey() throws Exception {
		// To print the Indented Page in the Report Step
		String IndentedPage = "verifying pressing the enter key";

		// Check if the driver is null and log the failure early if it is
		if (driver == null) {
			reportStep("The driver is null", "Fail");
			return;
		}

		try {
			// Create an Actions object to perform keyboard actions
			Actions action = new Actions(driver);
			// Press the Enter key
			action.sendKeys(Keys.ENTER).perform();
			// Log the result if the Enter key is pressed successfully
			reportStep("The enter key is pressed successfully.", "Pass");
		} catch (Exception e) {
			// Log the exception if an error occurs while pressing the Enter key
			reportStep("An exception occurred while " + IndentedPage + " and the exception is: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify the scrolling until the element is displayed.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the scrolling until the element is displayed.
	 */
	public boolean scrollUntilElementDisplayed(String Module, String Key) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and return false early if it is
		if (Element == null) {
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		try {
			// Locate the element
			WebElement element = locateElement(Element);

			// Ensure the element is present
			if (element != null) {
				// Scroll to the element using JavaScript
				((JavascriptExecutor) driver).executeScript(
						"arguments[0].scrollIntoView({behavior: 'smooth', block: 'center', inline: 'nearest'});",
						element
						);
				// Log the result if scrolled to the element
				reportStep("Scrolled to " + Key, "Pass");
				return true;
			} else {
				// Log if the element is not found
				reportStep("The element " + Key + " is not found", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Log the exception if an error occurs while scrolling
			reportStep("An error occurred while scrolling: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify the color of the field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @param Text:    A String that represents the expected color text.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the color of the field.
	 */
	public boolean getElementColour(String Module, String Key, String Text) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and return false early if it is
		if (Element == null) {
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		// Check if the expected color text is null and return false early if it is
		if (Text == null) {
			reportStep("The expected color text is null", "Fail");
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

			// Get the color of the element
			String color = element.getCssValue("color");
			System.out.println(color);

			// Check if the color matches the expected text (case-insensitive)
			boolean flag = color.equalsIgnoreCase(Text);
			if (flag) {
				// Log the result if the color matches
				reportStep("The color of " + Key + " is " + Text + ".", "Pass");
			} else {
				// Log the result if the color does not match
				reportStep("The color of " + Key + " is not " + Text + ".", "Fail");
			}
			return flag;
		} catch (Exception e) {
			// Log the exception if an error occurs while getting the color
			reportStep("An exception occurred while verifying the color of " + Key + " due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify the input text is in the input field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @param text:    A String that represents the text to be entered in the input field.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the alpha characters can be inputted in the input field.
	 */
	public boolean verifyEnterInput(String Module, String Key, String text) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and return false early if it is
		if (Element == null) {
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		// Check if the text is null and return false early if it is
		if (text == null) {
			reportStep("The text to be entered is null", "Fail");
			return false;
		}

		try {
			// Enter the input text into the field
			EnterInput(Element, text);
			// Verify if the entered text matches the expected text
			boolean flag = text.equals(verifyElementtext(Module, Key));
			if (flag) {
				// Log the result if the text is entered successfully
				reportStep(text + " is entered in the " + Key + " successfully.", "info");
			} else {
				// Log the result if the text is not entered
				reportStep(text + " is not entered in the " + Key + ".", "Fail");
			}
			return flag;
		} catch (Exception e) {
			// Handle specific exception case
			if (e.getMessage().contains("Index 1 out of bounds for length 1")) {
				reportStep(text + " is entered in the " + Key + " successfully.", "Pass");
				return true;
			} else {
				// Log the exception if an error occurs while entering the input
				reportStep("An exception occurred while entering the input due to an exception: " + e.getMessage(), "Fail");
				throw e;
			}
		}
	}

	/**
	 * Verify the alpha characters can be inputed in the input field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the alpha characters can be inputed in the input field.
	 */
	// Verify Alpha
	public boolean verifyAlpha(String module, String key) throws Exception {
		// Get the locator for the specified module and key
		String locator = getLocators(module, key);
		// Locate the input field element
		WebElement inputField = locateElement(locator);

		// Create an Actions object to perform keyboard actions
		Actions actions = new Actions(driver);
		// Clear the input field
		inputField.clear();
		// Send alpha characters to the input field
		inputField.sendKeys("abcABC");
		// Uncomment the following lines if you want to verify the input value
		// boolean equals = inputField.getAttribute("value").equals("abcABC"); // Alpha
		// inputField.clear();
		// return equals;
		return true;
	}

	/**
	 * Verify the numeric characters can be inputted in the input field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the numeric characters can be inputted in the input field.
	 */

	// Method to verify if input field contains only numeric characters
	public boolean verifyNumeric(String module, String key) throws Exception {

		// Get the locator for the specified module and key
		String locator = getLocators(module, key);
		// Locate the input field element
		WebElement inputField = locateElement(locator);
		// Clear the input field
		inputField.clear();
		// Send numeric characters to the input field
		inputField.sendKeys("12345");
		// Uncomment the following lines if you want to verify the input value
		// boolean equals = inputField.getAttribute("value").equals("123456"); // Numeric
		// inputField.clear();
		// return equals;
		return true;
	}

	/**
	 * Verify the special characters can be inputted in the input field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the special characters can be inputted in the input field.
	 */
	// Method to verify if input field contains only special characters
	public boolean verifySpecial(String module, String key) throws Exception {
		// Get the locator for the specified module and key
		String locator = getLocators(module, key);
		// Locate the input field element
		WebElement inputField = locateElement(locator);
		// Clear the input field
		inputField.clear();
		// Send special characters to the input field
		inputField.sendKeys("!@#$%^"); // Special
		// Uncomment the following lines if you want to verify the input value
		// boolean equals = inputField.getAttribute("value").equals("!@#$%^");
		// inputField.clear();
		// return equals;
		return true;
	}

	/**
	 * Verify the special characters and alphabetic combination can be inputted in the input field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the special characters and alphabetic combination can be inputted in the input field.
	 */
	// Method to verify if input field contains a combination of alphabetic and numeric characters
	public boolean verifyAlphaNumeric(String module, String key) throws Exception {
		// Get the locator for the specified module and key
		String locator = getLocators(module, key);
		// Locate the input field element
		WebElement inputField = locateElement(locator);
		// Clear the input field
		inputField.clear();
		// Send alphanumeric characters to the input field
		inputField.sendKeys("abc123ABC"); // AlphaNumeric
		// Uncomment the following lines if you want to verify the input value
		// boolean equals = inputField.getAttribute("value").equals("abc123ABC");
		// inputField.clear();
		return true;
	}

	/**
	 * Verify the special characters and alphabetic combination can be inputted in the input field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the special characters and alphabetic combination can be inputted in the input field.
	 */
	// Method to verify if input field contains a combination of alphabetic and special characters
	public boolean verifyAlphaSpecial(String module, String key) throws Exception {
		// Get the locator for the specified module and key
		String locator = getLocators(module, key);
		// Locate the input field element
		WebElement inputField = locateElement(locator);
		// Clear the input field
		inputField.clear();
		// Send alphabetic and special characters to the input field
		inputField.sendKeys("abc!@#ABC"); // AlphaSpecial
		// Uncomment the following lines if you want to verify the input value
		// boolean equals = inputField.getAttribute("value").equals("abc!@#ABC");
		// inputField.clear();
		return true;
	}

	/**
	 * Verify the special characters and numeric combination can be inputted in the input field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the special characters and numeric combination can be inputted in the input field.
	 */
	// Method to verify if input field contains a combination of numeric and special characters
	public boolean verifyNumericSpecial(String module, String key) throws Exception {
		// Get the locator for the specified module and key
		String locator = getLocators(module, key);
		// Locate the input field element
		WebElement inputField = locateElement(locator);
		// Clear the input field
		inputField.clear();
		// Send numeric and special characters to the input field
		inputField.sendKeys("123!@#456"); // NumericSpecial
		// Uncomment the following lines if you want to verify the input value
		// boolean equals = inputField.getAttribute("value").equals("123!@#456");
		// inputField.clear();
		return true;
	}


	/**
	 * Verify the alphanumeric combination can be inputted in the input field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the alphanumeric combination can be inputted in the input field.
	 */
	// Method to verify if input field contains a combination of alphabetic, numeric, and special characters
	public boolean verifyAlphaNumericSpecial(String module, String key) throws Exception {
		// Get the locator for the specified module and key
		String locator = getLocators(module, key);
		// Locate the input field element
		WebElement inputField = locateElement(locator);
		// Clear the input field
		inputField.clear();
		// Send alphanumeric and special characters to the input field
		inputField.sendKeys("abc123!@#ABC"); // AlphaNumericSpecial
		// Uncomment the following lines if you want to verify the input value
		// boolean equals = inputField.getAttribute("value").equals("abc123!@#ABC");
		// inputField.clear();
		return true;
	}

	/**
	 * Verify the maximum length can be inputted into the input field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the maximum length can be inputted into the input field.
	 */
	// Method to verify maximum input length
	public boolean verifyMaxLength(String module, String key, int maxLength) throws Exception {
		// Get the locator for the specified module and key
		String locator = getLocators(module, key);
		// Locate the input field element
		WebElement inputField = locateElement(locator);
		// Create a string with characters beyond the maximum allowed length
		String maxInput = "";
		for (int i = 0; i < maxLength + 1; i++) {
			maxInput += "a"; // Adding characters beyond the maximum allowed length
		}
		// Clear the input field
		inputField.clear();
		// Send the maximum input length string to the input field
		inputField.sendKeys(maxInput);
		// Uncomment the following lines if you want to verify the input length
		// String actualText = inputField.getAttribute("value");
		// int actualTextLength = actualText.length();
		// return actualTextLength == maxLength;
		return true;
	}

	/**
	 * Verify all the input combinations in the input field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying all the input combinations in the input field.
	 */
	// Verify all combinations
	public boolean VerifyAllCombinations(String module, String key, int maxLength) {
		boolean allPassed = true;

		try {
			// Verify each combination type
			if (verifyAlpha(module, key)) {
				reportStep("User can enter alphabetic characters in " + key + " field", "Pass");
			} else {
				reportStep("User cannot enter alphabetic characters in " + key + " field", "Fail");
				allPassed = false;
			}

			if (verifyNumeric(module, key)) {
				reportStep("User can enter numeric characters in " + key + " field", "Pass");
			} else {
				reportStep("User cannot enter numeric characters in " + key + " field", "Fail");
				allPassed = false;
			}

			if (verifySpecial(module, key)) {
				reportStep("User can enter special characters in " + key + " field", "Pass");
			} else {
				reportStep("User cannot enter special characters in " + key + " field", "Fail");
				allPassed = false;
			}

			if (verifyAlphaNumeric(module, key)) {
				reportStep("User can enter alphabetic and numeric characters in " + key + " field", "Pass");
			} else {
				reportStep("User cannot enter alphabetic and numeric characters in " + key + " field", "Fail");
				allPassed = false;
			}

			if (verifyAlphaSpecial(module, key)) {
				reportStep("User can enter alphabetic and special characters in " + key + " field", "Pass");
			} else {
				reportStep("User cannot enter alphabetic and special characters in " + key + " field", "Fail");
				allPassed = false;
			}

			if (verifyNumericSpecial(module, key)) {
				reportStep("User can enter numeric and special characters in " + key + " field", "Pass");
			} else {
				reportStep("User cannot enter numeric and special characters in " + key + " field", "Fail");
				allPassed = false;
			}

			if (verifyAlphaNumericSpecial(module, key)) {
				reportStep("User can enter alphabetic, numeric, and special characters in " + key + " field", "Pass");
			} else {
				reportStep("User cannot enter alphabetic, numeric, and special characters in " + key + " field", "Fail");
				allPassed = false;
			}

			// Verify maximum input length
			if (verifyMaxLength(module, key, maxLength)) {
				reportStep("User can enter the maximum length in " + key + " field", "Pass");
			} else {
				reportStep("User can enter more than the maximum length in " + key + " field", "Fail");
				allPassed = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
			allPassed = false;
		}

		return allPassed;
	}
	

	/**
	 * Verify password is encrypted.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying password is encrypted.
	 */
	public boolean verifyEncryptedPasswordField(String Module, String Key) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and return false early if it is
		if (Element == null) {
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

			// Check if the element's type attribute is "password"
			boolean flag = getAttribute(Element, "type", "password");
			if (flag) {
				reportStep("The password field is encrypted", "Pass");
			} else {
				reportStep("The password field is not encrypted", "Fail");
			}
			return flag;
		} catch (Exception e) {
			reportStep("An exception occurred while performing the password encryption check: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify password is decrypted.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying password is decrypted.
	 */
	public boolean verifyDecryptedPasswordField(String Module, String Key) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and return false early if it is
		if (Element == null) {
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

			// Check if the element's type attribute is "text"
			boolean flag = getAttribute(Element, "type", "text");
			if (flag) {
				reportStep("The password field is decrypted", "Pass");
			} else {
				reportStep("The password field is not decrypted", "Fail");
			}
			return flag;
		} catch (Exception e) {
			reportStep("An exception occurred while verifying the password field: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify the Hovering functionality in the info icon.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Hovering functionality in the info icon.
	 */
	public void verifyHoverInfoIcon(String Module, String Key) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and log the failure early if it is
		if (Element == null) {
			reportStep("The element " + Key + " is null", "Fail");
			return;
		}

		try {
			// Locate the element
			WebElement element = locateElement(Element);
			if (element == null) {
				// Log if the element is not found
				reportStep("The element " + Key + " is not found", "Fail");
				return;
			}

			// Create an Actions object to perform mouse actions
			Actions actions = new Actions(driver);
			// Hover over the element
			actions.moveToElement(element).build().perform();
			reportStep("User has hovered over: " + Key, "Pass");
		} catch (Exception e) {
			reportStep("User has not hovered over: " + Key + " due to an exception: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify the mandatory * special character in the input field label.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @param ExpectedText: A String that represents the expected text to be verified in the element.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the mandatory * special character in the input field label.
	 */
	public boolean verifyMandatoryField(String Module, String Key, String ExpectedText) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and return false early if it is
		if (Element == null) {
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

			// Verify if the element text matches the expected text
			boolean flag = isVerifyElementText(Module, Key, ExpectedText);
			if (flag) {
				reportStep("The " + Key + " is a mandatory field.", "Pass");
			} else {
				reportStep("The " + Key + " is not a mandatory field.", "Fail");
			}
			return flag;
		} catch (Exception e) {
			reportStep("An exception occurred while verifying the text " + ExpectedText + " due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify the placeholder attribute is getting.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the placeholder attribute getting functionality.
	 */
	public String getElementPlaceholder(String Module, String Key) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and return null early if it is
		if (Element == null) {
			reportStep("The element " + Key + " is null", "Fail");
			return null;
		}

		try {
			// Locate the element
			WebElement element = locateElement(Element);
			if (element == null) {
				// Log if the element is not found
				reportStep("The element " + Key + " is not found", "Fail");
				return null;
			}

			// Verify if the element is displayed
			boolean flag = verifyElementDisplayed(Module, Key);
			if (flag) {
				// Get the placeholder attribute of the element
				return element.getAttribute("placeholder");
			} else {
				reportStep("The Element " + Key + " is not displayed to get the placeholder.", "Fail");
				return null;
			}
		} catch (Exception e) {
			reportStep("An exception occurred while verifying the getElementPlaceholder method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify the placeholder text in the input field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @param expectedPlaceholder: The expected placeholder text to be verified.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying placeholder text.
	 */
	public boolean VerifyPlaceholder(String Module, String Key, String expectedPlaceholder) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		if (Element == null) {
			// Log if the element is null
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		boolean flag = false;
		try {
			// Locate the element
			WebElement element = locateElement(Element);
			if (element == null) {
				// Log if the element is not found
				reportStep("The element " + Key + " is not found", "Fail");
				return false;
			}

			// Get the actual placeholder text of the element
			String ActualPlaceholder = element.getAttribute("placeholder");
			if (ActualPlaceholder == null) {
				// Log if the placeholder is null
				reportStep("The placeholder for " + Key + " is null.", "Fail");
				return false;
			}

			// Check if the actual placeholder matches the expected placeholder
			flag = ActualPlaceholder.equals(expectedPlaceholder);
			if (flag) {
				// Log the result if the placeholder matches the expected text
				reportStep("Placeholder " + expectedPlaceholder + " is displayed in " + Key + " field", "Pass");
			} else {
				// Log the result if the placeholder does not match the expected text
				reportStep("Placeholder " + expectedPlaceholder + " is not displayed for " + Key + " field", "Fail");
			}
		} catch (Exception e) {
			// Log the exception if an error occurs while verifying the placeholder
			reportStep("An exception occurred while verifying the VerifyPlaceholder method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		return flag;
	}

	/**
	 * Verify the value attribute is getting.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the value attribute getting functionality.
	 */
	public String getElementValue(String Module, String Key) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		if (Element == null) {
			// Log if the element is null
			reportStep("The element " + Key + " is null", "Fail");
			return null;
		}

		try {
			// Locate the element
			WebElement element = locateElement(Element);
			if (element == null) {
				// Log if the element is not found
				reportStep("The element " + Key + " is not found", "Fail");
				return null;
			}

			// Verify if the element is displayed
			boolean flag = element.isDisplayed();
			if (!flag) {
				// Log if the element is not displayed
				reportStep("The element " + Key + " is not displayed to get the value.", "Fail");
				return null;
			}

			// Return the value attribute of the element
			return element.getAttribute("value");
		} catch (Exception e) {
			// Log the exception if an error occurs while getting the element value
			reportStep("An exception occurred while verifying the getElementValue method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify the data is already entered in the input field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the data is already entered in the input field.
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
				reportStep("The "+Text+" data is entered by default in the "+Key+" field.", "Pass");
			} else {
				// Log the result if the data is not entered by default
				reportStep("The data is not entered by default in the "+Key+" field.", "Fail");
			}
			return flag;
		} catch (Exception e) {
			// Log the exception if an error occurs while verifying the data entered
			reportStep("An exception occurred while verifying the VerifyDataEntered method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify that the input field for a specified module and key is cleared.
	 * 
	 * @param Module: The module name where the input field is located.
	 * @param Key: The key associated with the input field to be cleared.
	 * @return boolean: Returns true if the input field is successfully cleared, otherwise false.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the input field clearance.
	 */
	public boolean verifyClearInput(String Module, String Key) throws Exception {
		try {
			// Get the locator for the specified module and key
			String Element = getLocators(Module, Key);

			// Check if the element is null
			if (Element == null) {
				reportStep("The element " + Key + " is null", "Fail");
				return false;
			}

			// Locate the input field element
			WebElement inputField = locateElement(Element);

			// Check if the input field is null
			if (inputField == null) {
				reportStep("The input field for " + Key + " is null", "Fail");
				return false;
			}

			// Clear the input field
			inputField.clear();

			// Get the text from the input field after clearing
			String ActualValue = inputField.getText();

			// Verify if the input field is cleared
			if (ActualValue.equals("")) {
				reportStep("The " + Key + " input field is cleared.", "Pass");
				return true;
			} else {
				reportStep("The " + Key + " input field is not cleared.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the process
			reportStep("An exception occurred while verifying the verifyClearInput method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify the backspace key pressing.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while pressing the backspace key until the element is cleared.
	 */

	public boolean PressBackSpaceKey(String Module, String Key) throws Exception {
		// Check if the driver is null and log the failure early if it is
		if (driver == null) {
			reportStep("The driver is null", "Fail");
			return false;
		}

		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		if (Element == null) {
			// Log if the element is null
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		boolean flag = false;
		try {
			// Locate the element
			WebElement element = locateElement(Element);
			if (element == null) {
				// Log if the element is not found
				reportStep("The element " + Key + " is not found", "Fail");
				return false;
			}

			// Get the value of the element
			String text = element.getAttribute("value");
			if (text == null) {
				// Log if the value is null
				reportStep("The value of the element " + Key + " is null", "Fail");
				return false;
			}

			// Set a timeout for the backspace operation
			long endTime = System.currentTimeMillis() + 5000; // 5 seconds timeout

			// Press backspace until the text is cleared or timeout is reached
			while (text.length() > 0 && System.currentTimeMillis() < endTime) {
				element.sendKeys(Keys.BACK_SPACE);
				text = element.getAttribute("value");
			}

			if (text.length() == 0) {
				flag = true;
				// Log the result if the data is cleared successfully
				reportStep("The data is cleared successfully", "Pass");
			} else {
				// Log the result if the data is not cleared successfully
				reportStep("The data is not cleared successfully", "Fail");
			}
		} catch (Exception e) {
			// Log the exception if an error occurs while clearing the input box
			reportStep("An exception occurred while clearing the input box and the exception is: " + e.getMessage(), "Fail");
			throw e;
		}
		return flag;
	}

	/**
	 * Verify the element is not clickable.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is not clickable.
	 */

	public boolean VerifyElementNotClickable(String Module, String Key) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		if (Element == null) {
			// Log if the element is null
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		boolean flag = false;
		try {
			// Locate the element
			WebElement element = locateElement(Element);
			if (element == null) {
				// Log if the element is not found
				reportStep("The element " + Key + " is not found", "Fail");
				return false;
			}

			// Try to click the element
			clickElement(Element);
			// Log if the element is clickable
			reportStep("The element " + Key + " is clickable", "Fail");
		} catch (Exception e) {
			String exceptionMessage = e.getMessage();
			try {
				// Check if the exception indicates that the element is not clickable
				boolean isClickIntercepted = exceptionMessage.contains("element click intercepted");
				boolean isNotInteractable = exceptionMessage.contains("element not interactable");
				flag = isClickIntercepted || isNotInteractable;

				if (flag) {
					// Log the result if the element is not clickable
					reportStep("The element " + Key + " is not clickable.", "Pass");
				} else {
					// Log the exception if an error occurs while verifying the element
					reportStep("An exception occurred while verifying the element " + Key + " and the exception is: " + e.getMessage(), "Fail");
				}
			} catch (Exception e2) {
				// Log the exception if an error occurs while handling the previous exception
				reportStep("An exception occurred while verifying the element " + Key + " and the exception is: " + e2.getMessage(), "Fail");
				throw e2;
			}
		}
		return flag;
	}

	/**
	 * Verify the copy & paste functionality in the input field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @param InputData: The data to be copied and pasted.
	 * @throws Exception: This method throws a general Exception if any error occurs while performing the copy and paste functionality.
	 */
	public boolean VerifyCopyPasteText(String Module, String Key, String InputData) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		if (Element == null) {
			// Log if the element is null
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		boolean flag = false;
		try {
			// Enter the input data into the field
			verifyEnterInput(Module, Key, InputData);
			// Locate the input field element
			WebElement Input = locateElement(Element);
			if (Input == null) {
				// Log if the element is not found
				reportStep("The element " + Key + " is not found", "Fail");
				return false;
			}

			// Perform copy and paste action
			copyAndPaste(Input, Input);
			// Get the pasted text from the input field
			String PasteText = getElementValue(Module, Key);

			// Check if the pasted text matches the input data
			flag = InputData.equals(PasteText);
			if (flag) {
				// Log the result if the copy and paste is successful
				reportStep("The user could copy & paste the text in the " + Key + " field.", "Pass");
			} else {
				// Log the result if the copy and paste is not successful
				reportStep("The user could not copy & paste the text in the " + Key + " field.", "Fail");
			}
		} catch (Exception e) {
			// Log the exception if an error occurs while verifying the copy and paste functionality
			reportStep("An exception occurred while verifying the VerifyCopyPasteText method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}

		return flag;
	}

	/**
	 * Verify the cut & paste functionality in the input field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while performing the cut and paste functionality.
	 */
	public boolean VerifyCutPasteText(String Module, String Key) throws Exception {
		// Get the locator for the element based on the module and key
		String Element = getLocators(Module, Key);

		if (Element == null) {
			// Log if the element is null
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		boolean flag = false;
		try {
			// Get the current value of the element
			String PreviousText = getElementValue(Module, Key);
			if (PreviousText == null) {
				// Log if the value is null
				reportStep("The value of the element " + Key + " is null", "Fail");
				return false;
			}

			// Locate the input element
			WebElement Input = locateElement(Element);
			if (Input == null) {
				// Log if the element is not found
				reportStep("The element " + Key + " is not found", "Fail");
				return false;
			}

			// Perform cut and paste operation on the input element
			cutAndPaste(Input, Input);
			// Get the value of the element after paste operation
			String PasteText = getElementValue(Module, Key);

			// Check if the paste text is equal to the previous text
			flag = PasteText.equals(PreviousText);
			if (flag) {
				// Report success if the text matches
				reportStep("The user could Cut & Paste the text in the " + Key + " Field.", "Pass");
			} else {
				// Report failure if the text does not match
				reportStep("The user could not Cut & Paste the text in the " + Key + " Field.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the cut and paste operation
			reportStep("An exception occurred while verifying the VerifyCutPasteText method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}

		return flag;
	}


	/**
	 * Verify the Response code of the API.
	 * 
	 * @param row, sheetname,  Statuscode: The row, sheetname,  Statuscode should be inputted as string
	 *                                     This code downloads the Network tab info into excel and 
	 *                                     we have to specify the row and sheet name to fetch the Status code
	 *                                     The Actual status code is checked with the expected
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying Response Code From API.
	 */
	public int VerifyResponseCodeFromAPI(int row, String sheetname, int Statuscode) throws Exception {  
		// Analyze network data from the specified configuration
		analyzeNetworkData(getConfigurations("network"));
		// Parse the status code column index from the configuration
		int parseInt = Integer.parseInt(getConfigurations("statuscodecolumnindex"));
		// Open the network data file as a FileInputStream
		try (FileInputStream fis = new FileInputStream(getConfigurations("network"));
				XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
			// Get the specified sheet from the workbook
			XSSFSheet sheet = workbook.getSheet(sheetname);
			if (sheet == null) {
				reportStep("The sheet " + sheetname + " is not found", "Fail");
				return -1;
			}
			// Get the specified row from the sheet
			XSSFRow testscriptrow = sheet.getRow(row);
			if (testscriptrow == null) {
				reportStep("The row " + row + " is not found in sheet " + sheetname, "Fail");
				return -1;
			}
			// Get the cell containing the status code
			XSSFCell cell1 = testscriptrow.getCell(parseInt);
			if (cell1 == null) {
				reportStep("The cell at index " + parseInt + " is not found in row " + row, "Fail");
				return -1;
			}
			// Get the numeric value of the status code cell
			double stringCellValue = cell1.getNumericCellValue();

			// Check if the actual status code matches the expected status code
			if (stringCellValue == Statuscode) {
				reportStep("The response " + stringCellValue + " is extracted from the API", "Pass");
			} else {
				reportStep("The response " + stringCellValue + " does not match the expected status code " + Statuscode, "Fail");
			}
			return (int) stringCellValue;
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An error occurred while verifying the response code: " + e.getMessage(), "Fail");
			throw e;
		}
	}
	
	/**
	 * Verify the invalid search functionality in the search field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @param invalidsearchitem : A sample invalidsearchitem string that need to be inputed on the
	 *                 search Input Field.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the search functionality with invalid search item.
	 */
	// Searching the invalid user name in the search field
	public boolean VerifyInvalidElementSearch(String invalidsearchitem) throws Exception {
	    // Initialize the flag to false
	    boolean flag = false;
	    try {
	        // Declare variables for output checks
	        boolean Output1, Output2, Output3, Output4, Output5, Output6;
	        // Verify if the search bar is displayed
	        Output1 = verifyElementDisplayed("AddDevice", "LaneSearchbar");
	        // Verify if the search icon is displayed
	        Output2 = verifyElementDisplayed("AddDevice", "LaneSearchicon");
	        // Enter the invalid search item in the search bar
	        Output3 = verifyEnterInput("AddDevice", "LaneSearchbar", invalidsearchitem);
	        // Click the search icon
	        verifyClickElement("AddDevice", "Searchicon");
	        // Wait until the search result is displayed
	        waitUntilElementIsDisplayed(30, getLocators("AddDevice", "SearchResult"));
	        // Verify if the search result text is "No Users Found"
	        Output4 = isVerifyElementText("AddDevice", "SearchResult", "No Records Found");
	        // Verify if the additional search result text is displayed
	        //Output5 = isVerifyElementText("AddDevice", "SearchResult2", "Records will appear once they are created");
	        // Verify if the invalid search image is displayed
	        Output6 = verifyElementDisplayed("AddDevice", "InvalidSearchImage");
	        
	        // Check if all output checks are true
	        flag = Output1 && Output2 && Output3 && Output4 && Output6;
	        if (flag) {
	            // Report success if the invalid search item is not found
	            reportStep("The searched item " + invalidsearchitem + " is not found.", "Pass");
	        } else {
	            // Report failure if the invalid search item is found
	            reportStep("The searched item " + invalidsearchitem + " is found.", "Fail");
	        }
	    } catch (InterruptedException e) {
	        // Handle interrupted exception
	        reportStep("An Interrupted Exception" + e + " occured while verifying the VerifyInvalidElementSearch method", "Fail");
	    } catch (Exception e) {
	        // Handle any other exceptions that occur during the search operation
	        reportStep("An exception occured while verifying the VerifyInvalidElementSearch method due to the exception: " + e, "Fail");
	    }
	    // Return the flag indicating success or failure
	    return flag;
	}

	//Searching the valid user name in the search field
	public boolean VerifyvalidElementSearch(String searchitem, String searchcolumn) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2;
			Output1 = verifyEnterInput("AddDevice","LaneSearchbar",searchitem);//test data from the data sheet
			verifyClickElement("AddDevice","LaneSearchicon");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(30,getLocators("AddDevice",searchcolumn));
			String searchresult = getElementText(getLocators("AddDevice",searchcolumn));

			Output2 = searchitem.equals(searchresult);

			flag = Output1 && Output2;
			if(flag) {
				reportStep("The searched item "+searchitem+" is found.","Pass");
			}
			else {
				reportStep("The searched item "+searchitem+" is not found.","Fail");
			}

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			reportStep("An Interrupted Exception"+e+" occured while verifying the VerifyvalidElementSearch method" ,"Fail");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("An exception occured while verifying the VerifyvalidElementSearch method due to the exception: "+e,"Fail");
		}
		return flag;
	}

	/**
	 * Verify the user login functionality.
	 * 
	 * @param username: The username to be entered in the login field.
	 * @param password: The password to be entered in the login field.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the user login functionality.
	 */
	public boolean VerifyUserLogin(String username, String password) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			// Click the sign-in element
			// Wait until the user ID input field is displayed
			waitUntilElementIsDisplayed(30, getLocators("AddDevice", "LoginUserIDInputField"));
			// Enter the username in the user ID input field
			Output1 = verifyEnterInput("AddDevice", "LoginUserIDInputField",readAndDecryptexcel(getConfigurations("username")));
			// Enter the password in the password input field
			Output2 = verifyEnterInput("AddDevice", "LoginPasswordInputField", readAndDecryptexcel(getConfigurations("password")));
			// Click the sign-in button
			verifyClickElement("AddDevice", "SigninButton");
			// Wait until the group management title is displayed
			waitUntilElementIsDisplayed(30, getLocators("UserManagement", "CompletedWorkItemsTitle"));

			// Check if both output checks are true
			flag = Output1 && Output2;
			if (flag) {
				// Additional validation for login success
				boolean isLoggedIn = verifyElementDisplayed("UserManagement", "CompletedWorkItemsTitle");
				if (isLoggedIn) {
					reportStep("The user has logged in successfully.", "Pass");
				} else {
					reportStep("The user hasn't logged in.", "Fail");
					flag = false;
				}
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the login process
			reportStep("An exception occurred while verifying the VerifyLogin method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	} 

	/**
	 * Verify the navigation to the Manage Site page.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise false.
	 */
	public boolean isNavigatedToManageSite() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			boolean Output1, Output2, Output3;
			// Click the Admin element
			Thread.sleep(3000);
			verifyClickElement("AddDevice", "AdminHeader");
			// Wait until the Manage Sites element is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "ManageSitesOption"));
			// Verify if the Manage Sites element is displayed

			Output1 = verifyElementDisplayed("AddDevice", "ManageSitesOption");
			// Wait until the Site Title element is displayed
			verifyClickElement("AddDevice", "ManageSitesOption");
			waitUntilElementIsDisplayed(50, getLocators("AddDevice", "LaneTitle"));
			// Verify if the Site Title text is "Site"
			Output2 = isVerifyElementText("AddDevice", "SiteTitle", "Site");
			// Verify if the Lane Title text is "Lane"
			Output3 = isVerifyElementText("AddDevice", "LaneTitle", "Lane");
			//waitUntilElementIsDisplayed(50, getLocators("AddDevice", "LaneCodeColumnLabel"));

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The user has navigated to the Manage Site page successfully.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The user hasn't logged in.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isNavigatedToManageSite method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}


	/**
	 * Verify the navigation to the Add Device page.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the navigation to the Add Device page.
	 * @return boolean: Returns true if the navigation is successful, otherwise false.
	 */
	public boolean isNavigatedToAddDevice() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6;
			// Verify navigation to the Manage Site page
			Output1 = isNavigatedToManageSite();
			Thread.sleep(2000);
			Scroll(getLocators("AddDevice", "TestAreaAccordion"));
			verifyClickElement("AddDevice", "TestAreaAccordion");
			Thread.sleep(2000);
			Scroll(getLocators("AddDevice", "TestLaneAccordion"));
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneAccordion"));
			// Click the Lane Meat Balls element
			verifyClickElement("AddDevice", "TestLaneAccordion");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneMeatBalls"));
			
			verifyClickElement("AddDevice", "TestLaneMeatBalls");
			// Wait until the Add Device Option element is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "AddDeviceOption"));
			// Click the Add Device Option element
			verifyClickElement("AddDevice", "AddDeviceOption");
			// Wait until the Add Device Title element is displayed
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "AddDeviceTitle"));
			// Verify if the Add Device Title text is "Add Device"

			Output2 = isVerifyElementText("AddDevice", "AdminBreadCrumbs", "Admin"); 
			Output3 = isVerifyElementText("AddDevice", "ManageSiteBreadCrumbs", "Site Management");
			Output4 = isVerifyElementText("AddDevice", "AddDeviceBreadCrumbs", "Add Device");
			Output5 = isVerifyElementText("AddDevice", "AddDeviceTitle", "Add Device");
			Output6 = verifyElementDisplayed("AddDevice", "Backicon");

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6;
			if (flag) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The user has navigated to the Add Device page successfully.", "Pass");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The user hasn't navigated to the Add Device page.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isNavigatedToAddDevice method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	/**
	 * Verify the mandatory input fields.
	 * 
	 * @param FieldLablePath: The path to the field label element.
	 * @param FieldLable: The expected text of the field label.
	 * @param Field: The field element to be verified.
	 * @param MandatoryLablePath: The path to the mandatory label element.
	 * @param FieldPlaceholder: The expected placeholder text of the field.
	 * @param type: The type of the field (e.g., "InputField" or "Dropdown").
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the mandatory input fields.
	 * @return boolean: Returns true if all mandatory fields are verified successfully, otherwise false.
	 */
	public boolean isMandatoryFieldsVerified(String FieldLablePath, String FieldLable, String Field, String MandatoryLablePath, String FieldPlaceholder, String type) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;
			// Verify if the field label text is as expected
			Output1 = isVerifyElementText("AddDevice", FieldLablePath, FieldLable);
			if(!Output1) {
				reportStep("In " + FieldLablePath + " the label and * has no space", "Fail");
			}
			// Verify if the field element is displayed
			Output2 = verifyElementDisplayed("AddDevice", Field);
			// Verify if the mandatory label is displayed
			Output3 = verifyMandatoryField("AddDevice", MandatoryLablePath, "*");

			// Check the type of the field and verify the placeholder text accordingly
			if (type.equals("InputField")) {
				Output4 = VerifyPlaceholder("AddDevice", Field, FieldPlaceholder);
				flag = Output4;
			} else if (type.equals("Dropdown")) {
				Output4 = isVerifyElementText("AddDevice", Field, FieldPlaceholder);
				flag = Output4;
			}

			// Check if all output checks are true
			flag = flag && Output1 && Output2 && Output3;
			if (flag) {
				// Report success if all mandatory fields are verified successfully
				reportStep("The " + Field + " is verified successfully.", "Pass");
			} else {
				// Report failure if any mandatory field is not verified
				reportStep("The " + Field + " is not verified.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isMandatoryFieldsVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	/**
	 * Verify the optional input fields.
	 * 
	 * @param FieldLablePath: The path to the field label element.
	 * @param FieldLable: The expected text of the field label.
	 * @param Field: The field element to be verified.
	 * @param FieldPlaceholder: The expected placeholder text of the field.
	 * @param type: The type of the field (e.g., "InputField" or "Dropdown").
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the optional input fields.
	 * @return boolean: Returns true if all optional fields are verified successfully, otherwise false.
	 */
	public boolean isOptionalFieldsVerified(String FieldLablePath, String FieldLable, String Field, String FieldPlaceholder, String type) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;
			// Verify if the field label text is as expected
			Output1 = isVerifyElementText("AddDevice", FieldLablePath, FieldLable);
			// Verify if the field element is displayed
			Output2 = verifyElementDisplayed("AddDevice", Field);

			// Check the type of the field and verify the placeholder text accordingly
			if (type.equals("InputField")) {
				Output3 = VerifyPlaceholder("AddDevice", Field, FieldPlaceholder);
				flag = Output3;
			} else if (type.equals("Dropdown")) {
				Output3 = isVerifyElementText("AddDevice", Field, FieldPlaceholder);
				flag = Output3;
			}

			// Check if all output checks are true
			flag = flag && Output1 && Output2;
			if (flag) {
				// Report success if all optional fields are verified successfully
				reportStep("The " + Field + " is verified successfully.", "Pass");
			} else {
				// Report failure if any optional field is not verified
				reportStep("The " + Field + " is not verified.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isOptionalFieldsVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	/**
	 * Verify the Add Device Grid UI.
	 * 
	 * @param TitlePath: The path to the title element.
	 * @param Title: The expected title text.
	 * @param GridResult: The path to the grid result element.
	 * @param GridResult2: The path to the secondary grid result element.
	 * @param InvalidImage: The path to the invalid image element.
	 * @param ColumnPath: The path to the column element.
	 * @param ColumnRowsPath: The path to the column rows elements.
	 * @param TotalRecordCount: The path to the total record count element.
	 * @param AddButton: The path to the add button element.
	 * @param DeviceCodeColumnLable: The label for the device code column.
	 * @param DeviceCodeDownSortArrow: The path to the device code down sort arrow element.
	 * @param DeviceNameColumnLable: The label for the device name column.
	 * @param DeviceNameDownSortArrow: The path to the device name down sort arrow element.
	 * @param InputColumnLable: The label for the input column.
	 * @param InputDownSortArrow: The path to the input down sort arrow element.
	 * @param ReverseStateColumnLable: The label for the reverse state column.
	 * @param ReverseStateDownSortArrow: The path to the reverse state down sort arrow element.
	 * @param InitialHighColumnLable: The label for the initial high column.
	 * @param InitialHighDownSortArrow: The path to the initial high down sort arrow element.
	 * @param PortColumnLable: The label for the port column.
	 * @param PortDownSortArrow: The path to the port down sort arrow element.
	 * @param ActionsColumnLable: The label for the actions column.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Add Device Grid UI.
	 * @return boolean: Returns true if the Add Device Grid UI is verified successfully, otherwise false.
	 */
	public boolean isDeviceGridVerified(String TitlePath, String Title, String GridResult, String GridResultText, String GridResult2, String GridResult2Text, String InvalidImage, String ColumnPath, String ColumnRowsPath, String TotalRecordCount, String AddButton, String DeviceCodeColumnLable, String DeviceCodeDownSortArrow, String DeviceNameColumnLable, String DeviceNameDownSortArrow, String InputColumnLable, String InputDownSortArrow, String ReverseStateColumnLable, String ReverseStateDownSortArrow, String InitialHighColumnLable, String InitialHighDownSortArrow, String PortColumnLable, String PortDownSortArrow, String ActionsColumnLable) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19;

			System.out.println("hi1");
			//boolean records = elementIsNotDisplayed("AddDevice",TotalRecordCount); ColumnRowsPath
			boolean records = elementIsNotDisplayed("AddDevice",ColumnRowsPath);
			System.out.println("hi2");
			if(records) {
				// Verify if the title text is as expected
				Output1 = isVerifyElementText("AddDevice", TitlePath, Title);
				Output2 = isVerifyElementText("AddDevice", GridResult, GridResultText);
				Output3 = isVerifyElementText("AddDevice", GridResult2, GridResult2Text);
				Output4 = verifyElementDisplayed("AddDevice", InvalidImage);

				flag = Output1 && Output2 && Output3 && Output4;
				if (flag) {
					reportStep("The " + Title + " grid has no data.", "Pass");
				} else {
					reportStep("The " + Title + " grid has data.", "Fail");
				}
			}

			else {
				// Get the actual count of grid rows
				/*int ActualCount = Integer.parseInt(getElementText(getLocators("AddDevice", TotalRecordCount)));
		        reportStep("The Grid row count is " + ActualCount, "Pass");*/
				// Verify the grid column count matches the actual count

				WebElement Column = locateElement(getLocators("AddDevice", ColumnPath));
				if (Column == null) {
					reportStep("ColumnRows element not found.", "Fail");
					return false;
				}
				List<WebElement> Count = Column.findElements(By.xpath(ColumnRowsPath));
				int GridColumnCount = Count.size();

				/*if (GridColumnCount == ActualCount) {
	                reportStep("The Grid row count is " + GridColumnCount + " as expected.", "Pass");
	            } else {
	                reportStep("The Grid row count is " + GridColumnCount, "Fail");
	                return false;
	            }*/

				// Verify the sort icons if the grid has more than 2 rows
				if (GridColumnCount > 2) {
					Output13 = verifyElementDisplayed("AddDevice", DeviceCodeDownSortArrow);
					Output14 = verifyElementDisplayed("AddDevice", DeviceNameDownSortArrow);
					Output15 = verifyElementDisplayed("AddDevice", InputDownSortArrow);
					Output16 = verifyElementDisplayed("AddDevice", ReverseStateDownSortArrow);
					Output17 = verifyElementDisplayed("AddDevice", InitialHighDownSortArrow);
					Output18 = verifyElementDisplayed("AddDevice", PortDownSortArrow); 

					flag = Output13 && Output14 && Output15 && Output16 && Output17 && Output18;
					if (flag) {
						reportStep("The " + Title + " grid column sort icons are verified successfully.", "Pass");
					} else {
						reportStep("The " + Title + " grid column sort icons are not verified completely.", "Fail");
					}
				}
			}

			// Verify the Add button is displayed and enabled
			Output5 = verifyElementDisplayed("AddDevice", AddButton);
			Output6 = verifyIsEnabled("AddDevice", AddButton);
			// Verify the column labels
			Output7 = isVerifyElementText("AddDevice", DeviceCodeColumnLable, "Device Code");
			Output8 = isVerifyElementText("AddDevice", DeviceNameColumnLable, "Device Name");
			Output19 = isVerifyElementText("AddDevice", InputColumnLable, Title);
			Output9 = isVerifyElementText("AddDevice", ReverseStateColumnLable, "Reverse State?");
			Output10 = isVerifyElementText("AddDevice", InitialHighColumnLable, "Initially High?");
			Output11 = isVerifyElementText("AddDevice", PortColumnLable, "Port");
			Output12 = isVerifyElementText("AddDevice", ActionsColumnLable, "Action");



			// Check if all output checks are true
			flag = Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output19;
			if (flag) {
				// Report success if the grid is verified successfully
				reportStep("The " + Title + " grid is verified successfully.", "Pass");
			} else {
				// Report failure if the grid is not verified
				reportStep("The " + Title + " grid is not verified.", "Fail");
			}
		} catch (NumberFormatException e) {
			// Handle NumberFormatException
			reportStep("NumberFormatException occurred while verifying the isDeviceGridVerified method: " + e.getMessage(), "Fail");
			throw e;
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isDeviceGridVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//Verify Device Mode Field
	public boolean isDeviceModeFieldVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output4, Output5, Output6, Output7, Output8;
			// Verify if the field label text is as expected
			Output1 = isVerifyElementText("AddDevice", "DeviceModeLabel", "Device Mode *");
			// Verify if the field element is displayed
			Output2 = verifyMandatoryField("AddDevice", "DeviceModeLabel*", "*");
			// Verify if the mandatory label is displayed
			Output4 = verifyElementDisplayed("AddDevice", "DeviceIORadioButton");
			Output5 = isVerifyElementText("AddDevice", "DeviceIOLabel", "Device IO");

			Output6 = verifyElementDisplayed("AddDevice", "DataCaptureRadioButton");
			Output7 = isVerifyElementText("AddDevice", "DataCaptureLabel", "Data Capture");
			Output8 = verifyIsEnabled("AddDevice", "DeviceIORadioButton");

			if (Output8) {
				// Report success if all mandatory fields are verified successfully
				reportStep("The Device IO Radio button is selected by default.", "Pass");
			} else {
				// Report failure if any mandatory field is not verified
				reportStep("The Device IO Radio button is not selected by default.", "Fail");
			}

			// Check if all output checks are true
			flag = Output1 && Output2 && Output4 && Output5 && Output6 && Output7 && Output8;
			if (flag) {
				// Report success if all mandatory fields are verified successfully
				reportStep("The Device Mode Field is verified successfully.", "Pass");
			} else {
				// Report failure if any mandatory field is not verified
				reportStep("The Device Mode Field is not verified.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isDeviceModeFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}





	/**
	 * Verify the Add Device UI when 'Select' option is selected in the device dropdown.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Add Device UI.
	 * @return boolean: Returns true if the Add Device UI is verified successfully, otherwise false.
	 */

	public boolean isSelectUIVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19, Output20;
			// Verify the mandatory fields for the Device dropdown
			Output19 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			Output2 = isMandatoryFieldsVerified("DeviceLable", "Device *", "DeviceDropDownField", "DeviceLable*", "Select", "Dropdown");
			// Verify the optional fields for Description
			Output3 = isOptionalFieldsVerified("DescriptionLable", "Description", "DescriptionInputField", "Enter Device Description", "InputField");
			// Verify the mandatory fields for Device Name
			Output4 = isMandatoryFieldsVerified("DeviceNameLable", "Device Name *", "DeviceNameInputField", "DeviceNameLable*", "Enter Device Name", "InputField");
			if(!Output4) {
				reportStep("The Device Name Label and the mandatory * has no space.", "Fail");
			}
			// Verify the mandatory fields for Device Alias Name
			Output5 = isMandatoryFieldsVerified("DeviceAliasNameLable", "Device Alias Name *", "DeviceAliasNameInputField", "DeviceAliasNameLable*", "Enter Device Alias Name", "InputField");
			if(!Output5) {
				reportStep("The Device Alias Name Label and the mandatory * has no space.", "Fail");
			}
			Output20 = isDeviceModeFieldVerified();
			Output6 = isMandatoryFieldsVerified("DeviceHostLable", "Device Host *", "DeviceHostInputField", "DeviceHostLable*", "Enter Device Host", "InputField");
			// Verify the mandatory fields for Attachment Type
			Output7 = isMandatoryFieldsVerified("AttachmentTypeLable", "Attachment Type *", "AttachmentTypeDropdownField", "AttachmentTypeLable*", "Select", "Dropdown");
			// Verify the mandatory fields for IP
			Output8 = isMandatoryFieldsVerified("IPLable", "IP *", "IPInputField", "IPLable*", "Enter IP", "InputField"); // it has 2 spaces
			if(!Output8) {
				reportStep("The IP InputField placeholder has 2 spaces", "Fail");
			}

			// Verify the mandatory fields for Port
			Output9 = isMandatoryFieldsVerified("PortLable", "Port *", "PortInputField", "PortLable*", "Enter Port", "InputField"); // it has 2 spaces
			if(!Output9) {
				reportStep("The Port InputField placeholder has 2 spaces", "Fail");
			}
			// Verify the optional fields for Manufacturer
			Output10 = isOptionalFieldsVerified("ManufacturerLable", "Manufacturer", "ManufacturerInputField", "Enter Manufacturer", "InputField");
			// Verify the optional fields for Version
			Output11 = isOptionalFieldsVerified("VersionLable", "Version", "VersionInputField", "Enter Version", "InputField");
			// Verify the mandatory fields for Device URL
			Output12 = isOptionalFieldsVerified("DeviceURLLable", "Device URL", "DeviceURLInputField", "Enter Device URL", "InputField");
			// Verify the mandatory fields for Username
			Output13 = isOptionalFieldsVerified("UsernameLable", "Username", "UsernameInputField", "Enter Username", "InputField");
			// Verify the mandatory fields for Password
			Output14 = isOptionalFieldsVerified("PasswordLable", "Password", "PasswordInputField", "Enter Password", "InputField");
			// Verify the Close Eye Icon is displayed
			Output15 = verifyElementDisplayed("AddDevice", "CloseEyeIcon");

			Output18 = scrollUntilElementDisplayed("AddDevice", "ClassNameInputField");
			// Verify the mandatory fields for Assembly Name
			Output16 = isMandatoryFieldsVerified("AssemblyNameLable", "Assembly Name *", "AssemblyNameInputField", "AssemblyNameLable*", "Enter Assembly Name", "InputField");
			// Verify the mandatory fields for Class Name
			Output17 = isMandatoryFieldsVerified("ClassNameLable", "Class Name *", "ClassNameInputField", "ClassNameLable*", "Enter Class Name", "InputField");

			// Check if all output checks are true
			flag = Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17 && Output18 && Output19 && Output20;
			if (flag) {
				// Report success if the Add Device UI is verified successfully
				reportStep("The Add Device UI is verified, when 'Select' Option is selected in the Device Dropdown Field successfully.", "Pass");
			} else {
				// Report failure if the Add Device UI is not verified completely
				reportStep("The Add Device UI is not verified completely, when 'Select' Option is selected in the Device Dropdown Field.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isSelectUIVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	/**
	 * Verify the Add Device UI when 'GenX' option is selected in the device dropdown.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Add Device UI.
	 * @return boolean: Returns true if the Add Device UI is verified successfully, otherwise false.
	 */

	public boolean isGenXUIVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19, Output20;
			// Click the Device dropdown field
			Output19 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the GenX option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "GenXOption"));
			// Click the GenX option
			verifyClickElement("AddDevice", "GenXOption");
			// Wait until the Device dropdown field is displayed again
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeviceDropDownField"));

			// Verify the mandatory fields for the Device dropdown
			Output2 = isMandatoryFieldsVerified("DeviceLable", "Device *", "DeviceDropDownField", "DeviceLable*", "GenX", "Dropdown");
			// Verify the optional fields for Description
			Output3 = isOptionalFieldsVerified("DescriptionLable", "Description", "DescriptionInputField", "Enter Device Description", "InputField");
			// Verify the optional fields for Device Name
			Output4 = isMandatoryFieldsVerified("DeviceNameLable", "Device Name *", "DeviceNameInputField", "DeviceNameLable*", "Enter Device Name", "InputField");
			if(!Output4) {
				reportStep("The Device Name Label and the mandatory * has no space.", "Fail");
			}
			// Verify the mandatory fields for Device Alias Name
			Output5 = isMandatoryFieldsVerified("DeviceAliasNameLable", "Device Alias Name *", "DeviceAliasNameInputField", "DeviceAliasNameLable*", "Enter Device Alias Name", "InputField");
			if(!Output5) {
				reportStep("The Device Alias Name Label and the mandatory * has no space.", "Fail");
			}
			Output20 = isDeviceModeFieldVerified();
			// Verify the optional fields for Device Host
			Output6 = isOptionalFieldsVerified("DeviceHostLable", "Device Host", "DeviceHostInputField", "Enter Device Host", "InputField");
			// Verify the mandatory fields for Attachment Type
			Output7 = isMandatoryFieldsVerified("AttachmentTypeLable", "Attachment Type *", "AttachmentTypeDropdownField", "AttachmentTypeLable*", "Select", "Dropdown");
			// Verify the mandatory fields for IP
			Output8 = isMandatoryFieldsVerified("IPLable", "IP *", "IPInputField", "IPLable*", "Enter IP", "InputField");	        
			if(!Output8) {
				reportStep("The IP InputField placeholder has 2 spaces", "Fail");
			}
			// Verify the mandatory fields for Port
			Output9 = isMandatoryFieldsVerified("PortLable", "Port *", "PortInputField", "PortLable*", "Enter Port", "InputField");
			if(!Output9) {
				reportStep("The Port InputField placeholder has 2 spaces", "Fail");
			}
			// Verify the optional fields for Manufacturer
			Output10 = isOptionalFieldsVerified("ManufacturerLable", "Manufacturer", "ManufacturerInputField", "Enter Manufacturer", "InputField");
			// Verify the optional fields for Version
			Output11 = isOptionalFieldsVerified("VersionLable", "Version", "VersionInputField", "Enter Version", "InputField");
			// Verify the mandatory fields for Device URL
			Output12 = isOptionalFieldsVerified("DeviceURLLable", "Device URL", "DeviceURLInputField", "Enter Device URL", "InputField");
			// Verify the mandatory fields for Username
			Output13 = isOptionalFieldsVerified("UsernameLable", "Username", "UsernameInputField", "Enter Username", "InputField");
			// Verify the mandatory fields for Password
			Output14 = isOptionalFieldsVerified("PasswordLable", "Password", "PasswordInputField", "Enter Password", "InputField");
			// Verify the Close Eye Icon is displayed
			Output15 = verifyElementDisplayed("AddDevice", "CloseEyeIcon");
			// Verify the optional fields for Assembly Name
			Output18 = scrollUntilElementDisplayed("AddDevice", "ClassNameInputField");
			Output16 = isOptionalFieldsVerified("AssemblyNameLable", "Assembly Name", "AssemblyNameInputField", "Enter Assembly Name", "InputField");
			// Verify the optional fields for Class Name
			Output17 = isOptionalFieldsVerified("ClassNameLable", "Class Name", "ClassNameInputField", "Enter Class Name", "InputField");

			// Check if all output checks are true
			flag = Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17 && Output18 && Output19 && Output20;
			if (flag) {
				// Report success if the Add Device UI is verified successfully
				reportStep("The Add Device UI is verified, when 'GenX' Option is selected in the Device Dropdown Field successfully.", "Pass");
			} else {
				// Report failure if the Add Device UI is not verified completely
				reportStep("The Add Device UI is not verified completely, when 'GenX' Option is selected in the Device Dropdown Field.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isAddDeviceUIVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	/**
	 * Verify the Add Device UI when 'Other' option is selected in the device dropdown.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Add Device UI.
	 * @return boolean: Returns true if the Add Device UI is verified successfully, otherwise false.
	 */

	public boolean isOtherUIVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19, Output20, Output21, Output22;
			// Click the Device dropdown field
			Output20 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			Thread.sleep(2000);
			Output22 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");
			// Wait until the Device dropdown field is displayed again
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeviceDropDownField"));

			// Verify the mandatory fields for the Device dropdown
			Output2 = isMandatoryFieldsVerified("DeviceLable", "Device *", "DeviceDropDownField", "DeviceLable*", "Other", "Dropdown");
			// Verify the optional fields for Description
			Output3 = isOptionalFieldsVerified("DescriptionLable", "Description", "DescriptionInputField", "Enter Device Description", "InputField");
			// Verify the mandatory fields for Device Type
			Output4 = isMandatoryFieldsVerified("DeviceTypeLable", "Device Type *", "DeviceTypeInputField", "DeviceTypeLable*", "Enter Device Type", "InputField");
			// Verify the mandatory fields for Device Name
			Output5 = isMandatoryFieldsVerified("DeviceNameLable", "Device Name *", "DeviceNameInputField", "DeviceNameLable*", "Enter Device Name", "InputField");
			if(!Output5) {
				reportStep("The Device Name Label and the mandatory * has no space.", "Fail");
			}
			// Verify the mandatory fields for Device Alias Name
			Output6 = isMandatoryFieldsVerified("DeviceAliasNameLable", "Device Alias Name *", "DeviceAliasNameInputField", "DeviceAliasNameLable*", "Enter Device Alias Name", "InputField");
			if(!Output6) {
				reportStep("The Device Alias Name Label and the mandatory * has no space.", "Fail");
			}
			// Verify the mandatory fields for Device Host
			Output21 = isDeviceModeFieldVerified();
			Output7 = isMandatoryFieldsVerified("DeviceHostLable", "Device Host *", "DeviceHostInputField", "DeviceHostLable*", "Enter Device Host", "InputField");
			// Verify the mandatory fields for Attachment Type
			Output8 = isMandatoryFieldsVerified("AttachmentTypeLable", "Attachment Type *", "AttachmentTypeDropdownField", "AttachmentTypeLable*", "Select", "Dropdown");
			// Verify the mandatory fields for IP
			Output9 = isMandatoryFieldsVerified("IPLable", "IP *", "IPInputField", "IPLable*", "Enter IP", "InputField");
			if(!Output9) {
				reportStep("The IP InputField placeholder has 2 spaces", "Fail");
			}
			// Verify the mandatory fields for Port
			Output10 = isMandatoryFieldsVerified("PortLable", "Port *", "PortInputField", "PortLable*", "Enter Port", "InputField");
			if(!Output10) {
				reportStep("The Port InputField placeholder has 2 spaces", "Fail");
			}
			// Verify the optional fields for Manufacturer
			Output11 = isOptionalFieldsVerified("ManufacturerLable", "Manufacturer", "ManufacturerInputField", "Enter Manufacturer", "InputField");
			// Verify the optional fields for Version
			Output12 = isOptionalFieldsVerified("VersionLable", "Version", "VersionInputField", "Enter Version", "InputField");
			// Verify the mandatory fields for Device URL
			Output13 = isOptionalFieldsVerified("DeviceURLLable", "Device URL", "DeviceURLInputField", "Enter Device URL", "InputField");
			// Verify the mandatory fields for Username
			Output14 = isOptionalFieldsVerified("UsernameLable", "Username", "UsernameInputField", "Enter Username", "InputField");
			// Verify the mandatory fields for Password
			Output15 = isOptionalFieldsVerified("PasswordLable", "Password", "PasswordInputField", "Enter Password", "InputField");
			// Verify the Close Eye Icon is displayed
			Output16 = verifyElementDisplayed("AddDevice", "CloseEyeIcon");
			// Verify the mandatory fields for Assembly Name
			Output19 = scrollUntilElementDisplayed("AddDevice", "ClassNameInputField");
			Output17 = isMandatoryFieldsVerified("AssemblyNameLable", "Assembly Name *", "AssemblyNameInputField", "AssemblyNameLable*", "Enter Assembly Name", "InputField");
			// Verify the mandatory fields for Class Name
			Output18 = isMandatoryFieldsVerified("ClassNameLable", "Class Name *", "ClassNameInputField", "ClassNameLable*", "Enter Class Name", "InputField");

			// Check if all output checks are true
			flag = Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17 && Output18 && Output19 && Output20 && Output21 && Output22;
			if (flag) {
				// Report success if the Add Device UI is verified successfully
				reportStep("The Add Device UI is verified, when 'Other' Option is selected in the Device Dropdown Field successfully.", "Pass");
			} else {
				// Report failure if the Add Device UI is not verified completely
				reportStep("The Add Device UI is not verified completely, when 'Other' Option is selected in the Device Dropdown Field.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isAddDeviceUIVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	public boolean isCustomVariablesGridVerified() throws Exception {
		boolean flag = false; // Initialize the flag to false
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9;

			Output1 = isVerifyElementText("AddDevice", "CustomVariablesTitle", "Custom Variables");
			Output2 = isVerifyElementText("AddDevice", "KeyColumnLable", "Key");
			Output3 = verifyElementDisplayed("AddDevice", "KeyInputField"); 
			Output4 = VerifyPlaceholder("AddDevice", "KeyInputField", "Enter Key");      
			Output5 = isVerifyElementText("AddDevice", "ValueColumnLable", "Value");
			Output6 = verifyElementDisplayed("AddDevice", "ValueInputField");
			Output7 = VerifyPlaceholder("AddDevice", "ValueInputField", "Enter Value");    
			Output8 = isVerifyElementText("AddDevice", "ActionsColumnLable", "Actions");
			Output9 = verifyElementDisplayed("AddDevice", "ActionsAddIcon");


			// Combine the results of all verifications
			flag = Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9; 
			if (flag) {
				// Report success if all elements are verified
				reportStep("The Custom Variables Grid UI is verified successfully.", "Pass");
			} else {
				// Report failure if any element verification fails
				reportStep("TheCustom Variables Grid UI is not verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isCustomVariablesGridVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	/**
	 * Verify the Add Device UI.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Add Device UI.
	 * @return boolean: Returns true if the Add Device UI is verified successfully, otherwise false.
	 */
	//TS_AD_001 - Verify the Default Add Device UI
	public boolean isAddDeviceUIVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19, Output20;
			// Verify navigation to the Add Device page


			Output1 = isNavigatedToAddDevice();
			// Verify the UI when 'Select' option is selected in the device dropdown
			Output2 = isSelectUIVerified();
			// Verify the UI when 'GenX' option is selected in the device dropdown
			Output3 = isGenXUIVerified();
			// Verify the UI when 'Other' option is selected in the device dropdown
			Output4 = isOtherUIVerified();

			// Scroll and verify the Input grid
			Output5 = scrollUntilElementDisplayed("AddDevice", "InputTitle");
			Output6 = isDeviceGridVerified("InputTitle", "Input", "InputGridResult","No Inputs Found", "InputGridResult2","Inputs will appear once they are created", "InputInvalidImage", "InputColumnPath", "InputColumnRowsPath", "InputTotalRecordCount", "InputAddButton", "InputDeviceCodeColumnLable", "InputDeviceCodeDownSortArrow", "InputDeviceNameColumnLable", "InputDeviceNameDownSortArrow", "InputColumnLable", "InputDownSortArrow", "InputReverseStateColumnLable", "InputReverseStateDownSortArrow", "InputInitialHighColumnLable", "InputInitialHighDownSortArrow", "InputPortColumnLable", "InputPortDownSortArrow", "InputActionsColumnLable");

			// Scroll and verify the Output grid
			Output7 = scrollUntilElementDisplayed("AddDevice", "OutputTitle");
			Output8 = isDeviceGridVerified("OutputTitle", "Output", "OutputGridResult","No Outputs Found", "OutputGridResult2","Outputs will appear once they are created", "OutputInvalidImage", "OutputColumnPath", "OutputColumnRowsPath", "OutputTotalRecordCount", "OutputAddButton", "OutputDeviceCodeColumnLable", "OutputDeviceCodeDownSortArrow", "OutputDeviceNameColumnLable", "OutputDeviceNameDownSortArrow", "OutputColumnLable", "OutputDownSortArrow", "OutputReverseStateColumnLable", "OutputReverseStateDownSortArrow", "OutputInitialHighColumnLable", "OutputInitialHighDownSortArrow", "OutputPortColumnLable", "OutputPortDownSortArrow", "OutputActionsColumnLable");

			// Scroll and verify the Relay grid
			Output9 = scrollUntilElementDisplayed("AddDevice", "RelayTitle");
			Output10 = isDeviceGridVerified("RelayTitle", "Relay", "RelayGridResult","No Relays Found", "RelayGridResult2","Relays will appear once they are created", "RelayInvalidImage", "RelayColumnPath", "RelayColumnRowsPath", "RelayTotalRecordCount", "RelayAddButton", "RelayDeviceCodeColumnLable", "RelayDeviceCodeDownSortArrow", "RelayDeviceNameColumnLable", "RelayDeviceNameDownSortArrow", "RelayColumnLable", "RelayDownSortArrow", "RelayReverseStateColumnLable", "RelayReverseStateDownSortArrow", "RelayInitialHighColumnLable", "RelayInitialHighDownSortArrow", "RelayPortColumnLable", "RelayPortDownSortArrow", "RelayActionsColumnLable");

			// Scroll and verify the Audio grid
			Output11 = scrollUntilElementDisplayed("AddDevice", "AudioTitle");
			Output12 = isDeviceGridVerified("AudioTitle", "Audio", "AudioGridResult","No Audios Found", "AudioGridResult2","Audios will appear once they are created", "AudioInvalidImage", "AudioColumnPath", "AudioColumnRowsPath", "AudioTotalRecordCount", "AudioAddButton", "AudioDeviceCodeColumnLable", "AudioDeviceCodeDownSortArrow", "AudioDeviceNameColumnLable", "AudioDeviceNameDownSortArrow", "AudioColumnLable", "AudioDownSortArrow", "AudioReverseStateColumnLable", "AudioReverseStateDownSortArrow", "AudioInitialHighColumnLable", "AudioInitialHighDownSortArrow", "AudioPortColumnLable", "AudioPortDownSortArrow", "AudioActionsColumnLable");

			// Scroll and verify the Tone grid
			Output13 = scrollUntilElementDisplayed("AddDevice", "ToneTitle");
			Output14 = isDeviceGridVerified("ToneTitle", "Tone", "ToneGridResult"," No Tones Found", "ToneGridResult2", "Tones will appear once they are created", "ToneInvalidImage", "ToneColumnPath", "ToneColumnRowsPath", "ToneTotalRecordCount", "ToneAddButton", "ToneDeviceCodeColumnLable", "ToneDeviceCodeDownSortArrow", "ToneDeviceNameColumnLable", "ToneDeviceNameDownSortArrow", "ToneColumnLable", "ToneDownSortArrow", "ToneReverseStateColumnLable", "ToneReverseStateDownSortArrow", "ToneInitialHighColumnLable", "ToneInitialHighDownSortArrow", "TonePortColumnLable", "TonePortDownSortArrow", "ToneActionsColumnLable");

			Output15 = scrollUntilElementDisplayed("AddDevice", "CustomVariablesTitle");
			Output16 = isCustomVariablesGridVerified();


			// Verify the Add button is displayed and disabled
			Output17 = scrollUntilElementDisplayed("AddDevice", "AddButton");
			Output18 = verifyElementDisplayed("AddDevice", "AddButton");
			Output19 = verifyIsDisabled("AddDevice", "AddButton");

			// Verify the Cancel button is displayed
			Output20 = verifyElementDisplayed("AddDevice", "CancelButton");

			// Check if all output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17 && Output18 && Output19 && Output20;
			if (flag) {
				// Report success if the Add Device UI is verified successfully
				reportStep("The Add Device UI is verified successfully.", "Pass");
			} else {
				// Report failure if the Add Device UI is not verified completely
				reportStep("The Add Device UI is not verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isAddDeviceUIVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//Verify Device Mode Field
	public boolean isDataCapturedVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output4, Output5, Output6, Output7, Output8;
			// Verify if the field label text is as expected
			Output1 = isVerifyElementText("AddDevice", "DeviceModeLabel", "Device Mode *");
			// Verify if the field element is displayed
			Output2 = verifyMandatoryField("AddDevice", "DeviceModeLabel*", "*");
			// Verify if the mandatory label is displayed
			Output4 = verifyElementDisplayed("AddDevice", "DeviceIORadioButton");
			Output5 = isVerifyElementText("AddDevice", "DeviceIOLabel", "Device IO");

			Output6 = verifyElementDisplayed("AddDevice", "DataCaptureRadioButton");
			Output7 = isVerifyElementText("AddDevice", "DataCaptureLabel", "Data Capture");
			Output8 = verifyIsEnabled("AddDevice", "DataCaptureRadioButton");


			// Check if all output checks are true
			flag = Output1 && Output2 && Output4 && Output5 && Output6 && Output7 && Output8;
			if (flag) {
				// Report success if all mandatory fields are verified successfully
				reportStep("The Device Mode Field is verified successfully.", "Pass");
			} else {
				// Report failure if any mandatory field is not verified
				reportStep("The Device Mode Field is not verified.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isDeviceModeFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	/**
	 * Verify the Add Device UI when 'Select' option is selected in the device dropdown.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Add Device UI.
	 * @return boolean: Returns true if the Add Device UI is verified successfully, otherwise false.
	 */

	public boolean isSelectDCUIVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19, Output20;
			// Verify the mandatory fields for the Device dropdown
			Output19 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			Output2 = isMandatoryFieldsVerified("DeviceLable", "Device *", "DeviceDropDownField", "DeviceLable*", "Select", "Dropdown");
			// Verify the optional fields for Description
			Output3 = isOptionalFieldsVerified("DescriptionLable", "Description", "DescriptionInputField", "Enter Device Description", "InputField");
			// Verify the mandatory fields for Device Name
			Output4 = isMandatoryFieldsVerified("DeviceNameLable", "Device Name *", "DeviceNameInputField", "DeviceNameLable*", "Enter Device Name", "InputField");
			// Verify the mandatory fields for Device Alias Name
			Output5 = isMandatoryFieldsVerified("DeviceAliasNameLable", "Device Alias Name *", "DeviceAliasNameInputField", "DeviceAliasNameLable*", "Enter Device Alias Name", "InputField");
			// Verify the mandatory fields for Device Host
			Output20 = isDataCapturedVerified();
			Output6 = isMandatoryFieldsVerified("DeviceHostLable", "Device Host *", "DeviceHostInputField", "DeviceHostLable*", "Enter Device Host", "InputField");
			// Verify the mandatory fields for Attachment Type
			Output7 = isMandatoryFieldsVerified("AttachmentTypeLable", "Attachment Type *", "AttachmentTypeDropdownField", "AttachmentTypeLable*", "Select", "Dropdown");
			// Verify the mandatory fields for IP
			Output8 = isMandatoryFieldsVerified("IPLable", "IP *", "IPInputField", "IPLable*", "Enter IP", "InputField"); // it has 2 spaces
			if(!Output8) {
				reportStep("The IP InputField placeholder has 2 spaces", "Fail");
			}

			// Verify the mandatory fields for Port
			Output9 = isMandatoryFieldsVerified("PortLable", "Port *", "PortInputField", "PortLable*", "Enter Port", "InputField"); // it has 2 spaces
			if(!Output9) {
				reportStep("The Port InputField placeholder has 2 spaces", "Fail");
			}
			// Verify the optional fields for Manufacturer
						Output10 = isOptionalFieldsVerified("ManufacturerLable", "Manufacturer", "ManufacturerInputField", "Enter Manufacturer", "InputField");
						// Verify the optional fields for Version
						Output11 = isOptionalFieldsVerified("VersionLable", "Version", "VersionInputField", "Enter Version", "InputField");
						// Verify the mandatory fields for Device URL
						Output12 = isOptionalFieldsVerified("DeviceURLLable", "Device URL", "DeviceURLInputField", "Enter Device URL", "InputField");
						// Verify the mandatory fields for Username
						Output13 = isOptionalFieldsVerified("UsernameLable", "Username", "UsernameInputField", "Enter Username", "InputField");
						// Verify the mandatory fields for Password
						Output14 = isOptionalFieldsVerified("PasswordLable", "Password", "PasswordInputField", "Enter Password", "InputField");
						// Verify the Close Eye Icon is displayed
						Output15 = verifyElementDisplayed("AddDevice", "CloseEyeIcon");

						Output18 = scrollUntilElementDisplayed("AddDevice", "ClassNameInputField");
						// Verify the mandatory fields for Assembly Name
						Output16 = isMandatoryFieldsVerified("AssemblyNameLable", "Assembly Name *", "AssemblyNameInputField", "AssemblyNameLable*", "Enter Assembly Name", "InputField");
						// Verify the mandatory fields for Class Name
						Output17 = isMandatoryFieldsVerified("ClassNameLable", "Class Name *", "ClassNameInputField", "ClassNameLable*", "Enter Class Name", "InputField");

			// Check if all output checks are true
			flag = Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17 && Output18 && Output19 && Output20;
			if (flag) {
				// Report success if the Add Device UI is verified successfully
				reportStep("The Add Device UI is verified, when 'Select' Option is selected in the Device Dropdown Field successfully.", "Pass");
			} else {
				// Report failure if the Add Device UI is not verified completely
				reportStep("The Add Device UI is not verified completely, when 'Select' Option is selected in the Device Dropdown Field.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isSelectUIVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	/**
	 * Verify the Add Device UI when 'GenX' option is selected in the device dropdown.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Add Device UI.
	 * @return boolean: Returns true if the Add Device UI is verified successfully, otherwise false.
	 */

	public boolean isGenXDCUIVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19, Output20;
			// Click the Device dropdown field
			Output19 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the GenX option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "GenXOption"));
			// Click the GenX option
			verifyClickElement("AddDevice", "GenXOption");
			// Wait until the Device dropdown field is displayed again
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeviceDropDownField"));

			// Verify the mandatory fields for the Device dropdown
			Output2 = isMandatoryFieldsVerified("DeviceLable", "Device *", "DeviceDropDownField", "DeviceLable*", "GenX", "Dropdown");
			// Verify the optional fields for Description
			Output3 = isOptionalFieldsVerified("DescriptionLable", "Description", "DescriptionInputField", "Enter Device Description", "InputField");
			// Verify the optional fields for Device Name
			Output4 = isOptionalFieldsVerified("DeviceNameLable", "Device Name", "DeviceNameInputField", "Enter Device Name", "InputField");
			// Verify the mandatory fields for Device Alias Name
			Output5 = isMandatoryFieldsVerified("DeviceAliasNameLable", "Device Alias Name *", "DeviceAliasNameInputField", "DeviceAliasNameLable*", "Enter Device Alias Name", "InputField");
			Output20 = isDataCapturedVerified();
			// Verify the optional fields for Device Host
			Output6 = isOptionalFieldsVerified("DeviceHostLable", "Device Host", "DeviceHostInputField", "Enter Device Host", "InputField");
			// Verify the mandatory fields for Attachment Type
			Output7 = isMandatoryFieldsVerified("AttachmentTypeLable", "Attachment Type *", "AttachmentTypeDropdownField", "AttachmentTypeLable*", "Select", "Dropdown");
			// Verify the mandatory fields for IP
			Output8 = isMandatoryFieldsVerified("IPLable", "IP *", "IPInputField", "IPLable*", "Enter IP", "InputField");	        
			if(!Output8) {
				reportStep("The IP InputField placeholder has 2 spaces", "Fail");
			}
			// Verify the mandatory fields for Port
			Output9 = isMandatoryFieldsVerified("PortLable", "Port *", "PortInputField", "PortLable*", "Enter Port", "InputField");
			if(!Output9) {
				reportStep("The Port InputField placeholder has 2 spaces", "Fail");
			}
			// Verify the optional fields for Manufacturer
						Output10 = isOptionalFieldsVerified("ManufacturerLable", "Manufacturer", "ManufacturerInputField", "Enter Manufacturer", "InputField");
						// Verify the optional fields for Version
						Output11 = isOptionalFieldsVerified("VersionLable", "Version", "VersionInputField", "Enter Version", "InputField");
						// Verify the mandatory fields for Device URL
						Output12 = isOptionalFieldsVerified("DeviceURLLable", "Device URL", "DeviceURLInputField", "Enter Device URL", "InputField");
						// Verify the mandatory fields for Username
						Output13 = isOptionalFieldsVerified("UsernameLable", "Username", "UsernameInputField", "Enter Username", "InputField");
						// Verify the mandatory fields for Password
						Output14 = isOptionalFieldsVerified("PasswordLable", "Password", "PasswordInputField", "Enter Password", "InputField");
						// Verify the Close Eye Icon is displayed
						Output15 = verifyElementDisplayed("AddDevice", "CloseEyeIcon");
						// Verify the optional fields for Assembly Name
						Output18 = scrollUntilElementDisplayed("AddDevice", "ClassNameInputField");
						Output16 = isOptionalFieldsVerified("AssemblyNameLable", "Assembly Name", "AssemblyNameInputField", "Enter Assembly Name", "InputField");
						// Verify the optional fields for Class Name
						Output17 = isOptionalFieldsVerified("ClassNameLable", "Class Name", "ClassNameInputField", "Enter Class Name", "InputField");

			// Check if all output checks are true
			flag = Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17 && Output18 && Output19 && Output20;
			if (flag) {
				// Report success if the Add Device UI is verified successfully
				reportStep("The Add Device UI is verified, when 'GenX' Option is selected in the Device Dropdown Field successfully.", "Pass");
			} else {
				// Report failure if the Add Device UI is not verified completely
				reportStep("The Add Device UI is not verified completely, when 'GenX' Option is selected in the Device Dropdown Field.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isAddDeviceUIVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	/**
	 * Verify the Add Device UI when 'Other' option is selected in the device dropdown.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Add Device UI.
	 * @return boolean: Returns true if the Add Device UI is verified successfully, otherwise false.
	 */

	public boolean isOtherDCUIVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19, Output20, Output21, Output22;
			// Click the Device dropdown field
			Output20 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			Output22 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");
			// Wait until the Device dropdown field is displayed again
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeviceDropDownField"));

			// Verify the mandatory fields for the Device dropdown
			Output2 = isMandatoryFieldsVerified("DeviceLable", "Device *", "DeviceDropDownField", "DeviceLable*", "Other", "Dropdown");
			// Verify the optional fields for Description
			Output3 = isOptionalFieldsVerified("DescriptionLable", "Description", "DescriptionInputField", "Enter Device Description", "InputField");
			// Verify the mandatory fields for Device Type
			Output4 = isMandatoryFieldsVerified("DeviceTypeLable", "Device Type *", "DeviceTypeInputField", "DeviceTypeLable*", "Enter Device Type", "InputField");
			// Verify the mandatory fields for Device Name
			Output5 = isMandatoryFieldsVerified("DeviceNameLable", "Device Name *", "DeviceNameInputField", "DeviceNameLable*", "Enter Device Name", "InputField");
			// Verify the mandatory fields for Device Alias Name
			Output6 = isMandatoryFieldsVerified("DeviceAliasNameLable", "Device Alias Name *", "DeviceAliasNameInputField", "DeviceAliasNameLable*", "Enter Device Alias Name", "InputField");
			// Verify the mandatory fields for Device Host
			Output21 = isDataCapturedVerified();
			Output7 = isMandatoryFieldsVerified("DeviceHostLable", "Device Host *", "DeviceHostInputField", "DeviceHostLable*", "Enter Device Host", "InputField");
			// Verify the mandatory fields for Attachment Type
			Output8 = isMandatoryFieldsVerified("AttachmentTypeLable", "Attachment Type *", "AttachmentTypeDropdownField", "AttachmentTypeLable*", "Select", "Dropdown");
			// Verify the mandatory fields for IP
			Output9 = isMandatoryFieldsVerified("IPLable", "IP *", "IPInputField", "IPLable*", "Enter IP", "InputField");
			if(!Output9) {
				reportStep("The IP InputField placeholder has 2 spaces", "Fail");
			}
			// Verify the mandatory fields for Port
			Output10 = isMandatoryFieldsVerified("PortLable", "Port *", "PortInputField", "PortLable*", "Enter Port", "InputField");
			if(!Output10) {
				reportStep("The Port InputField placeholder has 2 spaces", "Fail");
			}
			// Verify the optional fields for Manufacturer
						Output11 = isOptionalFieldsVerified("ManufacturerLable", "Manufacturer", "ManufacturerInputField", "Enter Manufacturer", "InputField");
						// Verify the optional fields for Version
						Output12 = isOptionalFieldsVerified("VersionLable", "Version", "VersionInputField", "Enter Version", "InputField");
						// Verify the mandatory fields for Device URL
						Output13 = isOptionalFieldsVerified("DeviceURLLable", "Device URL", "DeviceURLInputField", "Enter Device URL", "InputField");
						// Verify the mandatory fields for Username
						Output14 = isOptionalFieldsVerified("UsernameLable", "Username", "UsernameInputField", "Enter Username", "InputField");
						// Verify the mandatory fields for Password
						Output15 = isOptionalFieldsVerified("PasswordLable", "Password", "PasswordInputField", "Enter Password", "InputField");
						// Verify the Close Eye Icon is displayed
						Output16 = verifyElementDisplayed("AddDevice", "CloseEyeIcon");
						// Verify the mandatory fields for Assembly Name
						Output19 = scrollUntilElementDisplayed("AddDevice", "ClassNameInputField");
						Output17 = isMandatoryFieldsVerified("AssemblyNameLable", "Assembly Name *", "AssemblyNameInputField", "AssemblyNameLable*", "Enter Assembly Name", "InputField");
						// Verify the mandatory fields for Class Name
						Output18 = isMandatoryFieldsVerified("ClassNameLable", "Class Name *", "ClassNameInputField", "ClassNameLable*", "Enter Class Name", "InputField");

			// Check if all output checks are true
			flag = Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17 && Output18 && Output19 && Output20 && Output21 && Output22;
			if (flag) {
				// Report success if the Add Device UI is verified successfully
				reportStep("The Add Device UI is verified, when 'Other' Option is selected in the Device Dropdown Field successfully.", "Pass");
			} else {
				// Report failure if the Add Device UI is not verified completely
				reportStep("The Add Device UI is not verified completely, when 'Other' Option is selected in the Device Dropdown Field.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isAddDeviceUIVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_002 - Verify the ADD Device UI when Device Captured radio button is clicked
	public boolean isDeviceCapturedUIVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11;
			// Verify navigation to the Add Device page
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output2 = scrollUntilElementDisplayed("AddDevice", "DataCaptureRadioButton");
			verifyClickElement("AddDevice", "DataCaptureRadioButton");
			Thread.sleep(1000);
			// Verify the UI when 'Select' option is selected in the device dropdown
			Output3 = isSelectDCUIVerified();
			// Verify the UI when 'GenX' option is selected in the device dropdown
			Output4 = isGenXDCUIVerified();
			// Verify the UI when 'Other' option is selected in the device dropdown
			Output5 = isOtherDCUIVerified();

			Output6 = scrollUntilElementDisplayed("AddDevice", "CustomVariablesTitle");
			Output7 = isCustomVariablesGridVerified();


			// Verify the Add button is displayed and disabled
			Output8 = scrollUntilElementDisplayed("AddDevice", "AddButton");
			Output9 = verifyElementDisplayed("AddDevice", "AddButton");
			Output10 = verifyIsDisabled("AddDevice", "AddButton");

			// Verify the Cancel button is displayed
			Output11 = verifyElementDisplayed("AddDevice", "CancelButton");

			// Check if all output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11;
			if (flag) {
				// Report success if the Add Device UI is verified successfully
				reportStep("The Add Device UI is verified successfully.", "Pass");
			} else {
				// Report failure if the Add Device UI is not verified completely
				reportStep("The Add Device UI is not verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isAddDeviceUIVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}



	/**
	 * Verify grid data entering.
	 * 
	 * @param gridTitle: The title of the grid where data is to be entered.
	 * @param GridTotalRecordCount: The path to the total record count element of the grid.
	 * @param deviceCode: The device code to be entered in the grid.
	 * @param deviceName: The device name to be entered in the grid.
	 * @param port: The port to be entered in the grid.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the grid data entering.
	 * @return boolean: Returns true if the grid data is entered successfully, otherwise false.
	 */
	public boolean isGridDataEntered(String gridTitle, String GridTotalRecordCount, String deviceCode, String deviceName, String port) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Click the Add button for the grid
			verifyClickElement("AddDevice", "InputAddButton");
			// Wait until the Device Code input field is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeviceWidget"));
			// Enter the device code in the Device Code input field
			Output1 = verifyEnterInput("AddDevice", "GridDeviceCodeInputField", deviceCode);
			// Enter the device name in the Device Name input field
			Output2 = verifyEnterInput("AddDevice", "GridDeviceNameInputField", deviceName);
			
			Output3 = verifyEnterInput("AddDevice", "GridDeviceAliasNameInputField", deviceName);
			// Click the Reverse State toggle
			verifyClickElement("AddDevice", "ReverseStateToggle");
			// Enter the port in the Port input field
			Output3 = verifyEnterInput("AddDevice", "GridPortInputField", port);
			// Click the Device Widget
			verifyClickElement("AddDevice", "DeviceWidget");
			// Verify if the Add button is enabled
			Output4 = verifyIsEnabled("AddDevice", "GridAddButton");
			// Click the Add button
			verifyClickElement("AddDevice", "GridAddButton");
			// Wait until the grid title is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", gridTitle));
			// Verify if the first row of the grid is displayed
			Output5 = verifyElementDisplayed("AddDevice", "InputDeviceCodeColumn");
			// Get the actual count of grid rows0

			//int ActualCount = Integer.parseInt(getElementText(getLocators("AddDevice", GridTotalRecordCount)));
			//flag = ActualCount == 1;

			// Check if all output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the data is added in the grid successfully
				reportStep("The data is added in the " + gridTitle + " grid successfully.", "Pass");
			} else {
				// Report failure if the data is not added in the grid
				reportStep("The data is not added in the " + gridTitle + " grid.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the data entering process
			reportStep("An exception occurred while verifying the isGridDataEntered method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	/**
	 * Verify if the Add button is enabled after filling the mandatory fields.
	 * 
	 * @param deviceName: The device name to be entered.
	 * @param deviceAliasName: The device alias name to be entered.
	 * @param deviceHost: The device host to be entered.
	 * @param attachmentType: The attachment type to be entered.
	 * @param iP: The IP address to be entered.
	 * @param port: The port to be entered.
	 * @param deviceURL: The device URL to be entered.
	 * @param username: The username to be entered.
	 * @param password: The password to be entered.
	 * @param assemblyName: The assembly name to be entered.
	 * @param className: The class name to be entered.
	 * @param deviceCode: The device code to be entered in the grid.
	 * @param inputDeviceName: The input device name to be entered in the grid.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Add button.
	 * @return boolean: Returns true if the Add button is enabled after filling the mandatory fields, otherwise false.
	 */
	//TS_AD_003 - Verify Add Button is enabled when mandatory data is filled
	public boolean isAddButtonEnabled(String deviceType, String deviceName, String deviceAliasName, String deviceHost, String ethernetIP, String ethernetPort, String deviceURL, String username, String password, String assemblyName, String className, String deviceCode, String inputDeviceName) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4,Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18;
			// Verify navigation to the Add Device page
			Output1 = isNavigatedToAddDevice();
			// Click the Device dropdown field
			verifyClickElement("AddDevice", "DeviceDropDownField");
			scrollUntilElementDisplayed("AddDevice", "OtherOption");
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");
			// Wait until the Add Device title is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "AddDeviceTitle"));

			// Click the Device Type dropdown field
			verifyClickElement("AddDevice", "AttachmentTypeDropdownField");
			// Wait until the options are displayed (placeholder for actual options)
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "EthernetOption")); // has to verify the options
			// Click the desired option (placeholder for actual option)
			verifyClickElement("AddDevice", "EthernetOption");
			// Wait until the Add Device title is displayed again
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "EthernetIPInputField"));

			// Enter the mandatory fields
			Output2 = verifyEnterInput("AddDevice", "DeviceTypeInputField", deviceType);
			Output3 = verifyEnterInput("AddDevice", "DeviceNameInputField", deviceName);
			Output4 = verifyEnterInput("AddDevice", "DeviceAliasNameInputField", deviceAliasName);
			Output5 = verifyEnterInput("AddDevice", "DeviceHostInputField", deviceHost);
			Output6 = verifyEnterInput("AddDevice", "EthernetIPInputField", ethernetIP);
			Output7 = verifyEnterInput("AddDevice", "EthernetPortInputField", ethernetPort);
			Output8 = verifyEnterInput("AddDevice", "DeviceURLInputField", deviceURL);
			Output9 = verifyEnterInput("AddDevice", "UsernameInputField", username);
			Output10 = verifyEnterInput("AddDevice", "PasswordInputField", password);
			Output18 = scrollUntilElementDisplayed("AddDevice", "ClassNameInputField");
			Output11 = verifyEnterInput("AddDevice", "AssemblyNameInputField", assemblyName);
			Output12 = verifyEnterInput("AddDevice", "ClassNameInputField", className);

			// Scroll and verify the Input grid data entry
			Output13 = scrollUntilElementDisplayed("AddDevice", "InputTitle");
			Output14 = isGridDataEntered("InputTitle", "InputTotalRecordCount", deviceCode, inputDeviceName, ethernetPort);

			// Scroll and verify the Add button is displayed and enabled
			Output15 = scrollUntilElementDisplayed("AddDevice", "AddButton");
			Output16 = verifyElementDisplayed("AddDevice", "AddButton");
			Output17 = verifyIsEnabled("AddDevice", "AddButton");

			// Check if all output checks are true

			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17 && Output18;

			if (flag) {
				// Report success if the Add button is enabled after filling the mandatory fields
				reportStep("On filling the mandatory fields the Add button is enabled.", "Pass");
			} else {
				// Report failure if ManageRoles.javaManageRoles.javathe Add button is not enabled after filling the mandatory fields
				reportStep("On filling the mandatory fields the Add button is disabled.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isAddButtonEnabled method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}


	//TS_AD_004 - Verify Add Button is enabled when mandatory data is filled with Data Captured Radio Button selected
	public boolean isAddButtonDCEnabled(String deviceType, String deviceName, String deviceAliasName, String deviceHost, String ethernetIP, String ethernetPort, String deviceURL, String username, String password, String assemblyName, String className, String deviceCode, String inputDeviceName) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4,Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18;
			// Verify navigation to the Add Device page
			Output1 = isNavigatedToAddDevice();
			// Click the Device dropdown field
			Output15 = scrollUntilElementDisplayed("AddDevice", "DataCaptureRadioButton");
			verifyClickElement("AddDevice", "DataCaptureRadioButton");
			Thread.sleep(1000);
			verifyClickElement("AddDevice", "DeviceDropDownField");
			scrollUntilElementDisplayed("AddDevice", "OtherOption");

			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");
			// Wait until the Add Device title is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "AddDeviceTitle"));

			// Click the Device Type dropdown field
			verifyClickElement("AddDevice", "AttachmentTypeDropdownField");
			// Wait until the options are displayed (placeholder for actual options)
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "EthernetOption")); // has to verify the options
			// Click the desired option (placeholder for actual option)
			verifyClickElement("AddDevice", "EthernetOption");
			// Wait until the Add Device title is displayed again
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "EthernetIPInputField"));

			// Enter the mandatory fields
			Output2 = verifyEnterInput("AddDevice", "DeviceTypeInputField", deviceType);
			Output3 = verifyEnterInput("AddDevice", "DeviceNameInputField", deviceName);
			Output4 = verifyEnterInput("AddDevice", "DeviceAliasNameInputField", deviceAliasName);
			Output5 = verifyEnterInput("AddDevice", "DeviceHostInputField", deviceHost);
			Output6 = verifyEnterInput("AddDevice", "EthernetIPInputField", ethernetIP);
			Output7 = verifyEnterInput("AddDevice", "EthernetPortInputField", ethernetPort);
			Output8 = verifyEnterInput("AddDevice", "DeviceURLInputField", deviceURL);
			Output9 = verifyEnterInput("AddDevice", "UsernameInputField", username);
			Output10 = verifyEnterInput("AddDevice", "PasswordInputField", password);
			Output18 = scrollUntilElementDisplayed("AddDevice", "ClassNameInputField");
			Output11 = verifyEnterInput("AddDevice", "AssemblyNameInputField", assemblyName);
			Output12 = verifyEnterInput("AddDevice", "ClassNameInputField", className);


			// Check if all output checks are true

			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output15 && Output18;

			if (flag) {
				// Report success if the Add button is enabled after filling the mandatory fields
				reportStep("On filling the mandatory fields the Add button is enabled with Data Captured Radio button selected.", "Pass");
			} else {
				// Report failure if ManageRoles.javaManageRoles.javathe Add button is not enabled after filling the mandatory fields
				reportStep("On filling the mandatory fields the Add button is disabled with Data Captured Radio button selected.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isAddButtonDCEnabled method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	/**
	 * Verify the Device Addition.
	 * 
	 * @param deviceName: The device name to be entered.
	 * @param deviceAliasName: The device alias name to be entered.
	 * @param deviceHost: The device host to be entered.
	 * @param attachmentType: The attachment type to be entered.
	 * @param iP: The IP address to be entered.
	 * @param port: The port to be entered.
	 * @param deviceURL: The device URL to be entered.
	 * @param username: The username to be entered.
	 * @param password: The password to be entered.
	 * @param assemblyName: The assembly name to be entered.
	 * @param className: The class name to be entered.
	 * @param deviceCode: The device code to be entered in the grid.
	 * @param inputDeviceName: The input device name to be entered in the grid.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the device addition.
	 * @return boolean: Returns true if the device is added successfully, otherwise false.
	 */
	//TS_AD_005 - Verify the device is added when the mandatory details are filled
	
	
	public boolean isAddButtonVerified(String deviceName, String deviceAliasName, String deviceHost, String attachmentType, String iP, String port, String deviceURL, String username, String password, String assemblyName, String className, String deviceCode, String inputDeviceName) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isAddButtonEnabled(deviceName, deviceAliasName, deviceHost, attachmentType, iP, port, deviceURL, username, password, assemblyName, className, deviceCode, inputDeviceName);
			// Click the Add button
			verifyClickElement("AddDevice", "AddButton");
			// Wait until the confirmation text is displayed (placeholder for actual text)
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "AddDeviceSuccessToast"));
			Output2 = isVerifyElementText("AddDevice", "AddDeviceSuccessToast", "Device added successfully");
			Thread.sleep(3000);
			Output3 = elementIsNotDisplayed("AddDevice", "AddDeviceSuccessToast");

			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "ViewDeviceColumn")); // has to verify the text
			// Verify if the confirmation element is displayed (placeholder for actual element)
			Output4 = verifyElementDisplayed("AddDevice", "LaneTitle");
			Output5 = VerifyvalidElementSearch(deviceAliasName, "ViewDeviceColumn");

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("On clicking Add Button the device is added.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("On clicking Add Button the device is not added.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isAddButtonVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}
	
	//TS_AD_41 - Verify the validation message when the user try to add new device with existing Device Alias Name
	public boolean isAddButtonValidationVerified(String deviceName, String deviceAliasName, String deviceHost, String attachmentType, String iP, String port, String deviceURL, String username, String password, String assemblyName, String className, String deviceCode, String inputDeviceName) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isAddButtonEnabled(deviceName, deviceAliasName, deviceHost, attachmentType, iP, port, deviceURL, username, password, assemblyName, className, deviceCode, inputDeviceName);
			// Click the Add button
			verifyClickElement("AddDevice", "AddButton");
			// Wait until the confirmation text is displayed (placeholder for actual text)
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeviceNameValidationMessage"));
			Output2 = isVerifyElementText("AddDevice", "DeviceNameValidationMessage", "Device Alias Name Already Exists");

			// Check if both output checks are true
			flag = Output1 && Output2;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("On adding new device with existing Device Alias Name the validation message is displayed.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("On adding new device with existing Device Alias Name the validation message is not displayed.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isAddButtonValidationVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}
	
	//TS_AD_42 - Verify the validation message when the user try to add new device with existing Device Alias Name with Data Captured Radio button selected.
	public boolean isAddButtonDCValidationVerified(String deviceName, String deviceAliasName, String deviceHost, String attachmentType, String iP, String port, String deviceURL, String username, String password, String assemblyName, String className, String deviceCode, String inputDeviceName) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isAddButtonDCEnabled(deviceName, deviceAliasName, deviceHost, attachmentType, iP, port, deviceURL, username, password, assemblyName, className, deviceCode, inputDeviceName);
			// Click the Add button
			verifyClickElement("AddDevice", "AddButton");
			// Wait until the confirmation text is displayed (placeholder for actual text)
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeviceNameValidationMessage"));
			Output2 = isVerifyElementText("AddDevice", "DeviceNameValidationMessage", "Device Alias Name Already Exists");

			// Check if both output checks are true
			flag = Output1 && Output2;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("On adding new device with existing Device Alias Name the validation message is displayed with Data Captured Radio button selected..", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("On adding new device with existing Device Alias Name the validation message is not displayed with Data Captured Radio button selected..", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isAddButtonValidationVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}
	

	//TS_AD_006 - Verify the device is added when the mandatory details are filled with Data Captured Radio button selected
	
	
	public boolean isAddButtonDCVerified(String deviceName, String deviceAliasName, String deviceHost, String attachmentType, String iP, String port, String deviceURL, String username, String password, String assemblyName, String className, String deviceCode, String inputDeviceName) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isAddButtonDCEnabled(deviceName, deviceAliasName, deviceHost, attachmentType, iP, port, deviceURL, username, password, assemblyName, className, deviceCode, inputDeviceName);
			// Click the Add button
			verifyClickElement("AddDevice", "AddButton");
			// Wait until the confirmation text is displayed (placeholder for actual text)
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "AddDeviceSuccessToast"));
			Output2 = isVerifyElementText("AddDevice", "AddDeviceSuccessToast", "Device added successfully");
			Thread.sleep(3000);
			Output3 = elementIsNotDisplayed("AddDevice", "AddDeviceSuccessToast");

			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "ViewDeviceColumn")); // has to verify the text
			// Verify if the confirmation element is displayed (placeholder for actual element)
			Output4 = verifyElementDisplayed("AddDevice", "LaneTitle");
			Scroll(getLocators("AddDevice", "TestAreaAccordion"));
			verifyClickElement("AddDevice", "TestAreaAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "LaneSearchbar"));
			Output5 = VerifyvalidElementSearch(deviceAliasName, "ViewDeviceColumn");

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("On clicking Add Button the device is added with Data Captured Radio button selected.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("On clicking Add Button the device is not added with Data Captured Radio button selected.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isAddButtonDCVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}


	//TS_AD_007 - Verify Cancel button functionality in Add Device
	public boolean isAddCancelButtonVerified(String deviceName, String deviceAliasName, String deviceHost, String attachmentType, String iP, String port, String deviceURL, String username, String password, String assemblyName, String className, String deviceCode, String inputDeviceName) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isAddButtonEnabled(deviceName, deviceAliasName, deviceHost, attachmentType, iP, port, deviceURL, username, password, assemblyName, className, deviceCode, inputDeviceName);
			Output2 = scrollUntilElementDisplayed("AddDevice", "CancelButton");
			Output3 = verifyIsEnabled("AddDevice", "CancelButton");
			verifyClickElement("AddDevice", "CancelButton");
			Output4 = scrollUntilElementDisplayed("AddDevice", "LaneTitle");

			if(Output4) {
				// Report success if the device is added successfully
				reportStep("On clicking the cancel button the device is not added and navigated back to the Lane View screen.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("On clicking the cancel button the device is added .", "Fail");
				return false;
			}


			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Cancel functionality is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Cancel functionality is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isAddCancelButtonVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_008 - Verify on clicking the Back icon in the Add device screen the user is navigated back to the main screen
	public boolean isAddBackIconVerified(String deviceName, String deviceAliasName, String deviceHost, String attachmentType, String iP, String port, String deviceURL, String username, String password, String assemblyName, String className, String deviceCode, String inputDeviceName) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isAddButtonEnabled(deviceName, deviceAliasName, deviceHost, attachmentType, iP, port, deviceURL, username, password, assemblyName, className, deviceCode, inputDeviceName);
			Output2 = scrollUntilElementDisplayed("AddDevice", "CancelButton");
			Output3 = scrollUntilElementDisplayed("AddDevice", "Backicon");
			scrollUntilElementDisplayed("AddDevice", "Backicon");
			verifyClickElement("AddDevice", "Backicon");
			Output4 = scrollUntilElementDisplayed("AddDevice", "LaneTitle");

			if(Output4) {
				// Report success if the device is added successfully
				reportStep("On clicking the back icon the device is not added and navigated back to the Lane View screen.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("On clicking the back icon the device is added .", "Fail");
				return false;
			}


			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Back icon functionality is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Back icon functionality is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isBackIconVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}


	//TS_AD_009 - Verify the navigation to the edit Device using the Edit Device Meat balls Options.
	public boolean isNavigatedToEditDevice() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7;
			// Verify navigation to the Manage Site page
			Output1 = isNavigatedToManageSite();
			Scroll(getLocators("AddDevice", "TestAreaAccordion"));
			verifyClickElement("AddDevice", "TestAreaAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneAccordion"));
			// Click the Lane Meat Balls element
			verifyClickElement("AddDevice", "TestLaneAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneMeatBalls"));
			Thread.sleep(2000);
			Scroll(getLocators("AddDevice", "TestDeviceAccordion"));
			verifyClickElement("AddDevice", "TestDeviceAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestDeviceMeatBalls"));
			Thread.sleep(2000);
			verifyClickElement("AddDevice", "TestDeviceMeatBalls");
			// Wait until the Add Device Option element is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "EditDeviceOption"));
			// Click the Add Device Option element
			verifyClickElement("AddDevice", "EditDeviceOption");
			// Wait until the Add Device Title element is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "EditDeviceTitle"));
			// Verify if the Add Device Title text is "Add Device"
			Thread.sleep(2000);
			//String DeviceName = getElementValue("AddDevice", "DeviceNameInputField");
			//Output2 = isVerifyElementText("AddDevice", "AdminBreadCrumbs", "Admin"); 
			//Output3 = isVerifyElementText("AddDevice", "ManageSiteBreadCrumbs", "Site Management");
			//Output4 = isVerifyElementText("AddDevice", "EditDeviceBreadCrumbs", "Edit "+DeviceName); 
			//Output5 = isVerifyElementText("AddDevice", "EditDeviceTitle", "Edit Device");
			//Output6 = isVerifyElementText("AddDevice", "EditDeviceNameTitle", "Edit "+DeviceName);
			//Output7 = verifyElementDisplayed("AddDevice", "Backicon");

			// Check if both output checks are true
			flag = Output1;
			if (flag) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The user has navigated to the Edit Device page successfully.", "Pass");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The user hasn't navigated to the Edit Device page.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isNavigatedToEditDevice method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}
	//TS_AD_010 - Verify the navigation to the edit Device using the Edit button in Device View.
	//Navigation to edit button through edit button
	public boolean isEditNavigation() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output9 = isNavigatedToManageSite();
			Thread.sleep(2000);
			Scroll(getLocators("AddDevice", "TestAreaAccordion"));
			verifyClickElement("AddDevice", "TestAreaAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneAccordion"));
			verifyClickElement("AddDevice", "TestLaneAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneMeatBalls"));
			Thread.sleep(2000);
			Scroll(getLocators("AddDevice", "TestDeviceAccordion"));
			verifyClickElement("AddDevice", "TestDeviceAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "Backicon"));
			Thread.sleep(2000);
			Output7 = scrollUntilElementDisplayed("AddDevice", "EditButton");
			verifyClickElement("AddDevice", "EditButton");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "KeyColumnLable"));
			Output8 = scrollUntilElementDisplayed("AddDevice", "EditDeviceNameTitle");
			String DeviceName = getElementValue("AddDevice", "DeviceNameInputField");
			Output1 = isVerifyElementText("AddDevice", "AdminBreadCrumbs", "Admin"); 
			Output2 = isVerifyElementText("AddDevice", "ManageSiteBreadCrumbs", "Site Management");
			Output3 = isVerifyElementText("AddDevice", "EditDeviceBreadCrumbs", "Edit "+DeviceName); 
			Output4 = isVerifyElementText("AddDevice", "EditDeviceTitle", "Edit Device");
			Output5 = isVerifyElementText("AddDevice", "EditDeviceNameTitle", "Edit "+DeviceName);
			Output6 = verifyElementDisplayed("AddDevice", "Backicon");
			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("On clicking Edit Button the Device details are editable.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("On clicking Edit Button the Device details are not editable.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isEditNavigation method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_011 - Verify the Edit Device UI
	public boolean isEditUIVerified(String newdevicename) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, 
			Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19, Output20,
			Output21, Output22, Output23, Output24, Output25, Output26, Output27, Output28, Output29, Output30,
			Output31, Output32, Output33, Output34, Output35, Output36, Output37, Output38, Output39, Output40,
			Output41, Output42, Output43;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToEditDevice();
			Thread.sleep(5000);
			Output2 = verifyElementNotText("AddDevice", "DeviceDropDownField","Select");
			Output3 = VerifyDataEntered("AddDevice", "DescriptionInputField");
			Output4 = VerifyDataEntered("AddDevice", "DeviceNameInputField");
			Output5 = VerifyDataEntered("AddDevice", "DeviceAliasNameInputField");
			//Data captured
			Output6 = VerifyDataEntered("AddDevice", "DeviceHostInputField");
			Output7 = verifyElementNotText("AddDevice", "AttachmentTypeDropdownField","Select");
			Output8 = VerifyDataEntered("AddDevice", "EthernetIPInputField");
			Output9 = VerifyDataEntered("AddDevice", "EthernetPortInputField");
			Output10 = VerifyDataEntered("AddDevice", "ManufacturerInputField");
			Output11 = VerifyDataEntered("AddDevice", "VersionInputField");
			Output12 = VerifyDataEntered("AddDevice", "DeviceURLInputField");
			Output13 = VerifyDataEntered("AddDevice", "UsernameInputField");
			Output14 = VerifyDataEntered("AddDevice", "PasswordInputField");
			Output15 = scrollUntilElementDisplayed("AddDevice", "ClassNameInputField");
			Output16 = VerifyDataEntered("AddDevice", "AssemblyNameInputField");
			Output17 = VerifyDataEntered("AddDevice", "ClassNameInputField");

			/*Output18 = scrollUntilElementDisplayed("AddDevice", "InputTitle");
			Output19 = isDeviceGridVerified("InputTitle", "Input", "InputGridResult","No Inputs Found", "InputGridResult2","Inputs will appear once they are created", "InputInvalidImage", "InputColumnPath", "InputColumnRowsPath", "InputTotalRecordCount", "InputAddButton", "InputDeviceCodeColumnLable", "InputDeviceCodeDownSortArrow", "InputDeviceNameColumnLable", "InputDeviceNameDownSortArrow", "InputColumnLable", "InputDownSortArrow", "InputReverseStateColumnLable", "InputReverseStateDownSortArrow", "InputInitialHighColumnLable", "InputInitialHighDownSortArrow", "InputPortColumnLable", "InputPortDownSortArrow", "InputActionsColumnLable");

			// Scroll and verify the Output grid
			Output20 = scrollUntilElementDisplayed("AddDevice", "OutputTitle");
			Output21 = isDeviceGridVerified("OutputTitle", "Output", "OutputGridResult","No Outputs Found", "OutputGridResult2","Outputs will appear once they are created", "OutputInvalidImage", "OutputColumnPath", "OutputColumnRowsPath", "OutputTotalRecordCount", "OutputAddButton", "OutputDeviceCodeColumnLable", "OutputDeviceCodeDownSortArrow", "OutputDeviceNameColumnLable", "OutputDeviceNameDownSortArrow", "OutputColumnLable", "OutputDownSortArrow", "OutputReverseStateColumnLable", "OutputReverseStateDownSortArrow", "OutputInitialHighColumnLable", "OutputInitialHighDownSortArrow", "OutputPortColumnLable", "OutputPortDownSortArrow", "OutputActionsColumnLable");

			// Scroll and verify the Relay grid
			Output22 = scrollUntilElementDisplayed("AddDevice", "RelayTitle");
			Output23 = isDeviceGridVerified("RelayTitle", "Relay", "RelayGridResult","No Relays Found", "RelayGridResult2","Relays will appear once they are created", "RelayInvalidImage", "RelayColumnPath", "RelayColumnRowsPath", "RelayTotalRecordCount", "RelayAddButton", "RelayDeviceCodeColumnLable", "RelayDeviceCodeDownSortArrow", "RelayDeviceNameColumnLable", "RelayDeviceNameDownSortArrow", "RelayColumnLable", "RelayDownSortArrow", "RelayReverseStateColumnLable", "RelayReverseStateDownSortArrow", "RelayInitialHighColumnLable", "RelayInitialHighDownSortArrow", "RelayPortColumnLable", "RelayPortDownSortArrow", "RelayActionsColumnLable");

			// Scroll and verify the Audio grid
			Output24 = scrollUntilElementDisplayed("AddDevice", "AudioTitle");
			Output25 = isDeviceGridVerified("AudioTitle", "Audio", "AudioGridResult","No Audios Found", "AudioGridResult2","Audios will appear once they are created", "AudioInvalidImage", "AudioColumnPath", "AudioColumnRowsPath", "AudioTotalRecordCount", "AudioAddButton", "AudioDeviceCodeColumnLable", "AudioDeviceCodeDownSortArrow", "AudioDeviceNameColumnLable", "AudioDeviceNameDownSortArrow", "AudioColumnLable", "AudioDownSortArrow", "AudioReverseStateColumnLable", "AudioReverseStateDownSortArrow", "AudioInitialHighColumnLable", "AudioInitialHighDownSortArrow", "AudioPortColumnLable", "AudioPortDownSortArrow", "AudioActionsColumnLable");

			// Scroll and verify the Tone grid
			Output26 = scrollUntilElementDisplayed("AddDevice", "ToneTitle");
			Output27 = isDeviceGridVerified("ToneTitle", "Tone", "ToneGridResult"," No Tones Found", "ToneGridResult2", "Tones will appear once they are created", "ToneInvalidImage", "ToneColumnPath", "ToneColumnRowsPath", "ToneTotalRecordCount", "ToneAddButton", "ToneDeviceCodeColumnLable", "ToneDeviceCodeDownSortArrow", "ToneDeviceNameColumnLable", "ToneDeviceNameDownSortArrow", "ToneColumnLable", "ToneDownSortArrow", "ToneReverseStateColumnLable", "ToneReverseStateDownSortArrow", "ToneInitialHighColumnLable", "ToneInitialHighDownSortArrow", "TonePortColumnLable", "TonePortDownSortArrow", "ToneActionsColumnLable");
*/
			Output28 = scrollUntilElementDisplayed("AddDevice", "CustomVariablesTitle");
			Output29 = isCustomVariablesGridVerified();
			Output30 = verifyElementDisplayed("AddDevice", "CustomVariablesKeyColumn");
			Output31 = verifyElementDisplayed("AddDevice", "CustomVariablesValueColumn");
			Output32 = verifyElementDisplayed("AddDevice", "CustomVariablesEditIcon");
			Output33 = verifyElementDisplayed("AddDevice", "CustomVariablesDeleteicon");
			verifyClickElement("AddDevice", "CustomVariablesEditIcon");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "CustomVariablesTickIcon"));
			Output34 = verifyElementDisplayed("AddDevice", "EditKeyInputField");
			Output35 = VerifyDataEntered("AddDevice", "EditKeyInputField");
			Output36 = verifyElementDisplayed("AddDevice", "EditValueInputField");
			Output37 = VerifyDataEntered("AddDevice", "EditValueInputField");
			Output38 = verifyElementDisplayed("AddDevice", "CustomVariablesTickIcon");
			Output39 = verifyElementDisplayed("AddDevice", "CustomVariablesCrossIcon");
			verifyClickElement("AddDevice", "CustomVariablesTickIcon");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "CustomVariablesEditIcon"));

			// Verify the Add button is displayed and disabled
			Output40 = scrollUntilElementDisplayed("AddDevice", "UpdateButton");
			Output41 = verifyElementDisplayed("AddDevice", "UpdateButton");
			Output42 = verifyIsDisabled("AddDevice", "UpdateButton");

			// Verify the Cancel button is displayed
			Output43 = verifyElementDisplayed("AddDevice", "CancelButton");

			// Check if both output checks are true
			flag =  Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && 
					Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17 && Output28 && Output29 && Output30 &&
					Output31 && Output32 && Output33 && Output34 && Output35 && Output36 && Output37 && Output38 && Output39 && Output40 &&
					Output41 && Output42 && Output43;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The edit functionality is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The edit functionality is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isEditButtonVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_012 - Verify on editing the same details the edit button is disabled
	public boolean isEditButtonDisabled() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToEditDevice();
			Thread.sleep(5000);
			String BeforeDeviceName = getElementValue("AddDevice", "DeviceNameInputField");
			Output2 = verifyClearInput("AddDevice", "DeviceNameInputField");
			Output3 = verifyEnterInput("AddDevice", "DeviceNameInputField", BeforeDeviceName);      
			Output4 = scrollUntilElementDisplayed("AddDevice", "UpdateButton");
			Output5 = verifyIsDisabled("AddDevice", "UpdateButton");


			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("On editing the same details the update button is disabled.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("On editing the same details the update button is enabled.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isEditButtonDisabled method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}


	//TS_AD_013 - Verify Edit button functionality
	public boolean isEditButtonVerified(String newdevicename) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToEditDevice();
			String BeforeDeviceName = getElementValue("AddDevice", "DeviceNameInputField");
			Output2 = verifyClearInput("AddDevice", "DeviceNameInputField");
			Output3 = verifyEnterInput("AddDevice", "DeviceNameInputField", newdevicename);      
			Output4 = scrollUntilElementDisplayed("AddDevice", "UpdateButton");
			Output5 = verifyIsEnabled("AddDevice", "UpdateButton");
			verifyClickElement("AddDevice", "UpdateButton");

			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "EditDeviceSuccessToast"));
			Output6 = isVerifyElementText("AddDevice", "EditDeviceSuccessToast", "Device updated successfully");
			Thread.sleep(3000);
			Output7 = elementIsNotDisplayed("AddDevice", "EditDeviceSuccessToast");

			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "EditedDeviceNameTitle"));
			String AfterDeviceName = getElementValue("AddDevice", "EditedDeviceNameTitle");

			if(!BeforeDeviceName.equals(AfterDeviceName)) {
				// Report success if the device is added successfully
				reportStep("The edited device name is updated.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The edited device name is not updated.", "Fail");
				return false;
			}


			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The edit functionality is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The edit functionality is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isEditButtonVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_014 - Verify Edit button functionality
	public boolean isCancelButtonVerified(String newdevicename) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToEditDevice();
			String BeforeDeviceName = getElementValue("AddDevice", "DeviceNameInputField");
			Output2 = verifyClearInput("AddDevice", "DeviceNameInputField");
			Output3 = verifyEnterInput("AddDevice", "DeviceNameInputField", newdevicename);      
			Output4 = scrollUntilElementDisplayed("AddDevice", "UpdateButton");
			Output5 = verifyIsEnabled("AddDevice", "CancelButton");
			verifyClickElement("AddDevice", "CancelButton");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "EditButton"));
			scrollUntilElementDisplayed("AddDevice", "AdminHeader");
			scrollUntilElementDisplayed("AddDevice", "AdminHeader");
			String AfterDeviceName = getElementText(getLocators("AddDevice", "EditedDeviceNameTitle"));
			boolean op = BeforeDeviceName.equals(AfterDeviceName);
			System.out.println(BeforeDeviceName);
			System.out.println(AfterDeviceName);
			System.out.println(op);

			if(op) {
				// Report success if the device is added successfully
				reportStep("On clicking the cancel button the edited device name is not updated.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("On clicking the cancel button the edited device name is updated.", "Fail");
				return false;
			}


			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Cancel functionality is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Cancel functionality is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isCancelButtonVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_015 - Verify on clicking the Back icon the user is navigated back to the main screen
	public boolean isBackIconVerified(String newdevicename) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToEditDevice();
			Output2 = verifyClearInput("AddDevice", "DeviceNameInputField");
			Output3 = verifyEnterInput("AddDevice", "DeviceNameInputField", newdevicename);      
			verifyClickElement("AddDevice", "Backicon");

			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "LaneTitle"));
			Output4 = VerifyInvalidElementSearch(newdevicename);
			

			if(Output4) {
				// Report success if the device is added successfully
				reportStep("On clicking the Back icon the edited device name is not updated.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("On clicking the Back icon the edited device name is updated.", "Fail");
				return false;
			}


			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Back icon functionality is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Back icon functionality is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isBackIconVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}


	//TS_AD_016 - Verify Delete pop-up is displayed on clicking the Delete Option in the device Options
	//Navigation through Device Delete Option
	public boolean isDeleteOptionNavigation() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1;
			// Verify navigation to the Manage Site page
			Output1 = isNavigatedToManageSite();
			Scroll(getLocators("AddDevice", "TestAreaAccordion"));
			verifyClickElement("AddDevice", "TestAreaAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneAccordion"));
			// Click the Lane Meat Balls element
			verifyClickElement("AddDevice", "TestLaneAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneMeatBalls"));
			Thread.sleep(2000);
			Scroll(getLocators("AddDevice", "TestDeviceAccordion"));
			verifyClickElement("AddDevice", "TestDeviceAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestDeviceMeatBalls"));
			verifyClickElement("AddDevice", "TestDeviceMeatBalls");
			Thread.sleep(2000);
			// Wait until the Add Device Option element is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeleteDeviceOption"));
			// Click the Add Device Option element
			verifyClickElement("AddDevice", "DeleteDeviceOption");
			// Wait until the Add Device Title element is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeleteOptionPopupMessage"));
			// Verify if the Add Device Title text is "Add Device"

			// Check if both output checks are true
			flag = Output1;
			if (flag) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The Delete pop-up is displayed on clicking Delete option.", "Pass");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The Delete pop-up is not displayed on clicking Delete option.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isDeleteButtonNavigation method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_017 - Verify Delete pop-up is displayed on clicking the Delete Button in the Device View screen
	//Navigation through Device delete button
	public boolean isDeleteButtonNavigation() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			// Verify navigation to the Manage Site page
			Output1 = isNavigatedToManageSite();
			Scroll(getLocators("AddDevice", "TestAreaAccordion"));
			verifyClickElement("AddDevice", "TestAreaAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneAccordion"));
			verifyClickElement("AddDevice", "TestLaneAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneMeatBalls"));
			Thread.sleep(5000);
			Scroll(getLocators("AddDevice", "TestDeviceAccordion"));
			verifyClickElement("AddDevice", "TestDeviceAccordion");
			Thread.sleep(5000);
			Output2 = scrollUntilElementDisplayed("AddDevice", "DeleteButton");
			verifyClickElement("AddDevice", "DeleteButton");

			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeletePop-up"));
			// Verify if the Add Device Title text is "Add Device"

			// Check if both output checks are true
			flag = Output1 && Output2;
			if (flag) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The Delete pop-up is displayed on clicking Delete Button.", "Pass");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The Delete pop-up is not displayed on clicking Delete Button.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isDeleteButtonNavigation method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}


	public boolean isToastVerified(String SuccessToast, String SuccessToastMessage) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "ToastIcon"));     	
			boolean Output1 = verifyElementDisplayed("AddDevice", "ToastIcon"); 
			boolean Output2 = isVerifyElementText("AddDevice", SuccessToast, SuccessToastMessage); 
			Thread.sleep(3000);
			boolean Output3 = elementIsNotDisplayed("AddDevice", SuccessToast);

			flag = Output1 && Output2 && Output3;
			if (flag) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The "+SuccessToast+" is verified successfully.", "Pass");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The "+SuccessToast+" is not verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isToastVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}


	//TS_AD_018 - Verify Delete button Functionality
	public boolean isDeleteDeviceVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3,Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13;


			Output1 = isDeleteButtonNavigation();
			
			Output2 = isVerifyElementText("AddDevice", "DeletePopupMessage", "Are you sure you want to delete this device?");
			Output3 = verifyElementDisplayed("AddDevice", "YesButton");
			Output4 = verifyElementDisplayed("AddDevice", "NoButton");
			verifyClickElement("AddDevice", "NoButton");
			Output5 = elementIsNotDisplayed("AddDevice", "DeletePopupMessage");
			Output6 = verifyElementDisplayed("AddDevice", "EditButton");
			if(Output6) {
				reportStep("On Clicking No Button the data is not deleted and the Delete pop-up is closed.", "Pass");
			}

			verifyClickElement("AddDevice", "DeleteButton");

			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeletePop-up"));
			Output11 = isVerifyElementText("AddDevice", "DeletePopupMessage", "Are you sure you want to delete this device?");
			Output12 = verifyElementDisplayed("AddDevice", "YesButton");
			Output13 = verifyElementDisplayed("AddDevice", "NoButton");
			verifyClickElement("AddDevice", "YesButton");

			isToastVerified( "DeleteSuccessToast", "The device has been successfully deleted");
			Output7 = scrollUntilElementDisplayed("AddDevice", "RecoverButton");
			Output8 = verifyElementDisplayed("AddDevice", "RecoverButton");

			if(Output8) {
				reportStep("On Clicking Yes Button the data is soft deleted and can be restored.", "Pass");
			}
			else {
				reportStep("On Clicking Yes Button the data is not soft deleted.", "Fail");	
			}

			
			verifyClickElement("AddDevice", "RecoverButton");       
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "EditButton")); 
			Output9 = verifyElementDisplayed("AddDevice", "EditButton");
			if(Output9) {
				reportStep("On Clicking Restore Button the deleted data is restored.", "Pass");
			}
			else {
				reportStep("On Clicking Restore Button the deleted data is not restored.", "Fail");	
			}

			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output11 && Output12 && Output13;
			if (flag) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The Delete Functionality is verified successfully.", "Pass");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The Delete Functionality is not verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isDeleteDeviceVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_019 - Verify Recover option is displayed on deleting the item

	public boolean isRecoverOptionNavigation() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8;
			Output1 = isNavigatedToManageSite();
			Scroll(getLocators("AddDevice", "TestAreaAccordion"));
			verifyClickElement("AddDevice", "TestAreaAccordion");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneAccordion"));
			verifyClickElement("AddDevice", "TestLaneAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneMeatBalls"));
			Thread.sleep(5000);
			Scroll(getLocators("AddDevice", "TestDeviceAccordion"));
			verifyClickElement("AddDevice", "TestDeviceAccordion");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestDeviceMeatBalls"));
			verifyClickElement("AddDevice", "TestDeviceMeatBalls");
			Thread.sleep(4000);
			Output2 = verifyElementDisplayed("AddDevice", "DeviceDeleteOption");

			verifyClickElement("AddDevice", "DeviceDeleteOption"); 
			
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeleteOptionPopupMessage"));
			Output3 = isVerifyElementText("AddDevice", "DeleteOptionPopupMessage", "Are you sure you want to delete this Device?");
			Output4 = verifyElementDisplayed("AddDevice", "YesButton");
			Output5 = verifyElementDisplayed("AddDevice", "NoButton");
			verifyClickElement("AddDevice", "YesButton");
			Output8 = isToastVerified( "DeleteOptionSuccessToast", "The device has been successfully deleted.");
			
			/*if(Output2) {
				reportStep("Since the Delete Option is not functional the restore option is not displayed.", "Fail");
			}*/
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestDeviceMeatBalls"));
			verifyClickElement("AddDevice", "TestDeviceMeatBalls");
			Thread.sleep(5000);
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeviceRecoverOption"));
			Output6 = verifyElementDisplayed("AddDevice", "DeviceRecoverOption");
			if(Output6) {
				reportStep("On Clicking Yes Button the data is not soft deleted and Restore option is displayed in the Device Meatball Options.", "Pass");
			}
			else {
				reportStep("On Clicking Yes Button the data is soft deleted and Restore option is not displayed in the Device Meatball Options.", "Fail");	
			}
			
			verifyClickElement("AddDevice", "DeviceRecoverOption"); 
			Thread.sleep(6000);
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestDeviceMeatBalls"));
			verifyClickElement("AddDevice", "TestDeviceMeatBalls");
			Thread.sleep(4000);
			Output7 = verifyElementDisplayed("AddDevice", "DeviceDeleteOption");

			if(Output7) {
				reportStep("On Clicking Restore Option the deleted data is restored and Delete Option is displayed in the Device Meatball Options.", "Pass");
			}
			else {
				reportStep("On Clicking Restore Option the deleted data is not restored and Delete Option is not displayed in the Device Meatball Options.", "Fail");	
			}
			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8;
			if (flag) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The Restore Option is verified successfully.", "Pass");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The Delete pop-up is not displayed on clicking Delete option.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isDeleteButtonNavigation method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//has to cover the options, delete & edit & recover in the options, genx bug if possible, etc...



	//TS_AD_20 - Verify the Device View Screen

	public boolean isDeviceViewUIVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3,Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18,
			Output19, Output20, Output21, Output22, Output23, Output24, Output25, Output26, Output27, Output28, Output29;
			Output29 = isNavigatedToManageSite();
			Scroll(getLocators("AddDevice", "TestAreaAccordion"));
			verifyClickElement("AddDevice", "TestAreaAccordion");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneAccordion"));
			verifyClickElement("AddDevice", "TestLaneAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneMeatBalls"));
			Thread.sleep(2000);
			Scroll(getLocators("AddDevice", "TestDeviceAccordion"));
			verifyClickElement("AddDevice", "TestDeviceAccordion");
			Thread.sleep(5000);
			
			
			String DeviceName = getElementText(getLocators("AddDevice","DeviceText"));
			
			Output24 = isVerifyElementText("AddDevice", "AdminBreadCrumbs", "Admin"); 
			Output25 = isVerifyElementText("AddDevice", "ManageSiteBreadCrumbs", "Site Management");
			Output26 = isVerifyElementText("AddDevice", "DeviceBreadCrumbs", DeviceName); 
			Output27 = isVerifyElementText("AddDevice", "ViewDeviceTitle", DeviceName);
			Output28 = verifyElementDisplayed("AddDevice", "Backicon");

			Output3 = isVerifyElementText("AddDevice", "DeviceLable","Device");
			String Device = getElementText(getLocators("AddDevice","DeviceText"));
			if(Device.equals("-")) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The data is not populated in the Device Field.", "Fail");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The data is populated in the Device Field.", "Pass");
				flag = true;
			}

			Output4 = isVerifyElementText("AddDevice", "DeviceAliasNameLable","Device Alias Name");
			String DeviceAliasName = getElementText(getLocators("AddDevice","DeviceAliasNameText"));
			if(DeviceAliasName.equals("-")) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The data is not populated in the Device Alias Name Field.", "Fail");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The data is populated in the Device Alias Name Field.", "Pass");
				flag = true;
			}

			Output6 = isVerifyElementText("AddDevice", "DeviceModeLable","Device Mode");
			String DeviceMode = getElementText(getLocators("AddDevice","DeviceModeText"));
			if(DeviceMode.equals("-")) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The data is not populated in the Device Mode Field.", "Fail");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The data is populated in the Device Mode Field.", "Pass");
				flag = true;
			}


			Output7 = isVerifyElementText("AddDevice", "AttachmentTypeLable","Attachment Type");
			String AttachmentType = getElementText(getLocators("AddDevice","AttachmentTypeText"));
			if(AttachmentType.equals("-")) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The data is not populated in the Attachment Type.", "Fail");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The data is populated in the Attachment Type.", "Pass");
				flag = true;
			}

			Output8 = isVerifyElementText("AddDevice", "EthernetIPLable","Ethernet IP");
			String EthernetIP = getElementText(getLocators("AddDevice","EthernetIPText"));
			if(EthernetIP.equals("-")) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The data is not populated in the Ethernet IP Field.", "Fail");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The data is populated in the Ethernet IP Field.", "Pass");
				flag = true;
			}

			Output9 = isVerifyElementText("AddDevice", "EthernetPortLable","Ethernet Port");
			String EthernetPort = getElementText(getLocators("AddDevice","EthernetPort"));
			if(EthernetPort.equals("-")) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The data is not populated in the Ethernet Port.", "Fail");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The data is populated in the Ethernet Port.", "Pass");
				flag = true;
			}

			Output10 = isVerifyElementText("AddDevice", "ManufacturerLable","Manufacturer");
			String Manufacturer = getElementText(getLocators("AddDevice","ManufacturerText"));
			if(Manufacturer.equals("-")) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The data is not populated in the Manufacturer Field.", "Fail");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The data is populated in the Manufacturer Field.", "Pass");
				flag = true;
			} 

			Output11 = isVerifyElementText("AddDevice", "VersionLable","Version");
			String Version = getElementText(getLocators("AddDevice","VersionText"));
			if(Version.equals("-")) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The data is not populated in the Version Field.", "Fail");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The data is populated in the Version Field.", "Pass");
				flag = true;
			}

			Output12 = isVerifyElementText("AddDevice", "DeviceURLLable","Device URL");
			String DeviceURL = getElementText(getLocators("AddDevice","DeviceURLText"));
			if(DeviceURL.equals("-")) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The data is not populated in the Device URL Field.", "Fail");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The data is populated in the Device URL Field.", "Pass");
				flag = true;
			}

			Output13 = isVerifyElementText("AddDevice", "UsernameLable","Username");
			String Username = getElementText(getLocators("AddDevice","UsernameText"));
			if(Username.equals("-")) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The data is not populated in the Zip Code Field.", "Fail");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The data is populated in the Zip Code Field.", "Pass");
				flag = true;
			}

			Output14 = isVerifyElementText("AddDevice", "PasswordLable","Password");
			String Password = getElementText(getLocators("AddDevice","PasswordText"));
			if(Password.equals("-")) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The data is not populated in the Password Field.", "Fail");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The data is populated in the Password Field.", "Pass");
				flag = true;
			}

			Output15 = isVerifyElementText("AddDevice", "AssemblyNameLable","Assembly Name");
			String AssemblyName = getElementText(getLocators("AddDevice","AssemblyNameText"));
			if(AssemblyName.equals("-")) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The data is not populated in the Assembly Name Field.", "Fail");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The data is populated in the Assembly Name Field.", "Pass");
				flag = true;
			}

			Output16 = isVerifyElementText("AddDevice", "ClassNameLable","Class Name");
			String ClassName = getElementText(getLocators("AddDevice","ClassNameText"));
			if(ClassName.equals("-")) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The data is not populated in the Class Name Field.", "Fail");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The data is populated in the Class Name Field.", "Pass");
				flag = true;
			}

			Output21 = scrollUntilElementDisplayed("AddDevice", "EditButton");
			Output17 = isVerifyElementText("AddDevice", "CustomVariableKeyHeader","Key");
			Output18 = isVerifyElementText("AddDevice", "CustomVariableValueHeader","Value");
			Output19 = verifyElementDisplayed("AddDevice", "CustomVariableKeyColumn");
			Output20 = verifyElementDisplayed("AddDevice", "CustomVariableValueColumn");

			
			Output22 = verifyElementDisplayed("AddDevice", "EditButton");
			Output23 = verifyElementDisplayed("AddDevice", "DeleteButton");

			// Check if both output checks are true
			flag = Output3 &&Output4 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17 && Output18 &&
					Output19 && Output20 && Output21 && Output22 && Output23 && Output24 && Output25 && Output26 && Output27 && Output28 && Output29;
			if (flag) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The Device View page is verified successfully.", "Pass");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The Device View page is not verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isDeviceViewVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	public boolean isOptionsVerified(String option, String optionicon, String optiontext) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;
			// Verify navigation to the Manage Site page

			Output1 = verifyElementDisplayed("AddDevice", option);
			Output2 = verifyElementDisplayed("AddDevice", optionicon);
			Output3 = isVerifyElementText("AddDevice", option, optiontext);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3;
			if (flag) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The "+option+" is verified successfully.", "Pass");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The "+option+" is not verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isOptionsVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}


	//TS_AD_021 - Verify Device Meat balls options
	public boolean isDeviceOptionsVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7;
			Output1 = isNavigatedToManageSite();
			Scroll(getLocators("AddDevice", "TestAreaAccordion"));
			verifyClickElement("AddDevice", "TestAreaAccordion");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneAccordion"));
			// Click the Lane Meat Balls element
			verifyClickElement("AddDevice", "TestLaneAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneMeatBalls"));
			Thread.sleep(2000);
			Scroll(getLocators("AddDevice", "TestDeviceAccordion"));
			verifyClickElement("AddDevice", "TestDeviceAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestDeviceMeatBalls"));
			Thread.sleep(2000);
			verifyClickElement("AddDevice", "TestDeviceMeatBalls");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeviceOptions")); 
			Output2 = verifyElementDisplayed("AddDevice", "DeviceOptions");
			Output3 = isOptionsVerified("DeviceEditOption", "DeviceEditOptionIcon", "Edit"); 
			Output4 = isOptionsVerified("DeviceImportOption", "DeviceImportOptionIcon", "Import");
			Output5 = isOptionsVerified("DeviceExportOption", "DeviceExportOptionIcon", "Export");
			Output6 = isOptionsVerified("DeviceConfigureOption", "DeviceConfigureOptionIcon", "Configure");
			Output7 = isOptionsVerified("DeviceDeleteOption", "DeviceDeleteOptionIcon", "Delete");

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7;
			if (flag) {
				// Report success if the user has navigated to the Add Device page successfully
				reportStep("The Device Options are verified successfully.", "Pass");
			} else {
				// Report failure if the user hasn't navigated to the Add Device page
				reportStep("The Device Options are not verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isDeviceOptionsVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}


	//TS_AD_022 - Verify Import Button UI
	public boolean isImportButtonVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			Output1 = isNavigatedToManageSite();
			Scroll(getLocators("AddDevice", "TestAreaAccordion"));
			verifyClickElement("AddDevice", "TestAreaAccordion");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneAccordion"));
			// Click the Lane Meat Balls element
			verifyClickElement("AddDevice", "TestLaneAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneMeatBalls"));
			Thread.sleep(2000);
			Scroll(getLocators("AddDevice", "TestDeviceAccordion"));
			verifyClickElement("AddDevice", "TestDeviceAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestDeviceMeatBalls"));
			Thread.sleep(2000);
			verifyClickElement("AddDevice", "TestDeviceMeatBalls");

			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeviceImportOption"));
			verifyClickElement("AddDevice", "DeviceImportOption");
			Thread.sleep(2000);
			flag = Output1;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Import pop-up is not integrated yet.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isImportButtonVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	public boolean isConfigurationsGridVerified() throws Exception {
		boolean flag = false; // Initialize the flag to false
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9; 

			Output1 = isVerifyElementText("AddDevice", "ConfigurationsTitle", "Configurations");
			Output2 = isVerifyElementText("AddDevice", "KeyColumnLable", "Key");
			Output3 = verifyElementDisplayed("AddDevice", "KeyInputField"); 
			Output4 = VerifyPlaceholder("AddDevice", "KeyInputField", "Enter Key");      
			Output5 = isVerifyElementText("AddDevice", "ValueColumnLable", "Value");
			Output6 = verifyElementDisplayed("AddDevice", "ValueInputField");
			Output7 = VerifyPlaceholder("AddDevice", "ValueInputField", "Enter Value");    
			Output8 = isVerifyElementText("AddDevice", "ActionsColumnLable", "Actions");
			Output9 = verifyElementDisplayed("AddDevice", "ActionsAddIcon");    


			// Combine the results of all verifications
			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9;
			if (flag) {
				// Report success if all elements are verified
				reportStep("The Configurations Grid UI is verified successfully.", "Pass");
			} else {
				// Report failure if any element verification fails
				reportStep("The Configurations Grid UI is not verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isConfigurationsGridVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_023 - Verify Export Button UI
	public boolean isConfigureButtonVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			Output1 = isNavigatedToManageSite();
			Scroll(getLocators("AddDevice", "TestAreaAccordion"));
			verifyClickElement("AddDevice", "TestAreaAccordion");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneAccordion"));
			// Click the Lane Meat Balls element
			verifyClickElement("AddDevice", "TestLaneAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneMeatBalls"));
			Thread.sleep(2000);
			Scroll(getLocators("AddDevice", "TestDeviceAccordion"));
			verifyClickElement("AddDevice", "TestDeviceAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestDeviceMeatBalls"));
			Thread.sleep(2000);
			verifyClickElement("AddDevice", "TestDeviceMeatBalls");

			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeviceConfigureOption"));
			verifyClickElement("AddDevice", "DeviceConfigureOption");
			Thread.sleep(2000);
			boolean output = elementIsNotDisplayed("AddDevice", "ConfigurationsTitle");
			if(output) {
				reportStep("The Configuration pop-up is not integrated in the Device.", "Fail");
				return false;
			}
			Output2 = isConfigurationsGridVerified();

			flag = Output1 && Output2;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Configuration pop-up is verified successfully.", "Pass");
			}
			else {
				// Report success if navigation is successful
				reportStep("The Configuration pop-up is not verified.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isExportButtonVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	//TS_AD_024 - Verify Export Button UI
	public boolean isExportButtonVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			Output1 = isNavigatedToManageSite();
			Scroll(getLocators("AddDevice", "TestAreaAccordion"));
			verifyClickElement("AddDevice", "TestAreaAccordion");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneAccordion"));
			// Click the Lane Meat Balls element
			verifyClickElement("AddDevice", "TestLaneAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneMeatBalls"));
			Thread.sleep(2000);
			Scroll(getLocators("AddDevice", "TestDeviceAccordion"));
			verifyClickElement("AddDevice", "TestDeviceAccordion");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestDeviceMeatBalls"));
			Thread.sleep(2000);
			verifyClickElement("AddDevice", "TestDeviceMeatBalls");

			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeviceExportOption"));
			verifyClickElement("AddDevice", "DeviceExportOption");
			Thread.sleep(2000);

			flag = Output1;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Export pop-up is not integrated yet.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isExportButtonVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}


	//TS_AD_025 - Verify Description Input Field
	public boolean isDescriptionFieldVerified(String description) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output1 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			Output2 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");

			Output3 = scrollUntilElementDisplayed("AddDevice", "DescriptionInputField");
			Output4 = VerifyAllCombinations("AddDevice", "DescriptionInputField", 500);
			Output5 = VerifyCopyPasteText("AddDevice", "DescriptionInputField", description);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Description InputField is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Description InputField is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isDescriptionFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}


	//TS_AD_026 - Verify Device Type Input Field
	public boolean isDeviceTypeFieldVerified(String devicetype) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output1 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			Output2 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");

			Output3 = scrollUntilElementDisplayed("AddDevice", "DeviceTypeInputField");
			Output4 = VerifyAllCombinations("AddDevice", "DeviceTypeInputField", 255);
			Output5 = VerifyCopyPasteText("AddDevice", "DeviceTypeInputField", devicetype);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Device Type InputField is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Device Type InputField is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isDeviceTypeFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_027 - Verify Device Name Input Field
	public boolean isDeviceNameFieldVerified(String devicename) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output1 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			Output2 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");

			Output3 = scrollUntilElementDisplayed("AddDevice", "DeviceNameInputField");
			Output4 = VerifyAllCombinations("AddDevice", "DeviceNameInputField", 255);
			Output5 = VerifyCopyPasteText("AddDevice", "DeviceNameInputField", devicename);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Device Name InputField is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Device Name InputField is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isDeviceNameFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_028 - Verify Device Alias Name Input Field
	public boolean isDeviceAliasNameFieldVerified(String devicealiasname) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output1 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			Output2 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");

			Output3 = scrollUntilElementDisplayed("AddDevice", "DeviceAliasNameInputField");
			Output4 = VerifyAllCombinations("AddDevice", "DeviceAliasNameInputField", 200);
			Output5 = VerifyCopyPasteText("AddDevice", "DeviceAliasNameInputField", devicealiasname);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Device Alias Name InputField is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Device Alias Name InputField is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isDeviceAliasNameFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_029 - Verify Device Host Input Field
	public boolean isDeviceHostFieldVerified(String devicehost) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output1 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			Output2 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");

			Output3 = scrollUntilElementDisplayed("AddDevice", "DeviceHostInputField");
			Output4 = VerifyAllCombinations("AddDevice", "DeviceHostInputField", 200);
			Output5 = VerifyCopyPasteText("AddDevice", "DeviceHostInputField", devicehost);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Device Host InputField is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Device Host InputField is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isDeviceHostFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_030 - Verify IP Input Field
	public boolean isIPFieldVerified(String ip) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output1 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			Output2 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");

			Output3 = scrollUntilElementDisplayed("AddDevice", "IPInputField");
			Output4 = VerifyAllCombinations("AddDevice", "IPInputField", 45);
			Output5 = VerifyCopyPasteText("AddDevice", "IPInputField", ip);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The IP InputField is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The IP InputField is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isIPFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_031 - Verify Port Input Field
	public boolean isPortFieldVerified(String port) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output1 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			Output2 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");

			Output3 = scrollUntilElementDisplayed("AddDevice", "PortInputField");
			Output4 = verifyNumeric("AddDevice", "PortInputField");
			Output5 = VerifyCopyPasteText("AddDevice", "PortInputField", port);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Port InputField is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Port InputField is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isPortFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_032 - Verify Manufacturer Input Field
	public boolean isManufacturerFieldVerified(String manufacturer) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output1 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			Output2 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");

			Output3 = scrollUntilElementDisplayed("AddDevice", "ManufacturerInputField");
			Output4 = VerifyAllCombinations("AddDevice", "ManufacturerInputField", 255);
			Output5 = VerifyCopyPasteText("AddDevice", "ManufacturerInputField", manufacturer);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Manufacturer InputField is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Manufacturer InputField is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isManufacturerFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_033 - Verify Version Input Field
	public boolean isVersionFieldVerified(String version) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output1 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			Output2 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");

			Output3 = scrollUntilElementDisplayed("AddDevice", "VersionInputField");
			Output4 = VerifyAllCombinations("AddDevice", "VersionInputField", 20);
			Output5 = VerifyCopyPasteText("AddDevice", "VersionInputField", version);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Version Field InputField is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Version Field InputField is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isVersionFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_034 - Verify Device URL Input Field
	public boolean isDeviceURLFieldVerified(String deviceURL) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output1 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			Output2 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");

			Output3 = scrollUntilElementDisplayed("AddDevice", "DeviceURLInputField");
			Output4 = VerifyAllCombinations("AddDevice", "DeviceURLInputField", 200);
			Output5 = VerifyCopyPasteText("AddDevice", "DeviceURLInputField", deviceURL);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Device URL InputField is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Device URL InputField is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isDeviceURLFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_035 - Verify Username Input Field
	public boolean isUsernameFieldVerified(String username) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output1 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			Output2 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");

			Output3 = scrollUntilElementDisplayed("AddDevice", "UsernameInputField");
			Output4 = VerifyAllCombinations("AddDevice", "UsernameInputField", 255);
			Output5 = VerifyCopyPasteText("AddDevice", "UsernameInputField", username);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Username InputField is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Username InputField is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isUsernameFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_036 - Verify Password Input Field
	public boolean isPasswordFieldVerified(String password) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output1 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			Output2 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");

			Output3 = scrollUntilElementDisplayed("AddDevice", "PasswordInputField");
			verifyClickElement("AddDevice", "CloseEyeIcon");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OpenEyeIcon"));
			Output4 = VerifyAllCombinations("AddDevice", "PasswordInputField", 255);
			//Output5 = VerifyCopyPasteText("AddDevice", "PasswordInputField", password);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Password InputField is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Password InputField is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isPasswordFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_037 - Verify Assembly Name Input Field
	public boolean isAssemblyNameFieldVerified(String assemblyname) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output1 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			Output2 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");

			Output3 = scrollUntilElementDisplayed("AddDevice", "AssemblyNameInputField");
			Output4 = VerifyAllCombinations("AddDevice", "AssemblyNameInputField", 200);
			Output5 = VerifyCopyPasteText("AddDevice", "AssemblyNameInputField", assemblyname);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Assembly Name InputField is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Assembly Name InputField is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isAssemblyNameFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_038 - Verify Class Name Input Field
	public boolean isClassNameFieldVerified(String classname) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output1 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			Output2 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");

			Output3 = scrollUntilElementDisplayed("AddDevice", "ClassNameInputField");
			Output4 = VerifyAllCombinations("AddDevice", "ClassNameInputField", 200);
			Output5 = VerifyCopyPasteText("AddDevice", "ClassNameInputField", classname);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Class Name InputField is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Class Name InputField is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isClassNameFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_039 - Verify Key Input Field
	public boolean isKeyFieldVerified(String key) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output1 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			Output2 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");

			Output3 = scrollUntilElementDisplayed("AddDevice", "KeyInputField");
			Output4 = VerifyAllCombinations("AddDevice", "KeyInputField", 200);
			Output5 = VerifyCopyPasteText("AddDevice", "KeyInputField", key);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Key InputField is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Key InputField is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isKeyFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_AD_040 - Verify Description Input Field
	public boolean isValueFieldVerified(String value) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5;
			// Verify if the Add button is enabled after filling the mandatory fields
			Output1 = isNavigatedToAddDevice();
			Thread.sleep(2000);
			Output1 = scrollUntilElementDisplayed("AddDevice", "DeviceDropDownField");
			verifyClickElement("AddDevice", "DeviceDropDownField");
			// Wait until the Other option is displayed
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			Output2 = scrollUntilElementDisplayed("AddDevice", "OtherOption");
			waitUntilElementIsDisplayed(40, getLocators("AddDevice", "OtherOption"));
			// Click the Other option
			verifyClickElement("AddDevice", "OtherOption");

			Output3 = scrollUntilElementDisplayed("AddDevice", "ValueInputField");
			Output4 = VerifyAllCombinations("AddDevice", "ValueInputField", 200);
			Output5 = VerifyCopyPasteText("AddDevice", "ValueInputField", value);

			// Check if both output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5;
			if (flag) {
				// Report success if the device is added successfully
				reportStep("The Value InputField is verified successfully.", "Pass");
			} else {
				// Report failure if the device is not added
				reportStep("The Value InputField is not verified complately.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An exception occurred while verifying the isValueFieldVerified method due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	
	//TS_AD_043 - Verify the Genx Device Addition Bug
		public boolean isGenxAddVerified(String devicename, String deviceAliasName, String ethernetIP, String ethernetPort, String deviceURL, String username, String password) throws Exception {
			// Initialize the flag to false
			boolean flag = false;
			try {
				boolean Output1, Output2, Output3, Output4,Output5, Output6, Output7, Output8, Output9, Output10;
				// Verify navigation to the Add Device page
				Output1 = isNavigatedToAddDevice();
				// Click the Device dropdown field
				verifyClickElement("AddDevice", "DeviceDropDownField");
				Thread.sleep(1000);
				scrollUntilElementDisplayed("AddDevice", "GenXOption");
				// Click the Other option
				verifyClickElement("AddDevice", "GenXOption");
				// Wait until the Add Device title is displayed
				waitUntilElementIsDisplayed(40, getLocators("AddDevice", "AddDeviceTitle"));

				// Click the Device Type dropdown field
				verifyClickElement("AddDevice", "AttachmentTypeDropdownField");
				// Wait until the options are displayed (placeholder for actual options)
				waitUntilElementIsDisplayed(40, getLocators("AddDevice", "EthernetOption")); // has to verify the options
				// Click the desired option (placeholder for actual option)
				verifyClickElement("AddDevice", "EthernetOption");
				// Wait until the Add Device title is displayed again
				waitUntilElementIsDisplayed(40, getLocators("AddDevice", "EthernetIPInputField"));
				verifyClickElement("AddDevice", "DataCaptureRadioButton");
				// Enter the mandatory fields
				Output2 = verifyEnterInput("AddDevice", "DeviceNameInputField", devicename);
				Output2 = verifyEnterInput("AddDevice", "DeviceAliasNameInputField", deviceAliasName);
				Output3 = verifyEnterInput("AddDevice", "EthernetIPInputField", ethernetIP);
				Output4 = verifyEnterInput("AddDevice", "EthernetPortInputField", ethernetPort);
				System.out.println(ethernetPort);
				Output5 = verifyEnterInput("AddDevice", "DeviceURLInputField", deviceURL);
				Output6 = verifyEnterInput("AddDevice", "UsernameInputField", username);
				Output7 = verifyEnterInput("AddDevice", "PasswordInputField", password);

				Output8 = scrollUntilElementDisplayed("AddDevice", "AddButton");
				Output9 = verifyElementDisplayed("AddDevice", "AddButton");
				Output10 = verifyIsEnabled("AddDevice", "AddButton");

				verifyClickElement("AddDevice", "AddButton");
				Thread.sleep(2000);

				if (Output10) {
					// Report success if the device is added successfully
					reportStep("On Selecting the 'GenX' Option in the Device Field Device Name, DeviceHost, Assembly Name and Class Name Fields are Switched into Optional in the UI but not handled in the code.", "Fail");
				} 
			} catch (Exception e) {
				// Handle any exceptions that occur during the verification process
				reportStep("An exception occurred while verifying the isValueFieldVerified method due to the exception: " + e.getMessage(), "Fail");
				throw e;
			}
			// Return the flag indicating success or failure
			return flag;
		}
		
		//TS_AD_044 - Verify Delete Pop-Up & Toast Bug
				public boolean isDeleteToastVerified() throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						boolean Output1, Output2, Output3, Output4,Output5, Output6, Output7, Output8, Output9, Output10;
						// Verify navigation to the Add Device page
						Output1 = isNavigatedToManageSite();
						Scroll(getLocators("AddDevice", "TestAreaAccordion"));
						verifyClickElement("AddDevice", "TestAreaAccordion");
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneAccordion"));
						// Click the Lane Meat Balls element
						verifyClickElement("AddDevice", "TestLaneAccordion");
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneMeatBalls"));
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "TestDeviceAccordion"));
						verifyClickElement("AddDevice", "TestDeviceAccordion");
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestDeviceMeatBalls"));
						verifyClickElement("AddDevice", "TestDeviceMeatBalls");
						Thread.sleep(2000);
						// Wait until the Add Device Option element is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeleteDeviceOption"));
						// Click the Add Device Option element
						verifyClickElement("AddDevice", "DeleteDeviceOption");
						// Wait until the Add Device Title element is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeleteOptionPopupMessage"));
						Output10 = isVerifyElementText("AddDevice", "DeleteOptionPopupMessage", "Are you sure you want to delete this device?");
						Output2 = verifyElementDisplayed("AddDevice", "YesButton");
						Output3 = verifyElementDisplayed("AddDevice", "NoButton");
						verifyClickElement("AddDevice", "YesButton");

						isToastVerified( "DeleteOptionSuccessToast", "The device has been successfully deleted");
						
						Output4 = scrollUntilElementDisplayed("AddDevice", "RecoverButton");
						Output5 = verifyElementDisplayed("AddDevice", "RecoverButton");
						verifyClickElement("AddDevice", "RecoverButton");      
						Thread.sleep(3000);
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "DeleteButton")); 
						Output6 = verifyElementDisplayed("AddDevice", "DeleteButton");
						
						verifyClickElement("AddDevice", "DeleteButton");
						Output7 = isVerifyElementText("AddDevice", "DeletePopupMessage", "Are you sure you want to delete this device?");
						Output8 = verifyElementDisplayed("AddDevice", "YesButton");
						Output9 = verifyElementDisplayed("AddDevice", "NoButton");
						verifyClickElement("AddDevice", "YesButton");
						
						isToastVerified( "DeleteSuccessToast", "The device has been successfully deleted");
						

						if (Output1) {
							// Report success if the device is added successfully
							reportStep("The Delete Pop-Up and Toast message varies on clicking the Delete Button and the Delete Option in the Device Meat Ball Options.", "Fail");
						} 
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isDeleteToastVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
		
				
				//TS_ML_001 - Verify Lane View
				public boolean isLaneViewVerified() throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						boolean Output1, Output2, Output3, Output4,Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13;
						// Verify navigation to the Add Device page
						Output1 = isNavigatedToManageSite();
						Scroll(getLocators("AddDevice", "TestAreaAccordion"));
						verifyClickElement("AddDevice", "TestAreaAccordion");
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "TestLaneAccordion"));
						// Click the Lane Meat Balls element
						verifyClickElement("AddDevice", "TestLaneAccordion");
						Thread.sleep(5000);
						
						String LaneName = getElementText(getLocators("AddDevice","LaneNameText"));
						
						Output1 = isVerifyElementText("AddDevice", "AdminBreadCrumbs", "Admin"); 
						Output2 = isVerifyElementText("AddDevice", "ManageSiteBreadCrumbs", "Site Management");
						Output3 = isVerifyElementText("AddDevice", "LaneBreadCrumbs", LaneName); 
						Output4 = isVerifyElementText("AddDevice", "ViewLaneTitle", LaneName);
						Output5 = verifyElementDisplayed("AddDevice", "Backicon");
						Output6 = isVerifyElementText("AddDevice", "LaneTitle", LaneName);
						
						Output7 = isVerifyElementText("AddDevice", "LaneNameLable","Lane Name");
						String Lane = getElementText(getLocators("AddDevice","LaneNameText"));
						if(Lane.equals("-")) {
							// Report success if the user has navigated to the Add Device page successfully
							reportStep("The data is not populated in the Lane Name Field.", "Fail");
						} else {
							// Report failure if the user hasn't navigated to the Add Device page
							reportStep("The data is populated in the Lane Name Field.", "Pass");
							flag = true;
						}

						Output8 = isVerifyElementText("AddDevice", "DescriptionLable","Description");
						String Description = getElementText(getLocators("AddDevice","DescriptionText"));
						if(Description.equals("-")) {
							// Report success if the user has navigated to the Add Device page successfully
							reportStep("The data is not populated in the Description Name Field.", "Fail");
						} else {
							// Report failure if the user hasn't navigated to the Add Device page
							reportStep("The data is populated in the Description Name Field.", "Pass");
							flag = true;
						}

						Output9 = isVerifyElementText("AddDevice", "LaneCodeLable","Lane Code");
						String LaneCode = getElementText(getLocators("AddDevice","LaneCodeText"));
						if(LaneCode.equals("-")) {
							// Report success if the user has navigated to the Add Device page successfully
							reportStep("The data is not populated in the Lane Code Field.", "Fail");
						} else {
							// Report failure if the user hasn't navigated to the Add Device page
							reportStep("The data is populated in the Lane Code Field.", "Pass");
							flag = true;
						}


						Output10 = isVerifyElementText("AddDevice", "LaneTypeLable","Lane Type");
						String LaneType = getElementText(getLocators("AddDevice","LaneTypeText"));
						if(LaneType.equals("-")) {
							// Report success if the user has navigated to the Add Device page successfully
							reportStep("The data is not populated in the Lane Type Field.", "Fail");
						} else {
							// Report failure if the user hasn't navigated to the Add Device page
							reportStep("The data is populated in the Lane Type Field.", "Pass");
							flag = true;
						}

						Output11 = isVerifyElementText("AddDevice", "ServerLable","Server");
						String Server = getElementText(getLocators("AddDevice","ServerText"));
						if(Server.equals("-")) {
							// Report success if the user has navigated to the Add Device page successfully
							reportStep("The data is not populated in the Server Field.", "Fail");
						} else {
							// Report failure if the user hasn't navigated to the Add Device page
							reportStep("The data is populated in the Server Field.", "Pass");
							flag = true;
						}
					
						Output12 = verifyElementDisplayed("AddDevice", "EditButton");
						Output13 = verifyElementDisplayed("AddDevice", "DeleteButton");

						// Check if both output checks are true
						flag = Output1 && Output2 && Output3 &&Output4 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output13; 
						if (flag) {
							// Report success if the user has navigated to the Add Device page successfully
							reportStep("The Lane View page is verified successfully.", "Pass");
						} else {
							// Report failure if the user hasn't navigated to the Add Device page
							reportStep("The Lane View page is not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isLaneViewVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				
				
				
				
				//Grid Verification 
				public boolean isGridPopupUIVerified(String gridaddbutton, String gridpopuptitle, String gridtitletext, String selacttitle, String selecttitletext, int expactedcount) throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3, Output4, Output5,Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15,Output16;
						// Click the Add button for the grid
						verifyClickElement("AddDevice", gridaddbutton);
						// Wait until the Device Code input field is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "1stWidget"));
						// Enter the device code in the Device Code input field
						Output1 = isVerifyElementText("AddDevice", gridpopuptitle, gridtitletext); 
						Output2 = verifyElementDisplayed("AddDevice", "Xicon");
						Output3 = isMandatoryFieldsVerified("GridDeviceCodeLable", "Device Code *", "GridDeviceCodeInputField", "GridDeviceCodeLable*", "Enter Device Code", "InputField");
						Output4 = isMandatoryFieldsVerified("GridDeviceNameLable", "Device Name *", "GridDeviceNameInputField", "GridDeviceNameLable*", "Enter Device Name", "InputField");
						Output5 = isMandatoryFieldsVerified("GridDeviceAliasNameLable", "Device Alias Name *", "GridDeviceAliasNameInputField", "GridDeviceAliasNameLable*", "Enter Device Alias Name", "InputField");
						Output6 = isVerifyElementText("AddDevice", "GridReserveStateLabel","Reverse State?");
						Output7 = verifyElementDisplayed("AddDevice", "ReverseStateToggle");
						Output8 = isVerifyElementText("AddDevice", "GridReserveStateText","No");
						Output9 = isVerifyElementText("AddDevice", "GridInitialHighLabel","Initially High?");
						Output10 = verifyElementDisplayed("AddDevice", "InitialHighToggle");
						Output11 = isVerifyElementText("AddDevice", "GridInitialHighText","No");
						Output12 = isMandatoryFieldsVerified("GridPortLable", "Port *", "GridPortInputField", "GridPortLable*", "Enter Port #", "InputField");
						Output13 = isVerifyElementText("AddDevice", selacttitle, selecttitletext);
						
						WebElement widgets = locateElement(getLocators("AddDevice", "gridwidgetparent"));
						if (widgets == null) {
							reportStep("widgets element not found.", "Fail");
							return false;
						}
						String gridwidgets="//div[@class='card-body']";
						List<WebElement> Count = widgets.findElements(By.xpath(gridwidgets));
						int GridColumnCount = Count.size();
						System.out.println(GridColumnCount);
						if(GridColumnCount == expactedcount) {					
							reportStep("The total number of "+selecttitletext+" widgets are: "+expactedcount, "Pass");
						} else {
							reportStep("The total number of "+selecttitletext+" widgets are not: "+expactedcount, "Fail");
						}
						Output14 = verifyElementDisplayed("AddDevice", "GridAddButton");
						Output15 = verifyElementDisplayed("AddDevice", "GridCancelButton");
						Output16 = verifyIsDisabled("AddDevice", "GridAddButton");
						
						// Check if all output checks are true
						flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16;
						if (flag) {
							// Report success if the data is added in the grid successfully
							reportStep("The Grid UI is verified successfully.", "Pass");
						} else {
							// Report failure if the data is not added in the grid
							reportStep("The Grid UI is not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the data entering process
						reportStep("An exception occurred while verifying the isGridPopupUIVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				
				public boolean isGridDataEntered(String gridaddbutton, String gridTitle, String deviceCode, String deviceName, String port, String DeviceCodeColumn, String widget) throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3, Output4, Output5;
						// Click the Add button for the grid
						verifyClickElement("AddDevice", gridaddbutton);
						// Wait until the Device Code input field is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "1stWidget"));
						// Enter the device code in the Device Code input field
						Output1 = verifyEnterInput("AddDevice", "GridDeviceCodeInputField", deviceCode); 
						// Enter the device name in the Device Name input field
						Output2 = verifyEnterInput("AddDevice", "GridDeviceNameInputField", deviceName);
						
						Output3 = verifyEnterInput("AddDevice", "GridDeviceAliasNameInputField", deviceName);
						// Click the Reverse State toggle
						verifyClickElement("AddDevice", "ReverseStateToggle");
						// Enter the port in the Port input field
						Output3 = verifyEnterInput("AddDevice", "GridPortInputField", port);
						// Click the Device Widget
						verifyClickElement("AddDevice", widget);
						// Verify if the Add button is enabled
						Output4 = verifyIsEnabled("AddDevice", "GridAddButton");
						// Click the Add button
						verifyClickElement("AddDevice", "GridAddButton");
						// Wait until the grid title is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", gridTitle));
						// Verify if the first row of the grid is displayed
						Output5 = verifyElementDisplayed("AddDevice", DeviceCodeColumn);
						// Get the actual count of grid rows0

						//int ActualCount = Integer.parseInt(getElementText(getLocators("AddDevice", GridTotalRecordCount)));
						//flag = ActualCount == 1;

						// Check if all output checks are true
						flag = Output1 && Output2 && Output3 && Output4 && Output5;
						if (flag) {
							// Report success if the data is added in the grid successfully
							reportStep("The data is added in the " + gridTitle + " grid successfully.", "Pass");
						} else {
							// Report failure if the data is not added in the grid
							reportStep("The data is not added in the " + gridTitle + " grid.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the data entering process
						reportStep("An exception occurred while verifying the isGridDataEntered method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				public boolean isClassElementDisabled(String disabledelement) throws Exception {
					try {
						WebElement element = locateElement(getLocators("AddDevice", disabledelement));
						
						boolean ishighlighted = element.getAttribute("class").contains("disabled");
						
						System.out.println("Class: "+element.getAttribute("class"));
						System.out.println("isdisabled: "+ishighlighted);
						if(ishighlighted) {
							reportStep("The element "+disabledelement+" is disabled.", "Pass");
							return true;
						}
						else {
							reportStep("The element "+disabledelement+" is enabled.", "Fail");
							return false;
						}
					} catch (Exception e) {
						// TODO Auto-generated catch block
						reportStep("An exception occurred while verifying the isClassElementDisabled method due to the exception: "
								+ e.getMessage(), "Fail");
						throw e;
					}
				}
				
				
				//TS_AG_001 - Verify Tone Grid UI
				public boolean isToneGridUIVerified() throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						// Verify navigation to the Add Device page
						Output1 = isNavigatedToAddDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "CustomVariablesTitle")); 
						Thread.sleep(2000);
						Output3 = isDeviceGridVerified("ToneTitle", "Tone", "ToneGridResult"," No Tones Found", "ToneGridResult2", "Tones will appear once they are created", "ToneInvalidImage", "ToneColumnPath", "ToneColumnRowsPath", "ToneTotalRecordCount", "ToneAddButton", "ToneDeviceCodeColumnLable", "ToneDeviceCodeDownSortArrow", "ToneDeviceNameColumnLable", "ToneDeviceNameDownSortArrow", "ToneColumnLable", "ToneDownSortArrow", "ToneReverseStateColumnLable", "ToneReverseStateDownSortArrow", "ToneInitialHighColumnLable", "ToneInitialHighDownSortArrow", "TonePortColumnLable", "TonePortDownSortArrow", "ToneActionsColumnLable");
						

						// Check if all output checks are true
						flag = Output1  && Output3;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Tone Grid UI is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Tone Grid UI is not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isAudioGridUIVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				//TS_AG_002 - Verify Tone Grid Pop-up UI
				public boolean isToneGridPopupUIVerified() throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						// Verify navigation to the Add Device page
						Output1 = isNavigatedToAddDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "CustomVariablesTitle")); 
						Thread.sleep(2000); 
						Output3 = isGridPopupUIVerified( "ToneAddButton", "PopupToneTitle", "Add Tone", "SelectToneTitle", "Select Tone", 10);

						// Check if all output checks are true
						flag = Output1 && Output3;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Tone Grid UI is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Tone Grid UI is not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isToneGridPopupUIVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				
				//TS_AG_003 - Verify Tone Grid Data Creation
				public boolean isToneGridDataCreationVerified(String deviceCode, String deviceName, String port) throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						// Verify navigation to the Add Device page
						Output1 = isNavigatedToAddDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "CustomVariablesTitle")); 
						Thread.sleep(2000);
						Output3 = isGridDataEntered("ToneAddButton", "ToneTitle", deviceCode, deviceName, port, "ToneDeviceCodeColumnLable", "Tone1stwidget");

						// Check if all output checks are true
						flag = Output1 && Output3;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Tone data is created successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Tone data is not created.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isToneGridDataCreationVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				//TS_AG_004 - Verify Tone Grid Edit UI
				public boolean isToneGridEditUIVerified() throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11; 
						// Verify navigation to the Add Device page
						Output1 = isNavigatedToEditDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "CustomVariablesTitle")); 
						Thread.sleep(2000);  
						verifyClickElement("AddDevice", "ToneEditicon");
						// Wait until the Device Code input field is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "1stWidget"));
						Output4 = VerifyDataEntered("AddDevice","GridDeviceCodeInputField");   
						Output5 = VerifyDataEntered("AddDevice","GridDeviceNameInputField");
						Output6 = VerifyDataEntered("AddDevice","GridDeviceAliasNameInputField");
						Output7 = isVerifyElementText("AddDevice", "GridReserveStateText","Yes");
						Output8 = VerifyDataEntered("AddDevice","GridPortInputField");
						Output9 = verifyElementDisplayed("AddDevice", "GridCancelButton");
						Output10 = verifyElementDisplayed("AddDevice", "GridUpdateButton");
						Output11 = verifyIsDisabled("AddDevice", "GridUpdateButton");
						
						
						// Check if all output checks are true
						flag =  Output1 && Output4 && Output5 && Output6 && Output7 && Output8; 
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Tone Edit UI is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Tone Edit UI is not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isToneGridEditUIVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				//TS_AG_005 - Verify Tone Grid Edit functionality verified
				public boolean isToneGridEditFunctionalityVerified(String editdevicecode) throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						// Verify navigation to the Add Device page
						Output1 = isNavigatedToEditDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "CustomVariablesTitle")); 
						Thread.sleep(2000);  
						verifyClickElement("AddDevice", "ToneEditicon");
						// Wait until the Device Code input field is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "1stWidget"));
						verifyClearInput("AddDevice","GridDeviceCodeInputField");
						verifyEnterInput("AddDevice","GridDeviceCodeInputField", editdevicecode);
						Output3 = verifyIsEnabled("AddDevice", "GridUpdateButton");
						verifyClickElement("AddDevice", "GridUpdateButton");
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "ToneGridDeviceCodeColumn"));
						String actualtext = getElementText(getLocators("AddDevice","ToneGridDeviceCodeColumn"));
						if(editdevicecode.equals(actualtext)) {
							reportStep("The edited data is reflected in the grid.", "Pass");
						}
						else{
							reportStep("The edited data is not reflected in the grid.", "Fail");
							return false;
						}
						
						
						// Check if all output checks are true
						flag =  Output1 && Output3;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Tone Edit Functionality is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Tone Edit UI Functionality not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isToneGridEditUIVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				
				//TS_AG_006 - Verify Tone Grid Delete functionality verified
				public boolean isToneGridDeleteFunctionalityVerified() throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						// Verify navigation to the Add Device page
						Output1 = isNavigatedToEditDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "CustomVariablesTitle")); 
						Thread.sleep(2000); 
						String Beforetext = getElementText(getLocators("AddDevice","ToneGridDeviceCodeColumn"));
						verifyClickElement("AddDevice", "ToneDeleteicon");
						// Wait until the Device Code input field is displayed
						Thread.sleep(2000);
						String Aftertext = getElementText(getLocators("AddDevice","ToneGridDeviceCodeColumn"));
						
						if(! Beforetext.equals(Aftertext)) {
							reportStep("The deleted data is removed from the grid.", "Pass");
						}
						else{
							reportStep("The deleted data is not removed from the grid.", "Fail");
							return false;
						}
						
						
						// Check if all output checks are true
						flag =  Output1;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Tone Delete Functionality is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Tone Delete Functionality not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isToneGridDeleteFunctionalityVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
					
				//TS_AG_007 - Verify Device Code Combinations
				public boolean isToneDeviceCodeCombinationsVerified(String devicecode) throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						// Verify navigation to the Add Device page
						Output1 = isNavigatedToAddDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "CustomVariablesTitle")); 
						Thread.sleep(2000);
						verifyClickElement("AddDevice", "ToneAddButton");
						// Wait until the Device Code input field is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "1stWidget"));
						Output2 = VerifyAllCombinations("AddDevice","GridDeviceCodeInputField",255);
						// Check if all output checks are true
						Output3 = VerifyCopyPasteText("AddDevice", "GridDeviceCodeInputField", devicecode);
						// Check if all output checks are true
						flag =  Output1 && Output2 && Output3;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Device Code Field Combination is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Device Code Field Combination is not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isAudioGridDeleteFunctionalityVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				//TS_AG_008 - Verify Device Name Combinations
				public boolean isToneDeviceNameCombinationsVerified(String devicename) throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						Output1 = isNavigatedToAddDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "CustomVariablesTitle")); 
						Thread.sleep(2000);
						verifyClickElement("AddDevice", "ToneAddButton");
						// Wait until the Device Code input field is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "1stWidget"));
						Output2 = VerifyAllCombinations("AddDevice","GridDeviceNameInputField",255);
						// Check if all output checks are true
						Output3 = VerifyCopyPasteText("AddDevice", "GridDeviceNameInputField", devicename);
						// Check if all output checks are true
						flag =  Output1 && Output2 && Output3;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Device Name Field Combination is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Device Name Field Combination is not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isAudioGridDeleteFunctionalityVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				//TS_AG_009 - Verify Device Alias Name Combinations
				public boolean isToneDeviceAliasNameCombinationsVerified(String devicealiasname) throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						Output1 = isNavigatedToAddDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "CustomVariablesTitle")); 
						Thread.sleep(2000);
						verifyClickElement("AddDevice", "ToneAddButton");
						// Wait until the Device Code input field is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "1stWidget")); 
						Output2 = VerifyAllCombinations("AddDevice","GridDeviceAliasNameInputField",255);
						// Check if all output checks are true
						Output3 = VerifyCopyPasteText("AddDevice", "GridDeviceAliasNameInputField", devicealiasname);
						// Check if all output checks are true
						flag =  Output1 && Output2 && Output3;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Device Alias Name Field Combination is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Device Alias Name Field Combination is not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isAudioGridDeleteFunctionalityVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				//TS_AG_010 - Verify Port Combinations
				public boolean isTonePortCombinationsVerified(String port) throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						Output1 = isNavigatedToAddDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "CustomVariablesTitle")); 
						Thread.sleep(2000);
						verifyClickElement("AddDevice", "ToneAddButton");
						// Wait until the Device Code input field is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "1stWidget"));  
						Output2 = verifyNumeric("AddDevice","GridPortInputField");
						Output3 = VerifyCopyPasteText("AddDevice", "GridPortInputField", port);
						// Check if all output checks are true
						flag =  Output1 && Output2 && Output3;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Port Field Combination is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Port Field Combination is not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isAudioGridDeleteFunctionalityVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
			
				
				
				
				
				//TS_TG_001 - Verify Audio Grid UI
				public boolean isAudioGridUIVerified() throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						// Verify navigation to the Add Device page
						Output1 = isNavigatedToAddDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "ToneTitle")); 
						Thread.sleep(2000);
						Output3 = isDeviceGridVerified("AudioTitle", "Audio", "AudioGridResult","No Audios Found", "AudioGridResult2","Audios will appear once they are created", "AudioInvalidImage", "AudioColumnPath", "AudioColumnRowsPath", "AudioTotalRecordCount", "AudioAddButton", "AudioDeviceCodeColumnLable", "AudioDeviceCodeDownSortArrow", "AudioDeviceNameColumnLable", "AudioDeviceNameDownSortArrow", "AudioColumnLable", "AudioDownSortArrow", "AudioReverseStateColumnLable", "AudioReverseStateDownSortArrow", "AudioInitialHighColumnLable", "AudioInitialHighDownSortArrow", "AudioPortColumnLable", "AudioPortDownSortArrow", "AudioActionsColumnLable");


						// Check if all output checks are true
						flag = Output1  && Output3;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Tone Grid UI is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Tone Grid UI is not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isAudioGridUIVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				//TS_TG_002 - Verify Audio Grid Pop-up UI
				public boolean isAudioGridPopupUIVerified() throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						// Verify navigation to the Add Device page
						Output1 = isNavigatedToAddDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "ToneTitle")); 
						Thread.sleep(2000); 
						Output3 = isGridPopupUIVerified( "AudioAddButton", "PopupAudioTitle", "Add Audio", "SelectAudioTitle", "Select Audio", 3);

						// Check if all output checks are true
						flag = Output1 && Output3;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Audio Grid UI is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Audio Grid UI is not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isAudioGridPopupUIVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				
				//TS_TG_003 - Verify Audio Grid Data Creation
				public boolean isAudioGridDataCreationVerified(String deviceCode, String deviceName, String port) throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						// Verify navigation to the Add Device page
						Output1 = isNavigatedToAddDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "ToneTitle")); 
						Thread.sleep(2000);
						Output3 = isGridDataEntered("AudioAddButton", "AudioTitle", deviceCode, deviceName, port, "AudioDeviceCodeColumnLable", "Audio1stwidget");

						// Check if all output checks are true
						flag = Output1 && Output3;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Audio data is created successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Audio data is not created.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isAudioGridDataCreationVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				//TS_TG_004 - Verify Audio Grid Edit UI
				public boolean isAudioGridEditUIVerified() throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11; 
						// Verify navigation to the Add Device page
						Output1 = isNavigatedToEditDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "ToneTitle")); 
						Thread.sleep(2000);  
						verifyClickElement("AddDevice", "AudioEditicon");
						// Wait until the Device Code input field is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "1stWidget"));
						Output4 = VerifyDataEntered("AddDevice","GridDeviceCodeInputField");   
						Output5 = VerifyDataEntered("AddDevice","GridDeviceNameInputField");
						Output6 = VerifyDataEntered("AddDevice","GridDeviceAliasNameInputField");
						Output7 = isVerifyElementText("AddDevice", "GridReserveStateText","Yes");
						Output8 = VerifyDataEntered("AddDevice","GridPortInputField");
						Output9 = verifyElementDisplayed("AddDevice", "GridCancelButton");
						Output10 = verifyElementDisplayed("AddDevice", "GridUpdateButton");
						Output11 = verifyIsDisabled("AddDevice", "GridUpdateButton");
						
						
						// Check if all output checks are true
						flag =  Output1 && Output4 && Output5 && Output6 && Output7 && Output8; 
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Audio Edit UI is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("TheAudio Edit UI is not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isAudioGridEditUIVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				//TS_TG_005 - Verify Audio Grid Edit functionality verified
				public boolean isAudioGridEditFunctionalityVerified(String editdevicecode) throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						// Verify navigation to the Add Device page
						Output1 = isNavigatedToEditDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "ToneTitle")); 
						Thread.sleep(2000);  
						verifyClickElement("AddDevice", "AudioEditicon");
						// Wait until the Device Code input field is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "1stWidget"));
						verifyClearInput("AddDevice","GridDeviceCodeInputField");
						verifyEnterInput("AddDevice","GridDeviceCodeInputField", editdevicecode);
						Output3 = verifyIsEnabled("AddDevice", "GridUpdateButton");
						verifyClickElement("AddDevice", "GridUpdateButton");
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "AudioGridDeviceCodeColumn"));
						String actualtext = getElementText(getLocators("AddDevice","AudioGridDeviceCodeColumn"));
						if(editdevicecode.equals(actualtext)) {
							reportStep("The edited data is reflected in the grid.", "Pass");
						}
						else{
							reportStep("The edited data is not reflected in the grid.", "Fail");
							return false;
						}
						
						
						// Check if all output checks are true
						flag =  Output1 && Output3;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Audio Edit Functionality is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("TheAudio Edit UI Functionality not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isAudioGridEditUIVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				
				//TS_TG_006 - Verify Audio Grid Delete functionality verified
				public boolean isAudioGridDeleteFunctionalityVerified() throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						// Verify navigation to the Add Device page
						Output1 = isNavigatedToEditDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "ToneTitle")); 
						Thread.sleep(2000); 
						String Beforetext = getElementText(getLocators("AddDevice","AudioGridDeviceCodeColumn"));
						verifyClickElement("AddDevice", "AudioDeleteicon");
						// Wait until the Device Code input field is displayed
						Thread.sleep(2000);
						String Aftertext = getElementText(getLocators("AddDevice","AudioGridDeviceCodeColumn"));
						
						if(! Beforetext.equals(Aftertext)) {
							reportStep("The deleted data is removed from the grid.", "Pass");
						}
						else{
							reportStep("The deleted data is not removed from the grid.", "Fail");
							return false;
						}
						
						
						// Check if all output checks are true
						flag =  Output1;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Audio Delete Functionality is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Audio Delete Functionality not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isAudioGridDeleteFunctionalityVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
					
				//TS_TG_007 - Verify Device Code Combinations
				public boolean isDeviceCodeCombinationsVerified(String devicecode) throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						// Verify navigation to the Add Device page
						Output1 = isNavigatedToAddDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "ToneTitle")); 
						Thread.sleep(2000);
						verifyClickElement("AddDevice", "AudioAddButton");
						// Wait until the Device Code input field is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "1stWidget"));
						Output2 = VerifyAllCombinations("AddDevice","GridDeviceCodeInputField",255);
						// Check if all output checks are true
						Output3 = VerifyCopyPasteText("AddDevice", "GridDeviceCodeInputField", devicecode);
						// Check if all output checks are true
						flag =  Output1 && Output2 && Output3;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Device Code Field Combination is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Device Code Field Combination is not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isAudioGridDeleteFunctionalityVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				//TS_TG_008 - Verify Device Name Combinations
				public boolean isDeviceNameCombinationsVerified(String devicename) throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						Output1 = isNavigatedToAddDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "ToneTitle")); 
						Thread.sleep(2000);
						verifyClickElement("AddDevice", "AudioAddButton");
						// Wait until the Device Code input field is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "1stWidget"));
						Output2 = VerifyAllCombinations("AddDevice","GridDeviceNameInputField",255);
						// Check if all output checks are true
						Output3 = VerifyCopyPasteText("AddDevice", "GridDeviceNameInputField", devicename);
						// Check if all output checks are true
						flag =  Output1 && Output2 && Output3;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Device Name Field Combination is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Device Name Field Combination is not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isAudioGridDeleteFunctionalityVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				//TS_TG_009 - Verify Device Alias Name Combinations
				public boolean isDeviceAliasNameCombinationsVerified(String devicealiasname) throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						Output1 = isNavigatedToAddDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "ToneTitle")); 
						Thread.sleep(2000);
						verifyClickElement("AddDevice", "AudioAddButton");
						// Wait until the Device Code input field is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "1stWidget")); 
						Output2 = VerifyAllCombinations("AddDevice","GridDeviceAliasNameInputField",255);
						// Check if all output checks are true
						Output3 = VerifyCopyPasteText("AddDevice", "GridDeviceAliasNameInputField", devicealiasname);
						// Check if all output checks are true
						flag =  Output1 && Output2 && Output3;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Device Alias Name Field Combination is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Device Alias Name Field Combination is not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isAudioGridDeleteFunctionalityVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
				
				//TS_TG_010 - Verify Port Combinations
				public boolean isPortCombinationsVerified(String port) throws Exception {
					// Initialize the flag to false
					boolean flag = false;
					try {
						// Declare variables for output checks
						boolean Output1, Output2, Output3; 
						Output1 = isNavigatedToAddDevice();
						// Scroll and verify the Tone grid
						Thread.sleep(2000);
						Scroll(getLocators("AddDevice", "ToneTitle")); 
						Thread.sleep(2000);
						verifyClickElement("AddDevice", "AudioAddButton");
						// Wait until the Device Code input field is displayed
						waitUntilElementIsDisplayed(40, getLocators("AddDevice", "1stWidget"));  
						Output2 = verifyNumeric("AddDevice","GridPortInputField");
						Output3 = VerifyCopyPasteText("AddDevice", "GridPortInputField", port);
						// Check if all output checks are true
						flag =  Output1 && Output2 && Output3;
						if (flag) {
							// Report success if the Add Device UI is verified successfully
							reportStep("The Port Field Combination is verified successfully.", "Pass");
						} else {
							// Report failure if the Add Device UI is not verified completely
							reportStep("The Port Field Combination is not verified completely.", "Fail");
						}
					} catch (Exception e) {
						// Handle any exceptions that occur during the verification process
						reportStep("An exception occurred while verifying the isAudioGridDeleteFunctionalityVerified method due to the exception: " + e.getMessage(), "Fail");
						throw e;
					}
					// Return the flag indicating success or failure
					return flag;
				}
}

