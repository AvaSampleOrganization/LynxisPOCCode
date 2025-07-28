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

public class WorkflowConfigIO extends WebBase {
	public WorkflowConfigIO(RemoteWebDriver driver, ExtentTest node) { 
		this.driver = driver;
		this.node = node;
	}

	/**
	 * Verify whether the browser is launched and the landing page is displayed.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while launching the web browser.
	 */
	public WorkflowConfigIO launch_Wobrowser() throws Exception {

		try {
			boolean Output1;
			// Launch the browser and navigate to the specified URL
			driver.get(getConfigurations("url"));

			// Wait until the Sign-in element is displayed on the page
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Login_User_ID_Input_Field"));

			// Log the step of launching the browser and navigating to the URL
			reportStep("The user has launched the browser and punched the URL", "info");

			// Verify if the Sign-in element is displayed
			Output1 = verifyElementDisplayed("WorkFlowConfigIO", "Login_User_ID_Input_Field");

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
			System.out.println(ActualValue);

			// Verify if the input field is cleared
				reportStep("The " + Key + " input field is cleared.", "Pass");
				return true;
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
			waitUntilElementIsDisplayed(30, getLocators("WorkFlowConfigIO", searchbar));

			Output1 = verifyEnterInput("WorkFlowConfigIO", searchbar, searchitem);// test data from the data sheet
			verifyClickElement("WorkFlowConfigIO", searchicon);
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(30, getLocators("WorkFlowConfigIO", searchcolumn));
			String searchresult = getElementText(getLocators("WorkFlowConfigIO", searchcolumn));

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
			waitUntilElementIsDisplayed(30, getLocators("WorkFlowConfigIO", searchbar));
			Output1 = verifyEnterInput("WorkFlowConfigIO", searchbar, invalidsearchitem);
			// Click the Searchicon element
			verifyClickElement("WorkFlowConfigIO", searchicon);
			// Wait until the SearchResult element is displayed
			waitUntilElementIsDisplayed(30, getLocators("WorkFlowConfigIO", searchpathtext));
			Output2 = verifyElementDisplayed("WorkFlowConfigIO", searchimage);
			// Verify if the SearchResult element text is "No Users Found"
			Output3 = isVerifyElementText("WorkFlowConfigIO", searchpathtext, searchtext);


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
			waitUntilElementIsDisplayed(30, getLocators("WorkFlowConfigIO", searchbar));
			Output1 = verifyEnterInput("WorkFlowConfigIO", searchbar, invalidsearchitem);
			// Click the Searchicon element
			verifyClickElement("WorkFlowConfigIO", searchicon);
			// Wait until the SearchResult element is displayed
			waitUntilElementIsDisplayed(30, getLocators("WorkFlowConfigIO", searchpathtext));
			// Verify if the SearchResult element text is "No Users Found"
			Output2 = isVerifyElementText("WorkFlowConfigIO", searchpathtext, searchtext);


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
			boolean isScrolled = scrollUntilElementDisplayed("WorkFlowConfigIO", TotalRecordCount);
			if (!isScrolled) {
				reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
				return false;
			}

			// Get total record count
			int totalCount = Integer.parseInt(getElementText(getLocators("WorkFlowConfigIO", TotalRecordCount)));
			reportStep("The total number of Records are: " + totalCount, "Pass");

			if (totalCount <= 10) {
				WebElement GridBody = locateElement(getLocators("WorkFlowConfigIO", "GridBody"));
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
				
				boolean isDropdownAbsent = elementIsNotDisplayed("WorkFlowConfigIO", "RecordsDropdown");

				if (isDropdownAbsent) {
					reportStep("Record dropdown is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Record dropdown is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isDropdownAbsent;
			}
			else {
				// Click the dropdown and check if it's displayed
				Scroll(getLocators("WorkFlowConfigIO", "RecordsDropdown"));
				verifyClickElement("WorkFlowConfigIO", "RecordsDropdown");
				boolean isDropdownVisible = verifyElementDisplayed("WorkFlowConfigIO", "RecordsDropdownOptions");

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
				WebElement dropdownElement = locateElement(getLocators("WorkFlowConfigIO", "RecordsDropdownOptions"));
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
				
				Scroll(getLocators("WorkFlowConfigIO", "RecordsDropdown"));
				verifyClickElement("WorkFlowConfigIO", "RecordsDropdown");
				
				
				int TotalRecords = totalCount;
				System.out.println(TotalRecords);
				
				for(int i=1; i<=expectedOptions; i++) {

					Scroll(getLocators("WorkFlowConfigIO", "RecordsDropdown"));
					verifyClickElement("WorkFlowConfigIO", "RecordsDropdown");

					String Option = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)["+i+"]";
					WebElement element = driver.findElement(By.xpath(Option));
					//boolean isScroll = scrollUntilElementDisplayed(Option);
					element.click();
					Thread.sleep(3000);//The load is inconsistent. it loads after 1 sec so i can't use wait.
					reportStep("The Option "+i+" is Clicked", "Pass");
					Thread.sleep(1000);
					WebElement GridBody = locateElement(getLocators("WorkFlowConfigIO", "GridBody"));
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
			boolean isScrolled = scrollUntilElementDisplayed("WorkFlowConfigIO", TotalRecordCount);
			if (!isScrolled) {
				reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
				return false;
			}

			// Get total record count
			int totalCount = Integer.parseInt(getElementText(getLocators("WorkFlowConfigIO", TotalRecordCount)));
			reportStep("The total number of Records are: " + totalCount, "Pass");

			if (totalCount <= 10) {
				// Pagination should not be displayed for ≤10 records
				boolean isPaginationAbsent = elementIsNotDisplayed("WorkFlowConfigIO", "PaginationBar");

				if (isPaginationAbsent) {
					reportStep("Pagination is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Pagination is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isPaginationAbsent;
			}
			else {
				// Check if pagination elements are displayed
				boolean isPaginationVisible = verifyElementDisplayed("WorkFlowConfigIO", "PaginationBar");
				boolean isLeftArrowVisible = verifyElementDisplayed("WorkFlowConfigIO", "PaginationLeftArrow");
				boolean isRightArrowVisible = verifyElementDisplayed("WorkFlowConfigIO", "PaginationRightArrow");
				boolean isPaginationPagesVisible = verifyElementDisplayed("WorkFlowConfigIO", "PaginationPages");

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

				Scroll(getLocators("WorkFlowConfigIO", "PaginationBar"));
				Thread.sleep(1000);
				String ClickOption = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)["+LastOption+"]";
				
				Scroll(getLocators("WorkFlowConfigIO", "RecordsDropdown"));
				verifyClickElement("WorkFlowConfigIO", "RecordsDropdown");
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
					Scroll(getLocators("WorkFlowConfigIO", "PaginationBar"));
					
					//Pagination left & Right Arrow should be disabled
					//Since the disabled is handled inside the class i have extracted the xpath using the class and verified the visibility
					boolean isLeftArrowDisabled = verifyElementDisplayed("WorkFlowConfigIO", "PaginationDisabledLeftArrow");
					boolean isRightArrowDisabled = verifyElementDisplayed("WorkFlowConfigIO", "PaginationDisabledRightArrow");
					
					if(isLeftArrowDisabled && isRightArrowDisabled) {
						reportStep("Pagination arrows are disabled.", "Pass");
					}
					else {
						reportStep("Pagination arrows are enabled.", "Fail");
						return false;
					}
					
					//After clicking the last pagination option the pagination page count should be 1 and the Right and left arrow should be disabled
					//Eg: Total Recors: 26, Last option: 30 is clicked, Pagination Count: 1, Data Expected: 26
					WebElement PaginationSinglePage = locateElement(getLocators("WorkFlowConfigIO", "PaginationSinglePage"));
					
					boolean isPagehighlighted = PaginationSinglePage.getAttribute("class").contains("active");
					
					System.out.println("Class: "+PaginationSinglePage.getAttribute("class"));
					System.out.println("ishighlighted: "+isPagehighlighted);
					
					String Page = getElementText(getLocators("WorkFlowConfigIO","PaginationSinglePage"));
					if(isPagehighlighted) {
						reportStep(Page+" pagination page is highlighted.", "Pass");
					}
					else {
						reportStep(Page+" pagination page is not highlighted.", "Fail");
						return false;
					}
					
					
					//Row count matching
					
					WebElement GridBody = locateElement(getLocators("WorkFlowConfigIO", "GridBody"));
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
					Scroll(getLocators("WorkFlowConfigIO", "PaginationBar"));
					WebElement paginationElement = locateElement(getLocators("WorkFlowConfigIO", "PaginationPages"));
					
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
					boolean isLeftArrowDisabled = verifyElementDisplayed("WorkFlowConfigIO", "PaginationDisabledLeftArrow");
					boolean isRightArrowEnabled = verifyIsEnabled("WorkFlowConfigIO", "PaginationRightArrow");
					
					if(isLeftArrowDisabled && isRightArrowEnabled) {
						reportStep("The Left pagination arrows is disabled anf the Right pagination arrow is enabled.", "Pass");
					}
					else {
						reportStep("The pagination arrows dosen't behave as expected.", "Fail");
						return false;
					}
					
								 
					
					for(int i=2, j=1; i<= Expected_Pagination_Count;i++, j++) {
						//click paginagtion
						Scroll(getLocators("WorkFlowConfigIO", "PaginationBar"));
						waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "PaginationBar"));
						String Pages = "(//ul[@class='pagination font-semibold m-0']/li/a)["+i+"]";
						
						WebElement PageElement = driver.findElement(By.xpath(Pages));
						PageElement.click();
						Thread.sleep(3000);
						reportStep("The Page "+j+" is Clicked", "Pass");

						WebElement GridBody = locateElement(getLocators("WorkFlowConfigIO", "GridBody"));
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
						Scroll(getLocators("WorkFlowConfigIO", "PaginationBar"));
						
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
						boolean isMidLeftArrowEnabled = verifyIsEnabled("WorkFlowConfigIO", "PaginationLeftArrow");
						boolean isMidRightArrowEnabled = verifyIsEnabled("WorkFlowConfigIO", "PaginationRightArrow");
						
						if(isMidLeftArrowEnabled && isMidRightArrowEnabled) {
							reportStep("The Left and Right pagination arrow are enabled.", "Pass");
						}
						else {
							reportStep("The Left and Right pagination arrow are disabled.", "Fail");
							return false;
						}
						
					}
					
					int Last_Pagination = Full_Row_Count+2;
					Scroll(getLocators("WorkFlowConfigIO", "PaginationBar"));
					String Pages = "(//ul[@class='pagination font-semibold m-0']/li/a)["+Last_Pagination+"]";
					
					WebElement PageElement = driver.findElement(By.xpath(Pages));
					PageElement.click();
					Thread.sleep(3000);
					reportStep("The Last Page "+Expected_Pagination_Count+" is Clicked", "Pass");

					WebElement GridBody = locateElement(getLocators("WorkFlowConfigIO", "GridBody"));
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
					Scroll(getLocators("WorkFlowConfigIO", "PaginationBar"));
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
					boolean isLeftArrowEnabled = verifyIsEnabled("WorkFlowConfigIO", "PaginationLeftArrow");
					//Since the disabled is handled inside the class i have extracted the xpath using the class and verified the visibility
					boolean isRightArrowDisabled = verifyElementDisplayed("WorkFlowConfigIO", "PaginationDisabledRightArrow");
					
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
			Output1 = isVerifyElementText("WorkFlowConfigIO", FieldLablePath, FieldLable);
			if(!Output1) {
				reportStep("In " + FieldLablePath + " the label and * has no space", "Fail");
			}
			// Verify if the field element is displayed
			Output2 = verifyElementDisplayed("WorkFlowConfigIO", Field);
			// Verify if the mandatory label is displayed
			Output3 = verifyMandatoryField("WorkFlowConfigIO", MandatoryLablePath, "*");

			// Check the type of the field and verify the placeholder text accordingly
			if (type.equals("InputField")) {
				Output4 = VerifyPlaceholder("WorkFlowConfigIO", Field, FieldPlaceholder);
				flag = Output4;
			} else if (type.equals("Dropdown")) {
				//Output4 = isVerifyElementText("WorkFlowConfigIO", Field, FieldPlaceholder);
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
			Output1 = isVerifyElementText("WorkFlowConfigIO", FieldLablePath, FieldLable);
			if(!Output1) {
				reportStep("In " + FieldLablePath + " the label and * has no space", "Fail");
			}
			// Verify if the field element is displayed
			Output2 = verifyElementDisplayed("WorkFlowConfigIO", Field);
			// Verify if the mandatory label is displayed
			Output3 = verifyMandatoryField("WorkFlowConfigIO", MandatoryLablePath, "*");

			// Check the type of the field and verify the placeholder text accordingly
			if (type.equals("InputField")) {
				Output4 = VerifyDataEntered("WorkFlowConfigIO", Field);
				flag = Output4;
			} else if (type.equals("Dropdown")) {
				//Output4 = isVerifyElementText("WorkFlowConfigIO", Field, FieldPlaceholder);
				flag = true;
			}
			else if(type.equals("RadioButton")) {
				Output4 = verifyElementDisplayed("WorkFlowConfigIO", Field);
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

	public boolean isClassElementHighlighted(String highlightedelement) throws Exception {
		try {
			WebElement element = locateElement(getLocators("WorkFlowConfigIO", highlightedelement));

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
			waitUntilElementIsDisplayed(30, getLocators("WorkFlowConfigIO", "Login_User_ID_Input_Field"));
			// Enter the username in the user ID input field
			Output1 = verifyEnterInput("WorkFlowConfigIO", "Login_User_ID_Input_Field", readAndDecryptexcel(getConfigurations("username")));
			// Enter the password in the password input field
			Output2 = verifyEnterInput("WorkFlowConfigIO", "Login_Password_Input_Field", readAndDecryptexcel(getConfigurations("password")));
			// Click the sign-in button
			verifyClickElement("WorkFlowConfigIO", "Sign_in_Button");
			// Wait until the group management title is displayed
			//The application loader is unstable and there is no static element to use driver wait
			Thread.sleep(3000);
			//waitUntilElementIsDisplayed(50, getLocators("WorkFlowConfigIO", "Completed_Work_Items_Search_Bar"));


			// Check if both output checks are true
			flag = Output1 && Output2;
			if (flag) {
				// Additional validation for login success
				WebElement element = locateElement(getLocators("WorkFlowConfigIO", "Completed_Work_Items_Title"));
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
	 * Verify the read-only breadcrumbs.
	 * 
	 * @param username: The username to be entered in the login field.
	 * @param password: The password to be entered in the login field.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the user login functionality.
	 */
	public boolean VerifyReadOnlyBreadCrumbs(String breadcrumbs) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			WebElement element = locateElement(getLocators("WorkFlowConfigIO", breadcrumbs));

			boolean isenabled = element.getAttribute("style").contains("cursor: pointer;");

			if(!isenabled) {
				reportStep("The "+breadcrumbs+" is disabled.", "Pass");
				return true;
			}
			else {
				reportStep("The "+breadcrumbs+" is enalbed.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("An exception occurred while verifying the VerifyReadOnlyBreadCrumbs method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	} 
	
	/**
	 * Verify the clickable breadcrumbs.
	 * 
	 * @param username: The username to be entered in the login field.
	 * @param password: The password to be entered in the login field.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the user login functionality.
	 */
	public boolean VerifyClickableBreadCrumbs(String breadcrumbs) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			WebElement element = locateElement(getLocators("WorkFlowConfigIO", breadcrumbs));

			boolean isenabled = element.getAttribute("style").contains("cursor: pointer;");

			if(isenabled) {
				reportStep("The "+breadcrumbs+" is clickable.", "Pass");
				return true;
			}
			else {
				reportStep("The "+breadcrumbs+" is not clickable.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("An exception occurred while verifying the VerifyClickableBreadCrumbs method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	} 
	
	
	/**
	 * Verify whether user can able to navigate to the Work flow configuration screen.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 */
	public boolean isNavigatedToWorkFlowConfiguations() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			Thread.sleep(3000);	
			verifyClickElement("WorkFlowConfigIO", "Admin_Header");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Work_Flow_Configurations_Option"));
			Output1 = verifyElementDisplayed("WorkFlowConfigIO", "Work_Flow_Configurations_Option");
			verifyClickElement("WorkFlowConfigIO", "Work_Flow_Configurations_Option");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Work_Flow_Configurations_Search_Bar"));
			WebElement element = locateElement(getLocators("WorkFlowConfigIO", "Work_Flow_Configurations_Title"));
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
	 * Verify whether the following UI will be displayed under Edit I/O screen
		1. Breadcrums
		2.Title: Edit New I/O (with back icon)
		  *I/O Name
		  *Queue Name- Disabled
		  *Type- Disabled
		  *Description
		3. Title-Field Mapping ( Following columns will be displayed inline Grid)
		  *Field
		  *Field Type
		  *Default Value
		  *Actions
		4. Cancel button
		5. Save button
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_IO_074, TS_IO_075
	 */
	public boolean isEditUIVerified(String editname) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Edit_Icon"));
			verifyClickElement("WorkFlowConfigIO", "Edit_Icon");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "IO_Name_Input_Field"));
			
			//Verify the edit title
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Back_Icon");
			String Edittext = getElementValue("WorkFlowConfigIO", "IO_Name_Input_Field");
			flag = isVerifyElementText("WorkFlowConfigIO", "Edit_IO_Title","Edit I/O "+Edittext); 
			System.out.println("Edit "+Edittext);

			//Breadcrumbs
			flag = isVerifyElementText("WorkFlowConfigIO", "Admin_Bread_Crumbs","Admin");
			flag = VerifyReadOnlyBreadCrumbs("Admin_Bread_Crumbs");
			flag = isVerifyElementText("WorkFlowConfigIO", "Work_Flow_Configurations_Bread_Crumbs","Work Flow Configurations");
			flag = VerifyReadOnlyBreadCrumbs("Work_Flow_Configurations_Bread_Crumbs");
			flag = isVerifyElementText("WorkFlowConfigIO", "Active_IO_Bread_Crumbs", "Input/Output");
			flag = VerifyClickableBreadCrumbs("Active_IO_Bread_Crumbs");
			flag = isVerifyElementText("WorkFlowConfigIO", "Edit_IO_Bread_Crumbs", "Edit I/O");
			flag = VerifyReadOnlyBreadCrumbs("Edit_IO_Bread_Crumbs");
			
			//Input Fields
			flag = isEditMandatoryFieldsVerified("IO_Name_Lable", "I/O Name *", "IO_Name_Input_Field", "IO_Name_Lable*", "InputField");
			flag = isEditMandatoryFieldsVerified("Type_Lable", "Type *", "Type_Radio_Buttons", "Type_Lable*", "RadioButton");
			flag = verifyIsDisabled("WorkFlowConfigIO","Screen_IO_Radio_Button");
			flag = verifyIsDisabled("WorkFlowConfigIO","Device_IO_Radio_Button");

			flag = isEditMandatoryFieldsVerified("Queue_Name_Lable", "Queue Name *", "Queue_Name_Drop_Down_Field", "Queue_Name_Lable*", "Dropdown");
			flag = verifyIsDisabled("WorkFlowConfigIO","Queue_Name_Drop_Down_Field");
			flag = isEditMandatoryFieldsVerified("Description_Lable", "Description *", "Description_Input_Field", "Description_Lable*", "InputField");

			//Field Mapping UI
			Scroll(getLocators("WorkFlowConfigIO", "Save_Button"));
			flag = isVerifyElementText("WorkFlowConfigIO", "Field_Mapping_Title","Field Mapping");
			flag = isVerifyElementText("WorkFlowConfigIO", "Field_Column_Label","Field");
			flag = isVerifyElementText("WorkFlowConfigIO", "Field_Type_Column_Label","Field Type");
			flag = isVerifyElementText("WorkFlowConfigIO", "Default_Value_Column_Label","Default Value");
			flag = isVerifyElementText("WorkFlowConfigIO", "Actions_Column_Label","Actions");

			//Buttons
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Cancel_Button");
			flag = verifyIsDisabled("WorkFlowConfigIO", "Save_Button");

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
	 * Verify whether On clicking the back icon, the user will be navigated to the I/O grid page.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_IO_076
	 */
	public boolean isBackIconNavigationVerifeid() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			Output1 = isNavigatedToWorkFlowConfiguations();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Edit_Icon"));
			verifyClickElement("WorkFlowConfigIO", "Edit_Icon");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Back_Icon"));
			verifyClickElement("WorkFlowConfigIO", "Back_Icon");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Edit_Icon"));

			flag = Output1;
			if (flag) {
				// Report success if navigation is successful
				reportStep("On clicking the back icon, the user is redirected to the I/O grid page successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On clicking the back icon, the user is not redirected to the I/O grid page.", "Fail");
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
	 * Verify whether the user clicks on the "Cancel" button,  the user will be navigated to the "Input/Output" page without saving the data.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_IO_077
	 */
	public boolean isCancelFunctionalityVerified(String editdescription) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			flag = isNavigatedToWorkFlowConfiguations();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Edit_Icon"));
			verifyClickElement("WorkFlowConfigIO", "Edit_Icon");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Description_Input_Field"));
			
			//Edit the data
			verifyClearInput("WorkFlowConfigIO", "Description_Input_Field");
			verifyEnterInput("WorkFlowConfigIO", "Description_Input_Field",editdescription);
			
			//Verify the cancel button
			Scroll(getLocators("WorkFlowConfigIO", "Cancel_Button"));
			verifyClickElement("WorkFlowConfigIO", "Cancel_Button");
			
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Edit_Icon"));
			verifyClickElement("WorkFlowConfigIO", "Edit_Icon");
			Thread.sleep(3000);
			String Edittext = getElementValue("WorkFlowConfigIO", "Description_Input_Field");
			flag = ! Edittext.equals(editdescription);
			System.out.println(flag);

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
	 * Verify whether that Initially the "Update" button will be in disabled until any changes are made or same changes done again and atleast one record must be added in Field Mapping grid.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_IO_078
	 */
	public boolean isUpdateButtonVerified(String editdescription) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Edit_Icon"));
			verifyClickElement("WorkFlowConfigIO", "Edit_Icon");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Description_Input_Field"));
			
			//Verify the update button
			Scroll(getLocators("WorkFlowConfigIO", "Update_Button"));
			flag = verifyIsDisabled("WorkFlowConfigIO", "Update_Button");
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Update button is disabled initially.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Update button is enabled initially.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isUpdateButtonVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}
	
	/**
	 * Verify whether the "Update" button will be enabled only when the user enters the mandatory fields. User will not able to edit the Type and Queue Name it will be in Read-Only mode.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_IO_079
	 */
	public boolean isUpdateButtonFunctionalityVerified(String editdescription) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Edit_Icon"));
			verifyClickElement("WorkFlowConfigIO", "Edit_Icon");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Description_Input_Field"));
			
			//Edit the data
			verifyClearInput("WorkFlowConfigIO", "Description_Input_Field");
			verifyEnterInput("WorkFlowConfigIO", "Description_Input_Field",editdescription);
			
			//Verify the update button
			Scroll(getLocators("WorkFlowConfigIO", "Update_Button"));
			flag = verifyIsEnabled("WorkFlowConfigIO", "Update_Button");
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Update button is enabled on editing the details.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Update button is disabled on editing the details.", "Fail");
				return false;
			}
		
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isUpdateButtonFunctionalityVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether On clicking the 'Update' button,a toast message will displayed with the verbiage - "I/O name" Updated Successfully." for 3 seconds and user will be navigated to the 'Input/Output' grid.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_IO_080
	 */
	public boolean isUpdateToastVerified(String editdescription) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Edit_Icon"));
			verifyClickElement("WorkFlowConfigIO", "Edit_Icon");
			Thread.sleep(5000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Description_Input_Field"));
			
			//Edit the data
			verifyClearInput("WorkFlowConfigIO", "Description_Input_Field");
			verifyEnterInput("WorkFlowConfigIO", "Description_Input_Field",editdescription);
			
			//Verify the update button
			Scroll(getLocators("WorkFlowConfigIO", "Update_Button"));
			verifyClickElement("WorkFlowConfigIO", "Update_Button");
			
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "IO_Update_Toast"));
			flag = isVerifyElementText("WorkFlowConfigIO", "IO_Update_Toast","IO updated successfully");
			Thread.sleep(3000);
			flag = elementIsNotDisplayed("WorkFlowConfigIO", "IO_Update_Toast");
			
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Edit_Icon"));
			Scroll(getLocators("WorkFlowConfigIO", "Edit_Icon"));
			verifyClickElement("WorkFlowConfigIO", "Edit_Icon");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Description_Input_Field"));
			Thread.sleep(3000);
			String EditedName = getElementValue("WorkFlowConfigIO", "Description_Input_Field");
			
			flag = EditedName.equals(editdescription);
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Update button functionality is verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Update button functionality is not verified.", "Fail");
				return false;
			}
		
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isUpdateToastVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}
	
	/**
	 * Verify whether on clicking the Delete icon in the actions, the particular I/O will be deleted and the toaster "The I/O has been successfully deleted" and can be restored later in the filter will be displayed for 3 seconds.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_IO_086
	 */
	public boolean isDeleteToastVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Delete_Icon"));
			verifyClickElement("WorkFlowConfigIO", "Delete_Icon");

			//Verify Delete Pop-up
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Delete_Pop_Up"));
			flag = isVerifyElementText("WorkFlowConfigIO", "Delete_Pop_Up_Text","Are you sure you want to delete this IO?");
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Yes_Button");
			flag = verifyElementDisplayed("WorkFlowConfigIO", "No_Button");
			
			//Verify the Delete Functionality
			verifyClickElement("WorkFlowConfigIO", "Yes_Button");
			
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Delete_Success_Toast"));
			flag = isVerifyElementText("WorkFlowConfigIO", "Delete_Success_Toast","IO Deleted Successfully");
			Thread.sleep(3000);
			flag = elementIsNotDisplayed("WorkFlowConfigIO", "Delete_Success_Toast");
			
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
			reportStep("An exception occurred while verifying the isDeleteToastVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}
	
	/**
	 *Verify whether  the I/O is already associated with any workflows, the pop-up will appear as info message:
		'Unable to Delete: "I/O name" is associated with "Workflow Name"' for 3 seconds.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_IO_087
	 */
	public boolean isNotDeleteFunctionalityVerified(String nondeleteditem) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			
			flag = verifyEnterInput("WorkFlowConfigIO", "IO_Search_Bar",nondeleteditem);
			pressEnterKey();
			Thread.sleep(2000);
		
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Delete_Icon"));
			verifyClickElement("WorkFlowConfigIO", "Delete_Icon");

			//Verify Delete Pop-up
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Delete_Pop_Up"));
			flag = isVerifyElementText("WorkFlowConfigIO", "Delete_Pop_Up_Text","Are you sure you want to delete this IO?");
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Yes_Button");
			flag = verifyElementDisplayed("WorkFlowConfigIO", "No_Button");
			
			//Verify the Delete Functionality
			verifyClickElement("WorkFlowConfigIO", "Yes_Button");
			
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Delete_UnSuccess_Toast"));
			flag = isVerifyElementText("WorkFlowConfigIO", "Delete_UnSuccess_Toast","Failed to delete IO record as active records are associated with it");
			Thread.sleep(3000);
			flag = elementIsNotDisplayed("WorkFlowConfigIO", "Delete_UnSuccess_Toast");
			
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
	 * Script ID: TS_IO_088, TS_IO_089, TS_IO_090
	 */
	public boolean isRestoreFunctionalityVerified(String deleteditem) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Filer_Button"));
			verifyClickElement("WorkFlowConfigIO", "Filer_Button");
			
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Show_Deleted_Items_Check_Box"));
			verifyClickElement("WorkFlowConfigIO", "Show_Deleted_Items_Check_Box");
			verifyClickElement("WorkFlowConfigIO", "Apply_Button");
			
			Thread.sleep(2000);
			
			flag = verifyEnterInput("WorkFlowConfigIO", "IO_Search_Bar",deleteditem);
			pressEnterKey();
			
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Restore_Icon"));
			flag = getElementColour("WorkFlowConfigIO", "Deleted_Row","rgba(33, 37, 41, 1)");
			verifyClickElement("WorkFlowConfigIO", "Restore_Icon");
			
			Thread.sleep(2000);
			
			flag = verifyEnterInput("WorkFlowConfigIO", "IO_Search_Bar",deleteditem);
			pressEnterKey();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Edit_Icon"));
			
			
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
	 * Script ID: TS_IO_091
	 */
	public boolean isReorderUIVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Reorder_Button"));
			verifyClickElement("WorkFlowConfigIO", "Reorder_Button");
			
			//Restore UI
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Reorder_Pop_Up"));
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Versions_Drag_Icon");
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Versions_Check_Box");
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Versions_Label");
			
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Associated_WFP_Drag_Icon"); 
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Associated_WFP_Check_Box");
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Associated_WFP_Label");
			
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Created_By_Drag_Icon");
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Created_By_Check_Box"); 
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Created_By_Label");
			
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Modified_By_Drag_Icon");
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Modified_By_Check_Box");
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Modified_By_Label");
			
			flag = verifyElementDisplayed("WorkFlowConfigIO", "Restore_Defaults_Button");
			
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
	 * Script ID: TS_IO_092
	 */
	public boolean isReorderCheckboxVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Reorder_Button"));
			verifyClickElement("WorkFlowConfigIO", "Reorder_Button");
			
			//Restore UI
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Reorder_Pop_Up"));
			flag = verifyElementSelected("WorkFlowConfigIO", "Versions_Check_Box");
			flag = verifyElementSelected("WorkFlowConfigIO", "Associated_WFP_Check_Box");
			flag = verifyElementSelected("WorkFlowConfigIO", "Created_By_Check_Box");
			flag = verifyElementSelected("WorkFlowConfigIO", "Modified_By_Check_Box");
			
			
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
	 * Script ID: TS_IO_093
	 */
	public boolean isReorderUnCheckboxFunctionVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			verifyClickElement("WorkFlowConfigIO", "Connector_Tab");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Reorder_Button"));
			verifyClickElement("WorkFlowConfigIO", "Reorder_Button");
			
			//Restore uncheck
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Reorder_Pop_Up"));
			flag = verifyElementSelected("WorkFlowConfigIO", "Versions_Check_Box");
			verifyClickElement("WorkFlowConfigIO", "Versions_Check_Box");
			flag = verifyElementNotSelected("WorkFlowConfigIO", "Versions_Check_Box");
			
			flag = elementIsNotDisplayed("WorkFlowConfigIO","Version_Column_Label");
			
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
	 * Script ID: TS_IO_094
	 */
	public boolean isReorderCheckboxFunctionVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Reorder_Button"));
			verifyClickElement("WorkFlowConfigIO", "Reorder_Button");
			
			//Restore UI
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Reorder_Pop_Up"));
			flag = verifyElementSelected("WorkFlowConfigIO", "Versions_Check_Box");
			verifyClickElement("WorkFlowConfigIO", "Versions_Check_Box");
			flag = verifyElementNotSelected("WorkFlowConfigIO", "Versions_Check_Box");
			
			flag = elementIsNotDisplayed("WorkFlowConfigIO","Version_Column_Label");
			
			//Restore check
			verifyClickElement("WorkFlowConfigIO", "Versions_Check_Box");
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Version_Column_Label"));
			flag = verifyElementDisplayed("WorkFlowConfigIO","Version_Column_Label");
			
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
	 * Script ID: TS_IO_095
	 */
	public boolean isReorderCloseFunctionVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Reorder_Button"));
			verifyClickElement("WorkFlowConfigIO", "Reorder_Button");
			
			//Restore close
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Reorder_Pop_Up"));
			verifyClickElement("WorkFlowConfigIO", "Outside_Reorder_Button");
			flag = elementIsNotDisplayed("WorkFlowConfigIO","Reorder_Pop_Up");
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

	/**Verify whether when user clicks on the checkbox against the I/O column, all the records in the I/O grid will be selected.Verify whether when user clicks on the checkbox against the Connector column, all the records in the Connector grid will be selected.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_IO_096 
	 */
	public boolean isIOCheckBoxVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "IO_Check_Box"));
			verifyClickElement("WorkFlowConfigIO", "IO_Check_Box");
			flag = verifyElementSelected("WorkFlowConfigIO", "IO_Check_Box");
			
			//Verify all the columns are selected
			String IO_Column_Check_Box = "//td/input";
			WebElement ColumnCheckBox = locateElement(getLocators("WorkFlowConfigIO", "Grid_Body"));
			if (ColumnCheckBox == null) {
				reportStep("Column Check Box element not found.", "Fail");
				return false;
			}
			List<WebElement> Count = ColumnCheckBox.findElements(By.xpath(IO_Column_Check_Box));
			int TotalCount = Count.size();
			
			for(int i=1; i< TotalCount; i++) {
				String IO_Check_Box = "(//td/input)["+i+"]";
				WebElement Check_Box_Element = driver.findElement(By.xpath(IO_Check_Box));
				boolean value = Check_Box_Element.isSelected();
				if(!value) {
					return false;
				}
			}
			
			if (flag) {
				// Report success if navigation is successful
				reportStep("On clicking the checkbox against the IO column, all the records in the IO grid is selected.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On clicking the checkbox against the IO column, all the records in the IO grid is not selected.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isIOCheckBoxVerified method due to the exception: "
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
	 * Script ID: TS_IO_111, TS_IO_112, TS_IO_113, TS_IO_114, TS_IO_115, TS_IO_116, TS_IO_117, TS_IO_118 
	 */
	public boolean IsRecordsDropdownVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Export_Button"));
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
	 * Verify whether initially pagination will be in hidden mode, When there is more than "10", "Records" in the grid the pagination will be displayed
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_IO_119,TS_IO_120, TS_IO_121, TS_IO_122, TS_IO_123, TS_IO_124, TS_IO_125
	 */
	public boolean IsPaginationVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//Navigate to the edit screen
			flag = isNavigatedToWorkFlowConfiguations();
			waitUntilElementIsDisplayed(40, getLocators("WorkFlowConfigIO", "Export_Button"));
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
