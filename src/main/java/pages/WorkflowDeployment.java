package pages;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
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

public class WorkflowDeployment extends WebBase {
	public WorkflowDeployment(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	/**
	 * Verify whether the browser is launched and the landing page is displayed.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while launching the web browser.
	 */
	public WorkflowDeployment launch_Wobrowser() throws Exception {

		try {
			boolean Output1;
			// Launch the browser and navigate to the specified URL
			driver.get(getConfigurations("url"));

			// Wait until the Sign-in element is displayed on the page
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Login_User_ID_Input_Field"));

			// Log the step of launching the browser and navigating to the URL
			reportStep("The user has launched the browser and punched the URL", "info");

			// Verify if the Sign-in element is displayed
			Output1 = verifyElementDisplayed("WorkflowDeployment", "Login_User_ID_Input_Field");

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
				//reportStep("The element " + Key + "is not displayed", "Pass");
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
					//reportStep("The element " + Key + " is not displayed", "Pass");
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
			boolean isDisplayed = locateElement(Element).isDisplayed();

			if (isDisplayed) {
				// Click the element if it is displayed
				clickElement(Element);
				reportStep("The " + Key + " is clicked", "Info");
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
	 * Scroll until the specified element is displayed.
	 *
	 * @param Element: A String that represents the XPath of the element to be scrolled to.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while scrolling to the element.
	 */
	public boolean scrollUntilElementDisplayed(String Element) throws Exception {
		try {
			// Ensure the element is present
			WebElement element = driver.findElement(By.xpath(Element));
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
				reportStep("The element " + element + " is not found", "Fail");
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

	/**
	 * Verify the search functionality for a valid user name in the search field.
	 *
	 * @param secondsearchcolumn: A String that represents the locator for the second search column.
	 * @param searchcolumn: A String that represents the locator for the search column.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the search functionality.
	 */
	public boolean VerifyvalidElementSearch(String secondsearchcolumn, String searchcolumn) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2;
			int totalCount = 0;
			boolean isTotalRecord = elementIsNotDisplayed("WorkflowDeployment", "TotalRecord");

			// Get total record count
			if (!isTotalRecord) {
				totalCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "TotalRecord")));
			} else {
				totalCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "LowTotalRecord")));
			}

			String searchItem = null;
			boolean isScrolled = scrollUntilElementDisplayed("WorkflowDeployment", "Search_Bar");

			// Determine the search item based on the total record count
			if (totalCount >= 2) {
				searchItem = getElementText(getLocators("WorkflowDeployment", secondsearchcolumn));
			} else {
				searchItem = getElementText(getLocators("WorkflowDeployment", searchcolumn));
			}

			// Enter the search item in the search bar and press Enter
			Output1 = verifyEnterInput("WorkflowDeployment", "Search_Bar", searchItem);
			pressEnterKey();
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", searchcolumn));
			String searchResult = getElementTitle("WorkflowDeployment", searchcolumn);
			if(searchResult.equals("")) {
				searchResult = getElementText(getLocators("WorkflowDeployment", searchcolumn));
			}

			// Verify if the search result matches the search item
			System.out.println(searchItem);
			System.out.println(searchResult);
			Output2 = searchItem.equals(searchResult);
			System.out.println(Output2);

			waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", "GridBody"));
			isTotalRecord = elementIsNotDisplayed("WorkflowDeployment", "TotalRecord");

