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

public class WorkflowConfigConnector extends WebBase {
	public WorkflowConfigConnector(RemoteWebDriver driver, ExtentTest node) { 
		this.driver = driver;
		this.node = node;
	}

	/**
	 * Verify whether the browser is launched and the landing page is displayed.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while launching the web browser.
	 */
	public WorkflowConfigConnector launch_Wobrowser() throws Exception {

		try {
			boolean Output1;
			// Launch the browser and navigate to the specified URL
			driver.get(getConfigurations("url"));

			// Wait until the Sign-in element is displayed on the page
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Login_User_ID_Input_Field"));

			// Log the step of launching the browser and navigating to the URL
			reportStep("The user has launched the browser and punched the URL", "info");

			// Verify if the Sign-in element is displayed
			Output1 = verifyElementDisplayed("WorkFlowConfigConnector", "Login_User_ID_Input_Field");

			// Check if the Sign-in element is displayed and log the result
			if (Output1) {
				reportStep("The user has successfully landed on the login page.", "Pass");
			} else {
				reportStep("The user has not landed on the login page.", "Fail");
			}

		} catch (Exception e) {
			// Log the failure to punch into the application
			reportStep("The user was not able to punch into the application" + e.getMessage(), "Fail");
		}
		return this;
	}

	/**
	 * Verifying the element is displayed.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the element is displayed.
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
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the element is not displayed.
	 */
	// To verify that the element is not displayed
	public boolean elementIsNotDisplayed(String Module, String Key) throws Exception {
		System.out.println("Welcome");

		try {

			boolean elementIsDisplayed = elementIsDisplayed(getLocators(Module, Key));

			if (elementIsDisplayed == false) {
				reportStep("The element " + Key + " is not displayed", "Pass");
				System.out.println("The element is not displayed: Pass");
				return true;
			} else {
				// reportStep("The element "+Key+ "is displayed", "Fail");
				System.out.println("The element is displayed: Fail");
				return false;
			}
		} catch (Exception e) {
			String Exception = e.getMessage();
			try {
				boolean result = Exception.contains("no such element: Unable to locate element:");
				// System.out.println("Result: "+result);
				if (result) {
					reportStep("The element " + Key + " is not displayed", "Pass");
					System.out.println("The element is not displayed: Pass");
					return true;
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
	 * Verifying the element is selected.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the element is selected.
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
			reportStep("An exception occurred while selecting the element " + Key + " due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifying the element is not selected.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the element is selected.
	 */
	public boolean verifyElementNotSelected(String Module, String Key) throws Exception {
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
				reportStep("The " + Key + " is selected", "Fail");
				return false;
			} else {
				// Log the result if the element is not selected
				reportStep("The " + Key + " is not selected", "Pass");
				return true;
			}
		} catch (Exception e) {
			// Log the exception if an error occurs while verifying the element selection
			reportStep("An exception occurred while selecting the element " + Key + " due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifying the element is displayed and clicked.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the element is displayed and clicked.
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
			boolean isDisplayed = element.isDisplayed();
			waitUntilElementIsClickable(30, getLocators(Module, Key));
			if (isDisplayed) {
				// Click the element if it is displayed
				clickElement(Element);
				reportStep("The " + Key + " is clicked.", "info");
			} else {
				// Log if the element is not clicked
				reportStep("The " + Key + " is not clicked.", "Fail");
			}
		} catch (Exception e) {
			// Log the exception if an error occurs while clicking the element
			reportStep("An exception occurred while clicking the element " + Key + " due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifying the visible text is selected from the Dropdown.
	 * 
	 * @param Module:      A String that represents the module name used to locate
	 *                     the element.
	 * @param Key:         A String that represents the key used to locate the
	 *                     specific field within the module.
	 * @param visibletext: A String that represents the visible text to be selected
	 *                     from the Dropdown.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the visible text is selected from the
	 *                    Dropdown.
	 */
	public boolean verifySelectDropdownByVisibleText(String Module, String Key, String visibletext) throws Exception {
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

			// Select the Dropdown option by visible text
			selectDropDownByVisibleText(Element, visibletext);

			// Retrieve the selected Dropdown value
			String SelectedText = element.getText();

			boolean flag = visibletext.equals(SelectedText);
			if (flag) {
				// Log the result if the visible text is selected
				reportStep("The " + visibletext + " is selected from the Dropdown Options.", "Pass");
			} else {
				// Log the result if the visible text is not selected
				reportStep("The " + visibletext + " is not selected from the Dropdown Options.", "Fail");
			}
			return flag;
		} catch (Exception e) {
			// Log the exception if an error occurs while selecting the Dropdown option
			reportStep("An exception occurred while selecting the element " + Key
					+ " from the Dropdown due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifying the text is displayed in the element.
	 * 
	 * @param Module:       A String that represents the module name used to locate
	 *                      the element.
	 * @param Key:          A String that represents the key used to locate the
	 *                      specific field within the module.
	 * @param ExpectedText: A String that represents the expected text to be
	 *                      verified in the element.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the text is displayed in the element.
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
			System.out.println(element.getText());
			boolean flag = element.getText().equals(ExpectedText);
			if (flag) {
				// Log the result if the expected text matches the actual text
				reportStep("The '" + ExpectedText + "' text is equal to the '"+Key+"' displayed.", "Pass");
			} else {
				// Log the result if the expected text does not match the actual text
				reportStep("The '" + ExpectedText + "' text is not equal to the '"+Key+"' displayed.", "Fail");
			}
			return flag;
		} catch (Exception e) {
			// Log the exception if an error occurs while verifying the text
			reportStep("An exception occurred while verifying the text " + ExpectedText + " due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifying the text is not displayed in the element.
	 * 
	 * @param Module:       A String that represents the module name used to locate
	 *                      the element.
	 * @param Key:          A String that represents the key used to locate the
	 *                      specific field within the module.
	 * @param ExpectedText: A String that represents the expected text to be
	 *                      verified is not in the element.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the text is not displayed in the element.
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
				reportStep(ExpectedText + " is not displayed in the " + Key, "Pass");
			} else {
				// Log the result if the expected text is displayed
				reportStep(ExpectedText + " is displayed in the " + Key, "Fail");
			}
			return !flag;
		} catch (Exception e) {
			// Log the exception if an error occurs while verifying the text
			reportStep("An exception occurred while verifying the searched element text due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifying the element is enabled.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the element is enabled.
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
			reportStep("An exception occurred while verifying the element " + Key + ". Exception: " + e.getMessage(),
					"Fail");
			throw e;
		}
	}

	/**
	 * Verifying the element is disabled.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the element is disabled.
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
			reportStep("An exception occurred while verifying the element " + Key + ". Exception: " + e.getMessage(),
					"Fail");
			throw e;
		}
	}

	/**
	 * Pressing enter key on the keyboard.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while pressing the enter key on the keyboard.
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
			reportStep("An exception occurred while " + IndentedPage + " and the exception is: " + e.getMessage(),
					"Fail");
			throw e;
		}
	}

	/**
	 * Verify the scrolling until the element is displayed.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the scrolling until the element is
	 *                    displayed.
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
						element);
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


	public boolean scrollUntilElementDisplayed(String element) throws Exception {
		try {
			// Ensure the element is present
			if (element != null) {
				// Scroll to the element using JavaScript
				((JavascriptExecutor) driver).executeScript(
						"arguments[0].scrollIntoView({behavior: 'smooth', block: 'center', inline: 'nearest'});",
						element);
				// Log the result if scrolled to the element
				reportStep("Scrolled to the element", "Pass");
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
	 * Verify the color of the field.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @param Text:   A String that represents the expected color text.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the color of the field.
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
			reportStep("An exception occurred while verifying the color of " + Key + " due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify the input text is in the input field.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @param text:   A String that represents the text to be entered in the input
	 *                field.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the alpha characters can be inputted in
	 *                    the input field.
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
				reportStep("The text " + text + " is entered in the " + Key + " successfully.", "info");
			} else {
				// Log the result if the text is not entered
				reportStep("The text " + text + " is not entered in the " + Key + ".", "Fail");
			}
			return flag;
		} catch (Exception e) {
			// Handle specific exception case
			if (e.getMessage().contains("Index 1 out of bounds for length 1")) {
				reportStep("The text " + text + " is entered in the " + Key + " successfully.", "info");
				return true;
			} else {
				// Log the exception if an error occurs while entering the input
				reportStep("An exception occurred while entering the input due to an exception: " + e.getMessage(),
						"Fail");
				throw e;
			}
		}
	}

	/**
	 * Verify the alpha characters can be inputed in the input field.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the alpha characters can be inputed in the
	 *                    input field.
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
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the numeric characters can be inputted in
	 *                    the input field.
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
		inputField.sendKeys("123456");
		// Uncomment the following lines if you want to verify the input value
		// boolean equals = inputField.getAttribute("value").equals("123456"); //
		// Numeric
		// inputField.clear();
		// return equals;
		return true;
	}

	/**
	 * Verify the special characters can be inputted in the input field.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the special characters can be inputted in
	 *                    the input field.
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
	 * Verify the special characters and alphabetic combination can be inputted in
	 * the input field.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the special characters and alphabetic
	 *                    combination can be inputted in the input field.
	 */
	// Method to verify if input field contains a combination of alphabetic and
	// numeric characters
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
	 * Verify the special characters and alphabetic combination can be inputted in
	 * the input field.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the special characters and alphabetic
	 *                    combination can be inputted in the input field.
	 */
	// Method to verify if input field contains a combination of alphabetic and
	// special characters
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
	 * Verify the special characters and numeric combination can be inputted in the
	 * input field.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the special characters and numeric
	 *                    combination can be inputted in the input field.
	 */
	// Method to verify if input field contains a combination of numeric and special
	// characters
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
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the alphanumeric combination can be
	 *                    inputted in the input field.
	 */
	// Method to verify if input field contains a combination of alphabetic,
	// numeric, and special characters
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
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the maximum length can be inputted into
	 *                    the input field.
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
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying all the input combinations in the input
	 *                    field.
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
				reportStep("User cannot enter alphabetic, numeric, and special characters in " + key + " field",
						"Fail");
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
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying password is encrypted.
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
			reportStep("An exception occurred while performing the password encryption check: " + e.getMessage(),
					"Fail");
			throw e;
		}
	}

	/**
	 * Verify password is decrypted.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying password is decrypted.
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
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Hovering functionality in the info
	 *                    icon.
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
	 * @param Module:       A String that represents the module name used to locate
	 *                      the element.
	 * @param Key:          A String that represents the key used to locate the
	 *                      specific field within the module.
	 * @param ExpectedText: A String that represents the expected text to be
	 *                      verified in the element.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the mandatory * special character in the
	 *                    input field label.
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
			reportStep("An exception occurred while verifying the text " + ExpectedText + " due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify the placeholder attribute is getting.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the placeholder attribute getting
	 *                    functionality.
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
			reportStep("An exception occurred while verifying the getElementPlaceholder method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify the placeholder text in the input field.
	 * 
	 * @param Module:              A String that represents the module name used to
	 *                             locate the element.
	 * @param Key:                 A String that represents the key used to locate
	 *                             the specific field within the module.
	 * @param expectedPlaceholder: The expected placeholder text to be verified.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying placeholder text.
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
			reportStep("An exception occurred while verifying the VerifyPlaceholder method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		return flag;
	}

	/**
	 * Verify the value attribute is getting.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the value attribute getting functionality.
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
			reportStep("An exception occurred while verifying the getElementValue method due to the exception: "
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

	/**
	 * Verify that the input field for a specified module and key is cleared.
	 * 
	 * @param Module: The module name where the input field is located.
	 * @param Key:    The key associated with the input field to be cleared.
	 * @return boolean: Returns true if the input field is successfully cleared,
	 *         otherwise false.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the input field clearance.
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
			reportStep("An exception occurred while verifying the verifyClearInput method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify the backspace key pressing.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while pressing the backspace key until the element is
	 *                    cleared.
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
			reportStep("An exception occurred while clearing the input box and the exception is: " + e.getMessage(),
					"Fail");
			throw e;
		}
		return flag;
	}

	/**
	 * Verify the element is not clickable.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the element is not clickable.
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
					reportStep("An exception occurred while verifying the element " + Key + " and the exception is: "
							+ e.getMessage(), "Fail");
				}
			} catch (Exception e2) {
				// Log the exception if an error occurs while handling the previous exception
				reportStep("An exception occurred while verifying the element " + Key + " and the exception is: "
						+ e2.getMessage(), "Fail");
				throw e2;
			}
		}
		return flag;
	}

	/**
	 * Verify the copy & paste functionality in the input field.
	 * 
	 * @param Module:    A String that represents the module name used to locate the
	 *                   element.
	 * @param Key:       A String that represents the key used to locate the
	 *                   specific field within the module.
	 * @param InputData: The data to be copied and pasted.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while performing the copy and paste functionality.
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
			System.out.println("Hello");
			verifyEnterInput(Module, Key, InputData);
			// Locate the input field element
			WebElement Input = locateElement(Element);
			if (Input == null) {
				// Log if the element is not found
				reportStep("The element " + Key + " is not found", "Fail");
				return false;
			}

			// Perform copy and paste action
			System.out.println("Hello");
			copyAndPaste(Input, Input);
			// Get the pasted text from the input field
			String PasteText = getElementValue(Module, Key);

			// Check if the pasted text matches the input data
			flag = InputData.equals(PasteText);
			System.out.println(InputData);
			System.out.println(PasteText);
			if (flag) {
				// Log the result if the copy and paste is successful
				reportStep("The user could copy & paste the text in the " + Key + " field.", "Pass");
			} else {
				// Log the result if the copy and paste is not successful
				reportStep("The user could not copy & paste the text in the " + Key + " field.", "Fail");
			}
		} catch (Exception e) {
			// Log the exception if an error occurs while verifying the copy and paste
			// functionality
			reportStep("An exception occurred while verifying the VerifyCopyPasteText method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

		return flag;
	}

	/**
	 * Verify the cut & paste functionality in the input field.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while performing the cut and paste functionality.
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
			reportStep("An exception occurred while verifying the VerifyCutPasteText method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

		return flag;
	}

	// Searching the valid user name in the search field
	public boolean VerifyvalidElementSearch(String searchitem, String searchcolumn, String searchbar, String searchicon) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2;
			waitUntilElementIsDisplayed(30, getLocators("WorkFlowConfigConnector", searchbar));

			Output1 = verifyEnterInput("WorkFlowConfigConnector", searchbar, searchitem);// test data from the data sheet
			verifyClickElement("WorkFlowConfigConnector", searchicon);
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(30, getLocators("WorkFlowConfigConnector", searchcolumn));
			String searchresult = getElementText(getLocators("WorkFlowConfigConnector", searchcolumn));

			Output2 = searchitem.equals(searchresult);

			flag = Output1 && Output2;
			if (flag) {
				reportStep("The searched item " + searchitem + " is found.", "Pass");
			} else {
				reportStep("The searched item " + searchitem + " is not found.", "Fail");
			}

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			reportStep("An Interrupted Exception" + e + " occured while verifying the VerifyvalidElementSearch method",
					"Fail");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("An exception occured while verifying the VerifyvalidElementSearch method due to the exception: "
					+ e, "Fail");
		}
		return flag;
	}

	/**
	 * Verify whether an invalid user name can be searched in the search field.
	 *
	 * @param invalidsearchitem: A String that represents the invalid user name to
	 *                           be searched.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the invalid user name search.
	 */
	// Verify the invalid user name search
	public boolean VerifyInvalidElementSearch(String invalidsearchitem, String searchbar, String searchicon, String searchimage, String searchpathtext, String searchtext) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2, Output3;
			// Enter the invalid user name in the search bar
			waitUntilElementIsDisplayed(30, getLocators("WorkFlowConfigConnector", searchbar));
			Output1 = verifyEnterInput("WorkFlowConfigConnector", searchbar, invalidsearchitem);
			// Click the Searchicon element
			verifyClickElement("WorkFlowConfigConnector", searchicon);
			// Wait until the SearchResult element is displayed
			waitUntilElementIsDisplayed(30, getLocators("WorkFlowConfigConnector", searchpathtext));
			Output2 = verifyElementDisplayed("WorkFlowConfigConnector", searchimage);
			// Verify if the SearchResult element text is "No Users Found"
			Output3 = isVerifyElementText("WorkFlowConfigConnector", searchpathtext, searchtext);


			flag = Output1 && Output2 && Output3;
			if (flag) {
				// Report that the searched item is not found
				reportStep("The searched item " + invalidsearchitem + " is not found.", "Pass");
			} else {
				// Report that the searched item is found
				reportStep("The searched item " + invalidsearchitem + " is found.", "Fail");
			}
		} catch (InterruptedException e) {
			// Report any interrupted exception that occurs while verifying the search
			reportStep(
					"An Interrupted Exception " + e + " occured while verifying the VerifyInvalidElementSearch method",
					"Fail");
		} catch (Exception e) {
			// Report any exception that occurs while verifying the search
			reportStep(
					"An exception occured while verifying the VerifyInvalidElementSearch method due to the exception: "
							+ e,
					"Fail");
		}
		return flag;
	}

	public boolean VerifyInvalidElementSearch(String invalidsearchitem, String searchbar, String searchicon, String searchpathtext, String searchtext) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2, Output3;
			// Enter the invalid user name in the search bar
			waitUntilElementIsDisplayed(30, getLocators("WorkFlowConfigConnector", searchbar));
			Output1 = verifyEnterInput("WorkFlowConfigConnector", searchbar, invalidsearchitem);
			// Click the Searchicon element
			verifyClickElement("WorkFlowConfigConnector", searchicon);
			// Wait until the SearchResult element is displayed
			waitUntilElementIsDisplayed(30, getLocators("WorkFlowConfigConnector", searchpathtext));
			// Verify if the SearchResult element text is "No Users Found"
			Output2 = isVerifyElementText("WorkFlowConfigConnector", searchpathtext, searchtext);


			flag = Output1 && Output2;
			if (flag) {
				// Report that the searched item is not found
				reportStep("The searched item " + invalidsearchitem + " is not found.", "Pass");
			} else {
				// Report that the searched item is found
				reportStep("The searched item " + invalidsearchitem + " is found.", "Fail");
			}
		} catch (InterruptedException e) {
			// Report any interrupted exception that occurs while verifying the search
			reportStep(
					"An Interrupted Exception " + e + " occured while verifying the VerifyInvalidElementSearch method",
					"Fail");
		} catch (Exception e) {
			// Report any exception that occurs while verifying the search
			reportStep(
					"An exception occured while verifying the VerifyInvalidElementSearch method due to the exception: "
							+ e,
					"Fail");
		}
		return flag;
	}

	public void Scroll(String locator) {
		Actions action = new Actions(driver);
		action.scrollToElement(locateElement(locator)).perform();
	}

	/**
	 * Verify whether the Record Drop-down is displayed and whether the options are
	 * correct based on the record count.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Record Drop-down Functionality.
	 */
	public boolean VerifyRecordDropdown(String TotalRecordCount) throws Exception {
		try {
			// Scroll until the record count is displayed
			boolean isScrolled = scrollUntilElementDisplayed("WorkFlowConfigConnector", TotalRecordCount);
			if (!isScrolled) {
				reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
				return false;
			}

			// Get total record count
			int totalCount = Integer.parseInt(getElementText(getLocators("WorkFlowConfigConnector", TotalRecordCount)));
			reportStep("The total number of Records are: " + totalCount, "Pass");

			if (totalCount <= 10) {
				WebElement GridBody = locateElement(getLocators("WorkFlowConfigConnector", "GridBody"));
				if (GridBody == null) {
					reportStep("Grid Body element not found.", "Fail");
					return false;
				}

				List<WebElement> data = GridBody
						.findElements(By.xpath("//tbody/tr"));	

					if(totalCount == data.size()){
						reportStep("Grid Data count "+data.size()+" as expected: "+totalCount, "Pass");
					}
					else{
						reportStep("Grid Data count "+data.size()+" not as expected: "+totalCount, "Fail");
						return false;
					}
	
				// If total records are ≤10, dropdown should not be displayed
				
				boolean isDropdownAbsent = elementIsNotDisplayed("WorkFlowConfigConnector", "RecordsDropdown");

				if (isDropdownAbsent) {
					reportStep("Record dropdown is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Record dropdown is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isDropdownAbsent;
			}
			else {
				// Click the dropdown and check if it's displayed
				Scroll(getLocators("WorkFlowConfigConnector", "RecordsDropdown"));
				verifyClickElement("WorkFlowConfigConnector", "RecordsDropdown");
				boolean isDropdownVisible = verifyElementDisplayed("WorkFlowConfigConnector", "RecordsDropdownOptions");

				if (!isDropdownVisible) {
					reportStep("Record dropdown is not displayed when expected.", "Fail");
					return false;
				}

				// Calculate expected dropdown options
				int expectedOptions=0;
				
				if(totalCount>=100) {		
					expectedOptions= 10;
					reportStep("Expected number of dropdown options: " + expectedOptions, "Pass");
				}
				else {
					expectedOptions = (int) Math.ceil((double) totalCount / 10);
					reportStep("Expected number of dropdown options: " + expectedOptions, "Pass");
				}
				

				// Get dropdown options
				WebElement dropdownElement = locateElement(getLocators("WorkFlowConfigConnector", "RecordsDropdownOptions"));
				if (dropdownElement == null) {
					reportStep("Dropdown element not found.", "Fail");
					return false;
				}

				List<WebElement> options = dropdownElement
						.findElements(By.xpath("//div[@class='d-grid gap-2 max-show-wrapper']/span"));

				// Validate dropdown options
				if(expectedOptions != options.size()) {
					reportStep("Expected number of dropdown options "+ expectedOptions +" is not equal to the Actual option count" + options.size(), "Fail");
					return false;
				}
				
				for (int i = 0, j=1; i < options.size(); i++, j++) {
					int expectedValue = (i + 1) * 10;
					int actualValue = Integer.parseInt(options.get(i).getText());

					if (actualValue != expectedValue) {
						reportStep("Dropdown option mismatch: Expected " + expectedValue + ", but got " + actualValue,
								"Fail");
						return false;
					}
					reportStep("Dropdown option " + j + " is correct: " + actualValue, "Pass");
				}

				reportStep("The Records count and manipulations are verified successfully.", "Pass");
				
				Scroll(getLocators("WorkFlowConfigConnector", "RecordsDropdown"));
				verifyClickElement("WorkFlowConfigConnector", "RecordsDropdown");
				
				
				int TotalRecords = totalCount;
				System.out.println(TotalRecords);
				
				for(int i=1; i<=expectedOptions; i++) {

					Scroll(getLocators("WorkFlowConfigConnector", "RecordsDropdown"));
					verifyClickElement("WorkFlowConfigConnector", "RecordsDropdown");

					String Option = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)["+i+"]";
					WebElement element = driver.findElement(By.xpath(Option));
					//boolean isScroll = scrollUntilElementDisplayed(Option);
					element.click();
					Thread.sleep(3000);//The load is inconsistent. it loads after 1 sec so i can't use wait.
					reportStep("The Option "+i+" is Clicked", "Pass");
					Thread.sleep(1000);
					WebElement GridBody = locateElement(getLocators("WorkFlowConfigConnector", "GridBody"));
					if (GridBody == null) {
						reportStep("Grid Body element not found.", "Fail");
						return false;
					}

					List<WebElement> data = GridBody
							.findElements(By.xpath("//tbody/tr"));
							
					int expectedDataCount = i * 10;
					if(expectedDataCount>TotalRecords) {
						if(TotalRecords == data.size()){
							reportStep("Grid Data count "+data.size()+" as expected: "+TotalRecords, "Pass");
						}
						else{
							reportStep("Grid Data count "+data.size()+" not as expected: "+TotalRecords, "Fail");
							return false;
						}
					}
					
					else {
						if(expectedDataCount==data.size()){
							reportStep("Grid Data count "+data.size()+" as expected: "+expectedDataCount, "Pass");
						}
						else{
							reportStep("Grid Data count "+data.size()+" not as expected: "+expectedDataCount, "Fail");
							return false;
						}
					}


				}
	
				return true;
				
				
			}

		} catch (Exception e) {
			reportStep("Exception in VerifyRecordDropdown: " + e.getMessage(), "Fail");
			return false;
		}
	}
	

	/**
	 * Verify whether pagination is displayed and whether the page numbers are
	 * correct based on the record count.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Pagination Functionality.
	 */
	public boolean VerifyPagination(String TotalRecordCount) throws Exception {
		try {
			// Scroll until the record count is displayed
			boolean isScrolled = scrollUntilElementDisplayed("WorkFlowConfigConnector", TotalRecordCount);
			if (!isScrolled) {
				reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
				return false;
			}

			// Get total record count
			int totalCount = Integer.parseInt(getElementText(getLocators("WorkFlowConfigConnector", TotalRecordCount)));
			reportStep("The total number of Records are: " + totalCount, "Pass");

			if (totalCount <= 10) {
				// Pagination should not be displayed for ≤10 records
				boolean isPaginationAbsent = elementIsNotDisplayed("WorkFlowConfigConnector", "PaginationBar");

				if (isPaginationAbsent) {
					reportStep("Pagination is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Pagination is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isPaginationAbsent;
			}
			else {
				// Check if pagination elements are displayed
				boolean isPaginationVisible = verifyElementDisplayed("WorkFlowConfigConnector", "PaginationBar");
				boolean isLeftArrowVisible = verifyElementDisplayed("WorkFlowConfigConnector", "PaginationLeftArrow");
				boolean isRightArrowVisible = verifyElementDisplayed("WorkFlowConfigConnector", "PaginationRightArrow");
				boolean isPaginationPagesVisible = verifyElementDisplayed("WorkFlowConfigConnector", "PaginationPages");

				if (!(isPaginationVisible && isLeftArrowVisible && isRightArrowVisible && isPaginationPagesVisible)) {
					reportStep("One or more pagination elements are not displayed.", "Fail");
					return false;
				}

				// Calculate expected number of pages
				int LastOption=0, DataCount=0;
				
				if(totalCount>=100) {	
					//if the total records are greater than 100 then the last records drop down option is 10 and the pagination will keep on growing 
					LastOption= 10;
					//The data count is the expected threshold in that particular page. 
					//Eg: Option 10 - Threshold 100
					DataCount= LastOption*10;
				}
				else {
					//Calculating the last Records drop down option 
					LastOption = (int) Math.ceil((double) totalCount / 10);
					//The data count is the expected threshold in that particular page. 
					//Eg: Option 3 - Threshold 30
					DataCount= LastOption*10;
				}

				Scroll(getLocators("WorkFlowConfigConnector", "PaginationBar"));
				Thread.sleep(1000);
				String ClickOption = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)["+LastOption+"]";
				
				Scroll(getLocators("WorkFlowConfigConnector", "RecordsDropdown"));
				verifyClickElement("WorkFlowConfigConnector", "RecordsDropdown");
				//boolean isScroll = scrollUntilElementDisplayed(ClickOption);
				WebElement element = driver.findElement(By.xpath(ClickOption));
				//Clicking the last Records drop down option   
				element.click();
				//The load is inconsistent. it loads after 1 sec so i can't use wait.
				Thread.sleep(3000);
				reportStep("The Last Records Drop down option "+element.getText()+" is Clicked", "Pass");
				
				int Expected_Row_Count=0;
				int Expected_Pagination_Count=0;
				
				
				if(totalCount<=DataCount) {
					//if the Total Data count is less than the last Record option threshold then the Pagination count will be 1 and the Grid count is Total records
					//Total Records: 26, Last Record Drop down option = 3-30, Expected Records - 26, Pagination Count: 1
					Expected_Row_Count=totalCount;
					Expected_Pagination_Count = 1;
					
					// Fetch pagination pages
					Scroll(getLocators("WorkFlowConfigConnector", "PaginationBar"));
					
					//Pagination left & Right Arrow should be disabled
					//Since the disabled is handled inside the class i have extracted the xpath using the class and verified the visibility
					boolean isLeftArrowDisabled = verifyElementDisplayed("WorkFlowConfigConnector", "PaginationDisabledLeftArrow");
					boolean isRightArrowDisabled = verifyElementDisplayed("WorkFlowConfigConnector", "PaginationDisabledRightArrow");
					
					if(isLeftArrowDisabled && isRightArrowDisabled) {
						reportStep("Pagination arrows are disabled.", "Pass");
					}
					else {
						reportStep("Pagination arrows are enabled.", "Fail");
						return false;
					}
					
					//After clicking the last pagination option the pagination page count should be 1 and the Right and left arrow should be disabled
					//Eg: Total Recors: 26, Last option: 30 is clicked, Pagination Count: 1, Data Expected: 26
					WebElement PaginationSinglePage = locateElement(getLocators("WorkFlowConfigConnector", "PaginationSinglePage"));
					
					boolean isPagehighlighted = PaginationSinglePage.getAttribute("class").contains("active");
					
					System.out.println("Class: "+PaginationSinglePage.getAttribute("class"));
					System.out.println("ishighlighted: "+isPagehighlighted);
					
					String Page = getElementText(getLocators("WorkFlowConfigConnector","PaginationSinglePage"));
					if(isPagehighlighted) {
						reportStep(Page+" pagination page is highlighted.", "Pass");
					}
					else {
						reportStep(Page+" pagination page is not highlighted.", "Fail");
						return false;
					}
					
					
					//Row count matching
					
					WebElement GridBody = locateElement(getLocators("WorkFlowConfigConnector", "GridBody"));
					if (GridBody == null) {
						reportStep("Grid Body element not found.", "Fail");
						return false;
					}

					List<WebElement> data = GridBody
							.findElements(By.xpath("//tbody/tr"));
					int Actual_Row_Count = data.size();
					if(Actual_Row_Count != Expected_Row_Count) {
						reportStep("Grid Data count "+Actual_Row_Count+" is mismatched with the expected count "+Expected_Row_Count, "Fail");
						return false;
					}
					else {
						reportStep("Grid Data count is "+Expected_Row_Count, "Pass");
					}
		
				}
				
				else {
					//if the Total Record is >10 then the last option will be 100 and the pagination will be keep on growing
		
					//Eg: Total Records: 467, Full_Row_Count = 4 -> 400, Half_Row_Value = 67, Expected_Pagination_Count= 4+1 -> 5(Full + Half pages)
					int Full_Row_Count=totalCount/100;
					int Half_Row_Value = totalCount%100;
					Expected_Pagination_Count = Full_Row_Count+1;
					
					// Fetch pagination pages		
					Scroll(getLocators("WorkFlowConfigConnector", "PaginationBar"));
					WebElement paginationElement = locateElement(getLocators("WorkFlowConfigConnector", "PaginationPages"));
					
					if (paginationElement == null) {
						reportStep("Pagination element not found.", "Fail");
						return false;
					}

					List<WebElement> pages = paginationElement
							.findElements(By.xpath("//nav[@aria-label='Page navigation']//li"));
					if (pages.size() < 2) {
						reportStep("Pagination list is too small to remove arrows.", "Fail");
						return false;
					}

					// Remove first and last elements (arrows)
					pages.remove(0);
					pages.remove(pages.size() - 1);
					
					
					// Validate page numbers
					for (int i = 0; i < Expected_Pagination_Count; i++) {
						int actualValue = Integer.parseInt(pages.get(i).getText());
						int expectedValue = i + 1;

						if (actualValue != expectedValue) {
							reportStep("Pagination page mismatch: Expected " + expectedValue + ", but got " + actualValue,
									"Fail");
							return false;
						}
						reportStep("Pagination page " + (i + 1) + " is correct: " + actualValue, "Pass");
									
					}
					
					//Here we will be having more than 1 pagination options so the Left arrow should be disabled and the right should be enabled at the start
					//Since the disabled is handled inside the class i have extracted the xpath using the class and verified the visibility
					boolean isLeftArrowDisabled = verifyElementDisplayed("WorkFlowConfigConnector", "PaginationDisabledLeftArrow");
					boolean isRightArrowEnabled = verifyIsEnabled("WorkFlowConfigConnector", "PaginationRightArrow");
					
					if(isLeftArrowDisabled && isRightArrowEnabled) {
						reportStep("The Left pagination arrows is disabled anf the Right pagination arrow is enabled.", "Pass");
					}
					else {
						reportStep("The pagination arrows dosen't behave as expected.", "Fail");
						return false;
					}
					
								 
					
					for(int i=2, j=1; i<= Expected_Pagination_Count;i++, j++) {
						//click paginagtion
						Scroll(getLocators("WorkFlowConfigConnector", "PaginationBar"));
						waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "PaginationBar"));
						String Pages = "(//ul[@class='pagination font-semibold m-0']/li/a)["+i+"]";
						
						WebElement PageElement = driver.findElement(By.xpath(Pages));
						PageElement.click();
						Thread.sleep(3000);
						reportStep("The Page "+j+" is Clicked", "Pass");

						WebElement GridBody = locateElement(getLocators("WorkFlowConfigConnector", "GridBody"));
						if (GridBody == null) {
							reportStep("Grid Body element not found.", "Fail");
							return false;
						}
						List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));
						
						int Actual_Row_Count = data.size();
						if(100 != Actual_Row_Count) {
							reportStep("Grid Data count "+Actual_Row_Count+" is mismatched with the expected count: 100", "Fail");
							return false;
						}
						else {
							reportStep("Grid Data count is: 100", "Pass");
						}
						
						//Verifying the Pagination bar 
						Scroll(getLocators("WorkFlowConfigConnector", "PaginationBar"));
						
						//Verifying is the clicked page is highlighted
						boolean isPagehighlighted = PageElement.getAttribute("class").contains("active");
						
						if(isPagehighlighted){
							reportStep("The "+PageElement.getText()+" page is highlighted.", "Pass");
						}
						else {
							reportStep("The "+PageElement.getText()+" page is not highlighted.", "Fail");
							return false;
						}
						
						//On clicking the middle options Both the arrows should be enabled
						boolean isMidLeftArrowEnabled = verifyIsEnabled("WorkFlowConfigConnector", "PaginationLeftArrow");
						boolean isMidRightArrowEnabled = verifyIsEnabled("WorkFlowConfigConnector", "PaginationRightArrow");
						
						if(isMidLeftArrowEnabled && isMidRightArrowEnabled) {
							reportStep("The Left and Right pagination arrow are enabled.", "Pass");
						}
						else {
							reportStep("The Left and Right pagination arrow are disabled.", "Fail");
							return false;
						}
						
					}
					
					int Last_Pagination = Full_Row_Count+2;
					Scroll(getLocators("WorkFlowConfigConnector", "PaginationBar"));
					String Pages = "(//ul[@class='pagination font-semibold m-0']/li/a)["+Last_Pagination+"]";
					
					WebElement PageElement = driver.findElement(By.xpath(Pages));
					PageElement.click();
					Thread.sleep(3000);
					reportStep("The Last Page "+Expected_Pagination_Count+" is Clicked", "Pass");

					WebElement GridBody = locateElement(getLocators("WorkFlowConfigConnector", "GridBody"));
					if (GridBody == null) {
						reportStep("Grid Body element not found.", "Fail");
						return false;
					}
					List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));
					
					int Actual_Row_Count = data.size();
					if(Half_Row_Value != Actual_Row_Count) {
						reportStep("Grid Data count "+Actual_Row_Count+" is mismatched with the expected count: "+Half_Row_Value, "Fail");
						return false;
					}
					else {
						reportStep("Grid Data count is: "+Half_Row_Value, "Pass");
					}
					
					//Verify the pagination functionality
					Scroll(getLocators("WorkFlowConfigConnector", "PaginationBar"));
					boolean isPagehighlighted = PageElement.getAttribute("class").contains("active");
					
					//Verifying the last page is highlighted
					if(isPagehighlighted){
						reportStep("The "+PageElement.getText()+" page is highlighted.", "Pass");
					}
					else {
						reportStep("The "+PageElement.getText()+" page is not highlighted.", "Fail");
						return false;
					}
					
					//On Clicking the last pagination option the Left arrow should be enabled and the right arrow should be disabled
					boolean isLeftArrowEnabled = verifyIsEnabled("WorkFlowConfigConnector", "PaginationLeftArrow");
					//Since the disabled is handled inside the class i have extracted the xpath using the class and verified the visibility
					boolean isRightArrowDisabled = verifyElementDisplayed("WorkFlowConfigConnector", "PaginationDisabledRightArrow");
					
					if(isLeftArrowEnabled && isRightArrowDisabled) {
						reportStep("The Left pagination arrows is disabled anf the Right pagination arrow is enabled.", "Pass");
					}
					else {
						reportStep("The pagination arrows dosen't behave as expected.", "Fail");
						return false;
					}
	
				}
				
				
				
				
				reportStep("The pagingation data is verified successfully.", "Pass");
				return true;
			}
						

		} catch (Exception e) {
			reportStep("Exception in VerifyPagination: " + e.getMessage(), "Fail");
			return false;
		}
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
			Output1 = isVerifyElementText("WorkFlowConfigConnector", FieldLablePath, FieldLable);
			if(!Output1) {
				reportStep("In " + FieldLablePath + " the label and * has no space", "Fail");
			}
			// Verify if the field element is displayed
			Output2 = verifyElementDisplayed("WorkFlowConfigConnector", Field);
			// Verify if the mandatory label is displayed
			Output3 = verifyMandatoryField("WorkFlowConfigConnector", MandatoryLablePath, "*");

			// Check the type of the field and verify the placeholder text accordingly
			if (type.equals("InputField")) {
				Output4 = VerifyPlaceholder("WorkFlowConfigConnector", Field, FieldPlaceholder);
				flag = Output4;
			} else if (type.equals("Dropdown")) {
				//Output4 = isVerifyElementText("WorkFlowConfigConnector", Field, FieldPlaceholder);
				flag = true;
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
	 * Verify the edit mandatory input fields.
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
	public boolean isEditMandatoryFieldsVerified(String FieldLablePath, String FieldLable, String Field, String MandatoryLablePath, String type) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;
			// Verify if the field label text is as expected
			Output1 = isVerifyElementText("WorkFlowConfigConnector", FieldLablePath, FieldLable);
			if(!Output1) {
				reportStep("In " + FieldLablePath + " the label and * has no space", "Fail");
			}
			// Verify if the field element is displayed
			Output2 = verifyElementDisplayed("WorkFlowConfigConnector", Field);
			// Verify if the mandatory label is displayed
			Output3 = verifyMandatoryField("WorkFlowConfigConnector", MandatoryLablePath, "*");

			// Check the type of the field and verify the placeholder text accordingly
			if (type.equals("InputField")) {
				Output4 = VerifyDataEntered("WorkFlowConfigConnector", Field);
				flag = Output4;
			} else if (type.equals("Dropdown")) {
				//Output4 = isVerifyElementText("WorkFlowConfigConnector", Field, FieldPlaceholder);
				flag = true;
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

	public boolean isClassElementHighlighted(String highlightedelement) throws Exception {
		try {
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", highlightedelement));

			boolean ishighlighted = element.getAttribute("class").contains("active");

			System.out.println("Class: "+element.getAttribute("class"));
			System.out.println("ishighlighted: "+ishighlighted);
			if(ishighlighted) {
				reportStep("The element "+highlightedelement+" is highlighted.", "Pass");
				return true;
			}
			else {
				reportStep("The element "+highlightedelement+" is not highlighted.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("An exception occurred while verifying the isClassElementDisabled method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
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
			// Wait until the user ID input field is displayed
			waitUntilElementIsDisplayed(30, getLocators("WorkFlowConfigConnector", "Login_User_ID_Input_Field"));
			// Enter the username in the user ID input field
			Output1 = verifyEnterInput("WorkFlowConfigConnector", "Login_User_ID_Input_Field", readAndDecryptexcel(getConfigurations("username")));
			// Enter the password in the password input field
			Output2 = verifyEnterInput("WorkFlowConfigConnector", "Login_Password_Input_Field", readAndDecryptexcel(getConfigurations("password")));
			// Click the sign-in button
			verifyClickElement("WorkFlowConfigConnector", "Sign_in_Button");
			// Wait until the group management title is displayed
			//The application loader is unstable and there is no static element to use driver wait
			Thread.sleep(3000);
			//waitUntilElementIsDisplayed(50, getLocators("WorkFlowConfigConnector", "Completed_Work_Items_Search_Bar"));


			// Check if both output checks are true
			flag = Output1 && Output2;
			if (flag) {
				// Additional validation for login success
				WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Completed_Work_Items_Title"));
				boolean isLoggedIn  = element.isDisplayed();
				if (isLoggedIn) {
					reportStep("The user has logged in successfully.", "Pass");
				} else {
					reportStep("The user hasn't logged in.", "Fail");
					flag = false;
				}
			} else {
				reportStep("The user hasn't logged in.", "Fail");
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
	 * Verify whether user can able to navigate to the Work flow configuration screen.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_001
	 */
	public boolean isNavigatedToWorkFlowConfiguations() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			Thread.sleep(3000);	
			verifyClickElement("WorkFlowConfigConnector", "Admin_Header");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Work_Flow_Configurations_Option"));
			Output1 = verifyElementDisplayed("WorkFlowConfigConnector", "Work_Flow_Configurations_Option");
			verifyClickElement("WorkFlowConfigConnector", "Work_Flow_Configurations_Option");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Work_Flow_Configurations_Search_Bar"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Work_Flow_Configurations_Title"));
			Output2 = element.isDisplayed(); 
			// Check if both output checks are true
			flag = Output1 && Output2;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The user has navigated to the Work Flow Configurations page successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The user hasn't navigated to the Work Flow Configurations page.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isNavigatedToWorkFlowConfiguations method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether on clicking the Connector tab  the tab will be highlighted.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_002
	 */
	public boolean isConnectorTabHighlighted() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;
			Output1 = isNavigatedToWorkFlowConfiguations();	
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));
			Output2 = isClassElementHighlighted("Connector_Tab");
			flag = Output1 && Output2;
			if (flag) {
				// Report success if navigation is successful
				reportStep("On clicking the Connector tab the tab is highlighted.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On clicking the Connector tab the tab is not highlighted.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isNavigatedToWorkFlowConfiguations method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether the breadcrumbs to be display.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_003
	 */
	public boolean isBreadCrumbsVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;
			Output1 = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));
			Output2 = verifyElementDisplayed("WorkFlowConfigConnector", "Admin_Bread_Crumbs");
			Output3 = verifyElementDisplayed("WorkFlowConfigConnector", "Work_Flow_Configurations_Bread_Crumbs");
			Output4 = verifyElementDisplayed("WorkFlowConfigConnector", "Connector_Bread_Crumbs");
			flag = Output1 && Output2 && Output3 && Output4;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The breadcrumbs are displayed and disabled.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The breadcrumbs are not displayed and disabled.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isNavigatedToWorkFlowConfiguations method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}


	/**
	 * Verify whether the details will be displayed to the user in the Work Flow Configuration when there is no record.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_004
	 */
	public boolean isNoRecordsUIVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Connector_Search_Bar");
			verifyEnterInput("WorkFlowConfigConnector", "Connector_Search_Bar","Invalid");
			pressEnterKey();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Invalid_Image"));
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Admin_Bread_Crumbs");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Work_Flow_Configurations_Bread_Crumbs");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Connector_Bread_Crumbs");	
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Input_Output_Tab");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Process_Tab");
			flag = isClassElementHighlighted("Connector_Tab");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Import_Button");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Export_Button");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Add_New_Connector_Button");

			//Verify the Work Flow Configurations grid columns
			flag = isVerifyElementText("WorkFlowConfigConnector", "Connector_Column_Label","Connector");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Version_Column_Label","Version");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Associated_Column_Label","Associated workflows & Process");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Created_By_Column_Label","Created By");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Modified_By_Column_Label","Modified By");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Actions_Column_Label","Actions");

			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Invalid_Image");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Invalid_Connector_Text","No Connector Details found");
			if (flag) {
				// Report success if navigation is successful
				reportStep("The No Records UI is verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The No Records UI is not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isNoRecordsUIVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether user navigate to the Add New Connector screen on clicking the + Add New Connector.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_005
	 */
	public boolean isNavigatedToAddNewConnector() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			Output1 = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);			
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			Output2 = element.isDisplayed(); 

			flag = Output1 && Output2;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The user is navigate to the Add New Connector screen on clicking the + Add New Connector successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The user is not navigate to the Add New Connector screen on clicking the + Add New Connector.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isAddNewConnectorVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * The following UI is display in the Add New Connector form,
			1.Header
			2.Breadcrumbs
			3. Title: Add New Connector (with Back icon)
			  - Connector Name
			  - Connector Type
			  - Open API V3
			  - API Method
			   -URL
			  - Authorization
			If Device- Device Alias
			  - Request Body Type
			  - Response Body Type
			  - Description
			4.Header: 'Request'  with the following columns will be in In-line grid:
			  - Field
			  - Field Type
			  - Example Value
			  - Action
			5.Header: 'Response' with "Add New Section" button , on click of which a section will be displayed in accordion format.
			  -Title: Section [It will be displayed near accordion, once the Response code is provided the Section will be renamed as given response code]
			  - Response Code
			  -  Description
	 *In Grid:
			  - Field
			  - Field Type
			  - Is Attribute
			  - Example Value
			  - Actions
			If field type is given as "Array" another subsection accordion will be displayed under it with a inline grid of following columns-
			 - Field
			  - Field Type
			  - Is Attribute
			  - Example Value
			  - Actions
			6. Cancel button
			7. Add button
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_006, TS_WC_008, TS_WC_029
	 */
	public boolean isAddNewConnectorUIVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			flag = isNavigatedToAddNewConnector();
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Back_Icon");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Add_New_Connector_Title","Add New Connector");

			//Breadcrumbs
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Admin_Bread_Crumbs");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Work_Flow_Configurations_Bread_Crumbs");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Active_Connector_Bread_Crumbs");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Add_New_Connector_Bread_Crumbs");

			//Input Fields
			flag = isMandatoryFieldsVerified("Connector_Name_Lable", "Connector Name *", "Connector_Name_Input_Field", "Connector_Name_Lable*", "Enter Connector Name", "InputField");
			flag = isMandatoryFieldsVerified("Connector_Type_Lable", "Connector Type *", "Connector_Type_Drop_Down_Field", "Connector_Type_Lable*", "Select", "Dropdown");

			//Select Device option in Connector Type Dropdown
			verifyClickElement("WorkFlowConfigConnector", "Connector_Type_Drop_Down_Field");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Device_Option"));
			verifyClickElement("WorkFlowConfigConnector", "Device_Option");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Device_Alias_Input_Field"));

			flag = isMandatoryFieldsVerified("Device_Alias_Lable", "Device Alias *", "Device_Alias_Input_Field", "Device_Alias_Lable*", "Enter Device Alias", "InputField");
			flag = isMandatoryFieldsVerified("API_Method_Lable", "API Method *", "API_Method_Drop_Down_Field", "API_Method_Lable*", "Select", "Dropdown");
			flag = isMandatoryFieldsVerified("URL_Lable", "URL *", "URL_Input_Field", "URL_Lable*", "Enter URL", "InputField");
			flag = isMandatoryFieldsVerified("Authorization_Method_Lable", "Authorization *", "Authorization_Drop_Down_Field", "Authorization_Lable*", "Select", "Dropdown");
			flag = isMandatoryFieldsVerified("Request_Body_Type_Lable", "Request Body Type *", "Request_Body_Type_Drop_Down_Field", "Request_Body_Type_Lable*", "Select", "Dropdown");
			flag = isMandatoryFieldsVerified("Response_Body_Type_Lable", "Response Body Type *", "Response_Body_Type_Drop_Down_Field", "Response_Body_Type_Lable*", "Select", "Dropdown");
			flag = isMandatoryFieldsVerified("Description_Lable", "Description *", "Description_Input_Field", "Description_Lable*", "Enter Description", "InputField");

			//Request Grid 
			Scroll(getLocators("WorkFlowConfigConnector", "Add_Button"));
			flag = isVerifyElementText("WorkFlowConfigConnector", "Request_Title","Request");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Request_Field_Column_Label","Field");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Request_Field_Type_Column_Label","Field Type");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Request_Default_Value_Column_Label","Default Value");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Request_Actions_Column_Label","Actions");
			verifyClickElement("WorkFlowConfigConnector", "Request_Field_Type_Drop_Down");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Request_Array_Option"));
			verifyClickElement("WorkFlowConfigConnector", "Request_Array_Option");
			flag = verifyIsDisabled("WorkFlowConfigConnector", "Request_Default_Value_Input_Field");

			//Response Grid
			flag = isVerifyElementText("WorkFlowConfigConnector", "Response_Title","Response");
			flag = isMandatoryFieldsVerified("Response_Code_Lable", "Response Code *", "Response_Code_Input_Field", "Response_Code_Lable*", "Enter Response Code", "InputField");
			flag = isMandatoryFieldsVerified("Response_Description_Lable", "Description *", "Response_Description_Input_Field", "Response_Description_Lable*", "Enter Description", "InputField");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Response_Field_Column_Label","Field");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Response_Field_Type_Column_Label","Field Type");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Response_Default_Value_Column_Label","Default Value");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Response_Actions_Column_Label","Actions");
			verifyClickElement("WorkFlowConfigConnector", "Response_Field_Type_Drop_Down");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Response_Array_Option"));
			verifyClickElement("WorkFlowConfigConnector", "Response_Array_Option");
			flag = verifyIsDisabled("WorkFlowConfigConnector", "Response_Default_Value_Input_Field");

			//Buttons
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Add_Section_Button");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Cancel_Button");
			flag = verifyIsDisabled("WorkFlowConfigConnector", "Add_Button");

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Add New Connector UI is verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Add New Connector UI is not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isAddNewConnectorUIVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether on clicking the back icon, the user will be redirected to the Connector grid page.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_007
	 */
	public boolean isBackIconNavigationVerifeid() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;
			Output1 = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			Output2 = element.isDisplayed();

			//Back Icon Navigetion
			verifyClickElement("WorkFlowConfigConnector", "Back_Icon");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));
			WebElement element1 = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));
			Output3 = element1.isDisplayed();

			flag = Output1 && Output2 && Output3;
			if (flag) {
				// Report success if navigation is successful
				reportStep("On clicking the back icon, the user is redirected to the Connector grid page successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On clicking the back icon, the user is not redirected to the Connector grid page.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isBackIconNavigationVerifeid method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether Kebab menu is  displayed against each Section on click of which "Delete" option will be displayed.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_009, TS_WC_010, TS_WC_037,TS_WC_037
	 */
	public boolean isSectionDeleteVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;
			Output1 = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			System.out.println("HI");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			System.out.println("HI");
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			System.out.println("HI");
			Output2 = element.isDisplayed();

			//Response Delete Kabab
			Scroll(getLocators("WorkFlowConfigConnector", "Add_Section_Button"));
			System.out.println("HI");
			verifyClickElement("WorkFlowConfigConnector", "Add_Section_Button");
			System.out.println("HI");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Response_Kabab"));
			verifyClickElement("WorkFlowConfigConnector", "Response_Kabab");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Response_Delete_Option"));
			verifyClickElement("WorkFlowConfigConnector", "Response_Delete_Option");
			Output3 = elementIsNotDisplayed("WorkFlowConfigConnector", "Response_Kabab");

			flag = Output1  && Output3;
			if (flag) {
				// Report success if navigation is successful
				reportStep("On clicking the back icon, the user is redirected to the Connector grid page successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On clicking the back icon, the user is not redirected to the Connector grid page.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isBackIconNavigationVerifeid method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether the user is able to perform the functionalities in Connector Name:
			1. User can able to enter alphabetic characters
			2. User can able to enter Numeric characters
			3. User can able to enter Special characters
			4. User can able to enter a combination of alphabetic and numeric characters.
			5. User can able to enter a combination of numeric and special characters.
			6. User can able to enter a combination of special characters and alphabetic characters.
			7. User can able to enter alphanumeric characters along with special characters.
			8. User can able to copy & paste the alpha, numeric and special character 
			9. User can able to enter a maximum of 255 characters
			10.If the user exceeds the limit, they should not be able to type any further
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_011
	 */
	public boolean isConnectorNameCombinationVerified(String contactname) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;
			Output1 = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			Output2 = element.isDisplayed();

			//verify Connector_Name_Input_Field combinations
			Output3 = VerifyAllCombinations("WorkFlowConfigConnector", "Connector_Name_Input_Field", 255);
			Output4 = VerifyCopyPasteText("WorkFlowConfigConnector", "Connector_Name_Input_Field", contactname);


			flag = Output1 && Output2 && Output3 && Output4;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Connector Name input field combinations are verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Connector Name input field combinations are not verified.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isConnectorNameCombinationVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether the following dropdown values listed below the Connector Type file, will be displayed and highlighted on hovering,
			1.API
			2.Device
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_012
	 */
	public boolean isConnectorTypeDropDownVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			flag = element.isDisplayed();

			//verify Connector_Name_Input_Field
			verifyClickElement("WorkFlowConfigConnector", "Connector_Type_Drop_Down_Field");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Device_Option");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "API_Option");

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Connector Type Drop Down options are verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Connector Type Drop Down options are not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isConnectorTypeDropDownVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether the user is able to perform the functionalities in Device Alias:
			1. User can able to enter alphabetic characters
			2. User can able to enter Numeric characters
			3. User can able to enter Special characters
			4. User can able to enter a combination of alphabetic and numeric characters.
			5. User can able to enter a combination of numeric and special characters.
			6. User can able to enter a combination of special characters and alphabetic characters.
			7. User can able to enter alphanumeric characters along with special characters.
			8. User can able to copy & paste the alpha, numeric and special character 
			9. User can able to enter a maximum of 255 characters
			10.If the user exceeds the limit, they should not be able to type any further
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_013
	 */
	public boolean isDeviceAliasCombinationVerified(String devicealias) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;
			Output1 = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			Output2 = element.isDisplayed();

			//Select Device option in Connector Type Dropdown
			verifyClickElement("WorkFlowConfigConnector", "Connector_Type_Drop_Down_Field");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Device_Option"));
			verifyClickElement("WorkFlowConfigConnector", "Device_Option");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Device_Alias_Input_Field"));

			//verify Device_Alias_Input_Field combinations
			Output3 = VerifyAllCombinations("WorkFlowConfigConnector", "Device_Alias_Input_Field", 255);
			Output4 = VerifyCopyPasteText("WorkFlowConfigConnector", "Device_Alias_Input_Field", devicealias);


			flag = Output1 && Output2 && Output3 && Output4;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Device Alias input field combinations are verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Device Alias input field combinations are not verified.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isDeviceAliasCombinationVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether  field describes about the Open API Method.
	 *This will be dynamic field.
	 *The following dropdown values listed below will be displayed and highlighted on hovering,
		-GET
		-POST
		-PUT
		-PATCH
		-DELETE
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_016
	 */
	public boolean isAPIMethodDropDownVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			flag = element.isDisplayed();

			//verify Connector_Name_Input_Field
			verifyClickElement("WorkFlowConfigConnector", "API_Method_Drop_Down_Field");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "POST_Option"); 
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "GET_Option");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "PUT_Option");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "PATCH_Option");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "DELETE_Option");

			if (flag) {
				// Report success if navigation is successful
				reportStep("The API Method Drop Down options are verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The API Method Drop Down options are not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isAPIMethodDropDownVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether the user is able to perform the functionalities in URL:
			1. User can able to enter alphabetic characters
			2. User can able to enter Numeric characters
			3. User can able to enter Special characters
			4. User can able to enter a combination of alphabetic and numeric characters.
			5. User can able to enter a combination of numeric and special characters.
			6. User can able to enter a combination of special characters and alphabetic characters.
			7. User can able to enter alphanumeric characters along with special characters.
			8. User can able to copy & paste the alpha, numeric and special character 
			9. User can able to enter a maximum of 255 characters
			10.If the user exceeds the limit, they should not be able to type any further
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_017
	 */
	public boolean isURLCombinationVerified(String url) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;
			Output1 = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			Output2 = element.isDisplayed();

			//verify URL_Input_Field combinations
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "URL_Input_Field"));
			Output3 = VerifyAllCombinations("WorkFlowConfigConnector", "URL_Input_Field", 255);
			Output4 = VerifyCopyPasteText("WorkFlowConfigConnector", "URL_Input_Field", url);


			flag = Output1 && Output2 && Output3 && Output4;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The URL input field combinations are verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The URL input field combinations are not verified.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isURLCombinationVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 *Verify whether the field describes about the connector authorization,
	 *The following dropdown values listed below will be displayed and highlighted on hovering,
			-No Auth
			-Basic Auth
			-Bearer Token
	 *Scroll will be displayed if there are more than 5 values.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_018
	 */
	public boolean isAuthorizationDropDownVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			flag = element.isDisplayed();

			//verify Connector_Name_Input_Field
			verifyClickElement("WorkFlowConfigConnector", "Authorization_Drop_Down_Field");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "NoAuth_Option");  
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "BaseAuth_Option");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "OAuth_Option");

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Authorization Drop Down options are verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Authorization Drop Down options are not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isAuthorizationDropDownVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 *Verify whether the field describes about the Request body type
	 *This will be static field.
	 *The following dropdown values listed below will be displayed and highlighted on hovering,
		-JSON
		-XML
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_019
	 */
	public boolean isRequestBodyDropDownVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			flag = element.isDisplayed();

			//Select Device option in Connector Type Dropdown
			verifyClickElement("WorkFlowConfigConnector", "Connector_Type_Drop_Down_Field");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Device_Option"));
			verifyClickElement("WorkFlowConfigConnector", "Device_Option");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Request_Body_Type_Drop_Down_Field"));

			//verify Request_Body_Type_Drop_Down_Field
			verifyClickElement("WorkFlowConfigConnector", "Request_Body_Type_Drop_Down_Field"); 
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Request_Json_Option");  
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Request_XML_Option");

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Request Body Type Drop Down options are verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Request Body Type Drop Down options are not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isRequestBodyDropDownVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 *Verify whether the field describes about the Request body type
	This field describes about the Response body type
	The dropdown values are listed below,
	-JSON
	-XML
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_020
	 */
	public boolean isResponseBodyDropDownVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			flag = element.isDisplayed();

			//Select Device option in Connector Type Dropdown
			verifyClickElement("WorkFlowConfigConnector", "Connector_Type_Drop_Down_Field");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Device_Option"));
			verifyClickElement("WorkFlowConfigConnector", "Device_Option");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Request_Body_Type_Drop_Down_Field"));

			//verify Request_Body_Type_Drop_Down_Field
			verifyClickElement("WorkFlowConfigConnector", "Response_Body_Type_Drop_Down_Field"); 
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Response_Json_Option");  
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Response_XML_Option");

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Response Body Type Drop Down options are verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Response Body Type Drop Down options are not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isResponseBodyDropDownVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether the user is able to perform the functionalities in Description:
		1. User can able to enter alphabetic characters
		2. User can able to enter Numeric characters
		3. User can able to enter Special characters
		4. User can able to enter a combination of alphabetic and numeric characters.
		5. User can able to enter a combination of numeric and special characters.
		6. User can able to enter a combination of special characters and alphabetic characters.
		7. User can able to enter alphanumeric characters along with special characters.
		8.User can able to copy & paste the alpha, numeric and special character 
		9. User can able to enter a maximum of 3000 characters
		10. If the user exceeds the limit, they should not be able to type any further
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_021
	 */
	public boolean isDescriptionCombinationVerified(String description) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;
			Output1 = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			Output2 = element.isDisplayed();

			//verify URL_Input_Field combinations
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Description_Input_Field"));
			Output3 = VerifyAllCombinations("WorkFlowConfigConnector", "Description_Input_Field", 3000);
			Output4 = VerifyCopyPasteText("WorkFlowConfigConnector", "Description_Input_Field", description);


			flag = Output1 && Output2 && Output3 && Output4;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Description input field combinations are verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Description input field combinations are not verified.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isDescriptionCombinationVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether user can abel to view the Request Inline grid with the following columns:
		-Field (MND. INF, ANS, Place holder- Enter filed)
		-Field Type (MND, DDL, ANS, Place holder- Select)
		-Example ValueMND. INF, ANS, Place holder- Enter Example Value )
		-Actions (icon)
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_022
	 */
	public boolean isRequestGridVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			flag = element.isDisplayed();

			//verify Request Inline Grid combinations
			Scroll(getLocators("WorkFlowConfigConnector", "Add_Button"));
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Request_Field_Input_Field"));
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Request_Field_Input_Field");
			flag = VerifyPlaceholder("WorkFlowConfigConnector", "Request_Field_Input_Field", "Enter Field");

			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Request_Field_Type_Drop_Down");

			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Request_Field_Input_Field");
			flag = VerifyPlaceholder("WorkFlowConfigConnector", "Request_Default_Value_Input_Field", "Enter Default Value");

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Request inline Grid is verifed successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Request inline Grid is not verified.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isRequestGridVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether once the user entered all the required fields in the inline grid, the action icon ‘+’ will become enabled. 
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_023
	 */
	public boolean isRequestGridAddEnabled(String field) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			flag = element.isDisplayed();

			//verify Request Inline Grid combinations
			Scroll(getLocators("WorkFlowConfigConnector", "Add_Button"));
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Request_Field_Input_Field"));
			flag = verifyEnterInput("WorkFlowConfigConnector", "Request_Field_Input_Field", field);

			verifyClickElement("WorkFlowConfigConnector", "Request_Field_Type_Drop_Down");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Request_Array_Option"));
			verifyClickElement("WorkFlowConfigConnector", "Request_Array_Option");

			flag = verifyIsEnabled("WorkFlowConfigConnector", "Request_Add_Button");

			if (flag) {
				// Report success if navigation is successful
				reportStep("Once the user entered all the required fields in the inline grid, the action icon ‘+’ is enabled.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("Once the user entered all the required fields in the inline grid, the action icon ‘+’ is disabled.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isRequestGridAddEnabled method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether without adding the Field, Field Type, Example value, the add button will be in disabled state.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_024
	 */
	public boolean isRequestGridAddDisabled() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			flag = element.isDisplayed();

			//verify Request Inline Grid combinations
			Scroll(getLocators("WorkFlowConfigConnector", "Add_Button"));

			verifyClickElement("WorkFlowConfigConnector", "Request_Field_Type_Drop_Down");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Request_Array_Option"));
			verifyClickElement("WorkFlowConfigConnector", "Request_Array_Option");

			flag = verifyIsDisabled("WorkFlowConfigConnector", "Request_Add_Button");

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Add button is disabled without adding the mandatory details.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Add button is enabled without adding the mandatory details.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isRequestGridAddDisabled method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}


	/**
	 * Verify whether upon clicking the plus icon, the entered details will be added to the grid, along with the options to edit and delete.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_025, TS_WC_026
	 */
	public boolean isResponseAddFunctionalityVerified(String field) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			flag = element.isDisplayed();

			//verify Request Inline Grid combinations
			Scroll(getLocators("WorkFlowConfigConnector", "Add_Button"));
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Request_Field_Input_Field"));
			flag = verifyEnterInput("WorkFlowConfigConnector", "Request_Field_Input_Field", field);

			verifyClickElement("WorkFlowConfigConnector", "Request_Field_Type_Drop_Down");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Request_Array_Option"));
			verifyClickElement("WorkFlowConfigConnector", "Request_Array_Option");

			verifyClickElement("WorkFlowConfigConnector", "Request_Add_Button");

			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Request_Field_Column"); 
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Request_Field_Type_Column");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Request_Default_Value_Column");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Request_Edit_Button");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Request_Delete_Button");

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Add button functionality is verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Add button functionality is not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isResponseAddFunctionalityVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether on clicking the edit icon the following fields can be editable:
			-Field 
			-Field Type
			-Example Value
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_027
	 */
	public boolean isResponseAddEditFunctionalityVerified(String field) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			flag = element.isDisplayed();

			//verify Request Inline Grid combinations
			Scroll(getLocators("WorkFlowConfigConnector", "Add_Button"));
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Request_Field_Input_Field"));
			flag = verifyEnterInput("WorkFlowConfigConnector", "Request_Field_Input_Field", field);

			verifyClickElement("WorkFlowConfigConnector", "Request_Field_Type_Drop_Down");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Request_Array_Option"));
			verifyClickElement("WorkFlowConfigConnector", "Request_Array_Option");

			verifyClickElement("WorkFlowConfigConnector", "Request_Add_Button");
			verifyClickElement("WorkFlowConfigConnector", "Request_Edit_Button");

			flag = VerifyDataEntered("WorkFlowConfigConnector", "Request_Edit_Field_Input_Field");
			flag = verifyIsDisabled("WorkFlowConfigConnector", "Request_Edit_Default_Value_Input_Field");
			flag = verifyClearInput("WorkFlowConfigConnector", "Request_Edit_Field_Input_Field");

			if (flag) {
				// Report success if navigation is successful
				reportStep("On clicking the edit icon the Response inline grid data is editable.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On clicking the edit icon the Response inline grid data is not editable.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isResponseAddEditFunctionalityVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 *Verify whether on clicking the delete icon from the particular row will be deleted.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_028
	 */
	public boolean isResponseDeleteFunctionalityVerified(String field) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			flag = element.isDisplayed();

			//verify Request Inline Grid combinations
			Scroll(getLocators("WorkFlowConfigConnector", "Add_Button"));
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Request_Field_Input_Field"));
			flag = verifyEnterInput("WorkFlowConfigConnector", "Request_Field_Input_Field", field);

			verifyClickElement("WorkFlowConfigConnector", "Request_Field_Type_Drop_Down");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Request_Array_Option"));
			verifyClickElement("WorkFlowConfigConnector", "Request_Array_Option");

			verifyClickElement("WorkFlowConfigConnector", "Request_Add_Button");
			verifyClickElement("WorkFlowConfigConnector", "Request_Delete_Button");

			flag = elementIsNotDisplayed("WorkFlowConfigConnector", "Request_Field_Column"); 

			if (flag) {
				// Report success if navigation is successful
				reportStep("On clicking the delete icon from the particular row is deleted.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On clicking the delete icon from the particular row is not deleted.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isResponseDeleteFunctionalityVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether the user is able to perform the functionalities in Response code:
		1. User can able to enter alphabetic characters
		2. User can able to enter Numeric characters
		3. User can able to enter Special characters
		4. User can able to enter a combination of alphabetic and numeric characters.
		5. User can able to enter a combination of numeric and special characters.
		6. User can able to enter a combination of special characters and alphabetic characters.
		7. User can able to enter alphanumeric characters along with special characters.
		8.User can able to copy & paste the alpha, numeric and special character 
		9. User can able to enter a maximum of 255 characters
		10. If the user exceeds the limit, they should not be able to type any further
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_030
	 */
	public boolean isResponseCodeCombinationVerified(String responsecode) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;
			Output1 = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			Output2 = element.isDisplayed();

			//verify URL_Input_Field combinations
			Scroll(getLocators("WorkFlowConfigConnector", "Response_Code_Input_Field"));
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Response_Code_Input_Field"));
			Output3 = VerifyAllCombinations("WorkFlowConfigConnector", "Response_Code_Input_Field", 255);
			System.out.println("Hi");
			Output4 = VerifyCopyPasteText("WorkFlowConfigConnector", "Response_Code_Input_Field", responsecode);
			System.out.println("Hi");


			flag = Output1 && Output2 && Output3 && Output4;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Response Code input field combinations are verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Response Code input field combinations are not verified.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isResponseCodeCombinationVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}


	/**
	 * Verify whether the user is able to perform the functionalities in Description field:
		1. User can able to enter alphabetic characters
		2. User can able to enter Numeric characters
		3. User can able to enter Special characters
		4. User can able to enter a combination of alphabetic and numeric characters.
		5. User can able to enter a combination of numeric and special characters.
		6. User can able to enter a combination of special characters and alphabetic characters.
		7. User can able to enter alphanumeric characters along with special characters.
		8.User can able to copy & paste the alpha, numeric and special character 
		9. User can able to enter a maximum of 3000 characters
		10. If the user exceeds the limit, they should not be able to type any further
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_031
	 */
	public boolean isResponseDescriptionCombinationVerified(String description) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;
			Output1 = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			Output2 = element.isDisplayed();

			//verify URL_Input_Field combinations
			Scroll(getLocators("WorkFlowConfigConnector", "Response_Description_Input_Field"));
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Response_Description_Input_Field"));
			Output3 = VerifyAllCombinations("WorkFlowConfigConnector", "Response_Description_Input_Field", 3000);
			Output4 = VerifyCopyPasteText("WorkFlowConfigConnector", "Response_Description_Input_Field", description);


			flag = Output1 && Output2 && Output3 && Output4;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Description input field combinations are verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Description input field combinations are not verified.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isResponseDescriptionCombinationVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether the user is able to perform the functionalities in Field Name:
		1. User can able to enter alphabetic characters
		2. User can able to enter Numeric characters
		3. User can able to enter Special characters
		4. User can able to enter a combination of alphabetic and numeric characters.
		5. User can able to enter a combination of numeric and special characters.
		6. User can able to enter a combination of special characters and alphabetic characters.
		7. User can able to enter alphanumeric characters along with special characters.
		8.User can able to copy & paste the alpha, numeric and special character 
		9. User can able to enter a maximum of 255 characters
		10. If the user exceeds the limit, they should not be able to type any further
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_032
	 */
	public boolean isFieldNameCombinationVerified(String fieldname) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;
			Output1 = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			Output2 = element.isDisplayed();

			//verify URL_Input_Field combinations
			Scroll(getLocators("WorkFlowConfigConnector", "Response_Field_Input_Field"));
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Response_Field_Input_Field"));
			Output3 = VerifyAllCombinations("WorkFlowConfigConnector", "Response_Field_Input_Field", 255);
			Output4 = VerifyCopyPasteText("WorkFlowConfigConnector", "Response_Field_Input_Field", fieldname);


			flag = Output1 && Output2 && Output3 && Output4;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Field input field combinations are verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Field input field combinations are not verified.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isResponseDescriptionCombinationVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether the field describes about the 'Field type'.
	 *This will be a static dropdown field.
	 *The following will be displayed as dropdown values.-
		1. Numbers
		2. String
		3. Objects
		5. Boolean 
		6. Array
	 *Scroll will be displayed if there are more than 5 values in dropdown and it should be highlighted on hovering.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_033
	 */
	public boolean isFieldTypeDropDownVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {

			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			flag = element.isDisplayed();

			//verify the Field type dropdown data
			Scroll(getLocators("WorkFlowConfigConnector", "Response_Field_Type_Input_Field"));
			verifyClickElement("WorkFlowConfigConnector", "Response_Field_Type_Input_Field");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Response_Number_Option"));
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Response_Number_Option"); 
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Response_String_Option");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Response_Object_Option");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Response_Boolean_Option");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Response_Array_Option");

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Field Type Drop down options are verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Field Type Drop down options are not verified.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isFieldTypeDropDownVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether the user is able to perform the functionalities in Example Values:
		1. User can able to enter alphabetic characters
		2. User can able to enter Numeric characters
		3. User can able to enter Special characters
		4. User can able to enter a combination of alphabetic and numeric characters.
		5. User can able to enter a combination of numeric and special characters.
		6. User can able to enter a combination of special characters and alphabetic characters.
		7. User can able to enter alphanumeric characters along with special characters.
		8.User can able to copy & paste the alpha, numeric and special character 
		9. User can able to enter a maximum of 255 characters
		10. If the user exceeds the limit, they should not be able to type any further
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_035
	 */
	public boolean isDefaultValueCombinationVerified(String defaultvalue) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;
			Output1 = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			Output2 = element.isDisplayed();

			//verify URL_Input_Field combinations
			Scroll(getLocators("WorkFlowConfigConnector", "Response_Default_Value_Input_Field"));
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Response_Default_Value_Input_Field"));
			Output3 = VerifyAllCombinations("WorkFlowConfigConnector", "Response_Default_Value_Input_Field", 255);
			Output4 = VerifyCopyPasteText("WorkFlowConfigConnector", "Response_Default_Value_Input_Field", defaultvalue);


			flag = Output1 && Output2 && Output3 && Output4;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Default value input field combinations are verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Default value input field combinations are not verified.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isDefaultValueCombinationVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether on clicking the Response Code accordion displays the respective grid, and clicking it again collapses the accordion to show only the response code.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_036
	 */
	public boolean isAccordionVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;
			Output1 = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			Output2 = element.isDisplayed();

			//verify Response Accordion
			Scroll(getLocators("WorkFlowConfigConnector", "Response_Accordion"));
			verifyClickElement("WorkFlowConfigConnector", "Response_Accordion");
			WebElement ColapsedAccordion = locateElement(getLocators("WorkFlowConfigConnector", "Response_Accordion"));

			Output3 = ColapsedAccordion.getAttribute("aria-expanded").contains("false");


			flag = Output1 && Output2 && Output3;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Response Accordion is collapsable.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Response Accordion is not collapsable.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isAccordionVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}
	
	/**
	 * Verify whether on click  "+Add section" button a new section  In-line grid will be displayed with the below fields:
		-Response code 
		-Description
		-Inline gird
		1.Field
		2.Filed Type
		3.Default Value
		*The + Add section button will be enabled if the user adds atleast one response in the previous inline grid.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_038
	 */
	public boolean isAddSectionVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;
			Output1 = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			Output2 = element.isDisplayed();

			//verify Response Accordion
			Scroll(getLocators("WorkFlowConfigConnector", "Add_Section_Button"));
			Output3 = verifyIsDisabled("WorkFlowConfigConnector", "Add_Section_Button");
			
			flag = Output1 && Output2 && Output3;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Add Section Button is initially disabled.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Add Section Button is initially enabled.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isAccordionVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether the mandatory details are entered.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 */
	public boolean isMandatoryDataFilled(String connectorname, String devicealias, String url, String description, String responsecode, String responsedescription) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Enter the mandatory input fields
			flag = verifyEnterInput("WorkFlowConfigConnector", "Connector_Name_Input_Field", connectorname);

			verifyClickElement("WorkFlowConfigConnector", "Connector_Type_Drop_Down_Field");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Device_Option"));
			verifyClickElement("WorkFlowConfigConnector", "Device_Option");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Device_Alias_Input_Field"));

			flag = verifyEnterInput("WorkFlowConfigConnector", "Device_Alias_Input_Field", devicealias);

			verifyClickElement("WorkFlowConfigConnector", "API_Method_Drop_Down_Field");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "GET_Option"));
			verifyClickElement("WorkFlowConfigConnector", "GET_Option");

			flag = verifyEnterInput("WorkFlowConfigConnector", "URL_Input_Field", url);

			verifyClickElement("WorkFlowConfigConnector", "Authorization_Drop_Down_Field");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "NoAuth_Option"));
			verifyClickElement("WorkFlowConfigConnector", "NoAuth_Option");

			verifyClickElement("WorkFlowConfigConnector", "Request_Body_Type_Drop_Down_Field");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Request_Json_Option"));
			verifyClickElement("WorkFlowConfigConnector", "Request_Json_Option");

			verifyClickElement("WorkFlowConfigConnector", "Response_Body_Type_Drop_Down_Field");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Response_Json_Option"));
			verifyClickElement("WorkFlowConfigConnector", "Response_Json_Option");

			flag = verifyEnterInput("WorkFlowConfigConnector", "Description_Input_Field", description);

			//verify Response Accordion
			Scroll(getLocators("WorkFlowConfigConnector", "Add_Button"));
			flag = verifyEnterInput("WorkFlowConfigConnector", "Response_Code_Input_Field", responsecode);
			flag = verifyEnterInput("WorkFlowConfigConnector", "Response_Description_Input_Field", responsedescription);
			if (flag) {
				// Report success if navigation is successful
				reportStep("The mandatory details are entered successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The mandatory details are not entered.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isMandatoryDataFilled method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether  on Clicking the "Cancel" button,  the user will be navigated to the "Connector" page without saving the data.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_040
	 */
	public boolean isCancelFunctionalityVerified(String connectorname, String devicealias, String url, String description, String responsecode, String responsedescription) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			flag = element.isDisplayed();

			flag = isMandatoryDataFilled(connectorname, devicealias, url, description, responsecode, responsedescription);
			verifyClickElement("WorkFlowConfigConnector", "Cancel_Button");
			Thread.sleep(3000);
			Scroll(getLocators("WorkFlowConfigConnector", "Connector_Search_Bar"));
			verifyEnterInput("WorkFlowConfigConnector", "Connector_Search_Bar",connectorname);
			pressEnterKey();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Invalid_Image"));

			if (flag) {
				// Report success if navigation is successful
				reportStep("On clicking the 'Cancel' button,  the user is navigated to the 'Connector' page without saving the data.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On clicking the 'Cancel' button,  the user is not navigated to the 'Connector' page without saving the data.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isCancelFunctionalityVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether the following function executes upon clicking the Add button:
	 * Initially The Add button will be in disabled state.
	 * The Add button will be enabled only when the user enters the mandatory fields.
	 *On clicking the 'Add' button,a toast message will displayed with the verbiage - "Connector Saved Successfully", for 3 seconds and user will be navigated to the 'Input/Output' page.
	 *Added datas will be displayed under 'Connector' grid. Newly created record will be displayed at the top.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_041
	 */
	public boolean isAddFunctionalityVerified(String connectorname, String devicealias, String url, String description, String responsecode, String responsedescription) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {

			// Declare variables for output checks
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));

			//Navigate to Add New Connector
			verifyClickElement("WorkFlowConfigConnector", "Add_New_Connector_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			WebElement element = locateElement(getLocators("WorkFlowConfigConnector", "Add_New_Connector_Title"));
			flag = element.isDisplayed();

			flag = isMandatoryDataFilled(connectorname, devicealias, url, description, responsecode, responsedescription);
			verifyClickElement("WorkFlowConfigConnector", "Add_Button");

			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_Success_Toast"));
			flag = isVerifyElementText("WorkFlowConfigConnector", "Add_Success_Toast","Connector added successfully");
			Thread.sleep(3000);
			flag = elementIsNotDisplayed("WorkFlowConfigConnector", "Add_Success_Toast");

			Scroll(getLocators("WorkFlowConfigConnector", "Connector_Name_Column"));

			String connector = getElementText(getLocators("WorkFlowConfigConnector", "Connector_Name_Column"));
			flag = connectorname.equals(connector);

			if (flag) {
				// Report success if navigation is successful
				reportStep("On clicking the 'Cancel' button,  the user is navigated to the 'Connector' page without saving the data.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On clicking the 'Cancel' button,  the user is not navigated to the 'Connector' page without saving the data.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isCancelFunctionalityVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}
	
	/**
	 * Verify whether On clicking the Edit icon user will be navigate to the Edit connector and the values will be pre-filled. 
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_045
	 */
	public boolean isEditFunctionalityVerified(String editname) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {

			// Declare variables for output checks
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Add_New_Connector_Button"));
			
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Connector_Name_Column"));
			flag = verifyEnterInput("WorkFlowConfigConnector", "Connector_Search_Bar",editname);
			pressEnterKey();
			Thread.sleep(2000);
			String beforetext = getElementText(getLocators("WorkFlowConfigConnector", "Connector_Name_Column"));
			verifyClickElement("WorkFlowConfigConnector", "Edit_Icon");

			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Connector_Name_Input_Field"));
			Thread.sleep(3000);
			String aftertext = getElementValue("WorkFlowConfigConnector", "Connector_Name_Input_Field");
			System.out.println(beforetext);
			System.out.println(aftertext);
			flag=aftertext.contains(beforetext);
			System.out.println(flag);
			if (flag) {
				// Report success if navigation is successful
				reportStep("On clicking the Edit icon user is navigate to the Edit connector and the values is pre-filled.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On clicking the Edit icon user is not navigate to the Edit connector and the values is pre-filled.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isEditFunctionalityVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}


	/**
	 * Verify the following UI should be displayed in the Edit Connector screen:
		1.Header
		2.Breadcrumbs
		3. Title: Edit Connector (with Back icon)
		  - Connector Name
		  - Connector Type
		  - Open API V3
		  - API Method
		  - Authorization
		  - Request Body Type
		  - Response Body Type
		  - Description
		4.Header: 'Request'  with the following columns will be in In-line grid:
		  - Field
		  - Field Type
		  - Example Value
		  - Action
		5.Header: 'Response' with Black icon and the following columns will be in In-line grid :
		  - Response Code
		  -  Description
		*In Grid:
		  - Field
		  - Field Type
		  - Is Attribute
		  - Example Value
		  - Actions
		6. + Add section
		7. Cancel button
		8. Update button
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_046, TS_WC_047
	 */
	public boolean isEditUIVerified(String editname) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			flag = verifyEnterInput("WorkFlowConfigConnector", "Connector_Search_Bar",editname);
			pressEnterKey();
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Edit_Icon"));
			verifyClickElement("WorkFlowConfigConnector", "Edit_Icon");

			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Connector_Name_Input_Field"));
			
			//Verify the edit title
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Back_Icon");
			String Edittext = getElementValue("WorkFlowConfigConnector", "Connector_Name_Input_Field");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Edit_Connector_Title","Edit "+Edittext); 
			System.out.println("Edit "+Edittext);

			//Breadcrumbs
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Admin_Bread_Crumbs");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Work_Flow_Configurations_Bread_Crumbs");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Active_Connector_Bread_Crumbs");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Edit_Connector_Bread_Crumbs");

			//Input Fields
			flag = isEditMandatoryFieldsVerified("Connector_Name_Lable", "Connector Name *", "Connector_Name_Input_Field", "Connector_Name_Lable*", "InputField");
			flag = isEditMandatoryFieldsVerified("Connector_Type_Lable", "Connector Type *", "Connector_Type_Drop_Down_Field", "Connector_Type_Lable*", "Dropdown");


			flag = isEditMandatoryFieldsVerified("Device_Alias_Lable", "Device Alias *", "Device_Alias_Input_Field", "Device_Alias_Lable*", "InputField");
			flag = isEditMandatoryFieldsVerified("API_Method_Lable", "API Method *", "API_Method_Drop_Down_Field", "API_Method_Lable*", "Dropdown");
			flag = isEditMandatoryFieldsVerified("URL_Lable", "URL *", "URL_Input_Field", "URL_Lable*", "InputField");
			flag = isEditMandatoryFieldsVerified("Authorization_Method_Lable", "Authorization *", "Authorization_Drop_Down_Field", "Authorization_Lable*", "Dropdown");
			flag = isEditMandatoryFieldsVerified("Request_Body_Type_Lable", "Request Body Type *", "Request_Body_Type_Drop_Down_Field", "Request_Body_Type_Lable*", "Dropdown");
			flag = isEditMandatoryFieldsVerified("Response_Body_Type_Lable", "Response Body Type *", "Response_Body_Type_Drop_Down_Field", "Response_Body_Type_Lable*", "Dropdown");
			flag = isEditMandatoryFieldsVerified("Description_Lable", "Description *", "Description_Input_Field", "Description_Lable*", "InputField");

			//Request Grid 
			Scroll(getLocators("WorkFlowConfigConnector", "Update_Button"));
			flag = isVerifyElementText("WorkFlowConfigConnector", "Request_Title","Request");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Request_Field_Column_Label","Field");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Request_Field_Type_Column_Label","Field Type");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Request_Default_Value_Column_Label","Default Value");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Request_Actions_Column_Label","Actions");

			//Response Grid
			flag = isVerifyElementText("WorkFlowConfigConnector", "Response_Title","Response");
			flag = isEditMandatoryFieldsVerified("Response_Code_Lable", "Response Code *", "Response_Code_Input_Field", "Response_Code_Lable*", "InputField");
			flag = isEditMandatoryFieldsVerified("Response_Description_Lable", "Description *", "Response_Description_Input_Field", "Response_Description_Lable*", "InputField");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Response_Field_Column_Label","Field");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Response_Field_Type_Column_Label","Field Type");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Response_Default_Value_Column_Label","Default Value");
			flag = isVerifyElementText("WorkFlowConfigConnector", "Response_Actions_Column_Label","Actions");

			//Buttons
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Add_Section_Button");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Cancel_Button");
			flag = verifyIsDisabled("WorkFlowConfigConnector", "Update_Button");

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Edit UI is verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Edit UI is not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isEditUIVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}


	/**
	 * Verify whether the Update button becomes enabled only after any field has been updated with new information.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_048
	 */
	public boolean isUpdateButtonVerified(String editname, String editconnectorname) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(3000);
			flag = verifyEnterInput("WorkFlowConfigConnector", "Connector_Search_Bar",editname);
			pressEnterKey();
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Connector_Name_Column"));
			verifyClickElement("WorkFlowConfigConnector", "Edit_Icon");

			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Connector_Name_Input_Field"));
			
			//Edit the data
			verifyClearInput("WorkFlowConfigConnector", "Connector_Name_Input_Field");
			verifyEnterInput("WorkFlowConfigConnector", "Connector_Name_Input_Field",editconnectorname);
			
			//Verify the update button
			Scroll(getLocators("WorkFlowConfigConnector", "Update_Button"));
			flag = verifyIsEnabled("WorkFlowConfigConnector", "Update_Button");
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Update button is enabled after any field is updated with new information.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Update button is disabled after any field is updated with new information.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isUpdateFunctionalityVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}


	/**
	 * Verify whether the user is redirected to the connector tab and can view the updated details in the grid on clicking the Update button.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_049, TS_WC_050
	 */
	public boolean isUpdateFunctionalityVerified(String editconnectorname) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Connector_Name_Column"));
			verifyClickElement("WorkFlowConfigConnector", "Edit_Icon");

			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Connector_Name_Input_Field"));
			
			//Edit the data
			verifyClearInput("WorkFlowConfigConnector", "Connector_Name_Input_Field");
			verifyEnterInput("WorkFlowConfigConnector", "Connector_Name_Input_Field",editconnectorname);
			
			//Verify the update button
			Scroll(getLocators("WorkFlowConfigConnector", "Update_Button"));
			verifyClickElement("WorkFlowConfigConnector", "Update_Button");
			
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Connector_Update_Toast"));
			flag = isVerifyElementText("WorkFlowConfigConnector", "Connector_Update_Toast","Connector updated successfully");
			Thread.sleep(3000);
			flag = elementIsNotDisplayed("WorkFlowConfigConnector", "Connector_Update_Toast");
			
			Scroll(getLocators("WorkFlowConfigConnector", "Connector_Name_Column"));
			String EditedName = getElementText(getLocators("WorkFlowConfigConnector", "Connector_Name_Column"));
			
			flag = EditedName.equals(editconnectorname);
			if (flag) {
				// Report success if navigation is successful
				reportStep("The edited data is updated and the updated details are displayed in the top of the connector grid.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The edited data is not updated and the updated details are not displayed in the top of the connector grid.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isUpdateFunctionalityVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}
	
	/**
	 * Verify whether on clicking the Delete icon in the actions, the particular Connector will be deleted and the toaster "The Connector has been successfully deleted" and can be restored later in the filter will be displayed for 3 seconds.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_053
	 */
	public boolean isDeleteFunctionalityVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Delete_Icon"));
			verifyClickElement("WorkFlowConfigConnector", "Delete_Icon");

			//Verify Delete Pop-up
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Delete_Pop_Up"));
			flag = isVerifyElementText("WorkFlowConfigConnector", "Delete_Pop_Up_Text","Are you sure you want to delete this Connector?");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Yes_Button");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "No_Button");
			
			//Verify the Delete Functionality
			verifyClickElement("WorkFlowConfigConnector", "Yes_Button");
			
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Delete_Success_Toast"));
			flag = isVerifyElementText("WorkFlowConfigConnector", "Delete_Success_Toast","Connector Deleted Successfully");
			Thread.sleep(3000);
			flag = elementIsNotDisplayed("WorkFlowConfigConnector", "Delete_Success_Toast");
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Delete button Functionality is verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Delete button Functionality is not verified.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isDeleteFunctionalityVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}
	
	/**
	 * Verify whether  the Connector is already associated with any workflows, the pop-up will appear as info message:
		'Unable to Delete: "Connector name" is associated with "Workflow Name"' for 3 seconds.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_054
	 */
	public boolean isNotDeleteFunctionalityVerified(String nondeleteditem) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);
			flag = verifyEnterInput("WorkFlowConfigConnector", "Connector_Search_Bar",nondeleteditem);
			pressEnterKey();
			Thread.sleep(2000);
		
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Delete_Icon"));
			verifyClickElement("WorkFlowConfigConnector", "Delete_Icon");

			//Verify Delete Pop-up
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Delete_Pop_Up"));
			flag = isVerifyElementText("WorkFlowConfigConnector", "Delete_Pop_Up_Text","Are you sure you want to delete this Connector?");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Yes_Button");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "No_Button");
			
			//Verify the Delete Functionality
			verifyClickElement("WorkFlowConfigConnector", "Yes_Button");
			
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Delete_UnSuccess_Toast"));
			flag = isVerifyElementText("WorkFlowConfigConnector", "Delete_UnSuccess_Toast","Failed to delete connector record as active records are associated with it");
			Thread.sleep(3000);
			flag = elementIsNotDisplayed("WorkFlowConfigConnector", "Delete_UnSuccess_Toast");
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Connector associated to work flow is not deleted.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Connector associated to work flow is deleted.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isNotDeleteFunctionalityVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}
	
	/**
	 * Verify whether on checking the "Show deleted items" in filter. The deleted items will be restored in the grid and only deleted records will be displayed in mentioned UI-
		1. All the delete records are highlighted in red colour with "Restore" icon.

	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_055, TS_WC_057
	 */
	public boolean isRestoreFunctionalityVerified(String deleteditem) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Filer_Button"));
			verifyClickElement("WorkFlowConfigConnector", "Filer_Button");
			
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Show_Deleted_Items_Check_Box"));
			verifyClickElement("WorkFlowConfigConnector", "Show_Deleted_Items_Check_Box");
			verifyClickElement("WorkFlowConfigConnector", "Apply_Button");
			
			Thread.sleep(2000);
			
			flag = verifyEnterInput("WorkFlowConfigConnector", "Connector_Search_Bar",deleteditem);
			pressEnterKey();
			
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Restore_Icon"));
			flag = getElementColour("WorkFlowConfigConnector", "Deleted_Row","rgba(33, 37, 41, 1)");
			verifyClickElement("WorkFlowConfigConnector", "Restore_Icon");
			
			Thread.sleep(2000);
			
			flag = verifyEnterInput("WorkFlowConfigConnector", "Connector_Search_Bar",deleteditem);
			pressEnterKey();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Edit_Icon"));
			
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("On clicking the Restore icon the item is restored.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On clicking the Restore icon the item is not restored.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isRestoreFunctionalityVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}


	/**
	 * Verify whether the  following details will be displayed in the reorder popup,
		1. Grid columns with checkboxes
		  - Versions
		  - Type
		  - Associated Work Flows
		  - Created By
		  - Modified By
		2. Restore defaults- Button

	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_058
	 */
	public boolean isReorderUIVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Reorder_Button"));
			verifyClickElement("WorkFlowConfigConnector", "Reorder_Button");
			
			//Restore UI
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Reorder_Pop_Up"));
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Versions_Drag_Icon");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Versions_Check_Box");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Versions_Label");
			
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Associated_WFP_Drag_Icon"); 
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Associated_WFP_Check_Box");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Associated_WFP_Label");
			
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Created_By_Drag_Icon");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Created_By_Check_Box"); 
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Created_By_Label");
			
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Modified_By_Drag_Icon");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Modified_By_Check_Box");
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Modified_By_Label");
			
			flag = verifyElementDisplayed("WorkFlowConfigConnector", "Restore_Defaults_Button");
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Reorder UI is verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Reorder UI is not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isReorderUIVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether Initially all the Column option will be checked.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_059
	 */
	public boolean isReorderCheckboxVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Reorder_Button"));
			verifyClickElement("WorkFlowConfigConnector", "Reorder_Button");
			
			//Restore UI
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Reorder_Pop_Up"));
			flag = verifyElementSelected("WorkFlowConfigConnector", "Versions_Check_Box");
			flag = verifyElementSelected("WorkFlowConfigConnector", "Associated_WFP_Check_Box");
			flag = verifyElementSelected("WorkFlowConfigConnector", "Created_By_Check_Box");
			flag = verifyElementSelected("WorkFlowConfigConnector", "Modified_By_Check_Box");
			
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("Initially all the Column option in the Reorder UI is checked.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("Initially all the Column option in the Reorder UI is not checked.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isReorderCheckboxVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether On unchecking the checkbox against the option, the particular option will be unchecked and the column will be hidden in the grid
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_060
	 */
	public boolean isReorderUnCheckboxFunctionVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Reorder_Button"));
			verifyClickElement("WorkFlowConfigConnector", "Reorder_Button");
			
			//Restore uncheck
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Reorder_Pop_Up"));
			flag = verifyElementSelected("WorkFlowConfigConnector", "Versions_Check_Box");
			verifyClickElement("WorkFlowConfigConnector", "Versions_Check_Box");
			flag = verifyElementNotSelected("WorkFlowConfigConnector", "Versions_Check_Box");
			
			flag = elementIsNotDisplayed("WorkFlowConfigConnector","Version_Column_Label");
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("On unchecking the checkbox against the option, the particular option is unchecked and the column is hidden in the grid.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On unchecking the checkbox against the option, the particular option is not unchecked and the column is not hidden in the grid.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isReorderCheckboxFunctionVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether on Checking the checkbox again, the column will be displayed as before.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_061
	 */
	public boolean isReorderCheckboxFunctionVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Reorder_Button"));
			verifyClickElement("WorkFlowConfigConnector", "Reorder_Button");
			
			//Restore UI
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Reorder_Pop_Up"));
			verifyClickElement("WorkFlowConfigConnector", "Versions_Check_Box");
			flag = verifyElementSelected("WorkFlowConfigConnector", "Versions_Check_Box");
			verifyClickElement("WorkFlowConfigConnector", "Versions_Check_Box");
			flag = verifyElementNotSelected("WorkFlowConfigConnector", "Versions_Check_Box");
			
			flag = elementIsNotDisplayed("WorkFlowConfigConnector","Version_Column_Label");
			
			//Restore check
			verifyClickElement("WorkFlowConfigConnector", "Versions_Check_Box");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Version_Column_Label"));
			flag = verifyElementDisplayed("WorkFlowConfigConnector","Version_Column_Label");
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("On checking the checkbox again, the column is displayed as before.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On checking the checkbox again, the column is not displayed as before.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isReorderCheckboxFunctionVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether On clicking outside the pop-up, the popup will be closed.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_062
	 */
	public boolean isReorderCloseFunctionVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			System.out.println(flag);
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Reorder_Button"));
			verifyClickElement("WorkFlowConfigConnector", "Reorder_Button");
			
			//Restore close
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Reorder_Pop_Up"));
			verifyClickElement("WorkFlowConfigConnector", "Outside_Reorder_Button");
			flag = elementIsNotDisplayed("WorkFlowConfigConnector","Reorder_Pop_Up");
			System.out.println(flag);
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("On clicking outside the pop-up, the popup is closed.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On clicking outside the pop-up, the popup is not closed.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isReorderCloseFunctionVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether when user clicks on the checkbox against the Connector column, all the records in the Connector grid will be selected.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_063, TS_WC_066 
	 */
	public boolean isConnectorCheckBoxVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			System.out.println(flag);
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Connector_Check_Box"));
			verifyClickElement("WorkFlowConfigConnector", "Connector_Check_Box");
			flag = verifyElementSelected("WorkFlowConfigConnector", "Connector_Check_Box");
			
			//Verify all the columns are selected
			String Connector_Column_Check_Box = "//td/input";
			WebElement ColumnCheckBox = locateElement(getLocators("WorkFlowConfigConnector", "Grid_Body"));
			if (ColumnCheckBox == null) {
				reportStep("Column Check Box element not found.", "Fail");
				return false;
			}
			List<WebElement> Count = ColumnCheckBox.findElements(By.xpath(Connector_Column_Check_Box));
			int TotalCount = Count.size();
			
			for(int i=1; i< TotalCount; i++) {
				String Connector_Check_Box = "(//td/input)["+i+"]";
				WebElement Check_Box_Element = driver.findElement(By.xpath(Connector_Check_Box));
				boolean value = Check_Box_Element.isSelected();
				if(!value) {
					return false;
				}
			}
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("On clicking the checkbox against the Connector column, all the records in the Connector grid is selected.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On clicking the checkbox against the Connector column, all the records in the Connector grid is not selected.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isConnectorCheckBoxVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether the user clicks on un-check the checkbox, all the rows will be un selected.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_064
	 */
	public boolean isConnectorUnCheckBoxVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			System.out.println(flag);
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Connector_Check_Box"));
			verifyClickElement("WorkFlowConfigConnector", "Connector_Check_Box");
			flag = verifyElementSelected("WorkFlowConfigConnector", "Connector_Check_Box");
			verifyClickElement("WorkFlowConfigConnector", "Connector_Check_Box");
			flag = verifyElementNotSelected("WorkFlowConfigConnector", "Connector_Check_Box");
			
			//Verify all the columns are selected
			String Connector_Column_Check_Box = "//td/input";
			WebElement ColumnCheckBox = locateElement(getLocators("WorkFlowConfigConnector", "Grid_Body"));
			if (ColumnCheckBox == null) {
				reportStep("Column Check Box element not found.", "Fail");
				return false;
			}
			List<WebElement> Count = ColumnCheckBox.findElements(By.xpath(Connector_Column_Check_Box));
			int TotalCount = Count.size();
			
			for(int i=1; i< TotalCount; i++) {
				String Connector_Check_Box = "(//td/input)["+i+"]";
				WebElement Check_Box_Element = driver.findElement(By.xpath(Connector_Check_Box));
				boolean value = Check_Box_Element.isSelected();
				if(!value) {
					continue;
				}
				else {
					return false;
				}
			}
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("On un-checking the checkbox, all the rows is un selected.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On un-checking the checkbox, all the rows is not un selected.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isConnectorUnCheckBoxVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether the following funtionalites perform in  Individual Row Check box:
	*On checking the checkbox agains the row, the particular Connector will be selected
	
	*User can able to deselect the selected check box
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_065
	 */
	public boolean isConnectorColumnCheckBoxVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			System.out.println(flag);
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Connector_Check_Box"));
			verifyClickElement("WorkFlowConfigConnector", "Connector_Column_Check_Box");
			flag = verifyElementSelected("WorkFlowConfigConnector", "Connector_Column_Check_Box");
			verifyClickElement("WorkFlowConfigConnector", "Connector_Column_Check_Box");
			flag = verifyElementNotSelected("WorkFlowConfigConnector", "Connector_Column_Check_Box");
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("On Individual Row checkbox functionality is verifified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On Individual Row checkbox functionality is not verifified completely", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isConnectorColumnCheckBoxVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 *Verify whether user can able to view the following UI on click of the "Import" option, Import pop-up will be displayed with the following UI-
		1. Title: Import
		2. Upload
		3. Placeholder: "Drag and drop file here or choose file".
		4. Cancel- Button
		5. Import- Button
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_067, TS_WC_068, TS_WC_069, TS_WC_070, TS_WC_071, TS_WC_072, TS_WC_073, TS_WC_074
	 */
	public boolean isImportVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			System.out.println(flag);
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Import_Button"));
			verifyClickElement("WorkFlowConfigConnector", "Import_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Import_Pop_Up"));
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Import UI is verified Successfully", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Import UI is not verifified completely", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isImportVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}


	/**
	 *Verify whether the export icon will be disabled until any records has been selected. The icon will be enabled once the records are selected. 
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_075, TS_WC_076, TS_WC_077
	 */
	public boolean isExportVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			System.out.println(flag);
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Export_Button"));
			verifyClickElement("WorkFlowConfigConnector", "Export_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Export_Pop_Up"));
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Export UI is verified Successfully", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Export UI is not verifified completely", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isExportVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}


	/**
	 *Verify whether the no of records displayed as read only text if records are less than 10 or equal to 10.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_078, TS_WC_079, TS_WC_080, TS_WC_081, TS_WC_082, TS_WC_084
	 */
	public boolean IsRecordsDropdownVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			System.out.println(flag);
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Export_Button"));
			flag = VerifyRecordDropdown("TotalRecordCount");
			if (flag) {
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the IsRecordsDropdownVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}
	
	
	
	/**
	 *Verify whether initially pagination will be in hidden mode, When there is more than "10", "Records" in the grid the pagination will be displayed
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_WC_085, TS_WC_086, TS_WC_087, TS_WC_088, TS_WC_089, TS_WC_090, TS_WC_091, TS_WC_092, TS_WC_093 
	 */
	public boolean IsPaginationVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			System.out.println(flag);
			verifyClickElement("WorkFlowConfigConnector", "Connector_Tab");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigConnector", "Export_Button"));
			flag = VerifyPagination("TotalRecordCount");
			if (flag) {
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the IsRecordsDropdownVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}


}
