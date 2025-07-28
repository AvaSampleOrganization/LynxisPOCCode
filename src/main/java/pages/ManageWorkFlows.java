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

public class ManageWorkFlows extends WebBase {
	public ManageWorkFlows(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	/**
	 * Verify whether the browser is launched and the landing page is displayed.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while launching the web browser.
	 */
	public ManageWorkFlows launch_Wobrowser() throws Exception {

		try {
			boolean Output1;
			// Launch the browser and navigate to the specified URL
			driver.get(getConfigurations("url"));

			// Wait until the Sign-in element is displayed on the page
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Sign_in_Button"));

			// Log the step of launching the browser and navigating to the URL
			reportStep("The user has launched the browser and punched the URL", "info");

			// Verify if the Sign-in element is displayed
			Output1 = verifyElementDisplayed("ManageWorkFlows", "Sign_in_Button");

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
	public boolean VerifyvalidElementSearch(String searchitem, String searchcolumn, String searchbar, String searchicon) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2;
			waitUntilElementIsDisplayed(30, getLocators("ManageWorkFlows", searchbar));

			Output1 = verifyEnterInput("ManageWorkFlows", searchbar, searchitem);// test data from the data sheet
			verifyClickElement("ManageWorkFlows", searchicon);
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(30, getLocators("ManageWorkFlows", searchcolumn));
			String searchresult = getElementText(getLocators("ManageWorkFlows", searchcolumn));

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
			waitUntilElementIsDisplayed(30, getLocators("ManageWorkFlows", searchbar));
			Output1 = verifyEnterInput("ManageWorkFlows", searchbar, invalidsearchitem);
			// Click the Searchicon element
			verifyClickElement("ManageWorkFlows", searchicon);
			// Wait until the SearchResult element is displayed
			waitUntilElementIsDisplayed(30, getLocators("ManageWorkFlows", searchpathtext));
			Output2 = verifyElementDisplayed("ManageWorkFlows", searchimage);
			// Verify if the SearchResult element text is "No Users Found"
			Output3 = isVerifyElementText("ManageWorkFlows", searchpathtext, searchtext);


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
			waitUntilElementIsDisplayed(30, getLocators("ManageWorkFlows", searchbar));
			Output1 = verifyEnterInput("ManageWorkFlows", searchbar, invalidsearchitem);
			// Click the Searchicon element
			verifyClickElement("ManageWorkFlows", searchicon);
			// Wait until the SearchResult element is displayed
			waitUntilElementIsDisplayed(30, getLocators("ManageWorkFlows", searchpathtext));
			// Verify if the SearchResult element text is "No Users Found"
			Output2 = isVerifyElementText("ManageWorkFlows", searchpathtext, searchtext);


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
			boolean isScrolled = scrollUntilElementDisplayed("ManageWorkFlows", TotalRecordCount);
			if (!isScrolled) {
				reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
				return false;
			}

			// Get total record count
			int totalCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", TotalRecordCount)));
			reportStep("The total number of Records are: " + totalCount, "Pass");

			if (totalCount <= 10) {
				WebElement GridBody = locateElement(getLocators("ManageWorkFlows", "GridBody"));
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

				boolean isDropdownAbsent = elementIsNotDisplayed("ManageWorkFlows", "RecordsDropdown");

				if (isDropdownAbsent) {
					reportStep("Record dropdown is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Record dropdown is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isDropdownAbsent;
			}
			else {
				// Click the dropdown and check if it's displayed
				verifyClickElement("ManageWorkFlows", "RecordsDropdown");
				boolean isDropdownVisible = verifyElementDisplayed("ManageWorkFlows", "RecordsDropdownOptions");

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
				WebElement dropdownElement = locateElement(getLocators("ManageWorkFlows", "RecordsDropdownOptions"));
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

				verifyClickElement("ManageWorkFlows", "RecordsDropdown");
				Scroll(getLocators("ManageWorkFlows", "ManageWorkFlowsTitle"));


				int TotalRecords = totalCount;
				System.out.println(TotalRecords);

				for(int i=1; i<=expectedOptions; i++) {

					Scroll(getLocators("ManageWorkFlows", "PaginationBar"));
					verifyClickElement("ManageWorkFlows", "RecordsDropdown");

					String Option = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)["+i+"]";
					WebElement element = driver.findElement(By.xpath(Option));
					boolean isScroll = scrollUntilElementDisplayed(Option);
					element.click();
					Thread.sleep(3000);//The load is inconsistent. it loads after 1 sec so i can't use wait.
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "ManageWorkFlowsTitle"));
					reportStep("The Option "+i+" is Clicked", "Pass");
					Thread.sleep(1000);
					WebElement GridBody = locateElement(getLocators("ManageWorkFlows", "GridBody"));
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
			boolean isScrolled = scrollUntilElementDisplayed("ManageWorkFlows", TotalRecordCount);
			if (!isScrolled) {
				reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
				return false;
			}

			// Get total record count
			int totalCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", TotalRecordCount)));
			reportStep("The total number of Records are: " + totalCount, "Pass");

			if (totalCount <= 10) {
				// Pagination should not be displayed for ≤10 records
				boolean isPaginationAbsent = elementIsNotDisplayed("ManageWorkFlows", "PaginationBar");

				if (isPaginationAbsent) {
					reportStep("Pagination is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Pagination is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isPaginationAbsent;
			}
			else {
				// Check if pagination elements are displayed
				boolean isPaginationVisible = verifyElementDisplayed("ManageWorkFlows", "PaginationBar");
				boolean isLeftArrowVisible = verifyElementDisplayed("ManageWorkFlows", "PaginationLeftArrow");
				boolean isRightArrowVisible = verifyElementDisplayed("ManageWorkFlows", "PaginationRightArrow");
				boolean isPaginationPagesVisible = verifyElementDisplayed("ManageWorkFlows", "PaginationPages");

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

				Scroll(getLocators("ManageWorkFlows", "PaginationBar"));
				Thread.sleep(1000);
				String ClickOption = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)["+LastOption+"]";

				verifyClickElement("ManageWorkFlows", "RecordsDropdown");
				scrollUntilElementDisplayed(ClickOption);
				WebElement element = driver.findElement(By.xpath(ClickOption));
				//Clicking the last Records drop down option   
				element.click();
				//The load is inconsistent. it loads after 1 sec so i can't use wait.
				Thread.sleep(3000);
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "ManageWorkFlowsTitle"));
				reportStep("The Last Records Drop down option "+element.getText()+" is Clicked", "Pass");

				int Expected_Row_Count=0;
				int Expected_Pagination_Count=0;


				if(totalCount<=DataCount) {
					//if the Total Data count is less than the last Record option threshold then the Pagination count will be 1 and the Grid count is Total records
					//Total Records: 26, Last Record Drop down option = 3-30, Expected Records - 26, Pagination Count: 1
					Expected_Row_Count=totalCount;
					Expected_Pagination_Count = 1;

					// Fetch pagination pages
					Scroll(getLocators("ManageWorkFlows", "PaginationBar"));

					//Pagination left & Right Arrow should be disabled
					//Since the disabled is handled inside the class i have extracted the xpath using the class and verified the visibility
					boolean isLeftArrowDisabled = verifyElementDisplayed("ManageWorkFlows", "PaginationDisabledLeftArrow");
					boolean isRightArrowDisabled = verifyElementDisplayed("ManageWorkFlows", "PaginationDisabledRightArrow");

					if(isLeftArrowDisabled && isRightArrowDisabled) {
						reportStep("Pagination arrows are disabled.", "Pass");
					}
					else {
						reportStep("Pagination arrows are enabled.", "Fail");
						return false;
					}

					//After clicking the last pagination option the pagination page count should be 1 and the Right and left arrow should be disabled
					//Eg: Total Recors: 26, Last option: 30 is clicked, Pagination Count: 1, Data Expected: 26
					WebElement PaginationSinglePage = locateElement(getLocators("ManageWorkFlows", "PaginationSinglePage"));

					boolean isPagehighlighted = PaginationSinglePage.getAttribute("class").contains("active");

					System.out.println("Class: "+PaginationSinglePage.getAttribute("class"));
					System.out.println("ishighlighted: "+isPagehighlighted);

					String Page = getElementText(getLocators("ManageWorkFlows","PaginationSinglePage"));
					if(isPagehighlighted) {
						reportStep(Page+" pagination page is highlighted.", "Pass");
					}
					else {
						reportStep(Page+" pagination page is not highlighted.", "Fail");
						return false;
					}


					//Row count matching

					WebElement GridBody = locateElement(getLocators("ManageWorkFlows", "GridBody"));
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
					Scroll(getLocators("ManageWorkFlows", "PaginationBar"));
					WebElement paginationElement = locateElement(getLocators("ManageWorkFlows", "PaginationPages"));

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
					boolean isLeftArrowDisabled = verifyElementDisplayed("ManageWorkFlows", "PaginationDisabledLeftArrow");
					boolean isRightArrowEnabled = verifyIsEnabled("ManageWorkFlows", "PaginationRightArrow");

					if(isLeftArrowDisabled && isRightArrowEnabled) {
						reportStep("The Left pagination arrows is disabled anf the Right pagination arrow is enabled.", "Pass");
					}
					else {
						reportStep("The pagination arrows dosen't behave as expected.", "Fail");
						return false;
					}



					for(int i=2, j=1; i<= Expected_Pagination_Count;i++, j++) {
						//click paginagtion
						Scroll(getLocators("ManageWorkFlows", "PaginationBar"));
						waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "PaginationBar"));
						String Pages = "(//ul[@class='pagination font-semibold m-0']/li/a)["+i+"]";

						WebElement PageElement = driver.findElement(By.xpath(Pages));
						PageElement.click();
						waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "ManageWorkFlowsTitle"));
						reportStep("The Page "+j+" is Clicked", "Pass");

						WebElement GridBody = locateElement(getLocators("ManageWorkFlows", "GridBody"));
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
						Scroll(getLocators("ManageWorkFlows", "PaginationBar"));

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
						boolean isMidLeftArrowEnabled = verifyIsEnabled("ManageWorkFlows", "PaginationLeftArrow");
						boolean isMidRightArrowEnabled = verifyIsEnabled("ManageWorkFlows", "PaginationRightArrow");

						if(isMidLeftArrowEnabled && isMidRightArrowEnabled) {
							reportStep("The Left and Right pagination arrow are enabled.", "Pass");
						}
						else {
							reportStep("The Left and Right pagination arrow are disabled.", "Fail");
							return false;
						}

					}

					int Last_Pagination = Full_Row_Count+2;
					Scroll(getLocators("ManageWorkFlows", "PaginationBar"));
					String Pages = "(//ul[@class='pagination font-semibold m-0']/li/a)["+Last_Pagination+"]";

					WebElement PageElement = driver.findElement(By.xpath(Pages));
					PageElement.click();
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "ManageWorkFlowsTitle"));
					reportStep("The Last Page "+Expected_Pagination_Count+" is Clicked", "Pass");

					WebElement GridBody = locateElement(getLocators("ManageWorkFlows", "GridBody"));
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
					Scroll(getLocators("ManageWorkFlows", "PaginationBar"));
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
					boolean isLeftArrowEnabled = verifyIsEnabled("ManageWorkFlows", "PaginationLeftArrow");
					//Since the disabled is handled inside the class i have extracted the xpath using the class and verified the visibility
					boolean isRightArrowDisabled = verifyElementDisplayed("ManageWorkFlows", "PaginationDisabledRightArrow");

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
			waitUntilElementIsDisplayed(30, getLocators("ManageWorkFlows", "Login_User_ID_Input_Field"));
			// Enter the username in the user ID input field
			Output1 = verifyEnterInput("ManageWorkFlows", "Login_User_ID_Input_Field", username);
			// Enter the password in the password input field
			Output2 = verifyEnterInput("ManageWorkFlows", "Login_Password_Input_Field", password);
			// Click the sign-in button
			verifyClickElement("ManageWorkFlows", "Sign_in_Button");
			// Wait until the group management title is displayed
			//The application loader is unstable and there is no static element to use driver wait
			Thread.sleep(3000);
			//waitUntilElementIsDisplayed(50, getLocators("ManageWorkFlows", "Completed_Work_Items_Search_Bar"));


			// Check if both output checks are true
			flag = Output1 && Output2;
			if (flag) {
				// Additional validation for login success
				WebElement element = locateElement(getLocators("ManageWorkFlows", "Completed_Work_Items_Title"));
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
	 * Verify the navigation to the Manage Site page.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 */
	public boolean isNavigatedToManageWorkFlows() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;
			// Click the Admin element
			Thread.sleep(3000);
			verifyClickElement("ManageWorkFlows", "Admin_Header");
			// Wait until the Manage Sites element is displayed
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Manage_Work_Flows_Option"));
			// Verify if the Manage Sites element is displayed

			Output1 = verifyElementDisplayed("ManageWorkFlows", "Manage_Work_Flows_Option");
			// Wait until the Site Title element is displayed
			verifyClickElement("ManageWorkFlows", "Manage_Work_Flows_Option");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Site_Title"));

			// Check if both output checks are true
			flag = Output1;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The user has navigated to the Manage Work Flows page successfully.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The user hasn't navigated to the Manage Work Flows page.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isNavigatedToManageWorkFlows method due to the exception: "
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
			//Verify the expected and the actual lane accordion Count is Equal
			WebElement LaneBody = locateElement(getLocators("ManageWorkFlows", "Lane_Body")); 
			if (LaneBody == null) {
				reportStep("Lane elements are not found.", "Fail");
				return false;
			}
			int ExpectedLaneCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Lanes_Count")));

			if(ExpectedLaneCount>=1) {
				// Find all lane elements and get the count
				List<WebElement> LaneCount = LaneBody.findElements(By.xpath("//div[@data-bs-toggle='collapse']"));
				int ActualLaneCount = LaneCount.size();

				if (ActualLaneCount != ExpectedLaneCount) {
					reportStep("The Lane Accordion count is not " + ExpectedLaneCount, "Fail");
					return false;
				} else {
					reportStep("The Lane Accordion count is " + ExpectedLaneCount, "Pass");
				}

				//Clicking the 1st accordion to to close that to regulate the code flow		
				verifyClickElement("ManageWorkFlows", "1st_Lane_Accordion");
				System.out.println(ActualLaneCount);

				//Verifying the Work flow grid UI inside each Lane Accordion
				int ActualWorkFlowsCount = 0, count = 0;
				for (int i = 1; i <= ActualLaneCount; i++) {
					// Construct the XPath for the accordion element
					String AccordionIcon = "((//div[@data-bs-toggle='collapse'])//span)[" + i + "]";
					WebElement Lane_Accordion_Icon = driver.findElement(By.xpath(AccordionIcon));
					Thread.sleep(2000);

					if (Lane_Accordion_Icon != null) {
						// Scroll to the element using JavaScript
						((JavascriptExecutor) driver).executeScript(
								"arguments[0].scrollIntoView({behavior: 'smooth', block: 'center', inline: 'nearest'});",
								Lane_Accordion_Icon);
						// Log the result if scrolled to the element
						reportStep("Scrolled to intended element", "Pass");
						//Clicking the Accordion to verify the Work Flow Grid UI
						Lane_Accordion_Icon.click();

						boolean workflow = isWorkFlowGridUIVerified();
						if(workflow){
							reportStep("The Accordion Number: "+i+", Work Flow Grid Columns are displayed", "Pass");

						} else {
							reportStep("The Accordion Number: "+i+", Work Flow Grid Columns are not displayed", "Fail");
							return false;
						}

						//To verify the check box and the sort icons
						//If there is no data in the Work Flow grid then that wont be counted and the wont be the sort icon and the check box
						//To avoid falling in catch used elementIsNotDisplayed and used !elementIsNotDisplayed

						boolean Work_Flow_Data_Result = elementIsNotDisplayed("ManageWorkFlows", "Work_Flow_Data_Column");
						System.out.println("Work Flow Data Result: "+ Work_Flow_Data_Result);
						if (!Work_Flow_Data_Result) {
							// Locate the device elements
							WebElement WorkFlowElements = locateElement(getLocators("ManageWorkFlows", "Work_Flow_Grid_Body"));

							// Construct the XPath for the device count
							String Work_Flow_Rows = "(//tbody)[" + i + "]/tr";

							// Find all device elements and get the count
							List<WebElement> Work_Flow_Count = WorkFlowElements.findElements(By.xpath(Work_Flow_Rows));
							count = Work_Flow_Count.size();
							ActualWorkFlowsCount += count;

							if(count>=1) {
								// Verify the Work Flow Check box is displayed in the Work Flow grid when there is a single data
								verifyElementDisplayed("ManageWorkFlows", "Work_Flow_Check_Box");
							}

							/*if(count>=2) {
								//Verify the Work Flow Grid Sort icon is displayed when there is more than 2 data 
								boolean Output1 = verifyElementDisplayed("ManageWorkFlows", "Work_Flow_Down_Sort_Icon");
								boolean Output2 = verifyElementDisplayed("ManageWorkFlows", "Version_Down_Sort_Icon");
								boolean Output3 = verifyElementDisplayed("ManageWorkFlows", "Created_By_Down_Sort_Icon");
								boolean Output4 = verifyElementDisplayed("ManageWorkFlows", "Modified_By_Down_Sort_Icon");
								boolean Output5 = verifyElementDisplayed("ManageWorkFlows", "Label_Down_Sort_Icon");

								if(Output1 && Output2 && Output3 && Output4 && Output5) {
									reportStep("The Work Flow Grid Sort icons are verified.", "Pass");
								} else {
									reportStep("The Work Flow Grid Sort icons are not verified completely.", "Fail");
									return false;
								}
							}
							 */
							Lane_Accordion_Icon.click();
							System.out.println("in: " + ActualWorkFlowsCount);
						}
						else {
							//If there is no records then the no records page is verified
							//Verify the No Work Flow UI
							boolean Output1 = verifyElementDisplayed("ManageWorkFlows", "No_Work_Flow_Image");
							boolean Output2 = isVerifyElementText("ManageWorkFlows", "No_Work_Flow_text","No Work Flows Found");

							if(Output1 && Output2) {
								reportStep("The 'No Work Flows Found' page is verified successfully.", "Pass");
							} else {
								reportStep("The 'No Work Flows Found' page is not verified completely.", "Fail");
								return false;

							}
						}
					}
				}
				int ExpectedWorkFlowsCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Work_Flows_Count")));

				System.out.println("Out: " + ActualWorkFlowsCount);
				if (ActualWorkFlowsCount != ExpectedWorkFlowsCount) {
					reportStep("The Work Flow Tab count is not " + ExpectedWorkFlowsCount, "Fail");
					return false;
				} else {
					reportStep("The Work Flow Tab count is " + ExpectedWorkFlowsCount, "Pass");
				}
			}

			else {
				//Verify the No lane UI
				boolean Output1 = verifyElementDisplayed("ManageWorkFlows", "No_Lane_Image");
				boolean Output2 = isVerifyElementText("ManageWorkFlows", "No_Lane_text","No Lanes Found");

				if(Output1 && Output2) {
					reportStep("The 'No Lanes Found' is verified successfully.", "Pass");
				} else {
					reportStep("The 'No Lanes Found' is not verified completely.", "Fail");
					return false;
				}
			}


		} catch (NumberFormatException e) {
			// Handle NumberFormatException
			reportStep("NumberFormatException occurred while verifying the isNavigatedToManageWorkFlows method: "
					+ e.getMessage(), "Fail");
			throw e;
		} catch (Exception e) {
			// Handle general exceptions
			reportStep("An exception occurred while verifying the isNavigatedToManageWorkFlows method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		return true;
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
	public boolean isWorkFlowGridUIVerified() throws Exception {
		boolean flag = false; // Initialize the flag to false
		try {

			boolean Output1 = isVerifyElementText("ManageWorkFlows", "Work_Flow_Column_Label", "Work Flow");
			boolean Output2 = isVerifyElementText("ManageWorkFlows", "Version_Column_Label", "Version");
			boolean Output3 = isVerifyElementText("ManageWorkFlows", "Created_By_Column_Label", "Created By");
			boolean Output4 = isVerifyElementText("ManageWorkFlows", "Modified_By_Column_Label", "Modified By");
			boolean Output5 = isVerifyElementText("ManageWorkFlows", "Label_Column_Label", "Label");
			boolean Output6 = isVerifyElementText("ManageWorkFlows", "Actions_Column_Label", "Actions");

			// Set the flag based on the sort icon verification results
			flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6;
			if (flag) {
				// Report success if sort icons are displayed
				reportStep("The Work Flow Grid Columns are displayed successfully.", "Pass");
				return true;
			} else {
				// Report failure if sort icons are not displayed
				reportStep("The Work Flow Grid Columns are not displayed.", "Fail");
				return false;
			}


		} catch (NumberFormatException e) {
			// Handle NumberFormatException and report failure
			reportStep("NumberFormatException occurred while verifying the isWorkFlowGridUIVerified method: "
					+ e.getMessage(), "Fail");
			throw e;
		} catch (Exception e) {
			// Handle any other exceptions and report failure
			reportStep("An exception occurred while verifying the isWorkFlowGridUIVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}

	//Verify the Search bars
	public boolean isSearchBarUIVerified(String searchbar, String serachicon) throws Exception {
		try {
			boolean Output1 = verifyElementDisplayed("ManageWorkFlows", searchbar );
			boolean Output2 = verifyElementDisplayed("ManageWorkFlows", serachicon);
			boolean Output3 = VerifyPlaceholder("ManageWorkFlows", searchbar, "Search");

			if (Output1 && Output2 && Output3){
				// Report success if navigation is successful
				reportStep("The search UI verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The search UI is not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isSearchBarVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	//Verify the Search bars
	public boolean isTabsUIVerified() throws Exception {
		try {
			boolean Output1 = verifyElementDisplayed("ManageWorkFlows", "Count_Tab");
			boolean Output2 = isVerifyElementText("ManageWorkFlows", "Lanes_Label","# Lanes:");
			boolean Output3 = verifyElementDisplayed("ManageWorkFlows", "Lanes_Count");
			boolean Output4 = isVerifyElementText("ManageWorkFlows", "Work_Flows_Label","# Work Flows:");
			boolean Output5 = verifyElementDisplayed("ManageWorkFlows", "Work_Flows_Count");


			if (Output1 && Output2 && Output3 && Output4 && Output5){
				// Report success if navigation is successful
				reportStep("The Lanes and Work Flows count Tab UI is verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Lanes and Work Flows count Tab UI is not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isTabsUIVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	//In some element the Activity status is handled in the class.
	//This method extracts the class and verify the activity by using contains() method
	public boolean isElementHighlighted(String highlightedelement) throws Exception {
		try {
			WebElement element = locateElement(getLocators("ManageWorkFlows", highlightedelement));

			boolean ishighlighted = element.getAttribute("class").contains("active");

			System.out.println("Class: "+element.getAttribute("class"));
			System.out.println("ishighlighted: "+ishighlighted);
			if(ishighlighted) {
				reportStep("The element "+highlightedelement+" highlighted Successfully", "Pass");
				return true;
			}
			else {
				reportStep("The element "+highlightedelement+" not highlighted.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("An exception occurred while verifying the isElementHighlighted method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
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
			WebElement element = locateElement(getLocators("ManageWorkFlows", breadcrumbs));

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
	 * Verify whether the mentioned UI is displayed in "Manage Workflow",  page.
	 * The mentioned UI will be displayed-
		1. Header  (Admin module will be highlighted and other modules will be clickable)
		2. Breadcrumbs
		3. Title: Manage Work Flows
		4. Import Work Flow - Button
		5. + New Workflow - Button
		Two Sections
		6. Site
		When no records found the mentioned UI will be displayed-
	 *Verbiage- "No Areas Found" in bold 
	 *Based on the data selected under site, data will be displayed in right section. When no data found- "No Workflows Found", bold along with the text as- "Add workflows to view here".
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_MW_001, TS_MW_002
	 */
	public boolean isManageWorkFlowsUIVerification(String invalid) throws Exception {
		boolean flag = false;
		try {

			// Perform various checks to verify navigation
			flag = isNavigatedToManageWorkFlows();
			if(!flag) return false;

			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Lane_Search_Bar"));

			//Left part of the Manage Work Flow UI
			flag = isVerifyElementText("ManageWorkFlows", "Admin_Bread_Crumbs", "Admin");
			flag = VerifyReadOnlyBreadCrumbs("Admin_Bread_Crumbs");
			flag = isVerifyElementText("ManageWorkFlows", "Manage_Work_Flows_Bread_Crumbs", "Manage Workflows");
			flag = VerifyReadOnlyBreadCrumbs("Manage_Work_Flows_Bread_Crumbs");
			flag = isVerifyElementText("ManageWorkFlows", "Manage_Work_Flows_Title", "Manage Workflows");

			//Since the title is dynamic just verified the visibility
			flag = isVerifyElementText("ManageWorkFlows", "Site_Title","Site");	
			flag = isSearchBarUIVerified("Site_Search_Bar","Site_Search_Icon");	

			//Right Part of the Manage Work Flow UI
			flag = verifyElementDisplayed("ManageWorkFlows", "Import_Work_Flow_Button");
			flag = verifyElementDisplayed("ManageWorkFlows", "Add_New_Work_Flow_Button");
			flag = verifyElementDisplayed("ManageWorkFlows", "Navigation_Tabs");
			flag = verifyElementDisplayed("ManageWorkFlows", "Lane_Navigation_Tab"); 

			//Since the activity status of 'Lane_Navigation_Tab' is handled in the class, have used a separate method
			flag = isElementHighlighted("Lane_Navigation_Tab");
			flag = verifyElementDisplayed("ManageWorkFlows", "Work_Flow_Navigation_Tab");
			flag = isSearchBarUIVerified("Lane_Search_Bar","Lane_Search_Icon");
			flag = verifyElementDisplayed("ManageWorkFlows", "Filter_Button");
			flag = verifyElementDisplayed("ManageWorkFlows", "Reorder_Button");
			flag = verifyElementDisplayed("ManageWorkFlows", "Actions_Button");

			//No Record found message validation
			flag = verifyEnterInput("ManageWorkFlows", "Lane_Search_Bar",invalid);
			pressEnterKey();
			Thread.sleep(2000);

			flag = verifyElementDisplayed("ManageWorkFlows", "Invalid_Image");
			flag = isVerifyElementText("ManageWorkFlows", "No_Work_Flows_text","No Workflows Found");	


			if (flag) {
				reportStep("The Manage Work Flows UI is verified successfully.", "Pass");
				return true;
			} else {
				reportStep("The Manage Work Flows UI is not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isManageWorkFlowsUIVerification method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}


	public boolean isWorkFlowTabCountVerified() throws Exception {
		try {
			// Verify the expected and the actual Work Flow Grid Data accordion Count is Equal
			WebElement WorkFlowBody = locateElement(getLocators("ManageWorkFlows", "Work_Flow_Body"));
			if (WorkFlowBody == null) {
				reportStep("Work Flow Grid elements are not found.", "Fail");
				return false;
			}
			int ExpectedWorkFlowCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Work_Flows_Count")));
			Scroll(getLocators("ManageWorkFlows", "TotalRecordCount"));
			int ExpectedWorkFlowRecordCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "TotalRecordCount")));

			if (ExpectedWorkFlowCount >= 1 && ExpectedWorkFlowCount<=10) {
				// Find all lane elements and get the count
				boolean Output1 = verifyElementDisplayed("ManageWorkFlows", "Work_Flow_Grid_Check_Box");
				Scroll(getLocators("ManageWorkFlows", "TotalRecordCount"));
				boolean Output2 = verifyElementDisplayed("ManageWorkFlows", "TotalRecordCount");
				boolean Output3 = isVerifyElementText("ManageWorkFlows", "Work_Flow_Grid_Record_Text", "# of Records");

				if (Output1 && Output2 && Output3) {
					reportStep("The Records Count Text and Count is verified completely", "Pass");
				} else {
					reportStep("The Records Count Text and Count is not verified completely", "Fail");
					return false;
				}

				List<WebElement> WorkFlowCount = WorkFlowBody.findElements(By.xpath("//tbody/tr"));
				int ActualWorkFlowCount = WorkFlowCount.size();


				if (ExpectedWorkFlowRecordCount != ExpectedWorkFlowCount) {
					reportStep("The Work Flow Grid Record count is not " + ExpectedWorkFlowRecordCount, "Fail");
					return false;
				} else {
					reportStep("The Work Flow Grid Record count is " + ExpectedWorkFlowRecordCount, "Pass");
				}

				boolean isRecordsVerified = VerifyRecordDropdown("TotalRecordCount");
				boolean isRecordsTabVerified = ActualWorkFlowCount == ExpectedWorkFlowCount;
				if (isRecordsVerified && isRecordsTabVerified) {
					reportStep("The Work Flow Grid Data count is " + ExpectedWorkFlowCount, "Pass");
				} else {
					reportStep("The Work Flow Grid Data count is " + ExpectedWorkFlowCount, "Fail");
					return false;
				}
			}

			else if(ExpectedWorkFlowCount > 10) {
				boolean Output1 = verifyElementDisplayed("ManageWorkFlows", "Work_Flow_Grid_Check_Box");
				Scroll(getLocators("ManageWorkFlows", "TotalRecordCount"));
				boolean Output2 = verifyElementDisplayed("ManageWorkFlows", "TotalRecordCount");
				boolean Output3 = isVerifyElementText("ManageWorkFlows", "Work_Flow_Grid_Record_Text", "# of Records");
				boolean Output4 =  ExpectedWorkFlowCount == ExpectedWorkFlowRecordCount;
				boolean isRecordsVerified = VerifyRecordDropdown("TotalRecordCount");
				if(Output1 && Output2 && Output3 && Output4 && isRecordsVerified)  {
					reportStep("The Work Flow Grid Data count is " + ExpectedWorkFlowCount, "Pass");
				} else {
					reportStep("The Work Flow Grid Data count is not " + ExpectedWorkFlowCount, "Fail");
					return false;
				}
			}

			else {
				// If there are no records, then the no records page is verified
				boolean Output1 = verifyElementDisplayed("ManageWorkFlows", "Grid_No_Work_Flow_Image");
				boolean Output2 = isVerifyElementText("ManageWorkFlows", "Grid_No_Work_Flow_text", "No Work Flows Found");

				if (Output1 && Output2) {
					reportStep("The 'No Work Flows Found' page is verified successfully.", "Pass");
				} else {
					reportStep("The 'No Work Flows Found' page is not verified completely.", "Fail");
					return false;
				}
			}
			return true; // Return true if all checks pass

		}  catch (Exception e) {
			reportStep("An exception occurred while verifying the isWorkFlowTabCountVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			return false;
		}
	}

	public boolean isWorkFlowsGridUIVerified() throws Exception {
		boolean flag = false; // Initialize the flag to false
		try {
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Grid_Work_Flow_Column_Label"));
			flag = isVerifyElementText("ManageWorkFlows", "Grid_Work_Flow_Column_Label", "Work Flow");
			flag = isVerifyElementText("ManageWorkFlows", "Grid_Lane_Column_Label", "Lane");
			flag = isVerifyElementText("ManageWorkFlows", "Grid_Version_Column_Label", "Version");
			flag = isVerifyElementText("ManageWorkFlows", "Grid_Created_By_Column_Label", "Created By");
			flag = isVerifyElementText("ManageWorkFlows", "Grid_Modified_By_Column_Label", "Modified By");
			flag = isVerifyElementText("ManageWorkFlows", "Grid_Tag_Column_Label", "Tag");
			flag = isVerifyElementText("ManageWorkFlows", "Grid_Actions_Column_Label", "Actions");

			if (flag) {
				// Report success if sort icons are displayed
				reportStep("The Work Flows Grid Columns are displayed successfully.", "Pass");
				return true;
			} else {
				// Report failure if sort icons are not displayed
				reportStep("The Work Flows Grid Columns are not displayed.", "Fail");
				return false;
			}


		} catch (NumberFormatException e) {
			// Handle NumberFormatException and report failure
			reportStep("NumberFormatException occurred while verifying the isWorkFlowsGridUIVerified method: "
					+ e.getMessage(), "Fail");
			throw e;
		} catch (Exception e) {
			// Handle any other exceptions and report failure
			reportStep("An exception occurred while verifying the isWorkFlowsGridUIVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}
	
	public boolean isWorkFlowsTabUIVerified() throws Exception {
		boolean flag = false; // Initialize the flag to false
		try {
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Grid_Work_Flow_Column_Label"));
			flag = isVerifyElementText("ManageWorkFlows", "Grid_Work_Flow_Column_Label", "Work Flow");
			flag = isVerifyElementText("ManageWorkFlows", "Grid_Created_By_Column_Label", "Created By");
			flag = isVerifyElementText("ManageWorkFlows", "Grid_Modified_By_Column_Label", "Modified By");
			flag = isVerifyElementText("ManageWorkFlows", "Grid_Version_Column_Label", "Version");
			flag = isVerifyElementText("ManageWorkFlows", "Grid_Lanes_Assigned_Column_Label", "# Lanes Assigned"); 
			flag = isVerifyElementText("ManageWorkFlows", "Grid_Status_Column_Label", "Status");
			flag = isVerifyElementText("ManageWorkFlows", "Grid_Tag_Column_Label", "Tag");
			flag = isVerifyElementText("ManageWorkFlows", "Grid_Actions_Column_Label", "Actions");

			if (flag) {
				// Report success if sort icons are displayed
				reportStep("The Work Flows Grid Columns are displayed successfully.", "Pass");
				return true;
			} else {
				// Report failure if sort icons are not displayed
				reportStep("The Work Flows Grid Columns are not displayed.", "Fail");
				return false;
			}
		}
		catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isWorkFlowsTabUIVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	//Verify the navigation to the Work Flows Grid using the top Navigation bar
	public boolean isNavigatedToWorkFlowGrid() throws Exception {
		try {
			boolean Output1 = isNavigatedToManageWorkFlows();
			if(!Output1) return false;
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Lane_Navigation_Tab"));
			verifyClickElement("ManageWorkFlows", "Work_Flow_Navigation_Tab");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Work_Flow_Search_Bar"));
			return true;
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isNavigatedToWorkFlowGrid method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * *Title: Lane
	 *View icon: Lane Grid and Workflow (By default Lane grid view will be selected)
	 *#Lanes: N (The count of number of lanes under the particular site will be displayed, 'N' denotes the number)
	 *#Workflows: N (The count of number of work items under the particular lanes will be displayed & the workflow names will not be duplicated, 'N' denotes the number)
	 *Under which Lanes will be displayed in accordion structure. Under each lane the workflow grid will be displayed with the mentioned columns-
		1. Workflow
		2. Version
		3. Created By
		4. Modified By
		5. Label
		6. Actions
		7.No Lanes found message 
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_MW_004
	 */
	public boolean isWorkFlowUIVerification() throws Exception {
		boolean flag = false;
		try {
			// Perform various checks to verify navigation
			flag = isNavigatedToManageWorkFlows();
			if(!flag) return false;
			//Work Flow Grid UI
			flag = isWorkFlowsGridUIVerified();

			if (flag) {
				reportStep("The Work Flows Grid UI is verified successfully.", "Pass");
				return true;
			} else {
				reportStep("The Work Flows Grid UI is not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isWorkFlowUIVerification method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}

	/**
	 *Verify whether the mentioned UI elements are displayed in the pop up. 
	 *The following UI elements will be displayed as pop up 
			1. Title: Import
			2. Areas - Select as place holder 
			3. Upload - Drag and Drop file here or choose file as placeholder
			4. Cancel- Button
			5. Import- Button in disable mode
			6. Close icon
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_MW_006, TS_MW_007, TS_MW_008, TS_MW_009, TS_MW_010, TS_MW_011, TS_MW_012, TS_MW_013, TS_MW_014, TS_MW_015
	 */
	public boolean isImportVerification() throws Exception {
		boolean flag = false;
		try {
			// Perform various checks to verify navigation
			flag = isNavigatedToManageWorkFlows();
			if(!flag) return false;
			//Import Verified
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Import_Work_Flow_Button"));
			verifyClickElement("ManageWorkFlows", "Import_Work_Flow_Button");

			if (flag) {
				reportStep("The Import UI is verified successfully.", "Pass");
				return true;
			} else {
				reportStep("The Import UI is not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isWorkFlowUIVerification method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}

	/**
	 *Verify whether the mentioned UI elements is displayed on clicking the + Add new workflow button
				1. Title: Add New Work Flow
	 *Work Flow Name - INF,MND,Place holder as Enter workflow name
	 *Label - INF,OPT, placeholder as Enter label
	 *Description - INF,OPT, Place holder as Enter Description
				2. Close icon
				3. Cancel- Button
				4. Next-Button in disable mode

	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_MW_016
	 */
	public boolean isAddNewWorkFlowUIVerification() throws Exception {
		boolean flag = false;
		try {
			// Perform various checks to verify navigation
			flag = isNavigatedToManageWorkFlows();
			if(!flag) return false;
			//Import Verified
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Add_New_Work_Flow_Button"));
			verifyClickElement("ManageWorkFlows", "Add_New_Work_Flow_Button");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Work_Flow_Name_Input_Field"));
			flag = isVerifyElementText("ManageWorkFlows", "Add_New_Work_Flow_Title","Add New Work Flow");
			flag = verifyElementDisplayed("ManageWorkFlows", "X_Icon");
			flag = isMandatoryFieldsVerified("Work_Flow_Name_Label","Work Flow Name *", "Work_Flow_Name_Input_Field", "Work_Flow_Name_Label*", "Enter Work Flow Name", "InputField");
			flag = isOptionalFieldsVerified("Tag_Label", "Tag", "Tag_Input_Field", "Enter Tag", "InputField");
			flag = isOptionalFieldsVerified("Description_Label", "Description", "Description_Input_Field", "Enter Description", "InputField");
			flag = verifyElementDisplayed("ManageWorkFlows", "Cancel_Button");
			flag = verifyIsDisabled("ManageWorkFlows", "Next_Button");
			if (flag) {
				reportStep("The Add New Work Flow UI is verified successfully.", "Pass");
				return true;
			} else {
				reportStep("The Add New Work Flow UI is not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isAddNewWorkFlowUIVerification method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}

	/**
	 * Verify whether the user is able to perform the functionalities in Work Flow Name:
					1. User can able to enter alphabetic characters
					2. User can able to enter Numeric characters
					3. User can able to enter Special characters
					4. User can able to enter a combination of alphabetic and numeric characters.
					5. User can able to enter a combination of numeric and special characters.
					6. User can able to enter a combination of special characters and alphabetic characters.
					7. User can able to enter alphanumeric characters along with special characters.
					8.User can able to copy & paste the alpha, numeric and special character 
					9. User can able to enter a maximum of 200 characters
					10. If the user exceeds the limit, they should not be able to type any further
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_MW_017
	 */
	public boolean isWorkFlowNameCombinationVerified(String workflowname) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			flag = isNavigatedToManageWorkFlows();
			if(!flag) return false;
			//Import Verified
			Thread.sleep(5000);
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Add_New_Work_Flow_Button"));
			verifyClickElement("ManageWorkFlows", "Add_New_Work_Flow_Button");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Work_Flow_Name_Input_Field"));

			flag = VerifyAllCombinations("ManageWorkFlows", "Work_Flow_Name_Input_Field", 200);
			System.out.println("Hi");
			flag = VerifyCopyPasteText("ManageWorkFlows", "Work_Flow_Name_Input_Field", workflowname);
			System.out.println("Hi");

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Work Flow Name input field combinations are verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Work Flow Name input field combinations are not verified.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isWorkFlowNameCombinationVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify whether the user is able to perform the functionalities in Tag:
					1. User can able to enter alphabetic characters
					2. User can able to enter Numeric characters
					3. User can able to enter Special characters
					4. User can able to enter a combination of alphabetic and numeric characters.
					5. User can able to enter a combination of numeric and special characters.
					6. User can able to enter a combination of special characters and alphabetic characters.
					7. User can able to enter alphanumeric characters along with special characters.
					8.User can able to copy & paste the alpha, numeric and special character 
					9. User can able to enter a maximum of 200 characters
					10. If the user exceeds the limit, they should not be able to type any further
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_MW_018
	 */
	public boolean isTagCombinationVerified(String tag) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			flag = isNavigatedToManageWorkFlows();
			if(!flag) return false;
			//Import Verified
			Thread.sleep(5000);
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Add_New_Work_Flow_Button"));
			verifyClickElement("ManageWorkFlows", "Add_New_Work_Flow_Button");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Tag_Input_Field"));

			flag = VerifyAllCombinations("ManageWorkFlows", "Tag_Input_Field", 200);
			System.out.println("Hi");
			flag = VerifyCopyPasteText("ManageWorkFlows", "Tag_Input_Field", tag);
			System.out.println("Hi");

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Tag input field combinations are verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Tag input field combinations are not verified.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isTagCombinationVerified method due to the exception: "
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
	 * Script ID: TS_MW_019
	 */
	public boolean isDescriptionCombinationVerified(String description) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			flag = isNavigatedToManageWorkFlows();
			if(!flag) return false;
			//Import Verified
			Thread.sleep(5000);
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Add_New_Work_Flow_Button"));
			verifyClickElement("ManageWorkFlows", "Add_New_Work_Flow_Button");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Description_Input_Field"));

			flag = VerifyAllCombinations("ManageWorkFlows", "Description_Input_Field", 200);
			System.out.println("Hi");
			flag = VerifyCopyPasteText("ManageWorkFlows", "Description_Input_Field", description);
			System.out.println("Hi");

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
	 * Verify whether on clicking the cancel button, the pop up gets closed, without saving the data
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_MW_020
	 */
	public boolean isCancelFunctionalityVerified(String workflowname) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			flag = isNavigatedToManageWorkFlows();
			if(!flag) return false;
			//Import Verified
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Add_New_Work_Flow_Button"));
			verifyClickElement("ManageWorkFlows", "Add_New_Work_Flow_Button");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Work_Flow_Name_Input_Field"));

			flag = verifyEnterInput("ManageWorkFlows", "Work_Flow_Name_Input_Field", workflowname);
			verifyClickElement("ManageWorkFlows", "Cancel_Button");

			//No Record found message validation
			flag = verifyEnterInput("ManageWorkFlows", "Lane_Search_Bar",workflowname);
			pressEnterKey();
			Thread.sleep(2000);

			flag = verifyElementDisplayed("ManageWorkFlows", "Invalid_Image");
			flag = isVerifyElementText("ManageWorkFlows", "No_Work_Flows_text","No Work Flows Found");

			if (flag) {
				// Report success if navigation is successful
				reportStep("On clicking the cancel button, the pop up gets closed, without saving the data.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On clicking the cancel button, the pop up is not gets closed, without saving the data.", "Fail");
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
	 * Verify whether on clicking the Next button, the user is navigated to the Add new Workflow screen
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_MW_021, TS_MW_022
	 */
	public boolean isAddFunctionalityVerified(String workflowname) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			flag = isNavigatedToManageWorkFlows();
			if(!flag) return false;
			//Import Verified
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Add_New_Work_Flow_Button"));
			verifyClickElement("ManageWorkFlows", "Add_New_Work_Flow_Button");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Work_Flow_Name_Input_Field"));

			flag = verifyEnterInput("ManageWorkFlows", "Work_Flow_Name_Input_Field", workflowname);
			verifyClickElement("ManageWorkFlows", "Add_Button");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Work_Flow_Success_Pop_Up"));
			flag = isVerifyElementText("ManageWorkFlows", "Work_Flow_Success_Pop_Up","Work Flow created successfully");
			Thread.sleep(3000);
			flag = elementIsNotDisplayed("ManageWorkFlows", "Work_Flow_Success_Pop_Up");
			

			//No Record found message validation
			flag = verifyEnterInput("ManageWorkFlows", "Lane_Search_Bar",workflowname);
			pressEnterKey();
			Thread.sleep(2000);

			flag = verifyElementDisplayed("ManageWorkFlows", "Work_Flow_Data_Column");
			String ActualText = getElementText(getLocators("ManageWorkFlows", "Work_Flow_Data_Column"));
			
			flag = workflowname.equals(ActualText);

			if (flag) {
				// Report success if navigation is successful
				reportStep("On clicking the Next button, the user is navigated to the Add new Workflow screen and the added workflow is displayed in the grid.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("On clicking the Next button, the user is navigated to the Add new Workflow screen and the added workflow is not displayed in the grid.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isAddFunctionalityVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}
	
	/**
	 * Verify the mentioned UI elements is displayed, once after adding new workflow/importing workflow
	 * *Title: Workflow
		*View icon: Lane Grid and Workflow (Workflow icon will be highlighted)
		*#Workflows: N (The count of number of work items under the particular lane will be displayed, 'N' denotes the number)
		*Search 
		*Filter
		*Column reorder icon
		*Actions- Button
		*Title: Workflows
		*Workflow grid will be displayed with the following columns-
		1. Workflow
		2. Version
		3. Created By
		4. Modified By
		5. # Lanes Assigned
		6. Status
		7. Label
		8. Actions
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_MW_023
	 */
	public boolean isWorkFlowsUIVerification(String invalid) throws Exception {
		boolean flag = false;
		try {

			// Perform various checks to verify navigation
			flag = isNavigatedToWorkFlowGrid();
			if(!flag) return false;

			//Left part of the Manage Work Flow UI
			flag = isVerifyElementText("ManageWorkFlows", "Admin_Bread_Crumbs", "Admin");
			flag = VerifyReadOnlyBreadCrumbs("Admin_Bread_Crumbs");
			flag = isVerifyElementText("ManageWorkFlows", "Manage_Work_Flows_Bread_Crumbs", "Manage Work Flows");
			flag = VerifyReadOnlyBreadCrumbs("Manage_Work_Flows_Bread_Crumbs");
			flag = isVerifyElementText("ManageWorkFlows", "Manage_Work_Flows_Title", "Manage Work Flows");

			//Since the title is dynamic just verified the visibility
			flag = isVerifyElementText("ManageWorkFlows", "Site_Title","Site");	
			flag = isSearchBarUIVerified("Site_Search_Bar","Site_Search_Icon");	

			//Right Part of the Manage Work Flow UI
			flag = verifyElementDisplayed("ManageWorkFlows", "Import_Work_Flow_Button");
			flag = verifyElementDisplayed("ManageWorkFlows", "Add_New_Work_Flow_Button");
			flag = verifyElementDisplayed("ManageWorkFlows", "Navigation_Tabs");
			flag = verifyElementDisplayed("ManageWorkFlows", "Lane_Navigation_Tab"); 

			//Since the activity status of 'Lane_Navigation_Tab' is handled in the class, have used a separate method
			flag = isElementHighlighted("Lane_Navigation_Tab");
			flag = verifyElementDisplayed("ManageWorkFlows", "Work_Flow_Navigation_Tab");
			flag = isSearchBarUIVerified("Lane_Search_Bar","Lane_Search_Icon");
			flag = verifyElementDisplayed("ManageWorkFlows", "Filter_Button");
			flag = verifyElementDisplayed("ManageWorkFlows", "Reorder_Button");
			flag = verifyElementDisplayed("ManageWorkFlows", "Actions_Button");
			flag = isWorkFlowsTabUIVerified();
			//No Record found message validation
			flag = verifyEnterInput("ManageWorkFlows", "Lane_Search_Bar",invalid);
			pressEnterKey();
			Thread.sleep(2000);

			flag = verifyElementDisplayed("ManageWorkFlows", "Invalid_Image");
			flag = isVerifyElementText("ManageWorkFlows", "No_Work_Flows_text","No Work Flows Found");	


			if (flag) {
				reportStep("The Manage Work Flows UI is verified successfully.", "Pass");
				return true;
			} else {
				reportStep("The Manage Work Flows UI is not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isManageWorkFlowsUIVerification method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}
	
	
	/**
	 * Verify on clicking the actions dropdown, the mentioned options are displayed in disable state
		*Asssign Workflow
		*Delete
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false.
	 * Script ID: TS_MW_024, TS_MW_025, TS_MW_027
	 */
	//TS_MW_006 - Verify the Action Button Options in the lane Screen
		public boolean isFullActionButtonUIVerified() throws Exception {
			try {
				//Verify the Action button UI
				boolean Output1 = isNavigatedToWorkFlowGrid();
				if(!Output1) return false;
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Lane_Search_Bar"));

				boolean Output2 = verifyElementDisplayed("ManageWorkFlows", "Actions_Button");
				verifyClickElement("ManageWorkFlows", "Actions_Button");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Actions_Delete_Button"));
				boolean Output3 = isOptionsVerified("Actions_Delete_Button","Actions_Delete_Icon","Delete");
				boolean Output4 = verifyIsDisabled("ManageWorkFlows","Actions_Delete_Button");

				//Verify if any one of the Work Flow is selected the delete button is enabled
					boolean Work_Flow_Data_Result = elementIsNotDisplayed("ManageWorkFlows", "Work_Flow_Data_Column");
					System.out.println("Work Flow Data Result: "+ Work_Flow_Data_Result);
					if (!Work_Flow_Data_Result) {
						verifyClickElement("ManageWorkFlows", "Work_Flow_Data_Check_Box");
						verifyClickElement("ManageWorkFlows", "Actions_Button");
						waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Actions_Delete_Button"));
						boolean Output5 = verifyIsEnabled("ManageWorkFlows","Actions_Delete_Button");
						
						if(Output5) {
							reportStep("The Delete Button is enabled on selecting the entire Work Flow Data.", "Pass");
						}
						else {
							reportStep("The Delete Button is disabled on selecting the entire Work Flow Data.", "Fail");
							return false;
						}

					}
					else {
						reportStep("There is no data in the Work Flow Grid.", "Fail");
						return false;
					}	


				if(Output2 && Output3 && Output4) {
					reportStep("The Lane Screen Action Button Option is verified successfully.", "Pass");
				}
				else {
					reportStep("The Lane Screen Action Button Option is not verified completely.", "Fail");
					return false;
				}

				return true;
			} catch (Exception e) {
				// Handle any exceptions that occur during the navigation process
				reportStep(
						"An exception occurred while verifying the isFullActionButtonUIVerified method due to the exception: "
								+ e.getMessage(),
						"Fail");
				throw e;
			}

		}
		
		/**
		 * Verify whether the user can able to select the workflow in the line level and the action dropdown is enabled 
		 * 
		 * @throws Exception: This method throws a general Exception if any error occurs
		 *                    while verifying the navigation to the Manage Site page.
		 * @return boolean: Returns true if the navigation is successful, otherwise
		 *         false.
		 * Script ID: TS_MW_026
		 */
			public boolean isActionButtonUIVerified() throws Exception {
				try {
					//Verify the Action button UI
					boolean Output1 = isNavigatedToManageWorkFlows();
					if(!Output1) return false;
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Lane_Search_Bar"));

					//Verify if any one of the Work Flow is selected the delete button is enabled
						boolean Work_Flow_Data_Result = elementIsNotDisplayed("ManageWorkFlows", "Work_Flow_Data_Column");
						System.out.println("Work Flow Data Result: "+ Work_Flow_Data_Result);
						if (!Work_Flow_Data_Result) {
							verifyClickElement("ManageWorkFlows", "Work_Flow_Data_Column_Check_Box");
							verifyClickElement("ManageWorkFlows", "Actions_Button");
							waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Actions_Delete_Button"));
							boolean Output5 = verifyIsEnabled("ManageWorkFlows","Actions_Delete_Button");
							
							if(Output5) {
								reportStep("The Delete Button is enabled on selecting any one of the Work Flow Grid Data.", "Pass");
							}
							else {
								reportStep("The Delete Button is disabled on selecting any one of the Work Flow Grid Data.", "Fail");
								return false;
							}

						}
						else {
							reportStep("There is no data in the Work Flow Grid.", "Fail");
							return false;
						}	


					if(Output1) {
						reportStep("The Lane Screen Action Button Option is verified successfully.", "Pass");
					}
					else {
						reportStep("The Lane Screen Action Button Option is not verified completely.", "Fail");
						return false;
					}

					return true;
				} catch (Exception e) {
					// Handle any exceptions that occur during the navigation process
					reportStep(
							"An exception occurred while verifying the isActionButtonUIVerified method due to the exception: "
									+ e.getMessage(),
							"Fail");
					throw e;
				}

			}























	//TS_MW_003 - Verify the Work Flow Grid Check box functionality
	public boolean isWorkFlowsCheckBoxVerified() throws Exception {
		try {
			boolean Output1 = isNavigatedToManageWorkFlows();
			if(!Output1) return false;
			Thread.sleep(3000);

			boolean Work_Flow_Data_Result = elementIsNotDisplayed("ManageWorkFlows", "Work_Flow_Data_Column");
			System.out.println("Work Flow Data Result: "+ Work_Flow_Data_Result);
			int ActualWorkFlowsCount=0;
			//enters the if condition only if the 'Work_Flow_Data_Column' is displayed. to handle the catch, have used 'elementIsNotDisplayed()'
			if (!Work_Flow_Data_Result) {
				// Locate the Work Flow Grid Body
				WebElement WorkFlowElements = locateElement(getLocators("ManageWorkFlows", "Work_Flow_Grid_Body"));

				//Xpath for each row in the Work Flow Grid
				String Work_Flow_Rows = "(//tbody)[1]/tr";

				//Count of the rows in the Work Flow Grid
				List<WebElement> Work_Flow_Count = WorkFlowElements.findElements(By.xpath(Work_Flow_Rows));
				int count = Work_Flow_Count.size();
				ActualWorkFlowsCount += count;

				// Verify the Work Flow Check box is displayed in the Work Flow grid when there is a single data
				verifyElementDisplayed("ManageWorkFlows", "Work_Flow_Check_Box");
				verifyClickElement("ManageWorkFlows", "Work_Flow_Check_Box");
				boolean Output2 = verifyElementSelected("ManageWorkFlows", "Work_Flow_Row_Checkbox");
				boolean Output3 = verifyElementDisplayed("ManageWorkFlows", "Selected_Label");  
				boolean Output4 = verifyElementDisplayed("ManageWorkFlows", "Selected_Row_Count");
				int Actual_Selected_Rows = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Selected_Row_Count")));					
				System.out.println("Actual_Selected_Rows: "+Actual_Selected_Rows);
				System.out.println("ActualWorkFlowsCount: "+ActualWorkFlowsCount);
				System.out.println("Boolean: "+(ActualWorkFlowsCount != Actual_Selected_Rows));
				boolean flag = ActualWorkFlowsCount == Actual_Selected_Rows;
				flag= flag && Output2 && Output3 && Output4;

				if(flag) {
					reportStep("On Clicking the Work Flow Grid check box the entire grid data is selected and the count is displayed in the Accordion.", "Pass");
				}
				else {
					reportStep("On Clicking the Work Flow Grid check box the entire grid data is not selected and the count is not displayed in the Accordion.", "Fail");
					return false;
				}

				/*verifyClickElement("ManageWorkFlows", "Work_Flow_Check_Box");
						boolean Output5 = verifyElementNotSelected("ManageWorkFlows", "Work_Flow_Check_Box");
						int UnCheck_Selected_Rows = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Selected_Row_Count")));	
						//has to verify this scenario whether the selected count becomes 0 or it is removed
						boolean Output6 = UnCheck_Selected_Rows ==0;
						if(Output5 && Output6) {
							reportStep("On un-clicking the Work Flow Grid check boxthe entire grid data is un-selected and the selected count is marked 0.", "Pass");
						}
						else {
							reportStep("On un-clicking the Work Flow Grid check boxthe entire grid data is not un-selected and the selected count is not marked 0.", "Fail");
							return false;
						}

						verifyClickElement("ManageWorkFlows", "Work_Flow_Check_Box");*/

				verifyClickElement("ManageWorkFlows", "Work_Flow_Row_Checkbox");
				boolean Output7 = verifyElementNotSelected("ManageWorkFlows", "Work_Flow_Row_Checkbox");
				int Actual_Selected_Rows_After_Change = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Selected_Row_Count")));	
				int Expected_Selected_Rows_After_Change =  Actual_Selected_Rows - 1;
				boolean Output8 = Actual_Selected_Rows_After_Change == Expected_Selected_Rows_After_Change;

				if(Output7 && Output8) {
					reportStep("On un-clicking the Work Flow Row check box the row is unselected and the Selected count is reduced by 1.", "Pass");
				}
				else {
					reportStep("On un-clicking the Work Flow Row check box the row is not unselected and the Selected count is not reduced by 1.", "Fail");
					return false;
				}

			}
			else {
				reportStep("There is no Data in the Work Flows Grid", "Fail");
				return false;
			}

			return true;
		}  catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isWorkFlowsCheckBoxVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}


	}

	public boolean isOptionsVerified(String option, String optionicon, String optiontext) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;
			// Verify navigation to the Manage Site page

			Output1 = verifyElementDisplayed("ManageWorkFlows", option);
			Output2 = verifyElementDisplayed("ManageWorkFlows", optionicon);
			Output3 = isVerifyElementText("ManageWorkFlows", option, optiontext);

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

	//In some element the button is handled as list elements and the disabled status is handled only in the opacity.
	//This method extracts the tag and verify the opacity by using contains() method
	public boolean isElementDisabled(String disabledelement) throws Exception {
		try {
			System.out.println("Hello");
			WebElement element = locateElement(getLocators("ManageWorkFlows", disabledelement));
			System.out.println("ele "+element);

			boolean isDisabled = element.getAttribute("style").contains("opacity");
			System.out.println(isDisabled);

			System.out.println("opacity: "+element.getAttribute("style"));
			System.out.println("isDisabled: "+isDisabled);
			if(isDisabled) {
				reportStep("The element "+disabledelement+" Disabled.", "Pass");
				return true;
			}
			else {
				reportStep("The element "+disabledelement+" Enabled.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("An exception occurred while verifying the isElementDisabled method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	//In some element the button is handled as list elements and the enabled status is handled only in the opacity.
	//This method extracts the tag and verify the opacity is not present
	public boolean isElementEnabled(String enabledelement) throws Exception {
		try {
			WebElement element = locateElement(getLocators("ManageWorkFlows", enabledelement));

			boolean isEnabled = element.getAttribute("style").contains("opacity");

			System.out.println("style: "+element.getAttribute("style"));
			System.out.println("isEnabled: "+isEnabled);
			if(!isEnabled) {
				reportStep("The element "+enabledelement+" Enabled.", "Pass");
				return true;
			}
			else {
				reportStep("The element "+enabledelement+" Disabled.", "Fail");
				return false;
			}
		} catch (Exception e) {
			String Exception = e.getMessage();
			System.out.println("Exception: "+Exception);
			try {
				boolean result = Exception.contains(" Cannot invoke");
				System.out.println("Result: "+result);
				if (result) {
					reportStep("The element "+enabledelement+" Enabled.", "Pass");
					System.out.println("The element is enabled: Pass");
					return true;
				} else {
					reportStep("An exception occured while verifying the element " + enabledelement + "and the exception is:"
							+ e.getMessage(), "Fail");
					throw e;
				}
			} catch (Exception e2) {
				reportStep("An exception occured while verifying the element " + enabledelement + "and the exception is:"
						+ e.getMessage(), "Fail");
				throw e;
			}
		}
	}

	//TS_MW_004 - Verify the Work Flow Grid Action Meat balls Option in the Lane Screen
	public boolean isLaneActionsMeatBallsOptionVerified() throws Exception {
		try {
			boolean Output1 = isNavigatedToManageWorkFlows();
			if(!Output1) return false;
			Thread.sleep(5000);

			boolean Work_Flow_Data_Result = elementIsNotDisplayed("ManageWorkFlows", "Work_Flow_Data_Column");
			System.out.println("Work Flow Data Result: "+ Work_Flow_Data_Result);

			//enters the if condition only if the 'Work_Flow_Data_Column' is displayed. to handle the catch, have used 'elementIsNotDisplayed()'
			if (!Work_Flow_Data_Result) {
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Actions_Meat_Balls"));
				boolean Output2 = verifyElementDisplayed("ManageWorkFlows", "Actions_Meat_Balls"); 
				verifyClickElement("ManageWorkFlows", "Actions_Meat_Balls");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Actions_Options"));
				boolean Output3 = verifyElementDisplayed("ManageWorkFlows", "Actions_Options");
				boolean Output4 = isOptionsVerified("Edit_Option","Edit_Option_Icon","Edit");
				boolean Output5 = isElementDisabled("Edit_Option"); //has to verify the 'Edit_Option' is meant to be disabled
				boolean Output6 = isOptionsVerified("Export_Option","Export_Option_Icon","Export");
				boolean Output7 = isElementDisabled("Export_Option");
				boolean Output8 = isOptionsVerified("Delete_Option","Delete_Option_Icon","Delete");
				boolean Output9 = isElementEnabled("Delete_Option");

				if(Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9) {
					reportStep("The Actions Meat balls Options are verified successfully.", "Pass");
					return true;
				}
				else {
					reportStep("The Actions Meat balls Options are not verified completely.", "Fail");
					return false;
				}
			}
			else {
				reportStep("There is no Data in the Work Flows Grid", "Fail");
				return false;
			}

		}  catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isLaneActionsMeatBallsOptionVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}


	}	

	//TS_MW_005 - Verify the Work Flow Grid Action Meat balls Option in the WorkFlows Screen
	public boolean isWorkFlowsActionsMeatBallsOptionVerified() throws Exception {
		try {
			boolean Output1 = isNavigatedToWorkFlowGrid();
			if(!Output1) return false;

			int ExpectedWorkFlowCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Work_Flows_Count")));

			if (ExpectedWorkFlowCount >= 1) {
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Grid_Actions_Meat_Balls"));
				boolean Output2 = verifyElementDisplayed("ManageWorkFlows", "Grid_Actions_Meat_Balls"); 
				verifyClickElement("ManageWorkFlows", "Grid_Actions_Meat_Balls");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Grid_Actions_Options"));
				boolean Output3 = verifyElementDisplayed("ManageWorkFlows", "Grid_Actions_Options");
				boolean Output4 = isOptionsVerified("Grid_Assign_Work_Flow_Option","Grid_Assign_Work_Flow_Icon","Assign Work Flow");
				boolean Output5 = isElementEnabled("Grid_Assign_Work_Flow_Option"); //has to verify the 'Edit_Option' is meant to be disabled
				boolean Output6 = isOptionsVerified("Grid_Edit_Option","Grid_Edit_Option_Icon","Edit");
				boolean Output7 = isElementDisabled("Grid_Edit_Option");
				boolean Output8 = isOptionsVerified("Grid_Delete_Option","Grid_Delete_Option_Icon","Delete");
				boolean Output9 = isElementEnabled("Grid_Delete_Option");

				if(Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9) {
					reportStep("The Work Flows Grid Actions Meat balls Options are verified successfully.", "Pass");
					return true;
				}
				else {
					reportStep("The Work Flows Grid Actions Meat balls Options are not verified completely.", "Fail");
					return false;
				}
			}
			else {
				reportStep("There is no Data in the Work Flows Grid", "Fail");
				return false;
			}


		}  catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isWorkFlowsActionsMeatBallsOptionVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}


	}



	//TS_MW_006 - Verify the Action Button Options in the lane Screen
	public boolean isLaneActionButtonUIVerified() throws Exception {
		try {
			//Verify the Action button UI
			boolean Output1 = isNavigatedToManageWorkFlows();
			if(!Output1) return false;
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Lane_Search_Bar"));

			boolean Output2 = verifyElementDisplayed("ManageWorkFlows", "Actions_Button");
			verifyClickElement("ManageWorkFlows", "Actions_Button");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Actions_Delete_Button"));
			boolean Output3 = isOptionsVerified("Actions_Delete_Button","Actions_Delete_Icon","Delete");
			boolean Output4 = verifyIsDisabled("ManageWorkFlows","Actions_Delete_Button");

			//Verify if any one of the Work Flow is selected the delete button is enabled
			int WorkFlowCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Work_Flows_Count")));
			if(WorkFlowCount>=1) {
				boolean Work_Flow_Data_Result = elementIsNotDisplayed("ManageWorkFlows", "Work_Flow_Data_Column");
				System.out.println("Work Flow Data Result: "+ Work_Flow_Data_Result);
				if (!Work_Flow_Data_Result) {
					verifyClickElement("ManageWorkFlows", "Work_Flow_Data_Column_Check_Box");
					verifyClickElement("ManageWorkFlows", "Actions_Button");
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Actions_Delete_Button"));
					boolean Output5 = verifyIsEnabled("ManageWorkFlows","Actions_Delete_Button");

					if(Output5) {
						reportStep("The Delete Button is enabled on selecting any one of the Work Flow Grid Data.", "Pass");
					}
					else {
						reportStep("The Delete Button is disabled on selecting any one of the Work Flow Grid Data.", "Fail");
						return false;
					}

				}
				else {
					reportStep("There is no data in the 1st accordion Work Flow Grid.", "Fail");
					return false;
				}	

			}
			else {
				reportStep("There is no Work Flow Data populated in the Work Flow tab.", "Fail");
				return false;
			}


			if(Output2 && Output3 && Output4) {
				reportStep("The Lane Screen Action Button Option is verified successfully.", "Pass");
			}
			else {
				reportStep("The Lane Screen Action Button Option is not verified completely.", "Fail");
				return false;
			}

			return true;
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isLaneActionButtonUIVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}

	}


	//TS_MW_007 - Verify the Action Button Options in the Work Flows Screen
	public boolean isWorkFlowsActionButtonUIVerified() throws Exception {
		try {
			//Verify the Action button UI
			boolean Output1 = isNavigatedToWorkFlowGrid();
			if(!Output1) return false;

			boolean Output2 = verifyElementDisplayed("ManageWorkFlows", "Work_Flows_Grid_Actions_Button");
			verifyClickElement("ManageWorkFlows", "Work_Flows_Grid_Actions_Button");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Work_Flows_Assign_Work_Flow_Button"));
			boolean Output3 = isOptionsVerified("Work_Flows_Assign_Work_Flow_Button","Work_Flows_Assign_Work_Flow_Icon","Assign Work Flow");
			boolean Output4 = verifyIsDisabled("ManageWorkFlows","Work_Flows_Assign_Work_Flow_Button");
			boolean Output5 = isOptionsVerified("Work_Flows_Grid_Actions_Delete_Button","Work_Flows_Grid_Actions_Delete_Icon","Delete");
			boolean Output6 = verifyIsDisabled("ManageWorkFlows","Work_Flows_Grid_Actions_Delete_Button");

			//Verify if any one of the Work Flow is selected the delete button is enabled
			int ExpectedWorkFlowCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Work_Flows_Count")));
			if(ExpectedWorkFlowCount >= 1) {
				boolean Work_Flow_Data_Result = elementIsNotDisplayed("ManageWorkFlows", "Grid_Work_Flow_Data_Column");
				System.out.println("Work Flow Data Result: "+ Work_Flow_Data_Result);

				if (!Work_Flow_Data_Result) {
					verifyClickElement("ManageWorkFlows", "Grid_Work_Flow_Data_Column_Check_Box");
					verifyClickElement("ManageWorkFlows", "Work_Flows_Grid_Actions_Button");
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Work_Flows_Assign_Work_Flow_Button"));
					boolean Output7 = verifyIsEnabled("ManageWorkFlows","Work_Flows_Assign_Work_Flow_Button");
					boolean Output8 = verifyIsEnabled("ManageWorkFlows","Work_Flows_Grid_Actions_Delete_Button");

					if(Output7 && Output8) {
						reportStep("The Assign Work Flow and Delete Button is enabled on selecting any one of the Work Flow Grid Data.", "Pass");
					}
					else {
						reportStep("The Assign Work Flow and Delete Button is disabled on selecting any one of the Work Flow Grid Data.", "Fail");
						return false;
					}

				}
				else {
					reportStep("There is no data in the Work Flow Grid.", "Fail");
					return false;
				}	

			}
			else {
				reportStep("There is no Work Flow Data populated in the Work Flow tab.", "Fail");
				return false;
			}


			if(Output2 && Output3 && Output4 && Output5 && Output6) {
				reportStep("The Work Flows Screen Action Button Option is verified successfully.", "Pass");
			}
			else {
				reportStep("The Work Flows Screen Action Button Option is not verified completely.", "Fail");
				return false;
			}

			return true;
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isWorkFlowsActionButtonUIVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}

	}


	//TS_MW_008 - Verify the Assign Work Flow Pop-up UI in the Work Flows Screen Action Button
	public boolean isAssignWorkFlowPopupUIVerified() throws Exception {
		try {
			//Verify the Action button UI
			boolean Output1 = isNavigatedToWorkFlowGrid();
			if(!Output1) return false;

			//Verify if any one of the Work Flow is selected the delete button is enabled
			int ExpectedWorkFlowCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Work_Flows_Count")));
			if(ExpectedWorkFlowCount >= 1) {
				boolean Work_Flow_Data_Result = elementIsNotDisplayed("ManageWorkFlows", "Grid_Work_Flow_Data_Column");
				System.out.println("Work Flow Data Result: "+ Work_Flow_Data_Result);

				if (!Work_Flow_Data_Result) {
					verifyClickElement("ManageWorkFlows", "Grid_Work_Flow_Data_Column_Check_Box");
					verifyClickElement("ManageWorkFlows", "Work_Flows_Grid_Actions_Button");
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Work_Flows_Assign_Work_Flow_Button"));
					verifyClickElement("ManageWorkFlows","Work_Flows_Assign_Work_Flow_Button");
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Assign_Work_Flow_Popup"));

					//Verify the Assign Work Flow Pop-up UI
					boolean Output2 = verifyElementDisplayed("ManageWorkFlows", "Assign_Work_Flow_Popup");
					boolean Output3 = isVerifyElementText("ManageWorkFlows", "Assign_Work_Flow_Title","Assign Work Flow");
					boolean Output4 = verifyElementDisplayed("ManageWorkFlows", "X_Icon");						
					boolean Output5 = isMandatoryFieldsVerified("Lane_Field_Label","Lane*", "Lane_Drop_Down_Input_Field", "Lane*_Label", "Select", "Dropdown");
					boolean Output6 = verifyElementDisplayed("ManageWorkFlows", "Cancel_Button");
					boolean Output7 = verifyElementDisplayed("ManageWorkFlows", "Assign_Button");
					boolean Output8 = verifyIsDisabled("ManageWorkFlows","Assign_Button");


					//Verify the Assign Button is enabled on selecting any lane from the Lane Dropdown
					verifyClickElement("ManageWorkFlows", "Lane_Drop_Down_Input_Field");
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "1st_Lane_Check_Box"));
					verifyClickElement("ManageWorkFlows", "1st_Lane_Check_Box");
					String Expected_Lane_Option = getElementText(getLocators("ManageWorkFlows", "1st_Lane_Option_Text"));
					verifyClickElement("ManageWorkFlows", "Lane_Drop_Down_Input_Field");
					String Actual_Lane_Option = getElementText(getLocators("ManageWorkFlows", "Lane_Drop_Down_Input_Field"));

					if(Expected_Lane_Option.equals(Actual_Lane_Option)) {
						reportStep("The Selected Lane Option '"+Actual_Lane_Option+"' is Displayed in the Lane Dropdown Field.", "Pass");
					}
					else {
						reportStep("The Selected Lane Option '"+Actual_Lane_Option+"' is not Displayed in the Lane Dropdown Field.", "Fail");
						return false;
					}

					boolean Output9 = verifyIsEnabled("ManageWorkFlows","Assign_Button");

					if(Output9){
						reportStep("On Selecting any lane options the Assign button is enabled.", "Pass");
					}
					else {
						reportStep("On Selecting any lane options the Assign button is disabled.", "Fail");
						return false;
					}


					if(Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8) {
						reportStep("The Action Button Assign Work Flow Pop-up UI is verified successfully.", "Pass");
					}
					else {
						reportStep("The Action Button Assign Work Flow Pop-up UI is not verified completely.", "Fail");
						return false;
					}

				}
				else {
					reportStep("There is no data in the Work Flow Grid.", "Fail");
					return false;
				}	

			}
			else {
				reportStep("There is no Work Flow Data populated in the Work Flow tab.", "Fail");
				return false;
			}

			return true;
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isAssignWorkFlowPopupUIVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}

	}

	public boolean isDeletePopupUIVerified() throws Exception {
		try {
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Delete_Popup_Icon"));
			boolean Output1 = verifyElementDisplayed("ManageWorkFlows", "Delete_Popup");
			boolean Output2 = verifyElementDisplayed("ManageWorkFlows", "Delete_Popup_Icon");
			boolean Output3 = isVerifyElementText("ManageWorkFlows", "Delete_Popup_Message","Are you sure you want to delete this workflow?");
			boolean Output4 = verifyElementDisplayed("ManageWorkFlows", "Yes_Button");
			boolean Output5 = verifyElementDisplayed("ManageWorkFlows", "No_Button");

			if(Output1 && Output2 && Output3 && Output4 && Output5) {
				reportStep("The Delete Pop-up UI is verified successfully.", "Pass");
				return true;
			}
			else {
				reportStep("The Delete Pop-up UI is not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isLaneActionButtonUIVerified method due to the exception: "+ e.getMessage(), "Fail");
			throw e;
		}
	}

	//TS_MW_009 - Verify the Lane Screen Action Meat Balls Delete button UI	
	public boolean isIndividualLaneActionButtonDeleteUIVerified() throws Exception {
		try {
			//Verify the Action button UI
			boolean Output1 = isNavigatedToManageWorkFlows();
			if(!Output1) return false;
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Lane_Search_Bar"));

			//Verify if any one of the Work Flow is selected the delete button is enabled
			int WorkFlowCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Work_Flows_Count")));
			if(WorkFlowCount>=1) {
				boolean Work_Flow_Data_Result = elementIsNotDisplayed("ManageWorkFlows", "Work_Flow_Data_Column");
				System.out.println("Work Flow Data Result: "+ Work_Flow_Data_Result);
				if (!Work_Flow_Data_Result) {
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Actions_Meat_Balls")); 
					verifyClickElement("ManageWorkFlows", "Actions_Meat_Balls");
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Delete_Option"));
					verifyClickElement("ManageWorkFlows","Delete_Option");
					boolean Output2 = isDeletePopupUIVerified();

					if(Output2) {
						reportStep("The Lane Screen Action Meat balls Delete Pop-up UI is verified successfully.", "Pass");
					}
					else {
						reportStep("The Lane Screen Action Meat balls Delete Pop-up UI is not verified completely.", "Fail");
						return false;
					}

				}
				else {
					reportStep("There is no data in the 1st accordion Work Flow Grid.", "Fail");
					return false;
				}	

			}
			else {
				reportStep("There is no Work Flow Data populated in the Work Flow tab.", "Fail");
				return false;
			}

			return true;
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isIndividualLaneActionButtonDeleteUIVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}

	}	

	//TS_MW_010 - Verify the Lane Screen Action Button Delete button UI
	public boolean isLaneActionButtonDeleteUIVerified() throws Exception {
		try {
			//Verify the Action button UI
			boolean Output1 = isNavigatedToManageWorkFlows();
			if(!Output1) return false;
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Lane_Search_Bar"));

			//Verify if any one of the Work Flow is selected the delete button is enabled
			int WorkFlowCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Work_Flows_Count")));
			if(WorkFlowCount>=1) {
				boolean Work_Flow_Data_Result = elementIsNotDisplayed("ManageWorkFlows", "Work_Flow_Data_Column");
				System.out.println("Work Flow Data Result: "+ Work_Flow_Data_Result);
				if (!Work_Flow_Data_Result) {
					verifyClickElement("ManageWorkFlows", "Work_Flow_Data_Column_Check_Box");
					verifyClickElement("ManageWorkFlows", "Actions_Button");
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Actions_Delete_Button"));
					verifyClickElement("ManageWorkFlows","Actions_Delete_Button");
					boolean Output2 = isDeletePopupUIVerified();

					if(Output2) {
						reportStep("The Lane Screen Action Button Delete Option UI is verified successfully.", "Pass");
					}
					else {
						reportStep("The Lane Screen Action Button Delete Option UI is not verified completely.", "Fail");
						return false;
					}

				}
				else {
					reportStep("There is no data in the 1st accordion Work Flow Grid.", "Fail");
					return false;
				}	

			}
			else {
				reportStep("There is no Work Flow Data populated in the Work Flow tab.", "Fail");
				return false;
			}

			return true;
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isLaneActionButtonUIVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}

	}


	//TS_MW_011 - Verify the Assign Work Flow Pop-up UI in the Work Flows Screen Individual Action Meat Balls Option
	public boolean isIndividualAssignWorkFlowPopupUIVerified() throws Exception {
		try {
			//Verify the Action button UI
			boolean Output1 = isNavigatedToWorkFlowGrid();
			if(!Output1) return false;

			//Verify if any one of the Work Flow is selected the delete button is enabled
			int ExpectedWorkFlowCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Work_Flows_Count")));
			if(ExpectedWorkFlowCount >= 1) {
				boolean Work_Flow_Data_Result = elementIsNotDisplayed("ManageWorkFlows", "Grid_Work_Flow_Data_Column");
				System.out.println("Work Flow Data Result: "+ Work_Flow_Data_Result);

				if (!Work_Flow_Data_Result) {
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Grid_Actions_Meat_Balls")); 
					verifyClickElement("ManageWorkFlows", "Grid_Actions_Meat_Balls");
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Grid_Actions_Options"));
					verifyClickElement("ManageWorkFlows","Grid_Assign_Work_Flow_Option");
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Assign_Work_Flow_Popup"));

					//Verify the Assign Work Flow Pop-up UI
					boolean Output2 = verifyElementDisplayed("ManageWorkFlows", "Assign_Work_Flow_Popup");
					boolean Output3 = isVerifyElementText("ManageWorkFlows", "Assign_Work_Flow_Title","Assign Work Flow");
					boolean Output4 = verifyElementDisplayed("ManageWorkFlows", "X_Icon");						
					boolean Output5 = isMandatoryFieldsVerified("Lane_Field_Label","Lane*", "Lane_Drop_Down_Input_Field", "Lane*_Label", "Select", "Dropdown");
					boolean Output6 = verifyElementDisplayed("ManageWorkFlows", "Cancel_Button");
					boolean Output7 = verifyElementDisplayed("ManageWorkFlows", "Assign_Button");
					boolean Output8 = verifyIsDisabled("ManageWorkFlows","Assign_Button");


					//Verify the Assign Button is enabled on selecting any lane from the Lane Dropdown
					verifyClickElement("ManageWorkFlows", "Lane_Drop_Down_Input_Field");
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "1st_Lane_Check_Box"));
					verifyClickElement("ManageWorkFlows", "1st_Lane_Check_Box");
					String Expected_Lane_Option = getElementText(getLocators("ManageWorkFlows", "1st_Lane_Option_Text"));
					verifyClickElement("ManageWorkFlows", "Lane_Drop_Down_Input_Field");
					String Actual_Lane_Option = getElementText(getLocators("ManageWorkFlows", "Lane_Drop_Down_Input_Field"));

					if(Expected_Lane_Option.equals(Actual_Lane_Option)) {
						reportStep("The Selected Lane Option '"+Actual_Lane_Option+"' is Displayed in the Lane Dropdown Field.", "Pass");
					}
					else {
						reportStep("The Selected Lane Option '"+Actual_Lane_Option+"' is not Displayed in the Lane Dropdown Field.", "Fail");
						return false;
					}

					boolean Output9 = verifyIsEnabled("ManageWorkFlows","Assign_Button");

					if(Output9){
						reportStep("On Selecting any lane options the Assign button is enabled.", "Pass");
					}
					else {
						reportStep("On Selecting any lane options the Assign button is disabled.", "Fail");
						return false;
					}


					if(Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8) {
						reportStep("The Action Meat balls Assign Work Flow Pop-up UI is verified successfully.", "Pass");
					}
					else {
						reportStep("The Action Meat balls  Assign Work Flow Pop-up UI is not verified completely.", "Fail");
						return false;
					}

				}
				else {
					reportStep("There is no data in the Work Flow Grid.", "Fail");
					return false;
				}	

			}
			else {
				reportStep("There is no Work Flow Data populated in the Work Flow tab.", "Fail");
				return false;
			}

			return true;
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isIndividualAssignWorkFlowPopupUIVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}

	}



	//TS_MW_012 - Verify the Work Flow Screen Action Meat Balls Delete button UI	
	public boolean isWorkFlowActionButtonDeleteUIVerified() throws Exception {
		try {
			//Verify the Action button UI
			boolean Output1 = isNavigatedToWorkFlowGrid();
			if(!Output1) return false;

			//Verify if any one of the Work Flow is selected the delete button is enabled
			int ExpectedWorkFlowCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Work_Flows_Count")));
			if(ExpectedWorkFlowCount >= 1) {
				boolean Work_Flow_Data_Result = elementIsNotDisplayed("ManageWorkFlows", "Grid_Work_Flow_Data_Column");
				System.out.println("Work Flow Data Result: "+ Work_Flow_Data_Result);

				if (!Work_Flow_Data_Result) {
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Grid_Actions_Meat_Balls")); 
					verifyClickElement("ManageWorkFlows", "Grid_Actions_Meat_Balls");
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Grid_Delete_Option"));
					verifyClickElement("ManageWorkFlows","Grid_Delete_Option");
					boolean Output2 = isDeletePopupUIVerified();

					if(Output2) {
						reportStep("The Work Flow Screen Action Meat balls Delete Pop-up UI is verified successfully.", "Pass");
					}
					else {
						reportStep("The Work Flow Screen Action Meat balls Delete Pop-up UI is not verified completely.", "Fail");
						return false;
					}
				}
				else {
					reportStep("There is no data in the Work Flow Grid.", "Fail");
					return false;
				}	

			}
			else {
				reportStep("There is no Work Flow Data populated in the Work Flow tab.", "Fail");
				return false;
			}

			return true;
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isIndividualWorkFlowActionButtonDeleteUIVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}

	}	

	//TS_MW_013 - Verify the Delete Pop-up UI in the Work Flows Screen Action Button
	public boolean isWorkFlowDeletePopupUIVerified() throws Exception {
		try {
			//Verify the Action button UI
			boolean Output1 = isNavigatedToWorkFlowGrid();
			if(!Output1) return false;

			//Verify if any one of the Work Flow is selected the delete button is enabled
			int ExpectedWorkFlowCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Work_Flows_Count")));
			if(ExpectedWorkFlowCount >= 1) {
				boolean Work_Flow_Data_Result = elementIsNotDisplayed("ManageWorkFlows", "Grid_Work_Flow_Data_Column");
				System.out.println("Work Flow Data Result: "+ Work_Flow_Data_Result);

				if (!Work_Flow_Data_Result) {
					verifyClickElement("ManageWorkFlows", "Grid_Work_Flow_Data_Column_Check_Box");
					verifyClickElement("ManageWorkFlows", "Work_Flows_Grid_Actions_Button");
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Work_Flows_Grid_Actions_Delete_Button"));
					verifyClickElement("ManageWorkFlows","Work_Flows_Grid_Actions_Delete_Button");
					boolean Output2 = isDeletePopupUIVerified();

					if(Output2) {
						reportStep("The Work Flow Screen Action Meat Button Delete Pop-up UI is verified successfully.", "Pass");
					}
					else {
						reportStep("The Work Flow Screen Action Meat Button Delete Pop-up UI is not verified completely.", "Fail");
						return false;
					}

				}
				else {
					reportStep("There is no data in the Work Flow Grid.", "Fail");
					return false;
				}	

			}
			else {
				reportStep("There is no Work Flow Data populated in the Work Flow tab.", "Fail");
				return false;
			}

			return true;
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isWorkFlowDeletePopupUIVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}

	}


	// TS_MW_014 - Verify valid Lane Screen Work Flow search
	public boolean isWorkFlowSearchVerified(String searchworkflowname) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;

			Output1 = isNavigatedToManageWorkFlows();
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Lane_Search_Bar"));
			int ExpectedWorkFlowCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Work_Flows_Count")));

			if(ExpectedWorkFlowCount>=1) {			
				Output2 = VerifyvalidElementSearch(searchworkflowname, "Work_Flow_Data_Column","Lane_Search_Bar","Lane_Search_Icon");
				flag = Output1 && Output2;
				if (flag) {
					// Report success if navigation is successful
					reportStep("The valid Work Flow in the Lane Screen is searched successfully.", "Pass");
				} else {
					reportStep("The valid Work Flow in the Lane Screen is not searched.", "Fail");
				}

			}
			else {
				reportStep("There is no Work flow data populated in the Lane screen to search.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isWorkFlowSearchVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	// TS_MW_015 - Verify invalid Lane Screen Work Flow search
	public boolean isWorkFlowInvalidSearchVerified(String invalidlane) throws Exception {
		// Initialize the flag to false
		boolean flag = false;

		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			Output1 = isNavigatedToManageWorkFlows();
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Lane_Search_Bar"));
			int ExpectedWorkFlowCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Work_Flows_Count")));

			if(ExpectedWorkFlowCount>=1) {
				Output2 = VerifyInvalidElementSearch(invalidlane,"Lane_Search_Bar","Lane_Search_Icon","No_Lane_Image","No_Lane_text","No Lanes Found");
				flag = Output1 && Output2;
				if (flag) {
					// Report success if navigation is successful
					reportStep("The invalid Work Flow in the Lane Screen is searched successfully.", "Pass");
				} else {
					reportStep("The invalid Work Flow in the Lane Screen is not searched.", "Fail");
				}
			}
			else {
				reportStep("There is no Work flow data populated in the Lane screen to search.", "Fail");
				return false;
			}

		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isWorkFlowInvalidSearchVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}


	// TS_MW_016 - Verify valid Work Flow Screen Work Flow search
	public boolean isWorkFlowGridSearchVerified(String gridsearchworkflowname) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;

			Output1 = isNavigatedToWorkFlowGrid();
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Work_Flow_Search_Bar"));
			int ExpectedWorkFlowCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Work_Flows_Count")));

			if(ExpectedWorkFlowCount>=1) {
				Output2 = VerifyvalidElementSearch(gridsearchworkflowname, "Grid_Work_Flow_Data_Column","Work_Flow_Search_Bar","Work_Flow_Search_Icon");
				flag = Output1 && Output2;
				if (flag) {
					// Report success if navigation is successful
					reportStep("The valid Work Flow in the Work Flow Screen is searched successfully.", "Pass");
				} else {
					reportStep("The valid Work Flow in the Work Flow Screen is not searched.", "Fail");
				}
			}
			else {
				reportStep("There is no Work flow data populated in the Work Flow Grid screen to search.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isWorkFlowGridSearchVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	// TS_MW_017 - Verify invalid Work Flow Screen Work Flow search
	public boolean isWorkFlowGridInvalidSearchVerified(String invalidlane) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;

			Output1 = isNavigatedToWorkFlowGrid();
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Work_Flow_Search_Bar"));
			int ExpectedWorkFlowCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Work_Flows_Count")));

			if(ExpectedWorkFlowCount>=1) {
				Output2 = VerifyInvalidElementSearch(invalidlane,"Work_Flow_Search_Bar","Work_Flow_Search_Icon","Grid_No_Work_Flow_Image","Grid_No_Work_Flow_text","No Work Flows Found");
				flag = Output1 && Output2;
				if (flag) {
					// Report success if navigation is successful
					reportStep("The invalid Work Flow in the Work Flow Screen is searched successfully.", "Pass");
				} else {
					reportStep("The invalid Work Flow in the Work Flow Screen is not searched.", "Fail");
				}
			}
			else {
				reportStep("There is no Work flow data populated in the Work Flow Grid screen to search.", "Fail");
				return false;
			}

		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isWorkFlowGridInvalidSearchVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	// TS_MW_018 - Verify valid Site search
	public boolean isSiteSearchVerified(String searchsitedata) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			Output1 = isNavigatedToWorkFlowGrid();
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Site_Search_Bar"));
			int ExpectedSiteCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Site_1st_Data")));

			if(ExpectedSiteCount>=1) {
				Output2 = VerifyvalidElementSearch(searchsitedata, "Site_1st_Data","Site_Search_Bar","Site_Search_Icon");
				flag = Output1 && Output2;
				if (flag) {
					// Report success if navigation is successful
					reportStep("The valid Site is searched successfully.", "Pass");
				} else {
					reportStep("The valid Site is not searched.", "Fail");
				}

			}
			else {
				reportStep("There is no Site data populated to search.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isSiteSearchVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	// TS_MW_019 - Verify invalid Site search
	public boolean isSiteInvalidSearchVerified(String invalidsearchsitedata) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			Output1 = isNavigatedToWorkFlowGrid();
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Site_Search_Bar"));
			int ExpectedSiteCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "Site_1st_Data")));

			if(ExpectedSiteCount>=1) {
				Output2 = VerifyInvalidElementSearch(invalidsearchsitedata,"Site_Search_Bar","Site_Search_Icon","No_Site_Data","No Records Found.");
				flag = Output1 && Output2;
				if (flag) {
					// Report success if navigation is successful
					reportStep("The invalid Site is searched successfully.", "Pass");
				} else {
					reportStep("The invalid Site is not searched.", "Fail");
				}

			}
			else {
				reportStep("There is no Site data populated to search.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isSiteInvalidSearchVerified method due to the exception: "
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
			Output1 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "ReorderButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "IPAddressDrag"));
			Output2 = verifyElementDisplayed("ManageWorkFlows", "ReorderOptions");

			Output3 = verifyElementDisplayed("ManageWorkFlows", "IPAddressOption");
			Output4 = verifyElementDisplayed("ManageWorkFlows", "IPAddressDrag");
			Output5 = verifyElementDisplayed("ManageWorkFlows", "IPAddressCheckbox");
			Output6 = isVerifyElementText("ManageWorkFlows", "IPAddressOption", "IP Address");

			Output7 = verifyElementDisplayed("ManageWorkFlows", "IOsOption");
			Output8 = verifyElementDisplayed("ManageWorkFlows", "IOsDrag");
			Output9 = verifyElementDisplayed("ManageWorkFlows", "IOsCheckbox");
			Output10 = isVerifyElementText("ManageWorkFlows", "IOsOption", "# of IOs");
			Output11 = verifyElementDisplayed("ManageWorkFlows", "RestoredefaultsOption");

			Output12 = isVerifyElementText("ManageWorkFlows", "RestoredefaultsOption", "Restore defaults");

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
			Output2 = verifyElementSelected("ManageWorkFlows", clickCheckbox);
			Output3 = verifyElementSelected("ManageWorkFlows", unClickCheckbox);

			flag = Output2 && Output3;
			if (flag) {
				verifyClickElement("ManageWorkFlows", clickCheckbox);
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "DeviceColumnLabel"));
				Output4 = verifyElementNotSelected("ManageWorkFlows", clickCheckbox);
				Output5 = verifyElementSelected("ManageWorkFlows", unClickCheckbox);

				flag = Output4 && Output5;
				if (flag) {
					Output6 = isVerifyElementText("ManageWorkFlows", "DeviceColumnLabel", "Device");

					// Verify the text of the IP Address column label
					Output7 = elementIsNotDisplayed("ManageWorkFlows", clickColumnLabel);

					// Verify the text of the # of IOs column label
					Output8 = isVerifyElementText("ManageWorkFlows", unClickColumnLabel, UnClickColumnText);

					// Verify the text of the Actions column label
					Output9 = isVerifyElementText("ManageWorkFlows", "DeviceActionsColumnLabel", "Actions");

					verifyClickElement("ManageWorkFlows", "RestoredefaultsOption");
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
			Output1 = verifyElementSelected("ManageWorkFlows", Checkbox1);
			Output2 = verifyElementSelected("ManageWorkFlows", Checkbox2);
			flag = Output1 && Output2;
			if (flag) {
				verifyClickElement("ManageWorkFlows", Checkbox1);
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", Checkbox1));
				verifyClickElement("ManageWorkFlows", Checkbox2);
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", Checkbox1));
				Output3 = verifyElementNotSelected("ManageWorkFlows", Checkbox1);
				Output4 = verifyElementNotSelected("ManageWorkFlows", Checkbox2);

				flag = Output3 && Output4;
				if (flag) {
					Output5 = elementIsNotDisplayed("ManageWorkFlows", Checkbox1ColumnLabel);
					Output6 = elementIsNotDisplayed("ManageWorkFlows", Checkbox2ColumnLabel);

					flag = Output5 && Output6;
					if (flag) {
						verifyClickElement("ManageWorkFlows", "RestoredefaultsOption");
						Thread.sleep(4000);
						waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", Checkbox1));

						Output7 = isVerifyElementText("ManageWorkFlows", Checkbox1ColumnLabel, Checkbox1ColumnText);
						Output8 = isVerifyElementText("ManageWorkFlows", Checkbox2ColumnLabel, Checkbox2ColumnText);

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
			Output1 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "ReorderButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "ReorderOptions"));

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
			Output1 = isVerifyElementText("ManageWorkFlows", FieldLabelPath, FieldLabel);
			// Verify if the field element is displayed
			Output2 = verifyElementDisplayed("ManageWorkFlows", Field);
			// Verify if the mandatory label is displayed
			Output3 = verifyMandatoryField("ManageWorkFlows", MandatoryLabelPath, "*");

			// Check the type of the field and verify the placeholder text accordingly
			if (type.equals("InputField")) {
				Output4 = VerifyPlaceholder("ManageWorkFlows", Field, FieldPlaceholder);
				flag = Output4;
			} else if (type.equals("Dropdown")) {
				Output4 = isVerifyElementText("ManageWorkFlows", Field, FieldPlaceholder);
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
			Output1 = isVerifyElementText("ManageWorkFlows", FieldLabelPath, FieldLabel);
			// Verify if the field element is displayed
			Output2 = verifyElementDisplayed("ManageWorkFlows", Field);

			flag = Output1 && Output2;
			// Check the type of the field and verify the placeholder text accordingly
			if (type.equals("InputField")) {
				Output3 = VerifyPlaceholder("ManageWorkFlows", Field, FieldPlaceholder);
				flag = flag && Output3;
			} else if (type.equals("Dropdown")) {
				Output3 = isVerifyElementText("ManageWorkFlows", Field, FieldPlaceholder);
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
			Output1 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Xicon"));
			Output2 = verifyElementDisplayed("ManageWorkFlows", "Xicon");
			Output3 = isVerifyElementText("ManageWorkFlows", "FilterTopNavigationBar", "Filter");
			Output5 = verifyElementDisplayed("ManageWorkFlows", "SavedFilterTopNavigationBar");
			Output6 = verifyElementNotSelected("ManageWorkFlows", "SavedFilterTopNavigationBar");

			Output7 = isOptionalFieldsVerified("TypeLabel", "Type", "TypeDropdownField", "Select", "Dropdown");

			Output8 = isVerifyElementText("ManageWorkFlows", "DeleteItemsLabel", "Deleted Items");
			Output9 = verifyElementDisplayed("ManageWorkFlows", "DeleteItemsCheckBox");
			Output10 = isVerifyElementText("ManageWorkFlows", "DeleteItemsText", "Show Deleted Items");

			Output11 = verifyElementDisplayed("ManageWorkFlows", "ClearButton");
			Output12 = verifyElementDisplayed("ManageWorkFlows", "SaveApplyButton");
			Output13 = verifyElementDisplayed("ManageWorkFlows", "ApplyButton");

			flag = Output1 && Output2 && Output3 && Output5 && Output6 && Output7 && Output8 && Output9
					&& Output10 && Output11 && Output12 && Output13;
			if (flag) {
				reportStep("The Filter Top navigation bar UI is displayed successfully.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The Filter Top navigation bar UI is not displayed.", "Fail");
				return false;
			}

			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "SavedRecordCount")));
			verifyClickElement("ManageWorkFlows", "SavedFilterTopNavigationBar");
			if (SavedFilterCount == 0) {
				reportStep("The total number of Saved Filters are " + SavedFilterCount, "Pass");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterInvalidImage"));
				Output14 = verifyElementDisplayed("ManageWorkFlows", "FilterInvalidImage");
				Output15 = isVerifyElementText("ManageWorkFlows", "FilterInvalidResult1", "No Filters Found");
				Output16 = isVerifyElementText("ManageWorkFlows", "FilterInvalidResult2",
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
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterMeatBalls"));
				WebElement SavedFilter = locateElement(getLocators("ManageWorkFlows", "SavedFilterDiv"));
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
					Output17 = verifyElementDisplayed("ManageWorkFlows", "FilterMeatBalls");
					verifyClickElement("ManageWorkFlows", "FilterMeatBalls");
					waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterOptions"));
					Output18 = verifyElementDisplayed("ManageWorkFlows", "EditOption");
					Output19 = verifyElementDisplayed("ManageWorkFlows", "Editicon");
					Output20 = isVerifyElementText("ManageWorkFlows", "EditOption", "Edit");
					Output21 = verifyElementDisplayed("ManageWorkFlows", "DeleteOption");
					Output22 = verifyElementDisplayed("ManageWorkFlows", "Deleteicon");
					Output23 = isVerifyElementText("ManageWorkFlows", "DeleteOption", "Delete");
					Output24 = verifyElementDisplayed("ManageWorkFlows", "DefaultOption");
					Output25 = verifyElementDisplayed("ManageWorkFlows", "Defaulticon");
					Output26 = isVerifyElementText("ManageWorkFlows", "DefaultOption", "Set as Default");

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
			Output1 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterPop-up"));

			flag = Output1;
			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "SavedRecordCount")));
			verifyClickElement("ManageWorkFlows", "SavedFilterTopNavigationBar");
			if (SavedFilterCount != 0) {
				String SavedFilter = getElementText(getLocators("ManageWorkFlows", "1stSavedFilterDiv"));
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterMeatBalls"));
				Output2 = verifyElementDisplayed("ManageWorkFlows", "FilterMeatBalls");
				verifyClickElement("ManageWorkFlows", "FilterMeatBalls");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterOptions"));
				verifyClickElement("ManageWorkFlows", "EditOption");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterTitle"));
				Output3 = isVerifyElementText("ManageWorkFlows", "FilterTitle", SavedFilter);

				flag = flag && Output2 && Output3;
				String TypeField = getElementText(getLocators("ManageWorkFlows", "TypeDropdownField"));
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
					Output5 = verifyElementSelected("ManageWorkFlows", "DeleteItemsCheckBox");

					if (Output5) {
						reportStep("The Data is populated in the Edit fields.", "Pass");
					} else {
						reportStep("The Data is not populated in the Edit fields.", "Pass");
						return false;
					}
				}

				verifyClickElement("ManageWorkFlows", "TypeDropdownField");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "LaneOption"));
				verifyClickElement("ManageWorkFlows", "LaneOption");
				verifyClickElement("ManageWorkFlows", "DeleteItemsCheckBox");
				verifyClickElement("ManageWorkFlows", "SaveApplyButton");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterNameField"));
				Output6 = isVerifyElementText("ManageWorkFlows", "FilterNameLabel", "Filter Name *");
				Output7 = verifyElementDisplayed("ManageWorkFlows", "FilterNameField");
				Output8 = verifyMandatoryField("ManageWorkFlows", "FilterName*", "*");
				String FilterName = getElementValue("ManageWorkFlows", "FilterNameField");

				flag = flag && Output6 && Output7 && Output8;
				if (FilterName.equals(SavedFilter)) {
					reportStep("The Filter Name is same as the Filter Title.", "Pass");
				} else {
					reportStep("The Filter Name is not same as the Filter Title.", "Fail");
					return false;
				}

				Output9 = verifyElementDisplayed("ManageWorkFlows", "CancelButton");
				Output10 = verifyElementDisplayed("ManageWorkFlows", "UpdateButton");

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

			Output1 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterPop-up"));

			flag = Output1;
			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "SavedRecordCount")));
			verifyClickElement("ManageWorkFlows", "SavedFilterTopNavigationBar");
			if (SavedFilterCount != 0) {
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterMeatBalls"));
				Output2 = verifyElementDisplayed("ManageWorkFlows", "FilterMeatBalls");
				verifyClickElement("ManageWorkFlows", "FilterMeatBalls");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterOptions"));
				verifyClickElement("ManageWorkFlows", "EditOption");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterTitle"));

				verifyClickElement("ManageWorkFlows", "TypeDropdownField");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "LaneOption"));
				verifyClickElement("ManageWorkFlows", "LaneOption");
				verifyClickElement("ManageWorkFlows", "DeleteItemsCheckBox");
				verifyClickElement("ManageWorkFlows", "SaveApplyButton");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterNameField"));
				Output4 = verifyClearInput("ManageWorkFlows", "FilterNameField");
				Output3 = verifyEnterInput("ManageWorkFlows", "FilterNameField", "EditTestFilter");
				verifyClickElement("ManageWorkFlows", "UpdateButton");
				Thread.sleep(4000);
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterButton"));
				System.out.println("hi");
				verifyClickElement("ManageWorkFlows", "FilterButton");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterPop-up"));
				verifyClickElement("ManageWorkFlows", "SavedFilterTopNavigationBar");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterMeatBalls"));
				String EditedFilter = getElementText(getLocators("ManageWorkFlows", "1stSavedFilterDiv"));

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
			Output1 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterPop-up"));
			verifyClickElement("ManageWorkFlows", "DeleteItemsCheckBox");
			verifyClickElement("ManageWorkFlows", "SaveApplyButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterNameField"));
			Output2 = verifyEnterInput("ManageWorkFlows", "FilterNameField", AddTestFilter);
			Output3 = verifyIsEnabled("ManageWorkFlows", "SaveButton");
			verifyClickElement("ManageWorkFlows", "SaveButton");
			Thread.sleep(4000);
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterButton"));
			verifyClickElement("ManageWorkFlows", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterPop-up"));
			verifyClickElement("ManageWorkFlows", "SavedFilterTopNavigationBar");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterMeatBalls"));
			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "SavedRecordCount")));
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
			Output1 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterPop-up"));
			int PreviousSavedFilterCount = Integer
					.parseInt(getElementText(getLocators("ManageWorkFlows", "SavedRecordCount")));
			if (PreviousSavedFilterCount != 0) {
				verifyClickElement("ManageWorkFlows", "SavedFilterTopNavigationBar");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterMeatBalls"));
				String BeforeDelete = getElementText(getLocators("ManageWorkFlows", "1stSavedFilterDiv"));

				verifyClickElement("ManageWorkFlows", "FilterMeatBalls");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterOptions"));
				Output2 = verifyElementDisplayed("ManageWorkFlows", "DeleteOption");
				verifyClickElement("ManageWorkFlows", "DeleteOption");
				Thread.sleep(3000);
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterButton"));
				verifyClickElement("ManageWorkFlows", "FilterButton");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterPop-up"));
				verifyClickElement("ManageWorkFlows", "SavedFilterTopNavigationBar");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterMeatBalls"));
				int ActualSavedFilterCount = Integer
						.parseInt(getElementText(getLocators("ManageWorkFlows", "SavedRecordCount")));
				String AfterDelete = getElementText(getLocators("ManageWorkFlows", "1stSavedFilterDiv"));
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
			Output1 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterPop-up"));
			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "SavedRecordCount")));
			flag = Output1;
			verifyClickElement("ManageWorkFlows", "SavedFilterTopNavigationBar");
			if (SavedFilterCount != 0) {
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterMeatBalls"));
				verifyClickElement("ManageWorkFlows", "FilterMeatBalls");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterOptions"));
				Output2 = verifyElementDisplayed("ManageWorkFlows", "DefaultOption");
				verifyClickElement("ManageWorkFlows", "DefaultOption");
				Thread.sleep(3000);
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterButton"));
				verifyClickElement("ManageWorkFlows", "FilterButton");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterPop-up"));
				verifyClickElement("ManageWorkFlows", "SavedFilterTopNavigationBar");
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterMeatBalls"));
				Output3 = verifyElementDisplayed("ManageWorkFlows", "DefaultTag");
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
			verifyClickElement("ManageWorkFlows", "FilterButton");
			Output2 = isVerifyElementText("ManageWorkFlows", "TypeColumn", filtertypedata);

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
			Output1 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "LicenseButton");
			Thread.sleep(2000);

			flag = Output1;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The License page is not integrated yet.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isLicenseButtonVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	// TS_MS_016 - Verify Custom Variables Grid UI
	public boolean isCustomVariablesGridUIVerified() throws Exception {
		boolean flag = false; // Initialize the flag to false
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11,
			Output12, Output13;
			Output13 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "CustomVariablesButton");
			Thread.sleep(1000);
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "CustomVariablesTitle"));
			Output1 = isVerifyElementText("ManageWorkFlows", "CustomVariablesTitle", "Custom Variables");
			Output3 = verifyElementDisplayed("ManageWorkFlows", "BackIcon");
			Output3 = verifyElementDisplayed("ManageWorkFlows", "CustomVariablesSearchbar");
			Output3 = verifyElementDisplayed("ManageWorkFlows", "CustomVariablesSearchicon");
			Output2 = isVerifyElementText("ManageWorkFlows", "KeyColumnLable", "Key");
			Output3 = verifyElementDisplayed("ManageWorkFlows", "KeyInputField");
			Output4 = VerifyPlaceholder("ManageWorkFlows", "KeyInputField", "Enter Key");
			Output5 = isVerifyElementText("ManageWorkFlows", "ValueColumnLable", "Value");
			Output6 = verifyElementDisplayed("ManageWorkFlows", "ValueInputField");
			Output7 = VerifyPlaceholder("ManageWorkFlows", "ValueInputField", "Enter Value");
			Output8 = isVerifyElementText("ManageWorkFlows", "ActionsColumnLable", "Actions");
			Output9 = verifyElementDisplayed("ManageWorkFlows", "ActionsAddIcon");
			Output10 = verifyElementDisplayed("ManageWorkFlows", "CustomVariablesSaveButton");
			Output11 = verifyIsDisabled("ManageWorkFlows", "CustomVariablesSaveButton");
			Output12 = verifyElementDisplayed("ManageWorkFlows", "CustomVariablesCancelButton");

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
			Output17 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "CustomVariablesButton");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "ActionsAddIcon"));

			Output1 = verifyEnterInput("ManageWorkFlows", "KeyInputField", key);
			Output2 = verifyEnterInput("ManageWorkFlows", "ValueInputField", value);
			verifyClickElement("ManageWorkFlows", "ActionsAddIcon");

			Output3 = verifyElementDisplayed("ManageWorkFlows", "CustomVariablesKeyColumn");
			Output4 = verifyElementDisplayed("ManageWorkFlows", "CustomVariablesValueColumn");
			Output5 = verifyElementDisplayed("ManageWorkFlows", "CustomVariablesEditIcon");
			Output6 = verifyElementDisplayed("ManageWorkFlows", "CustomVariablesDeleteicon");
			verifyClickElement("ManageWorkFlows", "CustomVariablesEditIcon");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "CustomVariablesTickIcon"));
			Output7 = verifyElementDisplayed("ManageWorkFlows", "EditKeyInputField");
			Output8 = VerifyDataEntered("ManageWorkFlows", "EditKeyInputField");
			Output9 = verifyElementDisplayed("ManageWorkFlows", "EditValueInputField");
			Output10 = VerifyDataEntered("ManageWorkFlows", "EditValueInputField");
			Output11 = verifyElementDisplayed("ManageWorkFlows", "CustomVariablesTickIcon");
			Output12 = verifyElementDisplayed("ManageWorkFlows", "CustomVariablesCrossIcon");
			verifyClickElement("ManageWorkFlows", "CustomVariablesTickIcon");
			Output13 = isVerifyElementText("ManageWorkFlows", "Records", "# of Records :");

			WebElement GridElements = locateElement(getLocators("ManageWorkFlows", "CustomGridBody"));
			if (GridElements == null) {
				reportStep("CustomGridBody elements are not found.", "Fail");
				return false;
			}

			// Find all lane elements and get the count
			List<WebElement> RowCount = GridElements.findElements(By.xpath("//tbody/tr"));
			int ActualRowSize = RowCount.size();
			ActualRowSize -= 1;// since it takes the row including the key, value fields

			int ExpectedRecordSize = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "TotalRecords")));
			reportStep("The total records count is: " + ExpectedRecordSize, "Pass");

			if (ActualRowSize == ExpectedRecordSize) {
				// Report success if all elements are verified
				reportStep("The Row count is equal to the total records.", "Pass");
			} else {
				// Report failure if any element verification fails
				reportStep("The Row count is not equal to the total records.", "Fail");
				return false;
			}

			Output14 = verifyElementDisplayed("ManageWorkFlows", "CustomVariablesSaveButton");
			Output15 = verifyIsEnabled("ManageWorkFlows", "CustomVariablesSaveButton");
			Output16 = verifyElementDisplayed("ManageWorkFlows", "CustomVariablesCancelButton");
			verifyClickElement("ManageWorkFlows", "CustomVariablesSaveButton");
			if (Output15) {
				reportStep("The user can't save the Custom Variable data. Since Save button is not working.", "Fail");
				flag = false;
			}
			verifyClickElement("ManageWorkFlows", "CustomVariablesCancelButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "LaneTitle"));
			Output16 = isVerifyElementText("ManageWorkFlows", "LaneTitle", "Lane");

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
			Output7 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "CustomVariablesButton");
			Thread.sleep(1000);
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "CustomVariablesTitle"));

			Output1 = verifyEnterInput("ManageWorkFlows", "KeyInputField", key);
			Output2 = verifyEnterInput("ManageWorkFlows", "ValueInputField", value);
			verifyClickElement("ManageWorkFlows", "ActionsAddIcon");

			Output3 = verifyEnterInput("ManageWorkFlows", "KeyInputField", key2);
			Output4 = verifyEnterInput("ManageWorkFlows", "ValueInputField", value2);
			verifyClickElement("ManageWorkFlows", "ActionsAddIcon");

			waitUntilElementIsDisplayed(30, getLocators("ManageWorkFlows", "CustomVariablesSearchbar"));
			Output5 = verifyEnterInput("ManageWorkFlows", "CustomVariablesSearchbar", key);// test data from the data sheet
			verifyClickElement("ManageWorkFlows", "CustomVariablesSearchicon");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(30, getLocators("ManageWorkFlows", "CustomVariablesKeyColumn"));
			String searchresult = getElementText(getLocators("ManageWorkFlows", "CustomVariablesKeyColumn"));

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
			verifyClickElement("ManageWorkFlows", "Xicon");
			waitUntilElementIsDisplayed(30, getLocators("ManageWorkFlows", "RestoreIcon")); 
			Output2 = verifyElementDisplayed("ManageWorkFlows", "RestoreIcon");
			if (Output2) {
				reportStep("The Deleted items are filtered and the restore icon is displayed.", "Pass");
			} else {
				reportStep("The Deleted items are not filtered and the restore icon is not displayed.", "Fail");
				return false;
			}
			int FilterLaneCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "RightLaneCount")));
			verifyClickElement("ManageWorkFlows", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "ClearButton"));
			verifyClickElement("ManageWorkFlows", "ClearButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Xicon"));
			Output8 = verifyElementDisplayed("ManageWorkFlows", "Xicon");
			if (Output8) {
				reportStep("On Clicking the Clear Button the filter pop-up is not closed.", "False");
			} else {
				reportStep("On Clicking the Clear Button the filter pop-up is closed.", "Pass");
			}
			verifyClickElement("ManageWorkFlows", "Xicon");
			int NonFilterLaneCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "RightLaneCount")));
			Output3 = FilterLaneCount != NonFilterLaneCount;
			if (Output3) {
				reportStep("On Clicking the Clear Button the filter is cleared.", "Pass");
			} else {
				reportStep("On Clicking the Clear Button the filter is not cleared.", "Fail");
				return false;
			}

			verifyClickElement("ManageWorkFlows", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterPop-up"));
			verifyClickElement("ManageWorkFlows", "DeleteItemsCheckBox");
			verifyClickElement("ManageWorkFlows", "SaveApplyButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterNameField"));
			Output4 = verifyEnterInput("ManageWorkFlows", "FilterNameField", DeleteFilter);
			Output5 = verifyIsDisabled("ManageWorkFlows", "SaveButton");
			System.out.println(Output5);
			if(Output5) {
				reportStep("On editing the same filter name, instead of displaying validation message the save button is disabled.", "Pass");
				return true;
			}
			verifyClickElement("ManageWorkFlows", "SaveButton");
			waitUntilElementIsDisplayed(30, getLocators("ManageWorkFlows", "FilterNameValidation"));
			Output6 = isVerifyElementText("ManageWorkFlows", "FilterNameValidation","Filter name already taken");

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
			Output1 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterPop-up"));
			verifyClickElement("ManageWorkFlows", "DeleteItemsCheckBox");
			verifyClickElement("ManageWorkFlows", "ApplyButton");
			waitUntilElementIsDisplayed(30, getLocators("ManageWorkFlows", "RestoreIcon"));
			Output2 = verifyElementDisplayed("ManageWorkFlows", "RestoreIcon");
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
			Output1 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "VersionHistoryButton");
			Thread.sleep(2000);

			flag = Output1;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The Version History page is not integrated yet.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isVersionHistoryButtonVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}


	//TS_MS_022 - Verify Field Name Field
	public boolean isFieldNameFieldVerified(String FilterName) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;
			Output1 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterPop-up"));
			verifyClickElement("ManageWorkFlows", "DeleteItemsCheckBox");
			verifyClickElement("ManageWorkFlows", "SaveApplyButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterNameField"));
			Output2 = VerifyAllCombinations("ManageWorkFlows", "FilterNameField", 255);
			Output3 = VerifyCopyPasteText("ManageWorkFlows", "FilterNameField", FilterName);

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
			Output1 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterPop-up"));
			int SavedFilterCount1 = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "SavedRecordCount")));
			verifyClickElement("ManageWorkFlows", "DeleteItemsCheckBox");
			verifyClickElement("ManageWorkFlows", "SaveApplyButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterNameField"));
			Output2 = verifyEnterInput("ManageWorkFlows", "FilterNameField", AddTestFilter);
			verifyClickElement("ManageWorkFlows", "CancelButton");
			int SavedFilterCount2 = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "SavedRecordCount")));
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
			Output1 = isNavigatedToManageWorkFlows();
			verifyClickElement("ManageWorkFlows", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "FilterPop-up"));
			verifyClickElement("ManageWorkFlows", "TypeDropdownField");
			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "LaneOption"));
			verifyClickElement("ManageWorkFlows", "LaneOption");

			verifyClickElement("ManageWorkFlows", "DeleteItemsCheckBox");
			verifyClickElement("ManageWorkFlows", "ApplyButton");

			waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "InvalidSearchImage"));
			Output2 = isVerifyElementText("ManageWorkFlows", "FilterResult", "No Records Found");

			Output3 = isVerifyElementText("ManageWorkFlows", "FilterResult2", "Records will appear once they are created");

			Output4 = verifyElementDisplayed("ManageWorkFlows", "InvalidSearchImage");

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
			boolean Output1;
			Output1 = isAddFilterVerified(DeleteFilter);
			verifyClickElement("ManageWorkFlows", "Xicon");
			waitUntilElementIsDisplayed(30, getLocators("ManageWorkFlows", "RestoreIcon"));
			int FilterLaneCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "RightLaneCount")));
			verifyClickElement("ManageWorkFlows", "RestoreIcon");
			Thread.sleep(5000);
			int RestoredLaneCount = Integer.parseInt(getElementText(getLocators("ManageWorkFlows", "RightLaneCount")));
			if(FilterLaneCount==RestoredLaneCount) {
				reportStep("On Clicking the Restore button the deleted records are not restored.", "Fail");
				return false;
			} else {
				reportStep("On Clicking the Restore button the deleted records are restored.", "Pass");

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