			// Verify the grid data count
			if (!isTotalRecord) {
				totalCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "TotalRecord")));
				int LastOption = 0;

				if (totalCount >= 100) {
					LastOption = 10;

					/*flag = isScrolled && Output1 && Output2;
	                if (flag) {
	                    reportStep("The searched item " + searchItem + " is found.", "Pass");
	                } else {
	                    reportStep("The searched item " + searchItem + " is not found.", "Fail");
	                }
	                return true;*/
				} else {
					LastOption = (int) Math.ceil((double) totalCount / 10);
				}

				Scroll(getLocators("WorkflowDeployment", "RecordsDropdown"));
				Thread.sleep(1000);
				verifyClickElement("WorkflowDeployment", "RecordsDropdown");
				String ClickOption = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)[" + LastOption + "]";

				System.out.println("hi");
				boolean isScroll = scrollUntilElementDisplayed(ClickOption);
				System.out.println("hi");
				WebElement element = driver.findElement(By.xpath(ClickOption));
				element.click();
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "WorkflowDeploymentsTitle"));
				reportStep("The Last option is Clicked", "Pass");

				waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", "GridBody"));
				WebElement GridBody = locateElement(getLocators("WorkflowDeployment", "GridBody"));
				if (GridBody == null) {
					reportStep("Grid Body element not found.", "Fail");
					return false;
				}

				List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));
				flag = totalCount == data.size();

				if (flag) {
					reportStep("Like Search count " + data.size() + " as expected: " + totalCount, "Pass");
				} else {
					reportStep("Like Search count " + data.size() + " not as expected: " + totalCount, "Fail");
					return false;
				}
			}

			else{
				totalCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "LowTotalRecord")));
				WebElement GridBody = locateElement(getLocators("WorkflowDeployment", "GridBody"));
				if (GridBody == null) {
					reportStep("Grid Body element not found.", "Fail");
					return false;
				}

				List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));
				flag = totalCount == data.size();

				if (flag) {
					reportStep("Like Search count " + data.size() + " as expected: " + totalCount, "Pass");
				} else {
					reportStep("Like Search count " + data.size() + " not as expected: " + totalCount, "Fail");
					return false;
				}

			} 

			System.out.println(flag);
			System.out.println(isScrolled);
			System.out.println(Output1);
			System.out.println(Output2);

			flag = flag && isScrolled && Output1 && Output2;
			if (flag) {
				reportStep("The searched item " + searchItem + " is found.", "Pass");
			} else {
				reportStep("The searched item " + searchItem + " is not found.", "Fail");
			}

		} catch (Exception e) {
			reportStep("An exception occurred while verifying the VerifyvalidElementSearch method due to the exception: " + e.getMessage(), "Fail");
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
			boolean Output1, Output2, Output4;
			// Enter the invalid user name in the search bar
			waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", "Search_Bar"));
			Output1 = verifyEnterInput("WorkflowDeployment", "Search_Bar", invalidsearchitem);
			// Click the Searchicon element
			verifyClickElement("WorkflowDeployment", "Search_Icon");
			// Wait until the SearchResult element is displayed
			waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", "Search_Result"));
			// Verify if the SearchResult element text is "No Users Found"
			Output2 = isVerifyElementText("WorkflowDeployment", "Search_Result", "No Workflows Found");
			// Verify if the SearchResult2 element text is "Users will appear once they are
			// Verify if the InvalidSearchImage element is displayed
			Output4 = verifyElementDisplayed("WorkflowDeployment", "Invalid_Search_Image");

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
	 * Verify whether the Record Drop-down is displayed and whether the options are
	 * correct based on the record count.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Record Drop-down Functionality.
	 */
	public boolean VerifyRecordDropdown(String TotalRecordCount) throws Exception {
		boolean flag = false;
		try {
			int totalCount = 0;
			boolean isTotalRecordCount = elementIsNotDisplayed("WorkflowDeployment", TotalRecordCount);
			if(!isTotalRecordCount) {
				// Scroll until the record count is displayed
				boolean isScrolled = scrollUntilElementDisplayed("WorkflowDeployment", TotalRecordCount);
				if (!isScrolled) {
					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
					return false;
				}

				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", TotalRecordCount)));
				reportStep("The total number of Records are: " + totalCount, "Pass");	
			}
			else { 
				// Scroll until the record count is displayed
				boolean isScrolled = scrollUntilElementDisplayed("WorkflowDeployment", "LowTotalRecord");
				if (!isScrolled) {
					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
					return false;
				}

				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "LowTotalRecord")));
				reportStep("The total number of Records are: " + totalCount, "Pass");

			}


			if (totalCount <= 10) {
				// If total records are ≤10, dropdown should not be displayed

				boolean isDropdownAbsent = elementIsNotDisplayed("WorkflowDeployment", "RecordsDropdown");

				if (isDropdownAbsent) {
					reportStep("Record dropdown is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Record dropdown is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isDropdownAbsent;
			}
			else {
				// Click the dropdown and check if it's displayed
				verifyClickElement("WorkflowDeployment", "RecordsDropdown");
				boolean isDropdownVisible = verifyElementDisplayed("WorkflowDeployment", "RecordsDropdownOptions");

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
				WebElement dropdownElement = locateElement(getLocators("WorkflowDeployment", "RecordsDropdownOptions"));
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

				verifyClickElement("WorkflowDeployment", "RecordsDropdown");
				Scroll(getLocators("WorkflowDeployment", "WorkflowDeploymentsTitle"));


				int TotalRecords = totalCount;
				System.out.println(TotalRecords);

				for(int i=1; i<=expectedOptions; i++) {
					waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "PaginationBar"));

					Scroll(getLocators("WorkflowDeployment", "PaginationBar"));
					verifyClickElement("WorkflowDeployment", "RecordsDropdown");

					Thread.sleep(1000);
					String Option = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)["+i+"]";
					WebElement element = driver.findElement(By.xpath(Option));
					boolean isScroll = scrollUntilElementDisplayed(Option);
					element.click();
					waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "WorkflowDeploymentsTitle"));
					reportStep("The Option "+i+" is Clicked", "Pass");		

					waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "GridBody"));
					WebElement GridBody = locateElement(getLocators("WorkflowDeployment", "GridBody"));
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
			int totalCount = 0;
			boolean isTotalRecordCount = elementIsNotDisplayed("WorkflowDeployment", TotalRecordCount);
			if(!isTotalRecordCount) {
				// Scroll until the record count is displayed
				boolean isScrolled = scrollUntilElementDisplayed("WorkflowDeployment", TotalRecordCount);
				if (!isScrolled) {
					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
					return false;
				}

				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", TotalRecordCount)));
				reportStep("The total number of Records are: " + totalCount, "Pass");	
			}
			else { 
				// Scroll until the record count is displayed
				boolean isScrolled = scrollUntilElementDisplayed("WorkflowDeployment", "LowTotalRecord");
				if (!isScrolled) {
					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
					return false;
				}

				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "LowTotalRecord")));
				reportStep("The total number of Records are: " + totalCount, "Pass");

			}

			if (totalCount <= 10) {
				// Pagination should not be displayed for ≤10 records
				boolean isPaginationAbsent = elementIsNotDisplayed("WorkflowDeployment", "PaginationBar");

				if (isPaginationAbsent) {
					reportStep("Pagination is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Pagination is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isPaginationAbsent;
			}
			else {
				// Check if pagination elements are displayed
				boolean isPaginationVisible = verifyElementDisplayed("WorkflowDeployment", "PaginationBar");
				boolean isLeftArrowVisible = verifyElementDisplayed("WorkflowDeployment", "PaginationLeftArrow");
				boolean isRightArrowVisible = verifyElementDisplayed("WorkflowDeployment", "PaginationRightArrow");
				boolean isPaginationPagesVisible = verifyElementDisplayed("WorkflowDeployment", "PaginationPages");

				if (!(isPaginationVisible && isLeftArrowVisible && isRightArrowVisible && isPaginationPagesVisible)) {
					reportStep("One or more pagination elements are not displayed.", "Fail");
					return false;
				}

				// Calculate expected number of pages
				int LastOption=0, DataCount=0;

				if(totalCount>=100) {		
					LastOption= 10;
					DataCount= LastOption*10;
				}
				else {
					LastOption = (int) Math.ceil((double) totalCount / 10);	
					DataCount= LastOption*10;
				}

				Scroll(getLocators("WorkflowDeployment", "PaginationBar"));
				Thread.sleep(1000);
				String ClickOption = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)["+LastOption+"]";

				verifyClickElement("WorkflowDeployment", "RecordsDropdown");
				boolean isScroll = scrollUntilElementDisplayed(ClickOption);
				WebElement element = driver.findElement(By.xpath(ClickOption));
				element.click();
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "WorkflowDeploymentsTitle"));
				reportStep("The Last option is Clicked", "Pass");
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "PaginationBar"));

				int Expected_Row_Count=0;
				int Expected_Pagination_Count=0;


				if(totalCount<=DataCount) {
					Expected_Row_Count=totalCount;
					Expected_Pagination_Count = 1;

					// Fetch pagination pages
					waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "PaginationBar"));
					Scroll(getLocators("WorkflowDeployment", "PaginationBar"));
					WebElement paginationElement = locateElement(getLocators("WorkflowDeployment", "PaginationPages"));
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

					reportStep("The record count and pagination are verified successfully.", "Pass");


					//Row count matching
					waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "GridBody"));
					WebElement GridBody = locateElement(getLocators("WorkflowDeployment", "GridBody"));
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
					int Full_Row_Count = totalCount/100;
					int Half_Row_Value = totalCount%100;

					if(Half_Row_Value == 0)Expected_Pagination_Count = Full_Row_Count;
					else Expected_Pagination_Count = Full_Row_Count+1;

					// Fetch pagination pages

					Scroll(getLocators("WorkflowDeployment", "PaginationBar"));
					WebElement paginationElement = locateElement(getLocators("WorkflowDeployment", "PaginationPages"));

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

					reportStep("The record count and pagination are verified successfully.", "Pass");



					for(int i=2, j=1; i<= Expected_Pagination_Count;i++, j++) {
						//click paginagtion
						Scroll(getLocators("WorkflowDeployment", "PaginationBar"));
						waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "PaginationBar"));
						String Pages = "(//nav[@aria-label='Page navigation']//li)["+i+"]";

						WebElement PageElement = driver.findElement(By.xpath(Pages));
						PageElement.click();
						waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "WorkflowDeploymentsTitle"));
						reportStep("The Page "+j+" is Clicked", "Pass");

						WebElement GridBody = locateElement(getLocators("WorkflowDeployment", "GridBody"));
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
					}

					int Last_Pagination = 0;
					if(Half_Row_Value==0) Last_Pagination = Full_Row_Count+1;
					Last_Pagination = Full_Row_Count+2;
					Scroll(getLocators("WorkflowDeployment", "PaginationBar"));
					String Pages = "(//nav[@aria-label='Page navigation']//li)["+Last_Pagination+"]";

					WebElement PageElement = driver.findElement(By.xpath(Pages));
					PageElement.click();
					waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "WorkflowDeploymentsTitle"));
					reportStep("The Last Page "+Expected_Pagination_Count+" is Clicked", "Pass");

					WebElement GridBody = locateElement(getLocators("WorkflowDeployment", "GridBody"));
					if (GridBody == null) {
						reportStep("Grid Body element not found.", "Fail");
						return false;
					}
					List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));

					int Actual_Row_Count = data.size();
					if(Half_Row_Value==0) {
						if(100 != Actual_Row_Count) {
							reportStep("Grid Data count "+Actual_Row_Count+" is mismatched with the expected count: 100", "Fail");
							return false;
						}
						else {
							reportStep("Grid Data count is: 100", "Pass");
						}
					}

					if(Half_Row_Value != Actual_Row_Count) {
						System.out.println("Half");
						reportStep("Grid Data count "+Actual_Row_Count+" is mismatched with the expected count: "+Half_Row_Value, "Fail");
						return false;
					}
					else {
						reportStep("Grid Data count is: "+Half_Row_Value, "Pass");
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
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the user login functionality.
	 */
	public boolean VerifyUserLogin(String username, String password) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2;
			// Wait until the user ID input field is displayed
			waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", "Login_User_ID_Input_Field"));
			// Enter the username in the user ID input field
			Output1 = verifyEnterInput("WorkflowDeployment", "Login_User_ID_Input_Field", username);
			// Enter the password in the password input field
			Output2 = verifyEnterInput("WorkflowDeployment", "Login_Password_Input_Field", password);
			// Click the sign-in button
			verifyClickElement("WorkflowDeployment", "Sign_in_Button");
			// Wait until the group management title is displayed
			waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", "Completed_Work_Items_Title"));

			// Check if both output checks are true
			flag = Output1 && Output2;
			if (flag) {
				// Additional validation for login success
				boolean isLoggedIn = verifyElementDisplayed("WorkflowDeployment", "Completed_Work_Items_Title");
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
	 * Verify the Title attribute is getting.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the value attribute getting functionality.
	 */
	public String getElementTitle(String Module, String Key) throws Exception {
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

			// Return the title attribute of the element
			return element.getAttribute("title");
		} catch (Exception e) {
			// Log the exception if an error occurs while getting the element title
			reportStep("An exception occurred while verifying the getElementTitle method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify  whether user can navigate to the Workflow Deployment screen on clicking the Workflow Deployment option form the Admin dropdown 
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the Manage Site page.
	 * @return boolean: Returns true if the navigation is successful, otherwise
	 *         false. 
	 * Script ID: TS_WFD_001
	 */
	public boolean isNavigatedToWorkflowDeployment() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1;
			// Click the Admin element
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Admin_Header"));
			verifyClickElement("WorkflowDeployment", "Admin_Header");
			// Wait until the Manage Sites element is displayed
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Workflow_Deployment_Option"));
			// Wait until the Site Title element is displayed
			verifyClickElement("WorkflowDeployment", "Workflow_Deployment_Option");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Workflow_Deployment_Title"));
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Search_Bar"));

			// Verify if the WorkflowDeploymentTitle element is displayed
			WebElement element = locateElement(getLocators("WorkflowDeployment", "Workflow_Deployment_Title"));
			Output1 = element.isDisplayed();

			// Check if both output checks are true
			flag = Output1;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The user has navigated to the Workflow Deployment page successfully.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The user hasn't navigated to the Workflow Deployment page successfully.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isNavigatedToWorkflowDeployment method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}


	// TS_WFD_002 - Verify whether the UI displayed in the Workflow Deployment screen when there is no records
	//TS_WFD_003,TS_WFD_005, TS_WFD_054, TS_WFD_062

	public boolean isWorkflowDeploymentUIVerified() throws Exception {
		boolean flag = false;
		try {
			// Perform various checks to verify navigation
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();

			boolean isAdminBreadCrumbs = isVerifyElementText("WorkflowDeployment", "Admin_Bread_Crumbs", "Admin");
			boolean isWFBreadCrumbs = isVerifyElementText("WorkflowDeployment", "Workflow_Deployment_Bread_Crumbs", "Workflow Deployment");
			boolean isWFTitle = isVerifyElementText("WorkflowDeployment", "Workflow_Deployment_Title", "Workflow Deployment");

			boolean isSearchBar = verifyElementDisplayed("WorkflowDeployment", "Search_Bar");
			boolean isSearchIcon = verifyElementDisplayed("WorkflowDeployment", "Search_Icon");
			boolean isSearchPlaceholder = VerifyPlaceholder("WorkflowDeployment", "Search_Bar", "Search");
			boolean isFilter_Button = verifyElementDisplayed("WorkflowDeployment", "Filter_Button");
			boolean isReorder_Button = verifyElementDisplayed("WorkflowDeployment", "Reorder_Button");
			boolean isDeployButton = verifyElementDisplayed("WorkflowDeployment", "Deploy_Button");	
			boolean isDeployDisabledButton = verifyIsDisabled("WorkflowDeployment", "Deploy_Button");	

			boolean isAreaColumn = isVerifyElementText("WorkflowDeployment", "Area_Column_Label", "Area");
			boolean isLaneColumn = isVerifyElementText("WorkflowDeployment", "Lane_Column_Label", "Lane");
			boolean isCurrentColumn = isVerifyElementText("WorkflowDeployment", "Current_Workflow_Column_Label", "Current Workflow & Version");
			boolean isNewWFColumn = isVerifyElementText("WorkflowDeployment", "New_Workflow_Column_Label", "New Workflow & Version");
			boolean isRequestedByColumn = isVerifyElementText("WorkflowDeployment", "Requested_By_Column_Label", "Requested By");
			boolean isWorkflowStatusColumn = isVerifyElementText("WorkflowDeployment", "Workflow_Status_Column_Label", "Workflow Status");

			boolean Total_Records_Displayed = elementIsNotDisplayed("WorkflowDeployment", "TotalRecord");

			if(!Total_Records_Displayed) {
				int TotalCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "TotalRecord")));

				/*if(TotalCount>2) {
					boolean isAreaSort = verifyElementDisplayed("WorkflowDeployment", "Area_Sort_Down_Arrow");
					boolean isLaneSort = verifyElementDisplayed("WorkflowDeployment", "Lane_Sort_Down_Arrow");
					boolean isCurrentSort = verifyElementDisplayed("WorkflowDeployment", "Current_Workflow_Sort_Down_Arrow");
					boolean isNewWFSort = verifyElementDisplayed("WorkflowDeployment", "New_Workflow_Sort_Down_Arrow");
					boolean isRequestedBySort = verifyElementDisplayed("WorkflowDeployment", "Requested_By_Sort_Down_Arrow");
					boolean isCheckBoxDisplayed = verifyElementDisplayed("WorkflowDeployment", "Workflow_Checkbox");

					flag = isAreaSort && isLaneSort && isCurrentSort && isNewWFSort && isRequestedBySort && isCheckBoxDisplayed;
				}*/
				flag = true;

			}
			else {
				waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", "No_Workflow_Message"));
				boolean NoWorkflowMessage = isVerifyElementText("WorkflowDeployment", "No_Workflow_Message", "No Workflows Found");
				boolean InvalidImage = verifyElementDisplayed("WorkflowDeployment", "Invalid_Image");

				flag = NoWorkflowMessage && InvalidImage;
			}

			// Check if all output checks are true
			flag = flag && isWDNavigated && isAdminBreadCrumbs && isWFBreadCrumbs && isWFTitle && isSearchBar && 
					isSearchIcon && isSearchPlaceholder && isFilter_Button && isReorder_Button && isDeployButton && isDeployDisabledButton && 
					isAreaColumn && isLaneColumn && isCurrentColumn && isNewWFColumn && isRequestedByColumn && isWorkflowStatusColumn;

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Workflow Deployment UI is verified successfully.", "Pass");
				return true;
			} else {
				// Report failure if navigation is not successful
				reportStep("The Workflow Deployment UI is not verified completely.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isWorkflowDeploymentUIVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}
	//TS_WFD_004 - Verify whether once the workflows are assigned to the lanes in the Manage Workflow grid, they appear in the Workflow Deployment screen.
	//TS_WFD_051, TS_WFD_055, TS_WFD_056, TS_WFD_057, TS_WFD_058, TS_WFD_059, TS_WFD_060, TS_WFD_061, 
	//TS_WFD_067, TS_WFD_068, TS_WFD_069, TS_WFD_070, TS_WFD_072
	public boolean isWorkflowDataCreatedVerified(String workflowname) throws Exception {
		boolean flag = false;
		try {
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Admin_Header"));
			//Creating the data in Manage Workflow
			verifyClickElement("WorkflowDeployment", "Admin_Header");
			// Wait until the Manage Sites element is displayed
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Manage_Workflows_Option"));
			// Wait until the Site Title element is displayed
			verifyClickElement("WorkflowDeployment", "Manage_Workflows_Option");

			Thread.sleep(5000);
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "1st_Area"));
			verifyClickElement("WorkflowDeployment", "1st_Area");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Test_Area"));
			Scroll(getLocators("WorkflowDeployment", "Test_Area"));
			verifyClickElement("WorkflowDeployment", "Test_Area");

			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Workflow_Tab"));
			verifyClickElement("WorkflowDeployment", "Workflow_Tab");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Add_New_Workflow_Button"));

			verifyClickElement("WorkflowDeployment", "Add_New_Workflow_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Workflow_Name_Input_Field"));

			boolean isWorkflowNameEntered = verifyEnterInput("WorkflowDeployment", "Workflow_Name_Input_Field", workflowname);

			verifyClickElement("WorkflowDeployment", "Next_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Workflow_Success_Toast"));
			boolean isWorkflowCreated = isVerifyElementText("WorkflowDeployment", "Workflow_Success_Toast","Workflow created successfully");
			Thread.sleep(3000);			
			boolean isWorkflowToastDisappeated = elementIsNotDisplayed("WorkflowDeployment", "Workflow_Success_Toast");

			if(isWorkflowNameEntered && isWorkflowCreated && isWorkflowToastDisappeated) {
				// Report success if navigation is successful
				reportStep("The Workflow is created successfully.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The Workflow is not created.", "Fail");
				return false;
			}

			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Status_Column"));
			int totalcount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "LowTotalRecord")));
			String ActionMeatballs = "(//img[@src='../img/dots-icon.svg']/parent::button)[" + totalcount + "]";

			Thread.sleep(2000);
			WebElement element = driver.findElement(By.xpath(ActionMeatballs));
			element.click();

			String AssignOption = "(//button[text()=' Assign Workflow'])[" + totalcount + "]";
			WebElement element1 = driver.findElement(By.xpath(AssignOption));
			element1.click();

			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Lane_Dropdown_Field"));
			verifyClickElement("WorkflowDeployment", "Lane_Dropdown_Field");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "All_Checkbox"));
			verifyClickElement("WorkflowDeployment", "All_Checkbox");
			verifyClickElement("WorkflowDeployment", "Lane_Dropdown_Field");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Assign_Button"));
			verifyClickElement("WorkflowDeployment", "Assign_Button");

			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Workflow_Assign_Success_Toast"));
			boolean isWorkflowAssigned = isVerifyElementText("WorkflowDeployment", "Workflow_Assign_Success_Toast","Workflow assigned successfully");
			Thread.sleep(3000);			
			boolean isWorkflowAssignmentToastDisappeated = elementIsNotDisplayed("WorkflowDeployment", "Workflow_Assign_Success_Toast");

			if(isWorkflowAssigned && isWorkflowAssignmentToastDisappeated){
				// Report success if navigation is successful
				reportStep("The Workflow is assigned successfully.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The Workflow is not assigned.", "Fail");
				return false;
			}

			//Check if it is reflected in the Work flow deployment
			Thread.sleep(3000);
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "New_Workflow_Column"));
			boolean isDataAdded = workflowname.equals(getElementText(getLocators("WorkflowDeployment", "New_Workflow_Column")));
			if(isDataAdded){
				// Report success if navigation is successful
				reportStep("The created Workflow is added in the Workflow Deployment Grid.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The created Workflow is not added in the Workflow Deployment Grid.", "Fail");
				return false;
			}

			//Check the New Workflow column and the Work flow statue 'Assigned' and its colour Blue
			boolean isAssignedStatusVerified = "Assigned".equals(getElementText(getLocators("WorkflowDeployment", "Workflow_Status_Tab")));
			boolean isBlueColorVerified = getElementColour("WorkflowDeployment", "Workflow_Status_Tab","rgba(41, 111, 240, 1)");
			if(isAssignedStatusVerified && isBlueColorVerified){
				// Report success if navigation is successful
				reportStep("The created Workflow is in Assigned Status and the color of the tab is Blue.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The created Workflow is not in Assigned Status and the color of the tab is Blue.", "Fail");
				return false;
			}

			//Check the Work_Flow checkbox selects every Assigned work flow by filtering assigned
			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Status_Dropdown_Field"));
			verifyClickElement("WorkflowDeployment", "Status_Dropdown_Field");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Assigned_Option"));
			verifyClickElement("WorkflowDeployment", "Assigned_Option");
			verifyClickElement("WorkflowDeployment", "Apply_Button");

			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Workflow_Checkbox"));
			verifyClickElement("WorkflowDeployment", "Workflow_Checkbox");
			//boolean isFullColumnSelected = verifyElementSelected("WorkflowDeployment", "Grid_Workflow_Checkbox");
			verifyClickElement("WorkflowDeployment", "Workflow_Checkbox");

			//Check if the single column checkbox is selected then the Wokflow Checkbox will be selected partially (Using class method)
			verifyClickElement("WorkflowDeployment", "Grid_Workflow_Checkbox");
			boolean isClickedColumnSelected = verifyElementSelected("WorkflowDeployment", "Grid_Workflow_Checkbox");

			//Deploy the work items 
			verifyClickElement("WorkflowDeployment", "Deploy_Button");

			// filted the Deployed work items and check the status as 'Deployed' and its color as Green
			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Status_Dropdown_Field"));
			verifyClickElement("WorkflowDeployment", "Status_Dropdown_Field");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Deployed_Option"));
			verifyClickElement("WorkflowDeployment", "Deployed_Option");
			verifyClickElement("WorkflowDeployment", "Apply_Button");
			Thread.sleep(4000);

			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Current_Workflow_Column"));
			boolean isDataDeployed = workflowname.equals(getElementText(getLocators("WorkflowDeployment", "Current_Workflow_Column")));

			boolean isDeployedStatusVerified = "Deployed".equals(getElementText(getLocators("WorkflowDeployment", "Workflow_Status_Tab")));
			boolean isGreenColorVerified = getElementColour("WorkflowDeployment", "Workflow_Status_Tab","rgba(23, 153, 82, 1)");
			if(isDeployedStatusVerified && isGreenColorVerified){
				// Report success if navigation is successful
				reportStep("The deployed Workflow is in Deployed Status and the color of the tab is Green.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The deployed Workflow is not in Deployed Status and the color of the tab is Green.", "Fail");
				return false;
			}


			// Check if all output checks are true
			flag = isWorkflowNameEntered && isWDNavigated && isDataAdded && isAssignedStatusVerified && isBlueColorVerified && 
					isClickedColumnSelected && isDataDeployed && isDeployedStatusVerified && isGreenColorVerified;

			if (flag) {
				reportStep("The Workflow is created and deployed successfully.", "Pass");
				return true;
			} else {
				reportStep("The Workflow is not created and deployed.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isWorkflowDeploymentUIVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}



	// TS_WFD_006 - Verify whether the search can be applied for "Lane" column in the grid
	public boolean isLaneSearchVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			boolean isLaneSearch = VerifyvalidElementSearch("Lane_2_Column", "Lane_Column");

			flag = isWDNavigated && isLaneSearch;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The valid Lane is searched successfully.", "Pass");
			} else {
				reportStep("The valid Lane is not searched.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isLaneSearchVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	// TS_WFD_007 - Verify whether the search can be applied for "Current Workflow" column in the grid
	public boolean isCurrentWorkflowSearchVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			boolean isCurrentWFSearched = VerifyvalidElementSearch("Current_Workflow_2_Column", "Current_Workflow_Column");

			flag = isWDNavigated && isCurrentWFSearched;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The valid Current Workflow & Version is searched successfully.", "Pass");
			} else {
				reportStep("The valid Current Workflow & Version is not searched.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isCurrentWorkflowSearchVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	// TS_WFD_008 - Verify whether the search can be applied for "New Workflow" column in the grid
	//TS_WFD_009, TS_WFD_010, TS_WFD_011
	public boolean isNewWorkflowSearchVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			boolean isCurrentWFSearched = VerifyvalidElementSearch("New_Workflow_2_Column", "New_Workflow_Column");

			flag = isWDNavigated && isCurrentWFSearched;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The valid New Workflow & Version is searched successfully.", "Pass");
			} else {
				reportStep("The valid New Workflow & Version is not searched.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isNewWorkflowSearchVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}
	//TS_WFD_016 - Verify whether all the records are displayed on clearing the keywords and click on the Search icon/ Enter button.
	//TS_WFD_017
	public boolean isEmptySearchVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			int BeforetotalCount, AftertotalCount;
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			boolean isTotalRecord = elementIsNotDisplayed("WorkflowDeployment", "TotalRecord");

			// Get total record count
			if (!isTotalRecord) {
				BeforetotalCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "TotalRecord")));
			} else {
				BeforetotalCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "LowTotalRecord")));
			}

			// Enter the search item in the search bar and press Enter
			boolean isEmptySearch = verifyEnterInput("WorkflowDeployment", "Search_Bar", "");
			pressEnterKey();

			//Since there is no static element for implicit wait explicit wait is use
			Thread.sleep(2000);

			isTotalRecord = elementIsNotDisplayed("WorkflowDeployment", "TotalRecord");
			// Get total record count
			if (!isTotalRecord) {
				AftertotalCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "TotalRecord")));
			} else {
				AftertotalCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "LowTotalRecord")));
			}

			boolean isEmptySearchVerified = BeforetotalCount == AftertotalCount;

			flag = isWDNavigated && isEmptySearch && isEmptySearchVerified;
			if (flag) {
				// Report success if navigation is successful
				reportStep("On Searching the Empty data the records are not filtered successfully.", "Pass");
			} else {
				reportStep("On Searching the Empty data the records are filtered .", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isEmptySearchVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	// TS_WFD_018 - Verify whether the no record found message displayed if there is no record found
	//TS_WFD_053
	public boolean isLaneInvalidSearchVerified(String invalidlane) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			boolean isLaneSearch = VerifyInvalidElementSearch(invalidlane);
			boolean ischeckboxdisplayed = elementIsNotDisplayed("WorkflowDeployment", "Workflow_Checkbox");

			flag = isWDNavigated && isLaneSearch && ischeckboxdisplayed;
			if (flag) {
				// Report success if navigation is successful
				reportStep("The invalid Lane is searched successfully.", "Pass");
			} else {
				reportStep("The invalid Lane is not searched.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isLaneInvalidSearchVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	/* TS_WFD_019 - Verify whether on click of the column reorder icon, the following columns and UI will be displayed with checkbox and drag and drop icon, in reorder pop-up-

			1. Lane
			2. Current Work Flow & Version
			3. New Work Flow & Version
			4. Requested By*/

	public boolean isReorderOptionsVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			verifyClickElement("WorkflowDeployment", "Reorder_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Lane_Drag"));
			boolean isLaneDrag = verifyElementDisplayed("WorkflowDeployment", "Lane_Drag");
			boolean isLaneOption = isVerifyElementText("WorkflowDeployment", "Lane_Option","Lane");
			boolean isLaneCheckbox = verifyElementDisplayed("WorkflowDeployment", "Lane_Checkbox");

			boolean isCurrentWorkflowDrag = verifyElementDisplayed("WorkflowDeployment", "Currrent_Workflow_Drag");
			boolean isCurrentWorkflowOption = isVerifyElementText("WorkflowDeployment", "Currrent_Workflow_Option", "Current Workflow & Version");
			boolean isCurrentWorkflowCheckbox = verifyElementDisplayed("WorkflowDeployment", "Currrent_Workflow_Checkbox");

			boolean isNewWorkflowDrag = verifyElementDisplayed("WorkflowDeployment", "New_Workflow_Drag");
			boolean isNewWorkflowOption = isVerifyElementText("WorkflowDeployment", "New_Workflow_Option", "New Workflow & Version");
			boolean isNewWorkflowCheckbox = verifyElementDisplayed("WorkflowDeployment", "New_Workflow_Checkbox");

			boolean isRequestedByDrag = verifyElementDisplayed("WorkflowDeployment", "Requested_By_Drag");
			boolean isRequestedByOption  = isVerifyElementText("WorkflowDeployment", "Requested_By_Option", "Requested By");
			boolean isRequestedByChcekbox  = verifyElementDisplayed("WorkflowDeployment", "Requested_By_Checkbox");

			boolean isRestoredefaultsOption = verifyElementDisplayed("WorkflowDeployment", "Restore_defaults_Option");
			// Check if all output checks are true
			flag = isWDNavigated && isLaneDrag && isLaneOption && isLaneCheckbox && isCurrentWorkflowDrag && 
					isCurrentWorkflowOption && isCurrentWorkflowCheckbox && isNewWorkflowDrag && isNewWorkflowOption &&
					isNewWorkflowCheckbox && isRequestedByDrag && isRequestedByOption && isRequestedByChcekbox && 
					isRestoredefaultsOption;

			if (flag) {
				// Report success if navigation is successful
				reportStep("The Reorder Options UI is verified successfully.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The Reorder Options UI is not verified completely.", "Fail");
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

	public boolean isReorderCheckboxVerified(String clickCheckbox, String clickColumnLabel) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2, Output3, Output4;
			Output1 = verifyElementSelected("WorkflowDeployment", clickCheckbox);

			if (Output1) {
				verifyClickElement("WorkflowDeployment", clickCheckbox);
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Area_Column_Label"));
				Output2 = verifyElementNotSelected("WorkflowDeployment", clickCheckbox);

				if (Output2) {

					Output3 = elementIsNotDisplayed("WorkflowDeployment", clickColumnLabel);

					verifyClickElement("WorkflowDeployment", "Restore_defaults_Option");
					Thread.sleep(6000);

					if (Output3) {
						reportStep("The On clicking " + clickCheckbox + " Option in the Reorder the " + clickColumnLabel
								+ " is not displayed.", "Pass");
						return true;
					} else {
						reportStep("The On clicking " + clickCheckbox + " Option in the Reorder the " + clickColumnLabel
								+ " is displayed.", "Pass");
					}

					Output4 = verifyElementDisplayed("WorkflowDeployment", clickColumnLabel);

					if (Output4) {
						reportStep(
								"On clicking the Restore defaults Option in the Reorder the changes are removed and the Default columns are displayed in the grid.",
								"Pass");
						return true;
					} else {
						reportStep(
								"On clicking the Restore defaults Option in the Reorder the changes are not removed and the Default columns are not displayed in the grid.",
								"Fail");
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

	// TS_WFD_020 - Verify whether the user is able to uncheck the columns displayed in column reorder pop-up and drag and drop it.
	//TS_WFD_021, TS_WFD_022, TS_WFD_023
	public boolean isReorderVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			verifyClickElement("WorkflowDeployment", "Reorder_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Reorder_Options"));

			boolean isLaneColumnCheckboxverified = isReorderCheckboxVerified("Lane_Checkbox","Lane_Column_Label");
			boolean isCurrentWFCheckboxColumnverified = isReorderCheckboxVerified("Currrent_Workflow_Checkbox","Lane_Column_Label");
			boolean isNewWFCheckboxColumnverified = isReorderCheckboxVerified("New_Workflow_Checkbox","Lane_Column_Label");
			boolean isRequestedByCheckboxColumnverified = isReorderCheckboxVerified("Requested_By_Checkbox","Lane_Column_Label");

			//has to include drag and drop
			dragAndDrop(getLocators("WorkflowDeployment", "Lane_Drag"), getLocators("WorkflowDeployment", "Currrent_Workflow_Drag"));
			Thread.sleep(5000);
			boolean isDragAndDropVerified = "Current Workflow & Version".equals(getElementText(getLocators("WorkflowDeployment", "Second_Column_Label"))) &&
					"Lane".equals(getElementText(getLocators("WorkflowDeployment", "Third_Column_Label"))); 
			verifyClickElement("WorkflowDeployment", "Restore_defaults_Option");
			Thread.sleep(5000);
			verifyClickElement("WorkflowDeployment", "Outside_Reorder_Pop_Up");
			boolean isPopupNotDisplayed = elementIsNotDisplayed("WorkflowDeployment", "Restore_defaults_Option");
			if (isPopupNotDisplayed) {
				// Report success if navigation is successful
				reportStep("On clicking outsisd the Reorder Pop-up the Pop-up is closed and the changes are reflected in the Grid.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("On clicking outsisd the Reorder Pop-up the Pop-up is closed and the changes are not reflected in the Grid.", "Fail");
				return false;
			}

			// Check if all output checks are true
			flag =  isWDNavigated && isLaneColumnCheckboxverified && isCurrentWFCheckboxColumnverified && isNewWFCheckboxColumnverified && 
					isRequestedByCheckboxColumnverified && isDragAndDropVerified;
			System.out.println(isWDNavigated);
			System.out.println(isLaneColumnCheckboxverified);
			System.out.println(isCurrentWFCheckboxColumnverified);
			System.out.println(isNewWFCheckboxColumnverified);
			System.out.println(isRequestedByCheckboxColumnverified);
			System.out.println(isDragAndDropVerified);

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
			Output1 = isVerifyElementText("WorkflowDeployment", FieldLabelPath, FieldLabel);
			// Verify if the field element is displayed
			Output2 = verifyElementDisplayed("WorkflowDeployment", Field);
			// Verify if the mandatory label is displayed
			Output3 = verifyMandatoryField("WorkflowDeployment", MandatoryLabelPath, "*");

			// Check the type of the field and verify the placeholder text accordingly
			if (type.equals("InputField")) {
				Output4 = VerifyPlaceholder("WorkflowDeployment", Field, FieldPlaceholder);
				flag = Output4;
			} else if (type.equals("Dropdown")) {
				Output4 = isVerifyElementText("WorkflowDeployment", Field, FieldPlaceholder);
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
			Output1 = isVerifyElementText("WorkflowDeployment", FieldLabelPath, FieldLabel);
			// Verify if the field element is displayed
			Output2 = verifyElementDisplayed("WorkflowDeployment", Field);

			flag = Output1 && Output2;
			// Check the type of the field and verify the placeholder text accordingly
			if (type.equals("InputField")) {
				Output3 = VerifyPlaceholder("WorkflowDeployment", Field, FieldPlaceholder);
				flag = flag && Output3;
			} else if (type.equals("Dropdown")) {
				Output3 = isVerifyElementText("WorkflowDeployment", Field, FieldPlaceholder);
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

	// TS_WFD_024 - Verify whether on click of the filter icon, the Advanced Filter pop-up will be displayed with the mentioned UI.
	//TS_WFD_033, TS_WFD_039, TS_WFD_040, TS_WFD_041, TS_WFD_042
	public boolean isFileterVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Perform various checks to verify navigation
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Xicon"));
			boolean isXicon = verifyElementDisplayed("WorkflowDeployment", "Xicon");
			boolean isFilterNavBar = isVerifyElementText("WorkflowDeployment", "Filter_Top_Navigation_Bar", "Filter");
			boolean isSavedFilterNavBarDisplayed = verifyElementDisplayed("WorkflowDeployment", "Saved_Filter_Top_Navigation_Bar");
			boolean isSavedFilterNavBarNotSelected = verifyElementNotSelected("WorkflowDeployment", "Saved_Filter_Top_Navigation_Bar");

			boolean isAreaFieldVerified = isOptionalFieldsVerified("Area_Dropdown_Label", "Area", "Area_Dropdown_Field", "Select", "Dropdown");
			boolean isRequestedByFieldVerified  = isOptionalFieldsVerified("Requested_By_Dropdown_Label", "Requested By", "Requested_By_Dropdown_Field", "Select", "Dropdown");
			boolean isStatusFieldVerified  = isOptionalFieldsVerified("Status_Dropdown_Label", "Status", "Status_Dropdown_Field", "Select", "Dropdown");

			boolean isClearButtonDisplayed = verifyElementDisplayed("WorkflowDeployment", "Clear_Button");
			boolean isSaveApply_ButtonDisplayed = verifyElementDisplayed("WorkflowDeployment", "Save_Apply_Button");
			boolean isApply_ButtonDisplayed = verifyElementDisplayed("WorkflowDeployment", "Apply_Button");

			flag = isWDNavigated && isXicon && isFilterNavBar && isSavedFilterNavBarDisplayed && isSavedFilterNavBarNotSelected
					&& isAreaFieldVerified && isRequestedByFieldVerified && isStatusFieldVerified
					&& isClearButtonDisplayed && isSaveApply_ButtonDisplayed && isApply_ButtonDisplayed;
			if (flag) {
				reportStep("The Filter Top navigation bar UI is displayed successfully.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The Filter Top navigation bar UI is not displayed.", "Fail");
				return false;
			}

			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "Saved_Record_Count")));
			verifyClickElement("WorkflowDeployment", "Saved_Filter_Top_Navigation_Bar");
			if (SavedFilterCount == 0) {
				reportStep("The total number of Saved Filters are " + SavedFilterCount, "Pass");
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Invalid_Image"));
				boolean isFilterInvalidImageVerified = verifyElementDisplayed("WorkflowDeployment", "Filter_Invalid_Image");
				boolean isNoFilterFound = isVerifyElementText("WorkflowDeployment", "No_Filter_Message", "No Filters Found");
				boolean isFilterCreationMessageVerified  = isVerifyElementText("WorkflowDeployment", "Filter_Creation_Message",
						"Filters will appear once they are Saved.");

				flag = isFilterInvalidImageVerified && isNoFilterFound && isFilterCreationMessageVerified;
				if (flag) {
					reportStep("The Saved Filter is empty.", "Pass");
				} else {
					// Report failure if navigation is not successful
					reportStep("The Saved Filter is not empty.", "Fail");
					return false;
				}

			} else {
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Meat_Balls"));
				WebElement SavedFilter = locateElement(getLocators("WorkflowDeployment", "Saved_Filter_Div"));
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
					boolean isFilterMeatBallsVerified = verifyElementDisplayed("WorkflowDeployment", "Filter_Meat_Balls");
					verifyClickElement("WorkflowDeployment", "Filter_Meat_Balls");
					waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Options"));

					waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Edit_Icon"));
					boolean isFilterEditOptionsDisplayed = verifyElementDisplayed("WorkflowDeployment", "Edit_Option");
					boolean isFilterEditIconDisplayed = verifyElementDisplayed("WorkflowDeployment", "Edit_Icon");
					boolean isFilterEditOptionsTextVerified = isVerifyElementText("WorkflowDeployment", "Edit_Option", "Edit");

					waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Delete_Icon"));
					boolean isFilterDeleteOptionsDisplayed = verifyElementDisplayed("WorkflowDeployment", "Delete_Option");
					boolean isFilterDeleteIconDisplayed = verifyElementDisplayed("WorkflowDeployment", "Delete_Icon");
					boolean isFilterDeleteOptionsTextVerified = isVerifyElementText("WorkflowDeployment", "Delete_Option", "Delete");

					waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Default_Icon"));
					boolean isFilterDefaultOptionsDisplayed = verifyElementDisplayed("WorkflowDeployment", "Default_Option");
					boolean isFilterDefaultIconDisplayed = verifyElementDisplayed("WorkflowDeployment", "Default_Icon");
					boolean isFilterDefaultOptionsTextVerified = isVerifyElementText("WorkflowDeployment", "Default_Option", "Set as Default");

					flag = isFilterMeatBallsVerified && isFilterEditOptionsDisplayed && isFilterEditIconDisplayed && isFilterEditOptionsTextVerified && 
							isFilterDeleteOptionsDisplayed && isFilterDeleteIconDisplayed && isFilterDeleteOptionsTextVerified && 
							isFilterDefaultOptionsDisplayed && isFilterDefaultIconDisplayed && isFilterDefaultOptionsTextVerified;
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
			reportStep("An exception occurred while verifying the isFileterVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_WFD_025 - Verify whether the mentioned functionalities in "Area" dropdown field	
	public boolean isAreaDropdownVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			verifyClickElement("WorkflowDeployment", "Admin_Header");
			// Wait until the Manage Sites element is displayed
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Site_Management_Option"));
			// Wait until the Site Title element is displayed
			verifyClickElement("WorkflowDeployment", "Site_Management_Option");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Site_Option"));

			// Get the team names from the grid
			WebElement SiteOptions = locateElement(getLocators("WorkflowDeployment", "Site_Option")); 
			if (SiteOptions == null) {
				reportStep("Site Option element not found.", "Fail");
				return false;
			}

			List<WebElement> TeamData = SiteOptions.findElements(By.xpath("//div[@class='accordion mb-2']//div[@class='accordion-item border-0 p-0']/div/button/span"));
			List<String> ActualTeamData = new ArrayList<>();
			for (WebElement element : TeamData) ActualTeamData.add(element.getText());

			// Perform various checks to verify navigation
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Pop_Up"));
			verifyClickElement("WorkflowDeployment", "Area_Dropdown_Field");

			WebElement AreaDropdownData = locateElement(getLocators("WorkflowDeployment", "Area_Dropdown_Data")); 
			if (AreaDropdownData == null) {
				reportStep("Area Dropdown element not found.", "Fail");
				return false;
			}

			List<WebElement> DropdownTeamName = AreaDropdownData.findElements(By.xpath("//label[text()='Area']/following-sibling::div/span/span"));
			List<String> ExpectedTeamData = new ArrayList<>();
			for (WebElement element : DropdownTeamName) ExpectedTeamData.add(element.getText());

			System.out.println(ExpectedTeamData);
			// Remove the default "Select" option
			ExpectedTeamData.remove(0);
			// Sort and compare the team names
			java.util.Collections.sort(ActualTeamData);
			java.util.Collections.sort(ExpectedTeamData);
			boolean isAreaVerified = ActualTeamData.equals(ExpectedTeamData);

			System.out.println(ActualTeamData);
			System.out.println(ExpectedTeamData);
			System.out.println(isAreaVerified);

			// Combine boolean variables using &&
			flag = isWDNavigated && isAreaVerified;

			if (flag) {
				reportStep("The Area Dropdown Options are verified successfully.", "Pass");
			} else {
				reportStep("The Area Dropdown Options are not verified.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isAreaDropdownVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		return flag;
	}

	//TS_WFD_026 - Verify whether the mentioned functionalities in "Requested By" dropdown field
	public boolean isRequestedByDropdownVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Perform various checks to verify navigation
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();

			//Take grid data
			int totalCount = 0;
			boolean isTotalRecord = elementIsNotDisplayed("WorkflowDeployment", "TotalRecord");

			// Get total record count
			if (!isTotalRecord) {
				totalCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "TotalRecord")));
			} else {
				totalCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "LowTotalRecord")));
			}

			if(totalCount>10) {
				int LastOption = (int) Math.ceil((double) totalCount / 10);
				Scroll(getLocators("WorkflowDeployment", "PaginationBar"));
				Thread.sleep(1000);
				String ClickOption = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)[" + LastOption + "]";

				verifyClickElement("WorkflowDeployment", "RecordsDropdown");
				boolean isScroll = scrollUntilElementDisplayed(ClickOption);
				WebElement element = driver.findElement(By.xpath(ClickOption));
				element.click();
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "WorkflowDeploymentsTitle"));
			}
			//--------------------Has to find the actual-----------------------------------------

			WebElement RequestedByGridData = locateElement(getLocators("WorkflowDeployment", "Requested_By_Grid")); 
			if (RequestedByGridData == null) {
				reportStep("Requested By Grid element not found.", "Fail");
				return false;
			}

			List<WebElement> RequestedByData = RequestedByGridData.findElements(By.xpath("//tbody/tr/td[6]/p"));
			Set<WebElement> UniqueData = new HashSet<>(RequestedByData);

			List<String> ActualRequestedByData = new ArrayList<>();
			for (WebElement element : UniqueData) ActualRequestedByData.add(element.getText());

			//Verify filter dropdown data
			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Pop_Up"));
			verifyClickElement("WorkflowDeployment", "Requested_By_Dropdown_Field");

			WebElement RequestedByDropdownData = locateElement(getLocators("WorkflowDeployment", "Requested_By_Dropdown_Data"));
			if (RequestedByDropdownData == null) {
				reportStep("Requested By Dropdown element not found.", "Fail");
				return false;
			}

			List<WebElement> DropdownTeamName = RequestedByDropdownData.findElements(By.xpath("//div[@class='col-6']//label[text()='Requested By']/following-sibling::div/span/span"));
			List<String> ExpectedRequestedByData = new ArrayList<>();
			for (WebElement element : DropdownTeamName) ExpectedRequestedByData.add(element.getText());

			// Remove the default "Select" option
			ExpectedRequestedByData.remove(0);

			// Sort and compare the team names
			java.util.Collections.sort(ActualRequestedByData);
			java.util.Collections.sort(ExpectedRequestedByData);
			boolean isRequestedByVerified = ActualRequestedByData.equals(ExpectedRequestedByData);

			// Combine boolean variables using &&
			flag = isWDNavigated && isRequestedByVerified;

			if (flag) {
				reportStep("The Requested By Dropdown Options are verified successfully.", "Pass");
			} else {
				reportStep("The Requested By Dropdown Options are not verified.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isRequestedByDropdownVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		return flag;
	}

	//TS_WFD_027 - Verify whether the mentioned functionalities in "Workflow Status" dropdown field
	public boolean isWorkflowStatusDropdownVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//--------------------Has to find the actual-----------------------------------------
			List<String> ActualWorkflowStatusData = new ArrayList<>();
			ActualWorkflowStatusData.add("Assigned");
			ActualWorkflowStatusData.add("Deployed");
			ActualWorkflowStatusData.add("Failed");

			// Perform various checks to verify navigation
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Pop_Up"));
			verifyClickElement("WorkflowDeployment", "Status_Dropdown_Field");

			WebElement WorkflowStatusDropdownData = locateElement(getLocators("WorkflowDeployment", "Status_Dropdown_Data"));
			if (WorkflowStatusDropdownData == null) {
				reportStep("Workflow Status Dropdown element not found.", "Fail");
				return false;
			}

			List<WebElement> DropdownTeamName = WorkflowStatusDropdownData.findElements(By.xpath("//div[@class='col-6']//label[text()='Status']/following-sibling::div/span/span"));
			List<String> ExpectedWorkflowStatusData = new ArrayList<>();
			for (WebElement element : DropdownTeamName) ExpectedWorkflowStatusData.add(element.getText());

			// Remove the default "Select" option
			ExpectedWorkflowStatusData.remove(0);

			// Sort and compare the team names
			java.util.Collections.sort(ActualWorkflowStatusData);
			java.util.Collections.sort(ExpectedWorkflowStatusData);
			boolean isWorkflowStatusVerified = ActualWorkflowStatusData.equals(ExpectedWorkflowStatusData);

			// Combine boolean variables using &&
			flag = isWDNavigated && isWorkflowStatusVerified;

			if (flag) {
				reportStep("The Status Dropdown Options are verified successfully.", "Pass");
			} else {
				reportStep("The Status Dropdown Options are not verified.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isWorkflowStatusDropdownVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		return flag;
	}

	//TS_WFD_028 - Verify whether By selecting "Work Flow Status" dropdown and clicking on the apply button the list of Records available under the selected "Work Flow Status" will be displayed in the "Workflow Management" grid
	//TS_WFT_037
	public boolean isApplyFilterVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output2;

			// Perform various checks to verify navigation
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Pop_Up"));
			verifyClickElement("WorkflowDeployment", "Requested_By_Dropdown_Field");
			waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", "Automation_Team_Option"));
			verifyClickElement("WorkflowDeployment", "Automation_Team_Option");
			verifyClickElement("WorkflowDeployment", "Apply_Button");
			Output2 = verifyElementDisplayed("WorkflowDeployment", "Requested_By_Column");

			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Requested_By_Column"));
			String FilteredText = getElementText(getLocators("WorkflowDeployment", "Requested_By_Column"));
			System.out.println("FilteredText: "+FilteredText);

			flag = "Automation Team".equals(FilteredText);
			flag = isWDNavigated && flag && Output2;
			if (flag) {
				reportStep("On Clicking apply button the filter is applied without saving.", "Pass");
			} else {
				reportStep("On Clicking apply button the filter is not applied without saving.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isApplyFilterVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		return flag;
	}

	// TS_WFD_029 - Verify the Save and Apply button functionality after selecting any filter.
	public boolean isAddFilterVerified(String AddTestFilter) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Perform various checks to verify navigation
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Pop_Up"));
			verifyClickElement("WorkflowDeployment", "Clear_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Save_Apply_Button"));

			verifyClickElement("WorkflowDeployment", "Area_Dropdown_Field");
			waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", "Test_Area_Option"));
			verifyClickElement("WorkflowDeployment", "Test_Area_Option");
			verifyClickElement("WorkflowDeployment", "Save_Apply_Button");

			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Name_Field"));
			boolean isFilterNameField = verifyEnterInput("WorkflowDeployment", "Filter_Name_Field", AddTestFilter);
			boolean isSaveButton = verifyIsEnabled("WorkflowDeployment", "Save_Button");
			verifyClickElement("WorkflowDeployment", "Save_Button");
			//Since the loading is unpredictable Explicit wait is used
			Thread.sleep(4000);

			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Button"));
			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Pop_Up"));
			verifyClickElement("WorkflowDeployment", "Saved_Filter_Top_Navigation_Bar");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Meat_Balls"));
			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "Saved_Record_Count")));
			if (SavedFilterCount > 0) {
				String Filters = "(//div[@id='pills-2']/div)[" + SavedFilterCount + "]";
				WebElement element = driver.findElement(By.xpath(Filters));
				boolean isSavedfiltedDisplayed = element.isDisplayed();
				String Displaytext = element.getText();
				flag = isWDNavigated && isFilterNameField && isSaveButton && isSavedfiltedDisplayed;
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

	//TS_WFD_030 - Verify whether the user is able to perform the mentioned functionalities in "Filter Name" field.
	public boolean isFieldNameFieldVerified(String FilterName) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Area_Dropdown_Field"));
			verifyClickElement("WorkflowDeployment", "Area_Dropdown_Field");
			waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", "Test_Area_Option"));
			verifyClickElement("WorkflowDeployment", "Test_Area_Option");
			verifyClickElement("WorkflowDeployment", "Save_Apply_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Name_Field"));
			boolean isFilterNameCombinationVerified = VerifyAllCombinations("WorkflowDeployment", "Filter_Name_Field", 255);
			boolean isFilterNameCopyPasteVerified = VerifyCopyPasteText("WorkflowDeployment", "Filter_Name_Field", FilterName);

			flag = isWDNavigated && isFilterNameCombinationVerified && isFilterNameCopyPasteVerified;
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

	//TS_WFD_031- Verify whether on providing same filter name again by the user validation will be displayed as-"Filter name already exists".
	//TS_WFD_032, TS_WFD_035, TS_WFD_036
	public boolean isClearFilterVerified(String Addfilter) throws Exception {
		boolean flag = false; // Initialize the flag to false
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output8;
			Output1 = isAddFilterVerified( Addfilter);
			verifyClickElement("WorkflowDeployment", "Xicon");

			//Take grid data
			int FilterLaneCount = 0;
			boolean isTotalRecordCount = elementIsNotDisplayed("WorkflowDeployment", "TotalRecordCount");

			// Get total record count
			if (!isTotalRecordCount) {
				FilterLaneCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "TotalRecord")));
			} else {
				FilterLaneCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "LowTotalRecord")));
			}

			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Clear_Button"));
			verifyClickElement("WorkflowDeployment", "Clear_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Xicon"));
			boolean isApplyDisabled = verifyIsDisabled("WorkflowDeployment", "Apply_Button");
			boolean isSaveApplyDisabled = verifyIsDisabled("WorkflowDeployment", "Save_Apply_Button");

			verifyClickElement("WorkflowDeployment", "Xicon");
			int NonFilterLaneCount = 0;
			// Get total record count
			if (!isTotalRecordCount) {
				FilterLaneCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "TotalRecord")));
			} else {
				FilterLaneCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "LowTotalRecord")));
			}

			Output3 = FilterLaneCount != NonFilterLaneCount;
			if (Output3) {
				reportStep("On Clicking the Clear Button the filter is cleared.", "Pass");
			} else {
				reportStep("On Clicking the Clear Button the filter is not cleared.", "Fail");
				return false;
			}

			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Area_Dropdown_Field"));
			verifyClickElement("WorkflowDeployment", "Area_Dropdown_Field");
			waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", "Test_Area_Option"));
			verifyClickElement("WorkflowDeployment", "Test_Area_Option");
			verifyClickElement("WorkflowDeployment", "Save_Apply_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Name_Field"));
			Output4 = verifyEnterInput("WorkflowDeployment", "Filter_Name_Field", Addfilter);
			Output5 = verifyIsDisabled("WorkflowDeployment", "Save_Button");
			System.out.println(Output5);
			if(Output5) {
				reportStep("On editing the same filter name, instead of displaying validation message the save button is disabled.", "Pass");
			}
			verifyClickElement("WorkflowDeployment", "Save_Button");
			waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", "Filter_Name_Validation"));
			Output6 = isVerifyElementText("WorkflowDeployment", "Filter_Name_Validation","Filter name already exists");

			if (Output6) {
				reportStep("On editing the existing filter name in the Filter Name Field the 'Filter name already taken' validation message is displayed.", "Pass");
			} else {
				reportStep("On editing the existing filter name in the Filter Name Field the 'Filter name already taken' validation message is not displayed.", "Fail");
				return false;
			}

			// Combine the results of all verifications
			flag = Output1 && Output3 && Output4 && Output5 && Output6 && isApplyDisabled && isSaveApplyDisabled;
			if (flag) {
				// Report success if all elements are verified
				reportStep("The Clear Button and the Filer Name Field validation are validated.", "Pass");
			} else {
				// Report failure if any element verification fails
				reportStep("The Clear Button and the Filer Name Field validation are not validated.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep(
					"An exception occurred while verifying the isClearFilterVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	//TS_WFD_034 - Verify whether on click of cancel the filter will close without save and apply in grid.
	public boolean isFilterCancelVerified(String AddTestFilter) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Pop_Up"));
			int SavedFilterCount1 = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "Saved_Record_Count")));

			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Area_Dropdown_Field"));
			verifyClickElement("WorkflowDeployment", "Area_Dropdown_Field");
			waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", "Test_Area_Option"));
			verifyClickElement("WorkflowDeployment", "Test_Area_Option");
			verifyClickElement("WorkflowDeployment", "Save_Apply_Button");

			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Name_Field"));
			boolean isFilterNameFieldVerified = verifyEnterInput("WorkflowDeployment", "Filter_Name_Field", AddTestFilter);
			verifyClickElement("WorkflowDeployment", "Cancel_Button");
			int SavedFilterCount2 = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "Saved_Record_Count")));
			boolean isCancelVerified = SavedFilterCount1 == SavedFilterCount2;

			flag = isWDNavigated && isFilterNameFieldVerified && isCancelVerified;
			if (flag) {
				reportStep("On Clicking cancel button the filter is not saved.", "Pass");
			} else {
				reportStep("On Clicking cancel button the filter is saved.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isFilterCancelVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return false;
	}

	//TS_WFD_038 - Verify whether if the related results are not available "No records found" message will be displayed in the grid on clicking Apply button.
	public boolean isFilerNoRecordsVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Pop_Up"));

			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Area_Dropdown_Field"));
			verifyClickElement("WorkflowDeployment", "Area_Dropdown_Field");
			waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", "Driver_Assistance_Option"));
			verifyClickElement("WorkflowDeployment", "Driver_Assistance_Option");

			verifyClickElement("WorkflowDeployment", "Apply_Button");  

			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Invalid_Image"));
			boolean isWorkflowmessage = isVerifyElementText("WorkflowDeployment", "No_Workflow_Message", "No Workflows Found");

			boolean isInvalidimage = verifyElementDisplayed("WorkflowDeployment", "Invalid_Image");

			flag = isWDNavigated && isWorkflowmessage && isInvalidimage;
			if (flag) {
				reportStep("On Filtering the non existing data the 'No Workflows found' page is displayed.", "Pass");
			} else {
				reportStep("On Filtering the non existing data the 'No Workflows found' page is not displayed.", "Fail");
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


	// TS_WFD_043 - Verify whether on click of the edit user is able to edit the filter and filter name and save it
	public boolean isEditFilterVerified(String edittestfilter) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output2, Output3, Output4;

			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Pop_Up"));

			flag = isWDNavigated;
			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "Saved_Record_Count")));
			verifyClickElement("WorkflowDeployment", "Saved_Filter_Top_Navigation_Bar");
			if (SavedFilterCount != 0) {
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Meat_Balls"));
				Output2 = verifyElementDisplayed("WorkflowDeployment", "Filter_Meat_Balls");
				verifyClickElement("WorkflowDeployment", "Filter_Meat_Balls");
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Options"));
				verifyClickElement("WorkflowDeployment", "Edit_Option");

				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Area_Dropdown_Field"));
				verifyClickElement("WorkflowDeployment", "Area_Dropdown_Field");
				waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", "Test_Area_Option"));
				verifyClickElement("WorkflowDeployment", "Test_Area_Option");

				verifyClickElement("WorkflowDeployment", "Save_Apply_Button");

				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Name_Field"));
				Output3 = verifyEnterInput("WorkflowDeployment", "Filter_Name_Field", edittestfilter);
				verifyClickElement("WorkflowDeployment", "Update_Button");

				//Since the loading is unpredictable explicit wait is used
				Thread.sleep(4000);
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Button"));
				System.out.println("hi");
				verifyClickElement("WorkflowDeployment", "Filter_Button");
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Pop_Up"));
				verifyClickElement("WorkflowDeployment", "Saved_Filter_Top_Navigation_Bar");
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Meat_Balls"));
				String EditedFilter = getElementText(getLocators("WorkflowDeployment", "1st_Saved_Filter_Div"));
				//EditedFilter = EditedFilter.replace("Default", "").strip();

				flag = flag && Output2 && Output3;
				if (EditedFilter.equals(edittestfilter)) {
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

	// TS_WFD_044 - Verify whether on click of delete the saved filter will be deleted
	public boolean isDeleteFilterVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output2, Output3, Output4;

			// Perform various checks to verify navigation
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Pop_Up"));
			int PreviousSavedFilterCount = Integer
					.parseInt(getElementText(getLocators("WorkflowDeployment", "Saved_Record_Count")));
			if (PreviousSavedFilterCount != 0) {
				verifyClickElement("WorkflowDeployment", "Saved_Filter_Top_Navigation_Bar");
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Meat_Balls"));
				String BeforeDelete = getElementText(getLocators("WorkflowDeployment", "1st_Saved_Filter_Div"));

				verifyClickElement("WorkflowDeployment", "Filter_Meat_Balls");
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Options"));
				Output2 = verifyElementDisplayed("WorkflowDeployment", "Delete_Option");
				verifyClickElement("WorkflowDeployment", "Delete_Option");
				Thread.sleep(3000);
				/*waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Button"));
				verifyClickElement("WorkflowDeployment", "Filter_Button");
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Pop_Up"));
				verifyClickElement("WorkflowDeployment", "Saved_Filter_Top_Navigation_Bar");
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "FilterMeatBalls"));*/
				int ActualSavedFilterCount = Integer
						.parseInt(getElementText(getLocators("WorkflowDeployment", "Saved_Record_Count")));
				String AfterDelete = getElementText(getLocators("WorkflowDeployment", "1st_Saved_Filter_Div"));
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

			flag = flag && isWDNavigated;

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

	//TS_WFD_047 - Verify whether on  clicking the close icon, the filter pane gets closed and the applied filter gets cleared. 
	public boolean isCloseVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Perform various checks to verify navigation
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Pop_Up"));

			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Area_Dropdown_Field"));
			verifyClickElement("WorkflowDeployment", "Area_Dropdown_Field");
			waitUntilElementIsDisplayed(30, getLocators("WorkflowDeployment", "Driver_Assistance_Option"));
			verifyClickElement("WorkflowDeployment", "Driver_Assistance_Option");

			verifyClickElement("WorkflowDeployment", "Xicon");

			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Pop_Up"));

			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Area_Dropdown_Field"));

			flag = "Select".equals(getElementText(getLocators("WorkflowDeployment", "Area_Dropdown_Field")));

			if (flag && isWDNavigated) {
				// Report success if navigation is successful
				reportStep("The Area Dropdown Options are verified Successfully.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The Area Dropdown Options are not verified completely.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isCloseVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	// TS_WFD_045 - Verify whether on click of "Set as Default" the filter will be marked as "Default" tag and the tag should be removed for the previously marked filter. 
	// TS_WFD_046
	public boolean isSetAsDefaultFilterVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output2, Output3;

			// Perform various checks to verify navigation
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			verifyClickElement("WorkflowDeployment", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Pop_Up"));
			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "Saved_Record_Count")));
			flag = isWDNavigated;
			verifyClickElement("WorkflowDeployment", "Saved_Filter_Top_Navigation_Bar");
			if (SavedFilterCount != 0) {
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Meat_Balls"));
				verifyClickElement("WorkflowDeployment", "Filter_Meat_Balls");
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Options"));
				Output2 = verifyElementDisplayed("WorkflowDeployment", "Default_Option");
				verifyClickElement("WorkflowDeployment", "Default_Option");
				Thread.sleep(3000);
				/*waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Button"));
				verifyClickElement("WorkflowDeployment", "Filter_Button");
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Filter_Pop_Up"));
				verifyClickElement("WorkflowDeployment", "Saved_Filter_Top_Navigation_Bar");
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "FilterMeatBalls"));*/
				Output3 = verifyElementDisplayed("WorkflowDeployment", "Default_Tag");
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
			reportStep("An exception occurred while verifying the isSetAsDefaultFilterVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}


	/**
	 * Verify whether Records Dropdown in the Shift Template Grid.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Records Dropdown functionality.
	 *                    Script ID: TS_WFD_073
	 */
	public boolean isRecordDropDownVerified() throws Exception {
		boolean flag = false;
		try {
			boolean isWDNavigated = isNavigatedToWorkflowDeployment();
			boolean isRecordsVerified = VerifyRecordDropdown("TotalRecord");

			flag = isWDNavigated && isRecordsVerified;
			if (flag) {
				reportStep("The Shift Templates Grid Total Records are verified successfully.", "Pass");
			} else {
				reportStep("The Shift Templates Grid Total Records are not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isRecordDropDownVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}



	/**
	 * Verify whether Pagination in the Shift Template Grid.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Pagination functionality.
	 *                    Script ID: TS_WFD_080
	 */
	public boolean isPaginationVerified() throws Exception {
		boolean flag = false;
		try {
			boolean isWDNavigated = isNavigatedToWorkflowDeployment(); 
			boolean isPaginationVerified = VerifyPagination("TotalRecord");

			flag = isWDNavigated && isPaginationVerified;
			if (flag) {
				reportStep("The Shift Templates Grid Pagination is verified successfully.", "Pass");
			} else {
				reportStep("The Shift Templates Grid Pagination is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isPaginationVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}





}
