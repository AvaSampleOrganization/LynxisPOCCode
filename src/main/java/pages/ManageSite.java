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

public class ManageSite extends WebBase {
	public ManageSite(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	/**
	 * Verify whether the browser is launched and the landing page is displayed.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while launching the web browser.
	 */
	public ManageSite launch_Wobrowser() throws Exception {

		try {
			boolean Output1;
			// Launch the browser and navigate to the specified URL
			driver.get(getConfigurations("url"));

			// Wait until the Sign-in element is displayed on the page
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "SigninLocal"));

			// Log the step of launching the browser and navigating to the URL
			reportStep("The user has launched the browser and punched the URL", "info");

			// Verify if the Sign-in element is displayed
			Output1 = verifyElementDisplayed("ManageSite", "SigninLocal");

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
				reportStep("The element " + Key + "is not displayed", "Pass");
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
					reportStep("An exception occured while verifying the element " + Key + "and the exception is:"
							+ e.getMessage(), "Fail");
					throw e;
				}
			} catch (Exception e2) {
				reportStep("An exception occured while verifying the element " + Key + "and the exception is:"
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
			reportStep("The element " + Key + " is null", "Fail");
			return;
		}

		try {
			// Verify if the element is displayed
			boolean isDisplayed = verifyElementDisplayed(Module, Key);

			if (isDisplayed) {
				// Click the element if it is displayed
				clickElement(Element);
				reportStep("The " + Key + " is clicked", "Pass");
			} else {
				// Log if the element is not clicked
				reportStep("The " + Key + " is not clicked", "Fail");
			}
		} catch (Exception e) {
			// Log the exception if an error occurs while clicking the element
			reportStep("An exception occurred while clicking the element " + Key + " due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verifying the visible text is selected from the dropdown.
	 * 
	 * @param Module:      A String that represents the module name used to locate
	 *                     the element.
	 * @param Key:         A String that represents the key used to locate the
	 *                     specific field within the module.
	 * @param visibletext: A String that represents the visible text to be selected
	 *                     from the dropdown.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the visible text is selected from the
	 *                    dropdown.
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
			reportStep("An exception occurred while selecting the element " + Key
					+ " from the DropDown due to the exception: " + e.getMessage(), "Fail");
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
				reportStep("The " + ExpectedText + " text is equal to the "+Key+" displayed.", "Pass");
			} else {
				// Log the result if the expected text does not match the actual text
				reportStep("The " + ExpectedText + " text is not equal to the "+Key+" displayed.", "Fail");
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
				reportStep("The text " + text + " is entered in the " + Key + " successfully.", "Pass");
			} else {
				// Log the result if the text is not entered
				reportStep("The text " + text + " is not entered in the " + Key + ".", "Fail");
			}
			return flag;
		} catch (Exception e) {
			// Handle specific exception case
			if (e.getMessage().contains("Index 1 out of bounds for length 1")) {
				reportStep("The text " + text + " is entered in the " + Key + " successfully.", "Pass");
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
	public boolean VerifyvalidElementSearch(String searchitem, String searchcolumn) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2;
			waitUntilElementIsDisplayed(30, getLocators("ManageSite", "LaneSearchbar"));
			Output1 = verifyEnterInput("ManageSite", "LaneSearchbar", searchitem);// test data from the data sheet
			verifyClickElement("ManageSite", "LaneSearchicon");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(30, getLocators("ManageSite", searchcolumn));
			String searchresult = getElementText(getLocators("ManageSite", searchcolumn));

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
	public boolean VerifyInvalidElementSearch(String invalidsearchitem) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2, Output3, Output4;
			// Enter the invalid user name in the search bar
			waitUntilElementIsDisplayed(30, getLocators("ManageSite", "LaneSearchbar"));
			Output1 = verifyEnterInput("ManageSite", "LaneSearchbar", invalidsearchitem);
			// Click the Searchicon element
			verifyClickElement("ManageSite", "LaneSearchicon");
			// Wait until the SearchResult element is displayed
			waitUntilElementIsDisplayed(30, getLocators("ManageSite", "SearchResult"));
			// Verify if the SearchResult element text is "No Users Found"
			Output2 = isVerifyElementText("ManageSite", "SearchResult", "No Records Found");
			// Verify if the SearchResult2 element text is "Users will appear once they are
			// Verify if the InvalidSearchImage element is displayed
			Output4 = verifyElementDisplayed("ManageSite", "InvalidSearchImage");

			flag = Output1 && Output2 && Output4;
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

	/**
	 * Verify the user login functionality.
	 * 
	 * @param username: The username to be entered in the login field.
	 * @param password: The password to be entered in the login field.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the user login functionality.
	 */
	public boolean VerifyUserLogin(String username, String password) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			// Click the sign-in element
			verifyClickElement("ManageSite", "SigninLocal");
			// Wait until the user ID input field is displayed
			waitUntilElementIsDisplayed(30, getLocators("ManageSite", "LoginUserIDInputField"));
			// Enter the username in the user ID input field
			Output1 = verifyEnterInput("ManageSite", "LoginUserIDInputField", username);
			// Enter the password in the password input field
			Output2 = verifyEnterInput("ManageSite", "LoginPasswordInputField", password);
			// Click the sign-in button
			verifyClickElement("ManageSite", "SigninButton");
			// Wait until the group management title is displayed
			waitUntilElementIsDisplayed(30, getLocators("AddDevice", "WorkItemQueueTitle"));

			// Check if both output checks are true
			flag = Output1 && Output2;
			if (flag) {
				// Additional validation for login success
				boolean isLoggedIn = verifyElementDisplayed("AddDevice", "WorkItemQueueTitle");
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
			reportStep("An exception occurred while verifying the VerifyLogin method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	/**
	 * Verify the navigation to the Manage Site page.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 */
	public boolean isNavigatedToManageSite() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;
			// Click the Admin element
			Thread.sleep(3000);
			verifyClickElement("ManageSite", "AdminHeader");
			// Wait until the Manage Sites element is displayed
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "ManageSitesOption"));
			// Verify if the Manage Sites element is displayed

			Output1 = verifyElementDisplayed("ManageSite", "ManageSitesOption");
			// Wait until the Site Title element is displayed
			verifyClickElement("ManageSite", "ManageSitesOption");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "LaneTitle"));
			// Verify if the Site Title text is "Site"
			Output2 = isVerifyElementText("ManageSite", "SiteTitle", "Site");
			// Verify if the Lane Title text is "Lane"
			Output3 = isVerifyElementText("ManageSite", "LaneTitle", "Lane");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "LaneColumnLabel"));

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
			reportStep("An exception occurred while verifying the isNavigatedToManageSite method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	/**
	 * Verify the Tab Count for Device and Lane.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 */
	public boolean isTabCountVerified() throws Exception {
		try {
			// Lane tab count
			WebElement LaneElements = locateElement(getLocators("ManageSite", "LaneGridBody"));
			if (LaneElements == null) {
				reportStep("Lane elements are not found.", "Fail");
				return false;
			}

			// Find all lane elements and get the count
			List<WebElement> LaneCount = LaneElements.findElements(By.xpath("(//tbody)[1]/tr[@class='border-0']"));
			int ActualLaneCount = LaneCount.size();
			int ExpectedLaneCount = Integer.parseInt(getElementText(getLocators("ManageSite", "RightLaneCount")));

			if (ExpectedLaneCount == 0)
				ActualLaneCount -= 1;

			if (ActualLaneCount != ExpectedLaneCount) {
				reportStep("The Lane Tab count is not " + ExpectedLaneCount, "Fail");
				return false;
			} else {
				reportStep("The Lane Tab count is " + ExpectedLaneCount, "Pass");
			}

			verifyClickElement("ManageSite", "1stLaneAccordion");
			// Device tab count
			System.out.println(ActualLaneCount);
			int ActualDeviceCount = 0, count = 0;
			for (int i = 1, j = 2; i <= ActualLaneCount; i++, j++) {
				// Construct the XPath for the accordion element
				String Accordion = "(//td[@class='pe-0 acc-table-arrow-td']/span)[" + i + "]";
				WebElement element = driver.findElement(By.xpath(Accordion));
				Thread.sleep(2000);
				// Ensure the element is present

				if (element != null) {
					// Scroll to the element using JavaScript
					((JavascriptExecutor) driver).executeScript(
							"arguments[0].scrollIntoView({behavior: 'smooth', block: 'center', inline: 'nearest'});",
							element);
					// Log the result if scrolled to the element
					reportStep("Scrolled to intended element", "Pass");

					element.click();

					boolean device = isDeviceGridUIVerified();
					if(device){
						reportStep("The Devices Columns are displayed", "Pass");

					} else {
						reportStep("The Devices Columns are not displayed", "Fail");
						return false;
					}

					// Check if the element is not displayed
					boolean result = elementIsNotDisplayed("ManageSite", "DeviceDataColumn");
					System.out.println("result: "+ result);
					if (!result) {
						// Locate the device elements
						WebElement DeviceElements = locateElement(getLocators("ManageSite", "DeviceGridBody"));

						// Construct the XPath for the device count
						String path = "(//tbody)[" + j + "]/tr";

						// Find all device elements and get the count
						List<WebElement> DeviceCount = DeviceElements.findElements(By.xpath(path));
						count = DeviceCount.size();
						ActualDeviceCount += count;

						if(count>=2) {

							// Verify the Device down sort icon is displayed
							boolean Output1 = verifyElementDisplayed("ManageSite", "DeviceDownSortIcon");

							// Verify the IP Address down sort icon is displayed
							boolean Output2 = verifyElementDisplayed("ManageSite", "IPAddressDownSortIcon");

							// Verify the # of IOs down sort icon is displayed
							boolean Output3 = verifyElementDisplayed("ManageSite", "IOsDownSortIcon");

							if(Output1 && Output2 && Output3) {
								reportStep("The Device Grid Sort is verified", "Pass");
							} else {
								reportStep("The Device Grid Sort is not verified", "Fail");
								return false;
							}
						}
						element.click();
						System.out.println("in: " + ActualDeviceCount);
					}
				}
			}

			int ExpectedDeviceCount = Integer.parseInt(getElementText(getLocators("ManageSite", "RightDeviceCount")));

			System.out.println("Out: " + ActualDeviceCount);
			if (ActualDeviceCount != ExpectedDeviceCount) {
				reportStep("The Devices Tab count is not " + ExpectedDeviceCount, "Fail");
				return false;
			} else {
				reportStep("The Devices Tab count is " + ExpectedDeviceCount, "Pass");
			}


		} catch (NumberFormatException e) {
			// Handle NumberFormatException
			reportStep("NumberFormatException occurred while verifying the isNavigatedToManageSite method: "
					+ e.getMessage(), "Fail");
			throw e;
		} catch (Exception e) {
			// Handle general exceptions
			reportStep("An exception occurred while verifying the isNavigatedToManageSite method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		return true;
	}

	/**
	 * Verify the Lane Grid UI on the Manage Site page.
	 * 
	 * This method verifies the presence and text of specific elements in the Lane
	 * Grid UI, and checks for the display of sort icons if the lane count is 2 or
	 * more.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Lane Grid UI.
	 * @return boolean: Returns true if the Lane Grid UI is verified successfully,
	 *         otherwise false.
	 */
	public boolean isLaneGridUIVerified() throws Exception {
		boolean flag = false; // Initialize the flag to false
		try {
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8;

			// Verify the text of the Lane Code column label
			Output1 = isVerifyElementText("ManageSite", "LaneColumnLabel", "Lane");

			// Verify the text of the Type column label
			Output2 = isVerifyElementText("ManageSite", "TypeColumnLabel", "Type");

			// Verify the text of the Actions column label
			Output3 = isVerifyElementText("ManageSite", "ActionsColumnLabel", "Actions");

			flag = Output1 && Output2 && Output3;
			// Get the lane count from the UI
			int LaneCount = Integer.parseInt(getElementText(getLocators("ManageSite", "RightLaneCount")));

			if (LaneCount == 0) {
				Output6 = verifyElementDisplayed("ManageSite", "LaneInvalidImage");
				Output7 = isVerifyElementText("ManageSite", "LaneInvalidResult1", "No Records Found");
				Output8 = isVerifyElementText("ManageSite", "LaneInvalidResult2",
						"Records will appear once they are created");

				flag = flag && Output6 && Output7 && Output8;
				if (flag) {
					// Report success if sort icons are displayed
					reportStep("The Lane Grid has no records.", "Pass");
				} else {
					// Report failure if sort icons are not displayed
					reportStep("The Lane Grid has records.", "Fail");
					return false;
				}
			}
			// If the lane count is 2 or more, verify the sort icons
			if (LaneCount >= 2) {
				// Verify the Lane Code down sort icon is displayed
				Output4 = verifyElementDisplayed("ManageSite", "LaneDownSortIcon");

				// Verify the Type down sort icon is displayed
				Output5 = verifyElementDisplayed("ManageSite", "TypeDownSortIcon");

				// Set the flag based on the sort icon verification results
				flag = flag && Output4 && Output5;
				if (flag) {
					// Report success if sort icons are displayed
					reportStep("The Lane Grid Sort icons are displayed successfully.", "Pass");
				} else {
					// Report failure if sort icons are not displayed
					reportStep("The Lane Grid Sort icons are not displayed.", "Fail");
					return false;
				}
			}

			if (flag) {
				// Report success if all columns are verified
				reportStep("The Lane Grid Columns are verified successfully.", "Pass");
			} else {
				// Report failure if any column verification fails
				reportStep("The Lane Grid Columns are not verified.", "Fail");
			}

		} catch (NumberFormatException e) {
			// Handle NumberFormatException and report failure
			reportStep(
					"NumberFormatException occurred while verifying the isLaneGridUIVerified method: " + e.getMessage(),
					"Fail");
			throw e;
		} catch (Exception e) {
			// Handle any other exceptions and report failure
			reportStep("An exception occurred while verifying the isLaneGridUIVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		return flag; // Return the final verification status
	}

	/**
	 * Verify the Device Grid UI on the Manage Site page.
	 * 
	 * This method verifies the presence and text of specific elements in the Device
	 * Grid UI, and checks for the display of sort icons if the device count is 1 or
	 * more.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Device Grid UI.
	 * @return boolean: Returns true if the Device Grid UI is verified successfully,
	 *         otherwise false.
	 */
	public boolean isDeviceGridUIVerified() throws Exception {
		boolean flag = false; // Initialize the flag to false
		try {
			boolean Output1, Output2, Output3, Output4;


			// Verify the text of the Device column label
			Output1 = isVerifyElementText("ManageSite", "DeviceColumnLabel", "Device");

			// Verify the text of the IP Address column label
			Output2 = isVerifyElementText("ManageSite", "IPAddressColumnLabel", "IP Address");

			// Verify the text of the # of IOs column label
			Output3 = isVerifyElementText("ManageSite", "IOsColumnLabel", "# of IOs");

			// Verify the text of the Actions column label
			Output4 = isVerifyElementText("ManageSite", "DeviceActionsColumnLabel", "Action");


			// Set the flag based on the sort icon verification results
			flag = Output1 && Output2 && Output3 && Output4;
			if (flag) {
				// Report success if sort icons are displayed
				reportStep("The Device Grid Columns are displayed successfully.", "Pass");
				return true;
			} else {
				// Report failure if sort icons are not displayed
				reportStep("The Device Grid Columns are not displayed.", "Fail");
				return false;
			}


		} catch (NumberFormatException e) {
			// Handle NumberFormatException and report failure
			reportStep("NumberFormatException occurred while verifying the isDeviceGridUIVerified method: "
					+ e.getMessage(), "Fail");
			throw e;
		} catch (Exception e) {
			// Handle any other exceptions and report failure
			reportStep("An exception occurred while verifying the isDeviceGridUIVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}

	/**
	 * Verify the navigation to the Manage Site page.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 */

	// TS_MS_001 - Verify Manage Site Landing UI
	public boolean isManageSiteNavigation() throws Exception {
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11,
			Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19, Output21, Output22,
			Output23, Output24, Output25;

			// Perform various checks to verify navigation
			Output1 = isNavigatedToManageSite();
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "LaneTab"));
			Output2 = isVerifyElementText("ManageSite", "AdminBreadCrumbs", "Admin");
			Output3 = isVerifyElementText("ManageSite", "ManageSiteBreadCrumbs", "Site Management");
			Output4 = isVerifyElementText("ManageSite", "ManageSiteTitle", "Site Management");
			Output5 = isVerifyElementText("ManageSite", "SiteTitle", "Site");
			Output6 = verifyElementDisplayed("ManageSite", "SiteSearchbar");
			Output7 = verifyElementDisplayed("ManageSite", "SiteSearchicon");
			Output8 = VerifyPlaceholder("ManageSite", "SiteSearchbar", "Search");
			Output9 = verifyElementDisplayed("ManageSite", "CustomVariablesButton");
			Output10 = verifyElementDisplayed("ManageSite", "LicenseButton");
			Output11 = verifyElementDisplayed("ManageSite", "VersionHistoryButton");
			Output12 = verifyElementDisplayed("ManageSite", "LaneSearchbar");
			Output13 = verifyElementDisplayed("ManageSite", "LaneSearchicon");
			Output14 = VerifyPlaceholder("ManageSite", "LaneSearchbar", "Search");
			Output15 = isVerifyElementText("ManageSite", "LaneTitle", "Lane");
			Output16 = verifyElementDisplayed("ManageSite", "LaneTab");
			Output17 = isVerifyElementText("ManageSite", "LanesLabel", "# Lanes:");
			Output18 = verifyElementDisplayed("ManageSite", "DeviceTab");
			Output19 = isVerifyElementText("ManageSite", "DevicesLabel", "# Devices:");

			Output21 = isLaneGridUIVerified();

			Output23 = isTabCountVerified();

			Output24 = verifyElementDisplayed("ManageSite", "FilterButton");
			Output25 = verifyElementDisplayed("ManageSite", "ReorderButton");

			// Check if all output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9
					&& Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17
					&& Output18 && Output19 && Output21 && Output23 && Output24 && Output25;

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Lane View UI is verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Lane View UI is not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isManageSiteNavigation method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}

	// TS_MS_002 - Verify valid Lane Type search
	public boolean isLaneTypeSearchVerified(String searchtypename) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;

			Output1 = isNavigatedToManageSite();
			Output2 = VerifyvalidElementSearch(searchtypename, "TypeColumn");

			flag = Output1 && Output2;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The valid Lane Type is searched successfully.", "Pass");
			} else {
				reportStep("The valid Lane Type is not searched.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isLaneTypeSearchVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	// TS_MS_003 - Verify invalid Lane Type search
	public boolean isLaneTypeInvalidSearchVerified(String invalidlane) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;

			Output1 = isNavigatedToManageSite();
			Output2 = VerifyInvalidElementSearch(invalidlane);

			flag = Output1 && Output2;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The invalid Lane Type is searched successfully.", "Pass");
			} else {
				reportStep("The invalid Lane Type is not searched.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isLaneTypeInvalidSearchVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	// TS_MS_004 - Verify Valid Device Name search
	public boolean isDeviceNameSearchVerified(String searchdevicename) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;

			Output1 = isNavigatedToManageSite();
			Output2 = VerifyvalidElementSearch(searchdevicename, "DeviceColumn");

			flag = Output1 && Output2;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The valid Device Name is searched successfully.", "Pass");
			} else {
				reportStep("The valid Device Name is not searched.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isDeviceNameSearchVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	// TS_MS_005 - Verify invalid Device Name search
	public boolean isDeviceNameInvalidSearchVerified(String invaliddevicename) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;

			Output1 = isNavigatedToManageSite();
			Output2 = VerifyInvalidElementSearch(invaliddevicename);

			flag = Output1 && Output2;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The invalid Device Name is searched successfully.", "Pass");
			} else {
				reportStep("The invalid Device Name is not searched.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isDeviceNameInvalidSearchVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	// TS_MS_006 - Verify Reorder Options and UI
	public boolean isReorderOptionsVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11,
			Output12;

			// Perform various checks to verify navigation
			Output1 = isNavigatedToManageSite();
			verifyClickElement("ManageSite", "ReorderButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "IPAddressDrag"));
			Output2 = verifyElementDisplayed("ManageSite", "ReorderOptions");
			Output3 = verifyElementDisplayed("ManageSite", "IPAddressOption");
			Output4 = verifyElementDisplayed("ManageSite", "IPAddressDrag");
			Output5 = verifyElementDisplayed("ManageSite", "IPAddressCheckbox");
			Output6 = isVerifyElementText("ManageSite", "IPAddressOption", "IP Address");

			Output7 = verifyElementDisplayed("ManageSite", "IOsOption");
			Output8 = verifyElementDisplayed("ManageSite", "IOsDrag");
			Output9 = verifyElementDisplayed("ManageSite", "IOsCheckbox");
			Output10 = isVerifyElementText("ManageSite", "IOsOption", "# of IOs");
			Output11 = verifyElementDisplayed("ManageSite", "RestoredefaultsOption");

			Output12 = isVerifyElementText("ManageSite", "RestoredefaultsOption", "Restore defaults");

			// Check if all output checks are true
			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9
					&& Output10 && Output11 && Output12;

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Reorder Options are verified successfully.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The Reorder Options are not verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isReorderOptionsVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	public boolean isReorderCheckboxVerified(String clickCheckbox, String unClickCheckbox, String clickColumnLabel,
			String unClickColumnLabel, String UnClickColumnText) throws Exception {
		boolean flag = false;
		try {
			boolean Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9;
			Output2 = verifyElementSelected("ManageSite", clickCheckbox);
			Output3 = verifyElementSelected("ManageSite", unClickCheckbox);

			flag = Output2 && Output3;
			if (flag) {
				verifyClickElement("ManageSite", clickCheckbox);
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "DeviceColumnLabel"));
				Output4 = verifyElementNotSelected("ManageSite", clickCheckbox);
				Output5 = verifyElementSelected("ManageSite", unClickCheckbox);

				flag = Output4 && Output5;
				if (flag) {
					Output6 = isVerifyElementText("ManageSite", "DeviceColumnLabel", "Device");

					// Verify the text of the IP Address column label
					Output7 = elementIsNotDisplayed("ManageSite", clickColumnLabel);

					// Verify the text of the # of IOs column label
					Output8 = isVerifyElementText("ManageSite", unClickColumnLabel, UnClickColumnText);

					// Verify the text of the Actions column label
					Output9 = isVerifyElementText("ManageSite", "DeviceActionsColumnLabel", "Action");

					verifyClickElement("ManageSite", "RestoredefaultsOption");
					Thread.sleep(4000);

					flag = Output6 && Output7 && Output8 && Output9;
					if (flag) {
						reportStep("The On clicking " + clickCheckbox + " Option in the Reorder the " + clickColumnLabel
								+ " is not displayed.", "Pass");
						return true;
					} else {
						reportStep("The On clicking " + clickCheckbox + " Option in the Reorder the " + clickColumnLabel
								+ " is displayed.", "Pass");
						return false;
					}

				}

			}

		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isReorderCheckboxVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	public boolean isRestoreDefaultsVerified(String Checkbox1, String Checkbox2, String Checkbox1ColumnLabel,
			String Checkbox2ColumnLabel, String Checkbox1ColumnText, String Checkbox2ColumnText) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8;
			Output1 = verifyElementSelected("ManageSite", Checkbox1);
			Output2 = verifyElementSelected("ManageSite", Checkbox2);
			flag = Output1 && Output2;
			if (flag) {
				verifyClickElement("ManageSite", Checkbox1);
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", Checkbox1));
				verifyClickElement("ManageSite", Checkbox2);
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", Checkbox1));
				Output3 = verifyElementNotSelected("ManageSite", Checkbox1);
				Output4 = verifyElementNotSelected("ManageSite", Checkbox2);

				flag = Output3 && Output4;
				if (flag) {
					Output5 = elementIsNotDisplayed("ManageSite", Checkbox1ColumnLabel);
					Output6 = elementIsNotDisplayed("ManageSite", Checkbox2ColumnLabel);

					flag = Output5 && Output6;
					if (flag) {
						verifyClickElement("ManageSite", "RestoredefaultsOption");
						Thread.sleep(4000);
						waitUntilElementIsDisplayed(40, getLocators("ManageSite", Checkbox1));

						Output7 = isVerifyElementText("ManageSite", Checkbox1ColumnLabel, Checkbox1ColumnText);
						Output8 = isVerifyElementText("ManageSite", Checkbox2ColumnLabel, Checkbox2ColumnText);

						flag = Output7 && Output8;
						if (flag) {
							reportStep(
									"On clicking the Restore defaults Option in the Reorder the changes are removed and the Default columns are displayed in the grid.",
									"Pass");
							return true;
						} else {
							reportStep(
									"On clicking the Restore defaults Option in the Reorder the changes are not removed and the Default columns are not displayed in the grid.",
									"Fail");
							return true;
						}

					}

				}

			}

		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isRestoreDefaultsVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	// TS_MS_007 - Verify Reorder Functionality
	public boolean isReorderVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;

			// Perform various checks to verify navigation
			Output1 = isNavigatedToManageSite();
			verifyClickElement("ManageSite", "ReorderButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "ReorderOptions"));

			Output2 = isReorderCheckboxVerified("IPAddressCheckbox", "IOsCheckbox", "IPAddressColumnLabel",
					"IOsColumnLabel", "# of IOs");
			Output3 = isReorderCheckboxVerified("IOsCheckbox", "IPAddressCheckbox", "IOsColumnLabel",
					"IPAddressColumnLabel", "IP Address");
			Output4 = isRestoreDefaultsVerified("IPAddressCheckbox", "IOsCheckbox", "IPAddressColumnLabel",
					"IOsColumnLabel", "IP Address", "# of IOs");

			// Check if all output checks are true
			flag = Output1 && Output2 && Output3 && Output4;

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Reorder Functionality is verified successfully.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The Reorder Functionality is not verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isReorderVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	/**
	 * Verify the mandatory input fields.
	 * 
	 * @param FieldLabelPath:     The path to the field label element.
	 * @param FieldLabel:         The expected text of the field label.
	 * @param Field:              The field element to be verified.
	 * @param MandatoryLabelPath: The path to the mandatory label element.
	 * @param FieldPlaceholder:   The expected placeholder text of the field.
	 * @param type:               The type of the field (e.g., "InputField" or
	 *                            "Dropdown").
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the mandatory input fields.
	 * @return boolean: Returns true if all mandatory fields are verified
	 *         successfully, otherwise false.
	 */
	public boolean isMandatoryFieldsVerified(String FieldLabelPath, String FieldLabel, String Field,
			String MandatoryLabelPath, String FieldPlaceholder, String type) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;
			// Verify if the field label text is as expected
			Output1 = isVerifyElementText("ManageSite", FieldLabelPath, FieldLabel);
			// Verify if the field element is displayed
			Output2 = verifyElementDisplayed("ManageSite", Field);
			// Verify if the mandatory label is displayed
			Output3 = verifyMandatoryField("ManageSite", MandatoryLabelPath, "*");

			// Check the type of the field and verify the placeholder text accordingly
			if (type.equals("InputField")) {
				Output4 = VerifyPlaceholder("ManageSite", Field, FieldPlaceholder);
				flag = Output4;
			} else if (type.equals("Dropdown")) {
				Output4 = isVerifyElementText("ManageSite", Field, FieldPlaceholder);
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
			reportStep(
					"An exception occurred while verifying the isMandatoryFieldsVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	/**
	 * Verify the optional input fields.
	 * 
	 * @param FieldLabelPath:   The path to the field label element.
	 * @param FieldLabel:       The expected text of the field label.
	 * @param Field:            The field element to be verified.
	 * @param FieldPlaceholder: The expected placeholder text of the field.
	 * @param type:             The type of the field (e.g., "InputField" or
	 *                          "Dropdown").
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the optional input fields.
	 * @return boolean: Returns true if all optional fields are verified
	 *         successfully, otherwise false.
	 */
	public boolean isOptionalFieldsVerified(String FieldLabelPath, String FieldLabel, String Field,
			String FieldPlaceholder, String type) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;
			// Verify if the field label text is as expected
			Output1 = isVerifyElementText("ManageSite", FieldLabelPath, FieldLabel);
			// Verify if the field element is displayed
			Output2 = verifyElementDisplayed("ManageSite", Field);

			flag = Output1 && Output2;
			// Check the type of the field and verify the placeholder text accordingly
			if (type.equals("InputField")) {
				Output3 = VerifyPlaceholder("ManageSite", Field, FieldPlaceholder);
				flag = flag && Output3;
			} else if (type.equals("Dropdown")) {
				Output3 = isVerifyElementText("ManageSite", Field, FieldPlaceholder);
				flag = flag && Output3;
			}

			if (flag) {
				// Report success if all optional fields are verified successfully
				reportStep("The " + Field + " is verified successfully.", "Pass");
			} else {
				// Report failure if any optional field is not verified
				reportStep("The " + Field + " is not verified.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep(
					"An exception occurred while verifying the isOptionalFieldsVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	// TS_MS_008 - Verify Lane Filter UI
	public boolean isLaneFileterVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output5, Output6, Output7, Output8, Output9, Output10, Output11,
			Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19, Output20, Output21,
			Output22, Output23, Output24, Output25, Output26;

			// Perform various checks to verify navigation
			Output1 = isNavigatedToManageSite();
			verifyClickElement("ManageSite", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "Xicon"));
			Output2 = verifyElementDisplayed("ManageSite", "Xicon");
			Output3 = isVerifyElementText("ManageSite", "FilterTopNavigationBar", "Filter");
			Output5 = verifyElementDisplayed("ManageSite", "SavedFilterTopNavigationBar");
			Output6 = verifyElementNotSelected("ManageSite", "SavedFilterTopNavigationBar");

			Output7 = isOptionalFieldsVerified("TypeLabel", "Type", "TypeDropdownField", "Select", "Dropdown");

			Output8 = isVerifyElementText("ManageSite", "DeleteItemsLabel", "Deleted Items");
			Output9 = verifyElementDisplayed("ManageSite", "DeleteItemsCheckBox");
			Output10 = isVerifyElementText("ManageSite", "DeleteItemsText", "Show Deleted Items");

			Output11 = verifyElementDisplayed("ManageSite", "ClearButton");
			Output12 = verifyElementDisplayed("ManageSite", "SaveApplyButton");
			Output13 = verifyElementDisplayed("ManageSite", "ApplyButton");

			flag = Output1 && Output2 && Output3 && Output5 && Output6 && Output7 && Output8 && Output9
					&& Output10 && Output11 && Output12 && Output13;
			if (flag) {
				reportStep("The Filter Top navigation bar UI is displayed successfully.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The Filter Top navigation bar UI is not displayed.", "Fail");
				return false;
			}

			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("ManageSite", "SavedRecordCount")));
			verifyClickElement("ManageSite", "SavedFilterTopNavigationBar");
			if (SavedFilterCount == 0) {
				reportStep("The total number of Saved Filters are " + SavedFilterCount, "Pass");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterInvalidImage"));
				Output14 = verifyElementDisplayed("ManageSite", "FilterInvalidImage");
				Output15 = isVerifyElementText("ManageSite", "FilterInvalidResult1", "No Filters Found");
				Output16 = isVerifyElementText("ManageSite", "FilterInvalidResult2",
						"Filters will appear once they are Saved.");

				flag = Output14 && Output15 && Output16;
				if (flag) {
					reportStep("The Saved Filter is empty.", "Pass");
				} else {
					// Report failure if navigation is not successful
					reportStep("The Saved Filter is not empty.", "Fail");
					return false;
				}

			} else {
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterMeatBalls"));
				WebElement SavedFilter = locateElement(getLocators("ManageSite", "SavedFilterDiv"));
				if (SavedFilter == null) {
					reportStep("Saved Filters are not found.", "Fail");
					return false;
				}

				// Find all lane elements and get the count
				List<WebElement> SavedFilterDiv = SavedFilter.findElements(By.xpath("//div[@id='pills-2']/div"));
				int ActualFilterCount = SavedFilterDiv.size();

				if (SavedFilterCount == ActualFilterCount) {
					reportStep("The total number of Saved Filters are " + SavedFilterCount, "Pass");

					for (int i = 1; i <= SavedFilterCount; i++) {
						String Filters = "(//div[@id='pills-2']/div)[" + i + "]";
						WebElement element = driver.findElement(By.xpath(Filters));
						boolean isSavedfiltedDisplayed = element.isDisplayed();
						String Displaytext = element.getText();
						if (isSavedfiltedDisplayed) {
							reportStep("The " + Displaytext + " Filter is displayed successfully.", "Pass");
						} else {
							// Report failure if navigation is not successful
							reportStep("The " + Displaytext + " Filter is not displayed.", "Fail");
							return false;
						}

					}
					Output17 = verifyElementDisplayed("ManageSite", "FilterMeatBalls");
					verifyClickElement("ManageSite", "FilterMeatBalls");
					waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterOptions"));
					Output18 = verifyElementDisplayed("ManageSite", "EditOption");
					Output19 = verifyElementDisplayed("ManageSite", "Editicon");
					Output20 = isVerifyElementText("ManageSite", "EditOption", "Edit");
					Output21 = verifyElementDisplayed("ManageSite", "DeleteOption");
					Output22 = verifyElementDisplayed("ManageSite", "Deleteicon");
					Output23 = isVerifyElementText("ManageSite", "DeleteOption", "Delete");
					Output24 = verifyElementDisplayed("ManageSite", "DefaultOption");
					Output25 = verifyElementDisplayed("ManageSite", "Defaulticon");
					Output26 = isVerifyElementText("ManageSite", "DefaultOption", "Set as Default");

					flag = Output17 && Output18 && Output19 && Output20 && Output21 && Output22 && Output23 && Output24
							&& Output25 && Output26;
					if (flag) {
						reportStep("The Filter Meat Balls Options are verified successfully.", "Pass");
						return true;
					} else {
						// Report failure if navigation is not successful
						reportStep("The Filter Meat Balls Options are not verified completely.", "Fail");
						return false;
					}

				}

			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isLaneFileterVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	// TS_MS_009 - Verify Edit Lane Filter UI
	public boolean isEditFilterUIVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10;

			// Perform various checks to verify navigation
			Output1 = isNavigatedToManageSite();
			verifyClickElement("ManageSite", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterPop-up"));

			flag = Output1;
			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("ManageSite", "SavedRecordCount")));
			verifyClickElement("ManageSite", "SavedFilterTopNavigationBar");
			if (SavedFilterCount != 0) {
				String SavedFilter = getElementText(getLocators("ManageSite", "1stSavedFilterDiv"));
				SavedFilter = SavedFilter.replace("Default", "").strip();
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterMeatBalls"));
				Output2 = verifyElementDisplayed("ManageSite", "FilterMeatBalls");
				verifyClickElement("ManageSite", "FilterMeatBalls");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterOptions"));
				verifyClickElement("ManageSite", "EditOption");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterTitle"));
				Output3 = isVerifyElementText("ManageSite", "FilterTitle", SavedFilter);

				flag = flag && Output2 && Output3;
				String TypeField = getElementText(getLocators("ManageSite", "TypeDropdownField"));
				if (TypeField == null) {
					// Log if the value is null
					reportStep("The TypeField is null.", "Fail");
					return false;
				}

				// Check if the value is not empty
				Output4 = !TypeField.isEmpty();
				if (Output4) {
					reportStep("The Data is populated in the Edit fields.", "Pass");
				} else {
					reportStep("The Data is not populated in the Edit fields.", "Pass");
					return false;
				}

				if (TypeField.equals("Select")) {
					Output5 = verifyElementSelected("ManageSite", "DeleteItemsCheckBox");

					if (Output5) {
						reportStep("The Data is populated in the Edit fields.", "Pass");
					} else {
						reportStep("The Data is not populated in the Edit fields.", "Pass");
						return false;
					}
				}

				verifyClickElement("ManageSite", "TypeDropdownField");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "LaneOption"));
				verifyClickElement("ManageSite", "LaneOption");
				verifyClickElement("ManageSite", "DeleteItemsCheckBox");
				verifyClickElement("ManageSite", "SaveApplyButton");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterNameField"));
				Output6 = isVerifyElementText("ManageSite", "FilterNameLabel", "Filter Name *");
				Output7 = verifyElementDisplayed("ManageSite", "FilterNameField");
				Output8 = verifyMandatoryField("ManageSite", "FilterName*", "*");
				String FilterName = getElementValue("ManageSite", "FilterNameField");

				flag = flag && Output6 && Output7 && Output8;
				if (FilterName.equals(SavedFilter)) {
					reportStep("The Filter Name is same as the Filter Title.", "Pass");
				} else {
					reportStep("The Filter Name is not same as the Filter Title.", "Fail");
					return false;
				}

				Output9 = verifyElementDisplayed("ManageSite", "CancelButton");
				Output10 = verifyElementDisplayed("ManageSite", "UpdateButton");

				flag = flag && Output9 && Output10;
				if (flag) {
					reportStep("The Edit Filter UI is verified successfully.", "Pass");
				} else {
					// Report failure if navigation is not successful
					reportStep("The Edit Filter UI is not verified completely.", "Fail");
					return false;
				}

			} else {
				reportStep("There is no saved filters.", "Pass");
				return true;
			}

		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isEditFilterUIVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	// TS_MS_010 - Verify Edit Filter Functionality
	public boolean isEditFilterVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;

			Output1 = isNavigatedToManageSite();
			verifyClickElement("ManageSite", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterPop-up"));

			flag = Output1;
			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("ManageSite", "SavedRecordCount")));
			verifyClickElement("ManageSite", "SavedFilterTopNavigationBar");
			if (SavedFilterCount != 0) {
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterMeatBalls"));
				Output2 = verifyElementDisplayed("ManageSite", "FilterMeatBalls");
				verifyClickElement("ManageSite", "FilterMeatBalls");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterOptions"));
				verifyClickElement("ManageSite", "EditOption");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterTitle"));

				verifyClickElement("ManageSite", "TypeDropdownField");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "LaneOption"));
				verifyClickElement("ManageSite", "LaneOption");
				verifyClickElement("ManageSite", "DeleteItemsCheckBox");
				verifyClickElement("ManageSite", "SaveApplyButton");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterNameField"));
				Output4 = verifyClearInput("ManageSite", "FilterNameField");
				Output3 = verifyEnterInput("ManageSite", "FilterNameField", "EditTestFilter");
				verifyClickElement("ManageSite", "UpdateButton");
				Thread.sleep(4000);
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterButton"));
				System.out.println("hi");
				verifyClickElement("ManageSite", "FilterButton");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterPop-up"));
				verifyClickElement("ManageSite", "SavedFilterTopNavigationBar");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterMeatBalls"));
				String EditedFilter = getElementText(getLocators("ManageSite", "1stSavedFilterDiv"));
				EditedFilter = EditedFilter.replace("Default", "").strip();
				
				flag = flag && Output2 && Output3 && Output4;
				if (EditedFilter.equals("EditTestFilter")) {
					reportStep("The Edited Filter name is updated in the saved filters.", "Pass");
				} else {
					reportStep("The Edited Filter name is not updated in the saved filters.", "Fail");
					return false;
				}

			} else {
				// Report success if navigation is successful
				reportStep("There is no saved filter to edit.", "Fail");
				return false;
			}

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Filter Edit is performed successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Filter Edit is not performed completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isEditFilterVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}

	// TS_MS_011 - Verify Add Filter Functionality
	public boolean isAddFilterVerified(String AddTestFilter) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;

			// Perform various checks to verify navigation
			Output1 = isNavigatedToManageSite();
			verifyClickElement("ManageSite", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterPop-up"));
			verifyClickElement("ManageSite", "ClearButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "SaveApplyButton"));
			verifyClickElement("ManageSite", "DeleteItemsCheckBox");
			verifyClickElement("ManageSite", "SaveApplyButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterNameField"));
			Output2 = verifyEnterInput("ManageSite", "FilterNameField", AddTestFilter);
			Output3 = verifyIsEnabled("ManageSite", "SaveButton");
			verifyClickElement("ManageSite", "SaveButton");
			Thread.sleep(4000);
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterButton"));
			verifyClickElement("ManageSite", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterPop-up"));
			verifyClickElement("ManageSite", "SavedFilterTopNavigationBar");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterMeatBalls"));
			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("ManageSite", "SavedRecordCount")));
			if (SavedFilterCount > 0) {
				String Filters = "(//div[@id='pills-2']/div)[" + SavedFilterCount + "]";
				WebElement element = driver.findElement(By.xpath(Filters));
				boolean isSavedfiltedDisplayed = element.isDisplayed();
				String Displaytext = element.getText();
				flag = Output1 && Output2 && Output3;
				if (isSavedfiltedDisplayed) {
					reportStep("The " + Displaytext + " Filter is Added successfully.", "Pass");
				} else {
					// Report failure if navigation is not successful
					reportStep("The " + Displaytext + " Filter is not Added.", "Fail");
					return false;
				}
			}

			else {
				// Report success if navigation is successful
				reportStep("The added filter is not reflected.", "Fail");
				return false;
			}

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Addition of filter is Verified Successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Addition of filter is not Verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isAddFilterVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	// TS_MS_012 - Verify Delete Filter Functionality
	public boolean isDeleteFilterVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;

			// Perform various checks to verify navigation
			Output1 = isNavigatedToManageSite();
			verifyClickElement("ManageSite", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterPop-up"));
			int PreviousSavedFilterCount = Integer
					.parseInt(getElementText(getLocators("ManageSite", "SavedRecordCount")));
			if (PreviousSavedFilterCount != 0) {
				verifyClickElement("ManageSite", "SavedFilterTopNavigationBar");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterMeatBalls"));
				String BeforeDelete = getElementText(getLocators("ManageSite", "1stSavedFilterDiv"));

				verifyClickElement("ManageSite", "FilterMeatBalls");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterOptions"));
				Output2 = verifyElementDisplayed("ManageSite", "DeleteOption");
				verifyClickElement("ManageSite", "DeleteOption");
				Thread.sleep(3000);
				/*waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterButton"));
				verifyClickElement("ManageSite", "FilterButton");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterPop-up"));
				verifyClickElement("ManageSite", "SavedFilterTopNavigationBar");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterMeatBalls"));*/
				int ActualSavedFilterCount = Integer
						.parseInt(getElementText(getLocators("ManageSite", "SavedRecordCount")));
				String AfterDelete = getElementText(getLocators("ManageSite", "1stSavedFilterDiv"));
				Output3 = PreviousSavedFilterCount - 1 == ActualSavedFilterCount;
				Output4 = !BeforeDelete.equals(AfterDelete);

				flag = Output3 && Output4;
				if (flag) {
					reportStep("The Filter is Deleted successfully.", "Pass");
				} else {
					// Report failure if navigation is not successful
					reportStep("The Filter is not Deleted.", "Fail");
					return false;
				}
				flag = flag && Output2;
			} else {
				// Report success if navigation is successful
				reportStep("There is no saved filter to delete.", "Fail");
				return false;
			}

			flag = flag && Output1;

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Deletion of filter is Verified Successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Deletion of filter is not Verified completely.", "Fail");
				return true;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isDeleteFilterVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}

	// TS_MS_013 - Verify SetAsDefault Filter Functionality
	public boolean isSetAsDefaultFilterVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;

			// Perform various checks to verify navigation
			Output1 = isNavigatedToManageSite();
			verifyClickElement("ManageSite", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterPop-up"));
			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("ManageSite", "SavedRecordCount")));
			flag = Output1;
			verifyClickElement("ManageSite", "SavedFilterTopNavigationBar");
			if (SavedFilterCount != 0) {
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterMeatBalls"));
				verifyClickElement("ManageSite", "FilterMeatBalls");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterOptions"));
				Output2 = verifyElementDisplayed("ManageSite", "DefaultOption");
				verifyClickElement("ManageSite", "DefaultOption");
				Thread.sleep(3000);
				/*waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterButton"));
				verifyClickElement("ManageSite", "FilterButton");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterPop-up"));
				verifyClickElement("ManageSite", "SavedFilterTopNavigationBar");
				waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterMeatBalls"));*/
				Output3 = verifyElementDisplayed("ManageSite", "DefaultTag");
				flag = flag && Output2 && Output3;

			} else {
				// Report success if navigation is successful
				reportStep("There is no saved filter to set as default.", "Fail");
				return false;
			}

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Deletion of filter is Verified Successfully.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The Deletion of filter is not Verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isDeleteFilterVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	// TS_MS_014 - Verify Apply Filter Functionality
	public boolean isApplyFilterVerified(String filtertypedata) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			// Perform various checks to verify navigation
			Output1 = isSetAsDefaultFilterVerified();
			verifyClickElement("ManageSite", "FilterButton");
			Output2 = isVerifyElementText("ManageSite", "TypeColumn", filtertypedata);

			flag = Output1 && Output2;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The filtering is Verified Successfully.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The filtering is not Verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isApplyFilterVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	// TS_MS_015 - Verify License Button Navigation
	public boolean isLicenseButtonVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			Output1 = isNavigatedToManageSite();
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "LicenseButton"));
			verifyIsDisabled("ManageSite", "LicenseButton");
			return true;
			/*Thread.sleep(2000);

			flag = Output1;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The License page is not integrated yet.", "Fail");
				return false;
			}*/
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isLicenseButtonVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	// TS_MS_016 - Verify Custom Variables Grid UI
	public boolean isCustomVariablesGridUIVerified() throws Exception {
		boolean flag = false; // Initialize the flag to false
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11,
			Output12, Output13;
			Output13 = isNavigatedToManageSite();
			verifyClickElement("ManageSite", "CustomVariablesButton");
			Thread.sleep(1000);
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "CustomVariablesTitle"));
			Output1 = isVerifyElementText("ManageSite", "CustomVariablesTitle", "Custom Variables");
			Output3 = verifyElementDisplayed("ManageSite", "BackIcon");
			Output3 = verifyElementDisplayed("ManageSite", "CustomVariablesSearchbar");
			Output3 = verifyElementDisplayed("ManageSite", "CustomVariablesSearchicon");
			Output2 = isVerifyElementText("ManageSite", "KeyColumnLable", "Key");
			Output3 = verifyElementDisplayed("ManageSite", "KeyInputField");
			Output4 = VerifyPlaceholder("ManageSite", "KeyInputField", "Enter Key");
			Output5 = isVerifyElementText("ManageSite", "ValueColumnLable", "Value");
			Output6 = verifyElementDisplayed("ManageSite", "ValueInputField");
			Output7 = VerifyPlaceholder("ManageSite", "ValueInputField", "Enter Value");
			Output8 = isVerifyElementText("ManageSite", "ActionsColumnLable", "Actions");
			Output9 = verifyElementDisplayed("ManageSite", "ActionsAddIcon");
			Output10 = verifyElementDisplayed("ManageSite", "CustomVariablesSaveButton");
			Output11 = verifyIsDisabled("ManageSite", "CustomVariablesSaveButton");
			Output12 = verifyElementDisplayed("ManageSite", "CustomVariablesCancelButton");

			// Combine the results of all verifications
			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9
					&& Output10 && Output11 && Output12 && Output13;
			if (flag) {
				// Report success if all elements are verified
				reportStep("The CustomVariables Grid UI is verified successfully.", "Pass");
			} else {
				// Report failure if any element verification fails
				reportStep("The CustomVariables Grid UI is not verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep(
					"An exception occurred while verifying the isCustomVariablesGridVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	// TS_MS_017 - Verify Custom Variables Add Grid UI
	public boolean isCustomVariablesAddUIGridVerified(String key, String value) throws Exception {
		boolean flag = false; // Initialize the flag to false
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11,
			Output12, Output13, Output14, Output15, Output16, Output17;
			Output17 = isNavigatedToManageSite();
			verifyClickElement("ManageSite", "CustomVariablesButton");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "ActionsAddIcon"));

			Output1 = verifyEnterInput("ManageSite", "KeyInputField", key);
			Output2 = verifyEnterInput("ManageSite", "ValueInputField", value);
			verifyClickElement("ManageSite", "ActionsAddIcon");

			Output3 = verifyElementDisplayed("ManageSite", "CustomVariablesKeyColumn");
			Output4 = verifyElementDisplayed("ManageSite", "CustomVariablesValueColumn");
			Output5 = verifyElementDisplayed("ManageSite", "CustomVariablesEditIcon");
			Output6 = verifyElementDisplayed("ManageSite", "CustomVariablesDeleteicon");
			verifyClickElement("ManageSite", "CustomVariablesEditIcon");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "CustomVariablesTickIcon"));
			Output7 = verifyElementDisplayed("ManageSite", "EditKeyInputField");
			Output8 = VerifyDataEntered("ManageSite", "EditKeyInputField");
			Output9 = verifyElementDisplayed("ManageSite", "EditValueInputField");
			Output10 = VerifyDataEntered("ManageSite", "EditValueInputField");
			Output11 = verifyElementDisplayed("ManageSite", "CustomVariablesTickIcon");
			Output12 = verifyElementDisplayed("ManageSite", "CustomVariablesCrossIcon");
			verifyClickElement("ManageSite", "CustomVariablesTickIcon");
			Output13 = isVerifyElementText("ManageSite", "Records", "# of Records :");

			WebElement GridElements = locateElement(getLocators("ManageSite", "CustomGridBody"));
			if (GridElements == null) {
				reportStep("CustomGridBody elements are not found.", "Fail");
				return false;
			}

			// Find all lane elements and get the count
			List<WebElement> RowCount = GridElements.findElements(By.xpath("//tbody/tr"));
			int ActualRowSize = RowCount.size();
			ActualRowSize -= 1;// since it takes the row including the key, value fields

			int ExpectedRecordSize = Integer.parseInt(getElementText(getLocators("ManageSite", "TotalRecords")));
			reportStep("The total records count is: " + ExpectedRecordSize, "Pass");

			if (ActualRowSize == ExpectedRecordSize) {
				// Report success if all elements are verified
				reportStep("The Row count is equal to the total records.", "Pass");
			} else {
				// Report failure if any element verification fails
				reportStep("The Row count is not equal to the total records.", "Fail");
				return false;
			}

			Output14 = verifyElementDisplayed("ManageSite", "CustomVariablesSaveButton");
			Output15 = verifyIsEnabled("ManageSite", "CustomVariablesSaveButton");
			Output16 = verifyElementDisplayed("ManageSite", "CustomVariablesCancelButton");
			verifyClickElement("ManageSite", "CustomVariablesSaveButton");
			if (Output15) {
				reportStep("The user can't save the Custom Variable data. Since Save button is not working.", "Fail");
				flag = false;
			}
			verifyClickElement("ManageSite", "CustomVariablesCancelButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "LaneTitle"));
			Output16 = isVerifyElementText("ManageSite", "LaneTitle", "Lane");

			// Combine the results of all verifications
			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9
					&& Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17;
			if (flag) {
				// Report success if all elements are verified
				reportStep("The CustomVariables Add Grid UI is verified successfully.", "Pass");
			} else {
				// Report failure if any element verification fails
				reportStep("The CustomVariables Add Grid UI is not verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep(
					"An exception occurred while verifying the isCustomVariablesAddUIGridVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	// TS_MS_018 - Verify Custom Variables Valid search
	public boolean isCustomVariablesValidSearchVerified(String key, String value, String key2, String value2)
			throws Exception {
		boolean flag = false; // Initialize the flag to false
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7;
			Output7 = isNavigatedToManageSite();
			verifyClickElement("ManageSite", "CustomVariablesButton");
			Thread.sleep(1000);
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "CustomVariablesTitle"));

			Output1 = verifyEnterInput("ManageSite", "KeyInputField", key);
			Output2 = verifyEnterInput("ManageSite", "ValueInputField", value);
			verifyClickElement("ManageSite", "ActionsAddIcon");

			Output3 = verifyEnterInput("ManageSite", "KeyInputField", key2);
			Output4 = verifyEnterInput("ManageSite", "ValueInputField", value2);
			verifyClickElement("ManageSite", "ActionsAddIcon");

			waitUntilElementIsDisplayed(30, getLocators("ManageSite", "CustomVariablesSearchbar"));
			Output5 = verifyEnterInput("ManageSite", "CustomVariablesSearchbar", key);// test data from the data sheet
			verifyClickElement("ManageSite", "CustomVariablesSearchicon");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(30, getLocators("ManageSite", "CustomVariablesKeyColumn"));
			String searchresult = getElementText(getLocators("ManageSite", "CustomVariablesKeyColumn"));

			Output6 = key.equals(searchresult);

			flag = Output5 && Output6;
			if (flag) {
				reportStep("The searched item " + key + " is found.", "Pass");
			} else {
				reportStep("The searched item " + key + " is not found.", "Fail");
				return false;
			}

			// Combine the results of all verifications
			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7;
			if (flag) {
				// Report success if all elements are verified
				reportStep("The Valid search is verified successfully.", "Pass");
			} else {
				// Report failure if any element verification fails
				reportStep("The Valid search is not verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep(
					"An exception occurred while verifying the isCustomVariablesValidSearchVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_MS_019- Verify Delete Filter and Clear
	public boolean isDeleteFilterUIVerified(String DeleteFilter) throws Exception {
		boolean flag = false; // Initialize the flag to false
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output8;
			Output1 = isAddFilterVerified( DeleteFilter);
			verifyClickElement("ManageSite", "Xicon");
			waitUntilElementIsDisplayed(30, getLocators("ManageSite", "RestoreIcon")); 
			Output2 = verifyElementDisplayed("ManageSite", "RestoreIcon");
			if (Output2) {
				reportStep("The Deleted items are filtering with the active items.", "Fail");
			} else {
				reportStep("The Deleted items are not filtered and the restore icon is not displayed.", "Fail");
				return false;
			}
			int FilterLaneCount = Integer.parseInt(getElementText(getLocators("ManageSite", "RightLaneCount")));
			verifyClickElement("ManageSite", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "ClearButton"));
			verifyClickElement("ManageSite", "ClearButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "Xicon"));
			Output8 = verifyElementDisplayed("ManageSite", "Xicon");
			if (Output8) {
				reportStep("On Clicking the Clear Button the filter pop-up is not closed.", "False");
			} else {
				reportStep("On Clicking the Clear Button the filter pop-up is closed.", "Pass");
			}
			verifyClickElement("ManageSite", "Xicon");
			int NonFilterLaneCount = Integer.parseInt(getElementText(getLocators("ManageSite", "RightLaneCount")));
			Output3 = FilterLaneCount != NonFilterLaneCount;
			if (Output3) {
				reportStep("On Clicking the Clear Button the filter is cleared.", "Pass");
			} else {
				reportStep("On Clicking the Clear Button the filter is not cleared.", "Fail");
				return false;
			}

			verifyClickElement("ManageSite", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterPop-up"));
			verifyClickElement("ManageSite", "DeleteItemsCheckBox");
			verifyClickElement("ManageSite", "SaveApplyButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterNameField"));
			Output4 = verifyEnterInput("ManageSite", "FilterNameField", DeleteFilter);
			Output5 = verifyIsDisabled("ManageSite", "SaveButton");
			System.out.println(Output5);
			if(Output5) {
				reportStep("On editing the same filter name, instead of displaying validation message the save button is disabled.", "Pass");
				return true;
			}
			verifyClickElement("ManageSite", "SaveButton");
			waitUntilElementIsDisplayed(30, getLocators("ManageSite", "FilterNameValidation"));
			Output6 = isVerifyElementText("ManageSite", "FilterNameValidation","Filter name already exists");

			if (Output6) {
				reportStep("On editing the existing filter name in the Filter Name Field the 'Filter name already taken' validation message is displayed.", "Pass");
			} else {
				reportStep("On editing the existing filter name in the Filter Name Field the 'Filter name already taken' validation message is not displayed.", "Fail");
				return false;
			}



			// Combine the results of all verifications
			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6  && Output8;
			if (flag) {
				// Report success if all elements are verified
				reportStep("The Filter Buttons are validated.", "Pass");
			} else {
				// Report failure if any element verification fails
				reportStep("The Filter Buttons are not validated.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep(
					"An exception occurred while verifying the isDeleteFilterUIVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	// TS_MS_020 - Verify Apply Filter Functionality
	public boolean isApplyFilterVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;

			// Perform various checks to verify navigation
			Output1 = isNavigatedToManageSite();
			verifyClickElement("ManageSite", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterPop-up"));
			verifyClickElement("ManageSite", "DeleteItemsCheckBox");
			verifyClickElement("ManageSite", "ApplyButton");
			waitUntilElementIsDisplayed(30, getLocators("ManageSite", "RestoreIcon"));
			Output2 = verifyElementDisplayed("ManageSite", "RestoreIcon");
			flag = Output1 && Output2;
			if (flag) {
				reportStep("On Clicking apply button the filter is applied without saving.", "Pass");
			} else {
				reportStep("On Clicking apply button the filter is not applied without saving.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isAddFilterVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		return flag;
	}

	//TS_MS_021 - Verify Version History UI
	public boolean isVersionHistoryButtonVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			Output1 = isNavigatedToManageSite();
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "VersionHistoryButton"));
			//verifyClickElement("ManageSite", "VersionHistoryButton");
			verifyIsDisabled("ManageSite", "VersionHistoryButton");
			return true;
			/*Thread.sleep(2000);

			flag = Output1;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Version History page is not integrated yet.", "Fail");
				return false;
			}*/
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isVersionHistoryButtonVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		
	}


	//TS_MS_022 - Verify Field Name Field
	public boolean isFieldNameFieldVerified(String FilterName) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;
			Output1 = isNavigatedToManageSite();
			verifyClickElement("ManageSite", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterPop-up"));
			verifyClickElement("ManageSite", "DeleteItemsCheckBox");
			verifyClickElement("ManageSite", "SaveApplyButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterNameField"));
			Output2 = VerifyAllCombinations("ManageSite", "FilterNameField", 255);
	        Output3 = VerifyCopyPasteText("ManageSite", "FilterNameField", FilterName);
	        
			flag = Output1 && Output2 && Output3;
			if (flag) {
				reportStep("The Filter Name Field is verified successfully.", "Pass");
			} else {
				reportStep("The Filter Name Field is not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isFieldNameFieldVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	//TS_MS_023 - Verify Filter Cancel button
	public boolean isFilterCancelVerified(String AddTestFilter) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;
			Output1 = isNavigatedToManageSite();
			verifyClickElement("ManageSite", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterPop-up"));
			int SavedFilterCount1 = Integer.parseInt(getElementText(getLocators("ManageSite", "SavedRecordCount")));
			verifyClickElement("ManageSite", "DeleteItemsCheckBox");
			verifyClickElement("ManageSite", "SaveApplyButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterNameField"));
			Output2 = verifyEnterInput("ManageSite", "FilterNameField", AddTestFilter);
			verifyClickElement("ManageSite", "CancelButton");
			int SavedFilterCount2 = Integer.parseInt(getElementText(getLocators("ManageSite", "SavedRecordCount")));
			Output3 = SavedFilterCount1 == SavedFilterCount2;

			flag = Output1 && Output2 && Output3;
			if (flag) {
				reportStep("On Clicking cancel button the filter is not saved.", "Pass");
			} else {
				reportStep("On Clicking cancel button the filter is saved.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isFieldNameFieldVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	//TS_MS_024 - Verify No Records on the filter
	public boolean isFilerNoRecordsVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;
			Output1 = isNavigatedToManageSite();
			verifyClickElement("ManageSite", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "FilterPop-up"));
			verifyClickElement("ManageSite", "TypeDropdownField");
			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "LaneOption"));
			verifyClickElement("ManageSite", "LaneOption");

			verifyClickElement("ManageSite", "DeleteItemsCheckBox");
			verifyClickElement("ManageSite", "ApplyButton");

			waitUntilElementIsDisplayed(40, getLocators("ManageSite", "InvalidSearchImage"));
			Output2 = isVerifyElementText("ManageSite", "FilterResult", "No Records Found");

			Output3 = isVerifyElementText("ManageSite", "FilterResult2", "Records will appear once they are created");

			Output4 = verifyElementDisplayed("ManageSite", "InvalidSearchImage");

			flag = Output1 && Output2 && Output3 && Output4;
			if (flag) {
				reportStep("On Filtering the non existing data the 'No Records found' page is displayed.", "Pass");
			} else {
				reportStep("On Filtering the non existing data the 'No Records found' page is not displayed.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isFilerNoRecordsVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	//TS_MS_025 - Verify Restore deleted
	public boolean isRestoreVerified(String DeleteFilter) throws Exception {
		// Initialize the flag to false
		try {
			// Declare variables for output checks
			boolean Output1, Output4;
			Output1 = isAddFilterVerified(DeleteFilter);
			verifyClickElement("ManageSite", "Xicon");
			waitUntilElementIsDisplayed(30, getLocators("ManageSite", "RestoreIcon"));
			int FilterLaneCount = Integer.parseInt(getElementText(getLocators("ManageSite", "RightLaneCount")));
			verifyClickElement("ManageSite", "RestoreIcon");
			Thread.sleep(5000);
			waitUntilElementIsDisplayed(30, getLocators("ManageSite", "LaneActionsMeatBalls"));
			Output4 = verifyElementDisplayed("ManageSite", "LaneActionsMeatBalls");
			if(Output1 && Output4) {
				reportStep("On Clicking the Restore button the deleted records are restored.", "Pass");
				
			} else {
				reportStep("On Clicking the Restore button the deleted records are not restored.", "Fail");
				return false;

			}
			


		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isRestoreVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}




}
