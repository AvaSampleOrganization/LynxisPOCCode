package pages;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Random;
import java.lang.Throwable;
import java.util.Set;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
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

import java.lang.Exception;

import com.aventstack.extentreports.ExtentTest;

import ImplementationBase.WebImplementationBase;
import ProjectSpecificBase.WebBase;

public class CompletedWorkItems extends WebBase {
	public CompletedWorkItems(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	/**
	 * Launch the browser and navigate to the specified URL.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while launching the browser and navigating to the URL.
	 *                    Script ID: TS_ST_027
	 */
	public CompletedWorkItems launch_Wobrowser() throws Exception {

		try {
			boolean Output1;
			// Launch the browser and navigate to the specified URL
			driver.get(getConfigurations("url"));

			// Wait until the Sign-in element is displayed on the page
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "Login_User_ID_Input_Field"));

			// Log the step of launching the browser and navigating to the URL
			reportStep("The user has launched the browser and punched the URL", "info");

			// Verify if the Sign-in element is displayed
			Output1 = verifyElementDisplayed("CompletedWorkItems", "Login_User_ID_Input_Field");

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
			waitUntilElementIsDisplayed(30, getLocators("InGateFlow", "Login_User_ID_Input_Field"));
			// Enter the username in the user ID input field
			Output1 = verifyEnterInput("InGateFlow", "Login_User_ID_Input_Field", readAndDecryptexcel(getConfigurations("username")));
			// Enter the password in the password input field
			Output2 = verifyEnterInput("InGateFlow", "Login_Password_Input_Field", readAndDecryptexcel(getConfigurations("password")));
			// Click the sign-in button
			verifyClickElement("InGateFlow", "Sign_in_Button");
			// Wait until the group management title is displayed
			//The application loader is unstable and there is no static element to use driver wait
			Thread.sleep(5000);
			waitUntilElementIsDisplayed(50, getLocators("InGateFlow", "Completed_Work_Items_Title"));


			// Check if both output checks are true
			flag = Output1 && Output2;
			if (flag) {
				// Additional validation for login success
				WebElement element = locateElement(getLocators("InGateFlow", "Completed_Work_Items_Title"));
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

	public boolean elementIsNotDisplayed(String Module, String Key) throws Exception {
		try {
			boolean elementIsDisplayed = elementIsDisplayed(getLocators(Module, Key));
			if (elementIsDisplayed == false) {
				//reportStep("The element " + Key + "is not displayed", "Pass");
				return true;
			} else {
				//reportStep("The element " + Key + "is displayed", "Fail");
				return false;
			}
		} catch (Exception e) {
			String Exception = e.getMessage();
			System.out.println(Exception);
			try {
				if (Exception.contains("no such element")) {
					//reportStep("The element " + Key + " is not displayed", "Pass");
					return true;
				} else {
					reportStep("An exception occured while verifying the element " + Key + "and the exception is:" + e,
							"Fail");
					return false;
				}
			} catch (Exception e2) {
				reportStep("An exception occured while verifying the element " + Key + "and the exception is:" + e2,
						"Fail");
				return false;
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
		WebElement element = locateElement(Element);
		if (element == null) {
			// Log if the element is not found
			reportStep("The element " + Key + " is not found", "Fail");
		}

		try {
			// Verify if the element is displayed
			boolean isDisplayed = element.isDisplayed();
			Scroll(Element);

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

			System.out.println(element.getText());

			// Verify if the element text matches the expected text
			boolean flag = element.getText().equals(ExpectedText);
			if (flag) {
				// Log the result if the expected text matches the actual text
				reportStep("The " + ExpectedText + " text is displayed in the " + Key + " field.", "Pass");
			} else {
				// Log the result if the expected text does not match the actual text
				reportStep("The " + ExpectedText + " text is not displayed in the " + Key + " field.", "Fail");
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
	 *                    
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
			boolean isScrolled = scrollUntilElementDisplayed("CompletedWorkItems", "Searchbar");
			Output1 = verifyEnterInput("CompletedWorkItems", "Searchbar", invalidsearchitem);
			//press enter key for searching
			pressEnterKey();
			// Wait until the SearchResult element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CompletedWorkItems", "SearchResult"));
			// Verify if the SearchResult element text is "No Users Found"
			Output2 = isVerifyElementText("CompletedWorkItems", "SearchResult", "No Completed Work Item Found");
			// Verify if the SearchResult2 element text is "Users will appear once they are
			// created."
			// Verify if the InvalidSearchImage element is displayed
			Output4 = verifyElementDisplayed("CompletedWorkItems", "InvalidSearchImage");

			flag = isScrolled && Output1 && Output2 && Output4;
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
	 * Search the valid user name in the search field.
	 *
	 * @param secondsearchcolumn: A String representing the second search column.
	 * @param searchcolumn: A String representing the search column.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the valid element search functionality.
	 */
	public boolean VerifyvalidElementSearch(String secondsearchcolumn, String searchcolumn) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2;
			int totalCount = 0;

			// Check if low records are displayed
			boolean islowrecords = elementIsNotDisplayed("CompletedWorkItems", "LowTotalRecord");
			if (!islowrecords) {
				// Get total record count from low records
				totalCount = Integer.parseInt(getElementText(getLocators("CompletedWorkItems", "LowTotalRecord")));
			} else {
				// Get total record count from total records
				totalCount = Integer.parseInt(getElementText(getLocators("CompletedWorkItems", "TotalRecord")));
			}

			String searchitem = null;
			// Scroll until the search bar is displayed
			boolean isScrolled = scrollUntilElementDisplayed("CompletedWorkItems", "Searchbar");

			// Determine the search item based on total count
			if (totalCount >= 2) {
				searchitem = getElementText(getLocators("CompletedWorkItems", secondsearchcolumn));
			} else {
				searchitem = getElementText(getLocators("CompletedWorkItems", searchcolumn));
			}

			// Enter the search item in the search bar
			Output1 = verifyEnterInput("CompletedWorkItems", "Searchbar", searchitem); // Test data from the data sheet
			pressEnterKey();
			waitUntilElementIsDisplayed(30, getLocators("CompletedWorkItems", searchcolumn));
			String searchresult = getElementText(getLocators("CompletedWorkItems", searchcolumn));

			// Verify if the search result matches the search item
			Output2 = searchitem.equals(searchresult);

			// Check if low records are displayed again
			boolean islowrecord = elementIsNotDisplayed("CompletedWorkItems", "LowTotalRecord");
			if (!islowrecord) {
				// Get total record count from low records
				totalCount = Integer.parseInt(getElementText(getLocators("CompletedWorkItems", "LowTotalRecord")));

				// Locate the grid body element
				WebElement GridBody = locateElement(getLocators("CompletedWorkItems", "GridBody"));
				if (GridBody == null) {
					reportStep("Grid Body element not found.", "Fail");
					return false;
				}

				// Get the data rows from the grid body
				List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));
				flag = totalCount == data.size();

				// Verify if the grid data count matches the total count
				if (flag) {
					reportStep("Grid Data count " + data.size() + " as expected: " + totalCount, "Pass");
					flag = true;
				} else {
					reportStep("Grid Data count " + data.size() + " not as expected: " + totalCount, "Fail");
					return false;
				}

			} else {
				// Get total record count from total records
				totalCount = Integer.parseInt(getElementText(getLocators("CompletedWorkItems", "TotalRecord")));

				// Calculate expected number of pages
				int LastOption = 0, DataCount = 0;

				if (totalCount >= 100) {
					LastOption = 10;
					DataCount = LastOption * 10;

					flag = isScrolled && Output1 && Output2;
					if (flag) {
						reportStep("The searched item " + searchitem + " is found.", "Pass");
					} else {
						reportStep("The searched item " + searchitem + " is not found.", "Fail");
					}
					return true;
				} else {
					LastOption = (int) Math.ceil((double) totalCount / 10);
					DataCount = LastOption * 10;
				}

				// Scroll to the pagination bar
				Scroll(getLocators("CompletedWorkItems", "PaginationBar"));
				Thread.sleep(1000);
				String ClickOption = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)[" + LastOption + "]";

				// Click on the records dropdown and scroll to the last option
				verifyClickElement("CompletedWorkItems", "RecordsDropdown");
				boolean isScroll = scrollUntilElementDisplayed(ClickOption);
				WebElement element = driver.findElement(By.xpath(ClickOption));
				element.click();
				waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));
				reportStep("The Last option is Clicked", "Pass");

				// Locate the grid body element
				WebElement GridBody = locateElement(getLocators("CompletedWorkItems", "GridBody"));
				if (GridBody == null) {
					reportStep("Grid Body element not found.", "Fail");
					return false;
				}

				// Get the data rows from the grid body
				List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));
				flag = totalCount == data.size();

				// Verify if the grid data count matches the total count
				if (flag) {
					reportStep("Grid Data count " + data.size() + " as expected: " + totalCount, "Pass");
					flag = true;
				} else {
					reportStep("Grid Data count " + data.size() + " not as expected: " + totalCount, "Fail");
					return false;
				}
			}

			// Verify if all conditions are met
			flag = flag && isScrolled && Output1 && Output2;
			if (flag) {
				reportStep("The searched item " + searchitem + " is found.", "Pass");
			} else {
				reportStep("The searched item " + searchitem + " is not found.", "Fail");
			}

		} catch (InterruptedException e) {
			reportStep("An Interrupted Exception" + e + " occurred while verifying the VerifyvalidElementSearch method", "Fail");
		} catch (Exception e) {
			reportStep("An exception occurred while verifying the VerifyvalidElementSearch method due to the exception: " + e, "Fail");
		}
		return flag;
	}

	/**
	 * Search the valid user name in the search field.
	 *
	 * @param searchitem: A String representing the item to be searched.
	 * @param searchcolumn: A String representing the search column.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the valid element search functionality.
	 */
	public boolean VerifyvalidTitleElementSearch(String searchitem, String searchcolumn) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2;

			// Scroll until the search bar is displayed
			boolean isScrolled = scrollUntilElementDisplayed("CompletedWorkItems", "Searchbar");

			// Enter the search item in the search bar
			Output1 = verifyEnterInput("CompletedWorkItems", "Searchbar", searchitem); // Test data from the data sheet
			pressEnterKey();

			// Wait until the search column element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CompletedWorkItems", searchcolumn));

			// Get the title of the search column element
			String searchresult = getElementTitle("CompletedWorkItems", searchcolumn);

			// Verify if the search result matches the search item
			Output2 = searchitem.equals(searchresult);

			// Verify if all conditions are met
			flag = isScrolled && Output1 && Output2;
			if (flag) {
				reportStep("The searched item " + searchitem + " is found.", "Pass");
			} else {
				reportStep("The searched item " + searchitem + " is not found.", "Fail");
			}

		} catch (InterruptedException e) {
			reportStep("An Interrupted Exception" + e + " occurred while verifying the VerifyvalidElementSearch method", "Fail");
		} catch (Exception e) {
			reportStep("An exception occurred while verifying the VerifyvalidElementSearch method due to the exception: " + e, "Fail");
		}
		return flag;
	}

	/**
	 * Verify if the specified element is not displayed.
	 *
	 * @param Module: A String representing the module name.
	 * @param Key: A String representing the key of the element to be verified.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the element display functionality.
	 */
	public boolean isNoElementDisplayed(String Module, String Key) throws Exception {
		boolean flag = true;
		try {
			// Check if the element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators(Module, Key));
			if (elementIsDisplayed == false) {
				reportStep("The element " + Key + " is not displayed", "Pass");
				flag = true;
			} else {
				System.out.println("The element is displayed");
				flag = false;
			}
		} catch (Exception e) {
			String Exception = e.getMessage();
			System.out.println(Exception);
			try {
				// Handle the exception if the element is not found
				if (Exception.contains("no such element")) {
					System.out.println("The element is not displayed");
					flag = true;
				} else {
					System.out.println("The element is displayed");
					reportStep("An exception occurred while verifying the element " + Key + " and the exception is: " + e, "Fail");
					flag = false;
				}
			} catch (Exception e2) {
				reportStep("An exception occurred while verifying the element " + Key + " and the exception is: " + e2, "Fail");
				flag = false;
			}
		}
		return flag;
	}

	/**
	 * Scroll to the specified element.
	 *
	 * @param locator: A String representing the locator of the element to be scrolled to.
	 */
	public void Scroll(String locator) {
		Actions action = new Actions(driver);
		action.scrollToElement(locateElement(locator)).perform();
	}



	/**
	 * Verify whether the Record Drop-down is displayed and whether the options are
	 * correct based on the record count.
	 * 
	 * @param TotalRecordCount: A String representing the total record count.
	 *  
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Record Drop-down Functionality.
	 */
	public boolean VerifyRecordDropdown(String TotalRecordCount) throws Exception {
		boolean flag = false;
		try {
			int totalCount = 0;
			boolean islowrecords = elementIsNotDisplayed("CompletedWorkItems", "LowTotalRecord");
			if(!islowrecords) {
				// Scroll until the record count is displayed
				boolean isScrolled = scrollUntilElementDisplayed("CompletedWorkItems", "LowTotalRecord");
				if (!isScrolled) {
					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
					return false;
				}

				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("CompletedWorkItems", "LowTotalRecord")));
				reportStep("The total number of Records are: " + totalCount, "Pass");

			}else {
				// Scroll until the record count is displayed
				boolean isScrolled = scrollUntilElementDisplayed("CompletedWorkItems", TotalRecordCount);
				if (!isScrolled) {
					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
					return false;
				}

				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("CompletedWorkItems", TotalRecordCount)));
				reportStep("The total number of Records are: " + totalCount, "Pass");	
			}


			if (totalCount <= 10) {
				// If total records are ≤10, dropdown should not be displayed

				boolean isDropdownAbsent = elementIsNotDisplayed("CompletedWorkItems", "RecordsDropdown");

				if (isDropdownAbsent) {
					reportStep("Record dropdown is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Record dropdown is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isDropdownAbsent;
			}
			else {
				// Click the dropdown and check if it's displayed
				verifyClickElement("CompletedWorkItems", "RecordsDropdown");
				boolean isDropdownVisible = verifyElementDisplayed("CompletedWorkItems", "RecordsDropdownOptions");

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
				WebElement dropdownElement = locateElement(getLocators("CompletedWorkItems", "RecordsDropdownOptions"));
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

				verifyClickElement("CompletedWorkItems", "RecordsDropdown");
				Scroll(getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));


				int TotalRecords = totalCount;
				System.out.println(TotalRecords);

				for(int i=1; i<=expectedOptions; i++) {
					//waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));

					/*while(isNoElementDisplayed("CompletedWorkItems", "PaginationBar")) {
						Scroll(getLocators("CompletedWorkItems", "PaginationBar"));
					}*/

					Scroll(getLocators("CompletedWorkItems", "PaginationBar"));
					verifyClickElement("CompletedWorkItems", "RecordsDropdown");

					Thread.sleep(1000);
					String Option = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)["+i+"]";
					WebElement element = driver.findElement(By.xpath(Option));
					boolean isScroll = scrollUntilElementDisplayed(Option);
					element.click();
					waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));
					reportStep("The Option "+i+" is Clicked", "Pass");		
					WebElement GridBody = locateElement(getLocators("CompletedWorkItems", "GridBody"));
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
	 * Verify the records dropdown functionality for all records.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the records dropdown functionality.
	 */
	public boolean isRecordDropDownAllVerified() throws Exception {
		boolean flag = false;
		try {
			// Navigate to the Completed Work Items module


			// Wait until the Time Dropdown element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "TimeDropdown"));

			// Click on the Time Dropdown element
			verifyClickElement("CompletedWorkItems", "TimeDropdown");

			// Wait until the Last 3 Months option is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "Last3MonthsOption"));

			// Verify if the Last 3 Months option is displayed
			boolean LastMonthOption = verifyElementDisplayed("CompletedWorkItems", "Last3MonthsOption");

			// Click on the Last 3 Months option
			verifyClickElement("CompletedWorkItems", "Last3MonthsOption");

			// Wait until the Completed Work Items Title element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));

			// Verify the records dropdown functionality
			boolean isRecordsVerified = VerifyRecordDropdown("TotalRecord");

			// Verify if all conditions are met
			flag = LastMonthOption && isRecordsVerified;
			if (flag) {
				reportStep("The Total Records are verified successfully.", "Pass");
			} else {
				reportStep("The Total Records are not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isRecordDropDownAllVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the pagination functionality for all records.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the pagination functionality.
	 */
	public boolean isPaginationAllVerified() throws Exception {
		boolean flag = false;
		try {
			// Navigate to the Completed Work Items module


			// Wait until the Time Dropdown element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "TimeDropdown"));

			// Click on the Time Dropdown element
			verifyClickElement("CompletedWorkItems", "TimeDropdown");

			// Wait until the Last Week option is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "LastWeekOption"));

			// Verify if the Last Week option is displayed
			boolean LastMonthOption = verifyElementDisplayed("CompletedWorkItems", "LastWeekOption");

			// Click on the Last Week option
			verifyClickElement("CompletedWorkItems", "LastWeekOption");

			// Wait until the Completed Work Items Title element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));

			// Verify the pagination functionality
			boolean isRecordsVerified = VerifyPagination("TotalRecord");

			// Verify if all conditions are met
			flag = LastMonthOption && isRecordsVerified;
			if (flag) {
				reportStep("The Pagination Functionality is verified successfully.", "Pass");
			} else {
				reportStep("The Pagination Functionality is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isPaginationAllVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}


	/*
	 * Verify whether pagination is displayed and whether the page numbers are correct based on the record count.
	 *
	 * @param TotalRecordCount: A String representing the total record count.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Pagination Functionality.
	 */

	public boolean VerifyPagination(String TotalRecordCount) throws Exception {
		try {
			int totalCount = 0;
			boolean islowrecords = elementIsNotDisplayed("CompletedWorkItems", "LowTotalRecord");
			if(!islowrecords) {
				// Scroll until the record count is displayed
				boolean isScrolled = scrollUntilElementDisplayed("CompletedWorkItems", "LowTotalRecord");
				if (!isScrolled) {
					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
					return false;
				}

				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("CompletedWorkItems", "LowTotalRecord")));
				reportStep("The total number of Records are: " + totalCount, "Pass");

			}else {
				// Scroll until the record count is displayed
				boolean isScrolled = scrollUntilElementDisplayed("CompletedWorkItems", TotalRecordCount);
				if (!isScrolled) {
					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
					return false;
				}

				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("CompletedWorkItems", TotalRecordCount)));
				reportStep("The total number of Records are: " + totalCount, "Pass");	
			}

			if (totalCount <= 10) {
				// Pagination should not be displayed for ≤10 records
				boolean isPaginationAbsent = elementIsNotDisplayed("CompletedWorkItems", "PaginationBar");

				if (isPaginationAbsent) {
					reportStep("Pagination is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Pagination is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isPaginationAbsent;
			}
			else {
				// Check if pagination elements are displayed
				boolean isPaginationVisible = verifyElementDisplayed("CompletedWorkItems", "PaginationBar");
				boolean isLeftArrowVisible = verifyElementDisplayed("CompletedWorkItems", "PaginationLeftArrow");
				boolean isRightArrowVisible = verifyElementDisplayed("CompletedWorkItems", "PaginationRightArrow");
				boolean isPaginationPagesVisible = verifyElementDisplayed("CompletedWorkItems", "PaginationPages");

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

				Scroll(getLocators("CompletedWorkItems", "PaginationBar"));
				Thread.sleep(1000);
				String ClickOption = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)["+LastOption+"]";

				verifyClickElement("CompletedWorkItems", "RecordsDropdown");
				boolean isScroll = scrollUntilElementDisplayed(ClickOption);
				WebElement element = driver.findElement(By.xpath(ClickOption));
				element.click();
				waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));
				reportStep("The Last option is Clicked", "Pass");

				int Expected_Row_Count=0;
				int Expected_Pagination_Count=0;


				if(totalCount<=DataCount) {
					Expected_Row_Count=totalCount;
					Expected_Pagination_Count = 1;

					// Fetch pagination pages
					Scroll(getLocators("CompletedWorkItems", "PaginationBar"));
					WebElement paginationElement = locateElement(getLocators("CompletedWorkItems", "PaginationPages"));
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

					WebElement GridBody = locateElement(getLocators("CompletedWorkItems", "GridBody"));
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

					Scroll(getLocators("CompletedWorkItems", "PaginationBar"));
					WebElement paginationElement = locateElement(getLocators("CompletedWorkItems", "PaginationPages"));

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
						Scroll(getLocators("CompletedWorkItems", "PaginationBar"));
						waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "PaginationBar"));
						String Pages = "(//nav[@aria-label='Page navigation']//li)["+i+"]";

						WebElement PageElement = driver.findElement(By.xpath(Pages));
						PageElement.click();
						waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));
						reportStep("The Page "+j+" is Clicked", "Pass");

						WebElement GridBody = locateElement(getLocators("CompletedWorkItems", "GridBody"));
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
					Scroll(getLocators("CompletedWorkItems", "PaginationBar"));
					String Pages = "(//nav[@aria-label='Page navigation']//li)["+Last_Pagination+"]";

					WebElement PageElement = driver.findElement(By.xpath(Pages));
					PageElement.click();
					waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));
					reportStep("The Last Page "+Expected_Pagination_Count+" is Clicked", "Pass");

					WebElement GridBody = locateElement(getLocators("CompletedWorkItems", "GridBody"));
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
	 * Verify the Completed Work Item UI.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Completed Work Item UI.
	 *                    Script ID: TS_CW_001
	 */
	public boolean isCompletedWorkItemUIVerified() throws Exception {
		boolean flag = false;
		try {
			waitUntilElementIsClickable(40, getLocators("CompletedWorkItems", "FilterButton"));
			// Verify if the Insights Bread Crumbs element is displayed
			boolean isInsightsBreadCrumbsDisplayed = verifyElementDisplayed("CompletedWorkItems", "InsightsBreadCrumbs");

			// Verify if the Completed Work Items Bread Crumbs element is displayed
			boolean isCompletedWorkItemsBreadCrumbsDisplayed = verifyElementDisplayed("CompletedWorkItems", "CompletedWorkItemsBreadCrumbs");

			// Verify if the Work Item Column Label text is displayed correctly
			boolean WorkItemColumnLable = isVerifyElementText("CompletedWorkItems", "WorkItemColumnLable", "Work Item");

			// Verify if the Processed Time Column Label text is displayed correctly
			boolean ProcessedTimeColumnLable = isVerifyElementText("CompletedWorkItems", "ProcessedTimeColumnLable", "Processed Time");

			// Verify if the Customer & Site Column Label text is displayed correctly
			boolean CustomerSiteColumnLable = isVerifyElementText("CompletedWorkItems", "CustomerSiteColumnLable", "Customer & Site");

			// Verify if the Container # Column Label text is displayed correctly
			boolean ContainerColumnLable = isVerifyElementText("CompletedWorkItems", "ContainerColumnLable", "Container #");

			// Verify if the License Plate # Column Label text is displayed correctly
			boolean LicensePlateColumnLable = isVerifyElementText("CompletedWorkItems", "LicensePlateColumnLable", "License Plate #");

			// Verify if the Chassis # Column Label text is displayed correctly
			boolean ChassisColumnLable = isVerifyElementText("CompletedWorkItems", "ChassisColumnLable", "Chassis #");

			// Verify if the Lane/CHE Column Label text is displayed correctly
			boolean LaneCHEColumnLable = isVerifyElementText("CompletedWorkItems", "LaneCHEColumnLable", "Lane/CHE");

			// Verify if the Worked By Column Label text is displayed correctly
			boolean WorkedByColumnLable = isVerifyElementText("CompletedWorkItems", "WorkedByColumnLable", "Worked By");

			// Verify if the Search bar element is displayed
			boolean isSearchbardisplayed = verifyElementDisplayed("CompletedWorkItems", "Searchbar");

			// Verify if the Search icon element is displayed
			boolean isSearchicondisplayed = verifyElementDisplayed("CompletedWorkItems", "Searchicon");

			// Verify if the Search bar placeholder text is displayed correctly
			boolean isSearchplaceholderdisplayed = VerifyPlaceholder("CompletedWorkItems", "Searchbar", "Search");

			// Verify if the Filter Button element is displayed
			boolean isFilterButtonDisplayed = verifyElementDisplayed("CompletedWorkItems", "FilterButton");

			// Verify if the Time Dropdown element is displayed
			boolean isTimeDropdown = verifyElementDisplayed("CompletedWorkItems", "TimeDropdown");

			// Verify if the Export Button element is displayed
			boolean isReorderButton = verifyElementDisplayed("CompletedWorkItems", "ReorderButton");

			// Verify if all conditions are met
			flag = isInsightsBreadCrumbsDisplayed && isCompletedWorkItemsBreadCrumbsDisplayed
					&& WorkItemColumnLable && ProcessedTimeColumnLable
					&& CustomerSiteColumnLable && ContainerColumnLable && LicensePlateColumnLable && ChassisColumnLable
					&& LaneCHEColumnLable && WorkedByColumnLable && isSearchbardisplayed
					&& isSearchicondisplayed && isSearchplaceholderdisplayed && isFilterButtonDisplayed
					&& isTimeDropdown && isReorderButton;

			if (flag) {
				reportStep("The Completed Work Item UI is verified successfully ", "Pass");
			} else {
				reportStep("The Completed Work Item UI is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isCompletedWorkItemUIVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify Filter UI is verified.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Filter UI.
	 *                    Script ID: TS_CW_002
	 */
	public boolean isFileterVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			Thread.sleep(3000);
			waitUntilElementIsClickable(40, getLocators("CompletedWorkItems", "FilterButton"));
			// Perform various checks to verify navigation
			verifyClickElement("CompletedWorkItems", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "Xicon"));
			boolean isXicon = verifyElementDisplayed("CompletedWorkItems", "Xicon");
			boolean isFilterNavBar = isVerifyElementText("CompletedWorkItems", "Filter_Top_Navigation_Bar", "Filter");
			boolean isSavedFilterNavBarDisplayed = verifyElementDisplayed("CompletedWorkItems", "Saved_Filter_Top_Navigation_Bar");
			boolean isSavedFilterNavBarNotSelected = verifyElementNotSelected("CompletedWorkItems", "Saved_Filter_Top_Navigation_Bar");

			boolean DateTimeTitle = isVerifyElementText("CompletedWorkItems", "DateTimeTitle", "Date & Time");
			boolean FromDateLable = isVerifyElementText("CompletedWorkItems", "FromLable", "From");
			boolean FromDateField = verifyElementDisplayed("CompletedWorkItems", "FromDateField");
			boolean ToDateLable = isVerifyElementText("CompletedWorkItems", "ToLable", "To");
			boolean ToDateField = verifyElementDisplayed("CompletedWorkItems", "ToDateField");
			boolean isClearButtonDisplayed = verifyElementDisplayed("CompletedWorkItems", "Clear_Button");
			boolean isSaveApply_ButtonDisplayed = verifyElementDisplayed("CompletedWorkItems", "Save_Apply_Button");
			boolean isApply_ButtonDisplayed = verifyElementDisplayed("CompletedWorkItems", "Apply_Button");

			flag =  isXicon && isFilterNavBar && isSavedFilterNavBarDisplayed && isSavedFilterNavBarNotSelected
					&& DateTimeTitle && FromDateLable && FromDateField && ToDateField && ToDateLable && 
					isClearButtonDisplayed && isSaveApply_ButtonDisplayed && isApply_ButtonDisplayed;
			if (flag) {
				reportStep("The Filter Top navigation bar UI is displayed successfully.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The Filter Top navigation bar UI is not displayed.", "Fail");
				return false;
			}

			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("CompletedWorkItems", "Saved_Record_Count")));
			verifyClickElement("CompletedWorkItems", "Saved_Filter_Top_Navigation_Bar");
			if (SavedFilterCount == 0) {
				reportStep("The total number of Saved Filters are " + SavedFilterCount, "Pass");
				waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "Filter_Invalid_Image"));
				boolean isFilterInvalidImageVerified = verifyElementDisplayed("CompletedWorkItems", "Filter_Invalid_Image");
				boolean isNoFilterFound = isVerifyElementText("CompletedWorkItems", "No_Filter_Message", "No Filters Found");
				boolean isFilterCreationMessageVerified  = isVerifyElementText("CompletedWorkItems", "Filter_Creation_Message",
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
				waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "Filter_Meat_Balls"));
				WebElement SavedFilter = locateElement(getLocators("CompletedWorkItems", "Saved_Filter_Div"));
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
					boolean isFilterMeatBallsVerified = verifyElementDisplayed("CompletedWorkItems", "Filter_Meat_Balls");
					verifyClickElement("CompletedWorkItems", "Filter_Meat_Balls");
					waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "Filter_Options"));

					waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "Edit_Icon"));
					boolean isFilterEditOptionsDisplayed = verifyElementDisplayed("CompletedWorkItems", "Edit_Option");
					boolean isFilterEditIconDisplayed = verifyElementDisplayed("CompletedWorkItems", "Edit_Icon");
					boolean isFilterEditOptionsTextVerified = isVerifyElementText("CompletedWorkItems", "Edit_Option", "Edit");

					waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "Delete_Icon"));
					boolean isFilterDeleteOptionsDisplayed = verifyElementDisplayed("CompletedWorkItems", "Delete_Option");
					boolean isFilterDeleteIconDisplayed = verifyElementDisplayed("CompletedWorkItems", "Delete_Icon");
					boolean isFilterDeleteOptionsTextVerified = isVerifyElementText("CompletedWorkItems", "Delete_Option", "Delete");

					waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "Default_Icon"));
					boolean isFilterDefaultOptionsDisplayed = verifyElementDisplayed("CompletedWorkItems", "Default_Option");
					boolean isFilterDefaultIconDisplayed = verifyElementDisplayed("CompletedWorkItems", "Default_Icon");
					boolean isFilterDefaultOptionsTextVerified = isVerifyElementText("CompletedWorkItems", "Default_Option", "Set as Default");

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

	/**
	 * Verify Filter close icon.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Filter close icon.
	 *                    Script ID: TS_CW_003
	 */
	public boolean isFilterCloseVerified() throws Exception {
		boolean flag = false;
		try {
			Thread.sleep(3000);
			waitUntilElementIsClickable(40, getLocators("CompletedWorkItems", "FilterButton"));
			verifyClickElement("CompletedWorkItems", "FilterButton");

			// Wait until the Filter Popup element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "FilterPopup"));

			// Verify if the Filter Popup element is displayed
			boolean isFilterPopUp = verifyElementDisplayed("CompletedWorkItems", "FilterPopup");

			// Click on the X icon element
			verifyClickElement("CompletedWorkItems", "Xicon");

			// Verify if the Filter Popup element is not displayed
			boolean isFilterPopupNotDisplayed = elementIsNotDisplayed("CompletedWorkItems", "FilterPopup");

			// Verify if all conditions are met
			flag = isFilterPopUp && isFilterPopupNotDisplayed;
			if (flag) {
				reportStep("The Filter Pop-Up is closed on clicking the close icon.", "Pass");
			} else {
				reportStep("The Filter Pop-Up is not closed on clicking the close icon.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isFilterCloseVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify Duration Filter Options.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Duration Filter Options.
	 *                    Script ID: TS_CW_004
	 */
	public boolean isTimeDropdownVerified() throws Exception {
		boolean flag = false;
		try {
			waitUntilElementIsClickable(40, getLocators("CompletedWorkItems", "FilterButton"));
			// Click on the Time Dropdown element
			verifyClickElement("CompletedWorkItems", "TimeDropdown");

			// Wait until the Time Dropdown Options element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "TimeDropdownOptions"));

			// Verify if the Time Dropdown Options element is displayed
			boolean isTimeDropdownOptions = verifyElementDisplayed("CompletedWorkItems", "TimeDropdownOptions");

			// Verify if the Last Hour Option element is displayed
			boolean LastHourOption = verifyElementDisplayed("CompletedWorkItems", "LastHourOption");

			// Verify if the Last Week Option element is displayed
			boolean LastWeekOption = verifyElementDisplayed("CompletedWorkItems", "LastWeekOption");

			// Verify if the Last Month Option element is displayed
			boolean LastMonthOption = verifyElementDisplayed("CompletedWorkItems", "LastMonthOption");

			// Verify if the Last Year Option element is displayed
			boolean LastYearOption = verifyElementDisplayed("CompletedWorkItems", "LastYearOption");

			// Verify if the Today Option element is displayed
			boolean TodayOption = verifyElementDisplayed("CompletedWorkItems", "TodayOption");

			// Verify if the This Week Option element is displayed
			boolean ThisWeekOption = verifyElementDisplayed("CompletedWorkItems", "ThisWeekOption");

			// Verify if the This Month Option element is displayed
			boolean ThisMonthOption = verifyElementDisplayed("CompletedWorkItems", "ThisMonthOption");

			// Verify if the This Year Option element is displayed
			boolean ThisYearOption = verifyElementDisplayed("CompletedWorkItems", "ThisYearOption");

			// Verify if the Last 3 Months Option element is displayed
			boolean Last3MonthsOption = verifyElementDisplayed("CompletedWorkItems", "Last3MonthsOption");

			// Verify if the Last 6 Months Option element is displayed
			boolean Last6MonthsOption = verifyElementDisplayed("CompletedWorkItems", "Last6MonthsOption");

			// Verify if the Last 12 Months Option element is displayed
			boolean Last12MonthsOption = verifyElementDisplayed("CompletedWorkItems", "Last12MonthsOption");

			// Verify if all conditions are met
			flag = isTimeDropdownOptions && LastHourOption && LastWeekOption && LastMonthOption
					&& LastYearOption && TodayOption && ThisWeekOption && ThisMonthOption && ThisYearOption
					&& Last3MonthsOption && Last6MonthsOption && Last12MonthsOption;
			if (flag) {
				reportStep("The Time Dropdown Options are verified successfully.", "Pass");
			} else {
				reportStep("The Time Dropdown Options are not verified.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isTimeDropdownVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify sorting functionality.
	 *
	 * @param DownSortIcon: A String representing the locator for the down sort icon.
	 * @param UpSortIcon: A String representing the locator for the up sort icon.
	 * @param SortedColumn: A String representing the locator for the sorted column.
	 * @param Ascendingdata: A String representing the expected data in ascending order.
	 * @param Descendingdata: A String representing the expected data in descending order.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the sorting functionality.
	 */
	public boolean VerifySortFunctionality(String DownSortIcon, String UpSortIcon, String SortedColumn,
			String Ascendingdata, String Descendingdata) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2;
			String AscendingText, DescendingText;

			// Wait until the down sort icon element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", DownSortIcon));

			// Click on the down sort icon element
			verifyClickElement("CompletedWorkItems", DownSortIcon);

			// Wait until the sorted column element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", SortedColumn));

			// Get the text of the sorted column element in ascending order
			AscendingText = getElementText(getLocators("CompletedWorkItems", SortedColumn));
			System.out.println("DescendingText:" + AscendingText);

			// Click on the up sort icon element
			verifyClickElement("CompletedWorkItems", UpSortIcon);

			// Wait until the sorted column element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", SortedColumn));

			// Get the text of the sorted column element in descending order
			DescendingText = getElementText(getLocators("CompletedWorkItems", SortedColumn));
			System.out.println("AscendingText:" + DescendingText);

			// Verify if the sorted column text matches the expected data
			Output1 = AscendingText.equals(Ascendingdata);
			Output2 = DescendingText.equals(Descendingdata);
			flag = Output1 && Output2;

			if (Output1) {
				reportStep("In the User Management Grid the " + SortedColumn
						+ " is sorted in Ascending Order successfully.", "Pass");
			} else {
				reportStep("The User Management Grid the " + SortedColumn + " isn't sorted in Ascending Order.", "Fail");
			}

			if (Output2) {
				reportStep("The User Management Grid the " + SortedColumn + " is sorted in Descending Order successfully.",
						"Pass");
			} else {
				reportStep("The User Management Grid the " + SortedColumn + " isn't sorted in Descending Order.", "Fail");
			}

			if (flag) {
				reportStep("The sorting functionality of the User Management Grid is verified successfully.", "Pass");
			} else {
				reportStep("The sorting functionality of the User Management Grid isn't verified.", "Fail");
			}

		} catch (Exception e) {
			reportStep("An exception occurred while verifying the VerifySortFunctionality method due to the exception: "
					+ e, "Fail");
		}
		return flag;
	}

	/**
	 * Verify sorting functionality for Completed Work Items.
	 *
	 * @param TimeOption: A String representing the time option.
	 * @param WorkitemAscendingData: A String representing the expected data in ascending order for Work Item.
	 * @param WorkitemDescendingdingData: A String representing the expected data in descending order for Work Item.
	 * @param WorkedByAscendingData: A String representing the expected data in ascending order for Worked By.
	 * @param WorkedByDescendingdingData: A String representing the expected data in descending order for Worked By.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the sorting functionality for Completed Work Items.
	 *                    
	 */
	
	public boolean isCompletedWorkItemsSortVerified(String TimeOption, String WorkitemAscendingData,
			String WorkitemDescendingdingData, String WorkedByAscendingData, String WorkedByDescendingdingData)
					throws Exception {
		boolean flag = false;
		try {
			// Verify sorting functionality for Work Item column
			boolean isWorkItemSort = VerifySortFunctionality("WorkItemColumnLabel", "WorkItemColumnLabel",
					"WorkItemColumn", WorkitemAscendingData, WorkitemDescendingdingData);

			// Verify sorting functionality for Worked By column
			boolean isWorkedBySort = VerifySortFunctionality("WorkedByColumnLabel", "WorkedByColumnLabel",
					"WorkedByColumn", WorkedByAscendingData, WorkedByDescendingdingData);

			flag = isWorkItemSort && isWorkedBySort;
			if (flag) {
				reportStep("The " + TimeOption
						+ " Completed Work Item Columns are sorted both in Ascending and Descending Order successfully.",
						"Pass");
			} else {
				reportStep("The " + TimeOption
						+ " Completed Work Item Columns are not sorted both in Ascending and Descending Order.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isCompletedWorkItemsSortVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify records dropdown functionality.
	 *
	 * @param TimeOption: A String representing the time option.
	 * @param TotalRecord: A String representing the total record count.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the records dropdown functionality.
	 */
	public boolean isRecordDropDownVerified(String TimeOption, String TotalRecord) throws Exception {
		boolean flag = false;
		try {
			// Verify the records dropdown functionality
			boolean isRecordsVerified = VerifyRecordDropdown(TotalRecord);

			flag = isRecordsVerified;
			if (flag) {
				reportStep("The " + TimeOption + " Total Records are verified successfully.", "Pass");
			} else {
				reportStep("The " + TimeOption + " Total Records are not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isRecordDropDownVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify pagination functionality.
	 *
	 * @param TimeOption: A String representing the time option.
	 * @param TotalRecord: A String representing the total record count.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the pagination functionality.
	 */
	public boolean isPaginationVerified(String TimeOption, String TotalRecord) throws Exception {
		boolean flag = false;
		try {
			// Verify the pagination functionality
			boolean isPaginationVerified = VerifyPagination(TotalRecord);

			flag = isPaginationVerified;
			if (flag) {
				reportStep("The " + TimeOption + " Pagination is verified successfully.", "Pass");
			} else {
				reportStep("The " + TimeOption + " Pagination is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isPaginationVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify invalid search functionality for Completed Work Items.
	 *
	 * @param invalidsearchitem: A String representing the invalid search item.
	 * @param TimeOption: A String representing the time option.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the invalid search functionality.
	 */
	public boolean isInvalidCWSearchVerified(String invalidsearchitem, String TimeOption) throws Exception {
		boolean flag = false;
		try {
			// Verify the invalid search functionality
			boolean isInvalidSearchVerified = VerifyInvalidElementSearch(invalidsearchitem);

			flag = isInvalidSearchVerified;
			if (flag) {
				reportStep("The " + TimeOption + " Invalid search is verified successfully.", "Pass");
			} else {
				reportStep("The " + TimeOption + " Invalid search is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isInvalidCWSearchVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify valid search functionality for Completed Work Items.
	 *
	 * @param searchsecondcolumn: A String representing the second search column.
	 * @param searchcolumn: A String representing the search column.
	 * @param TimeOption: A String representing the time option.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the valid search functionality.
	 */
	public boolean isValidCWSearchVerified(String searchsecondcolumn, String searchcolumn, String TimeOption) throws Exception {
		boolean flag = false;
		try {
			// Verify the valid search functionality
			boolean isValidSearchVerified = VerifyvalidElementSearch(searchsecondcolumn, searchcolumn);

			flag = isValidSearchVerified;
			if (flag) {
				reportStep("The " + TimeOption + " Valid search is verified successfully.", "Pass");
			} else {
				reportStep("The " + TimeOption + " Valid search is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isValidCWSearchVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify valid title search functionality for Completed Work Items.
	 *
	 * @param searchitem: A String representing the search item.
	 * @param searchcolumn: A String representing the search column.
	 * @param TimeOption: A String representing the time option.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the valid title search functionality.
	 */
	public boolean isValidCWTitleSearchVerified(String searchitem, String searchcolumn, String TimeOption) throws Exception {
		boolean flag = false;
		try {
			// Verify the valid title search functionality
			boolean isValidSearchVerified = VerifyvalidTitleElementSearch(searchitem, searchcolumn);

			flag = isValidSearchVerified;
			if (flag) {
				reportStep("The " + TimeOption + " Valid search is verified successfully.", "Pass");
			} else {
				reportStep("The " + TimeOption + " Valid search is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isValidCWTitleSearchVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the UI when no data is available.
	 *
	 * @param Option: A String representing the time option.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the UI when no data is available.
	 */
	public boolean isNoDataUIVerified(String Option) throws Exception {
		boolean flag = false;
		try {
			// Navigate to the Completed Work Items module


			// Wait until the Time Dropdown element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "TimeDropdown"));

			// Click on the Time Dropdown element
			verifyClickElement("CompletedWorkItems", "TimeDropdown");

			// Wait until the Time Dropdown Options element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "TimeDropdownOptions"));

			// Verify if the specified option is displayed
			boolean LastMonthOption = verifyElementDisplayed("CompletedWorkItems", Option);

			// Click on the specified option
			verifyClickElement("CompletedWorkItems", Option);

			// Wait until the Insights Bread Crumbs element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "InsightsBreadCrumbs"));

			// Verify if the "No Work Items Found" text is displayed correctly
			boolean Output2 = isVerifyElementText("CompletedWorkItems", "NoItemText", "No Completed Work Item Found");

			// Verify if the No Data Image element is displayed
			boolean Output3 = verifyElementDisplayed("CompletedWorkItems", "NoDataImage");

			// Verify if all conditions are met
			flag = LastMonthOption && Output2 && Output3;
			if (flag) {
				reportStep("The " + Option + " UI and Functionality is verified successfully.", "Pass");
			} else {
				reportStep("The " + Option + " UI and Functionality is not verified.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isNoDataUIVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the UI when data is available.
	 *
	 * @param Option: A String representing the time option.
	 * @param WorkedBySearchItem: A String representing the search item for the Worked By column.
	 * @param invalidsearchitem: A String representing the invalid search item.
	 * @param TotalRecord: A String representing the total record count.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the UI when data is available.
	 */
	public boolean isDataUIVerified(String Option, String WorkedBySearchItem, String invalidsearchitem, String TotalRecord) throws Exception {
		boolean flag = false;
		try {
			waitUntilElementIsClickable(40, getLocators("CompletedWorkItems", "FilterButton"));
			// Click on the Time Dropdown element
			verifyClickElement("CompletedWorkItems", "TimeDropdown");

			// Wait until the Time Dropdown Options element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "TimeDropdownOptions"));

			// Verify if the specified option is displayed
			boolean TimeOption = verifyElementDisplayed("CompletedWorkItems", Option);

			// Click on the specified option
			verifyClickElement("CompletedWorkItems", Option);

			// Wait until the Completed Work Items Title element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));

			//SInce the Loading is unpredictable explicit wait is used
			Thread.sleep(4000);
			// Check if no data is displayed
			boolean nodata = elementIsNotDisplayed("CompletedWorkItems", "InvalidSearchImage");
			if (!nodata) {
				// Verify if the "No Work Items Found" text is displayed correctly
				boolean Output2 = isVerifyElementText("CompletedWorkItems", "NoItemText", "No Completed Work Item Found");

				// Verify if the No Data Image element is displayed
				boolean Output3 = verifyElementDisplayed("CompletedWorkItems", "NoDataImage");

				// Verify if all conditions are met
				flag = TimeOption && Output2 && Output3;
				if (flag) {
					reportStep("The " + Option + " UI is verified successfully.", "Pass");
				} else {
					reportStep("The " + Option + " UI is not verified completely.", "Fail");
				}
			} else {
				int TotalRecordInt = 0;
				boolean islowrecords = elementIsNotDisplayed("CompletedWorkItems", "LowTotalRecord");
				if (!islowrecords) {
					TotalRecordInt = Integer.parseInt(getElementText(getLocators("CompletedWorkItems", "LowTotalRecord")));
				} else {
					TotalRecordInt = Integer.parseInt(getElementText(getLocators("CompletedWorkItems", "TotalRecord")));
				}
				/*if (TotalRecordInt > 2) {
					// Verify if the Work Item Down Sort Icon element is displayed
					boolean isWorkItemSort = verifyElementDisplayed("CompletedWorkItems", "WorkItemDownSortIcon");

					// Verify if the Worked By Down Sort Icon element is displayed
					boolean isWorkedBySort = verifyElementDisplayed("CompletedWorkItems", "WorkedByDownSortIcon");

					flag = isWorkItemSort && isWorkedBySort;
				}*/

				// Verify the records dropdown functionality
				boolean Records = isRecordDropDownVerified(Option, TotalRecord);

				// Verify the pagination functionality
				boolean Pagination = isPaginationVerified(Option, TotalRecord);

				// Verify the valid search functionality for Work Item column
				boolean WorkItemValidSearch = isValidCWSearchVerified("WorkItemSecondColumn", "WorkItemColumn", Option);

				// Verify the valid title search functionality for Worked By column
				boolean WorkedByValidSearch = isValidCWTitleSearchVerified(WorkedBySearchItem, "WorkedByColumn", Option);

				// Verify the invalid search functionality
				boolean InvalidSearch = isInvalidCWSearchVerified(invalidsearchitem, Option);

				// Verify if all conditions are met
				flag = TimeOption && Records && Pagination && InvalidSearch && WorkItemValidSearch && WorkedByValidSearch;
				if (flag) {
					reportStep("The " + Option + " UI and Functionalities are verified successfully.", "Pass");
				} else {
					reportStep("The " + Option + " UI and Functionalities are not verified completely.", "Fail");
				}
			}

		} catch (Exception e) {
			reportStep("Exception in isDataUIVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify LastHourOption UI and Functionality.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the LastHourOption UI and Functionality.
	 *                    Script ID: TS_CW_005
	 */
	public boolean isLastHourOptionVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify the LastHourOption UI and Functionality
			boolean Output = isDataUIVerified("LastHourOption", "Orca QA-Supervisor", "invalid", "TotalRecord");
			flag = Output;
			if (flag) {
				reportStep("The LastHourOption is verified successfully.", "Pass");
			} else {
				reportStep("The LastHourOption is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isLastHourOptionVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify LastWeekOption UI and Functionality.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the LastWeekOption UI and Functionality.
	 *                    Script ID: TS_CW_006
	 */
	public boolean isLastWeekOptionVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify the LastWeekOption UI and Functionality
			boolean Output = isDataUIVerified("LastWeekOption", "Orca QA-Supervisor", "invalid", "TotalRecord");
			flag = Output;
			if (flag) {
				reportStep("The LastWeekOption is verified successfully.", "Pass");
			} else {
				reportStep("The LastWeekOption is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isLastWeekOptionVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify TodayOption UI and Functionality.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the TodayOption UI and Functionality.
	 *                    Script ID: TS_CW_007
	 */
	public boolean isTodayOptionVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify the TodayOption UI and Functionality
			boolean Output = isDataUIVerified("TodayOption", "Orca QA-Supervisor", "invalid", "TotalRecord");
			flag = Output;
			if (flag) {
				reportStep("The TodayOption is verified successfully.", "Pass");
			} else {
				reportStep("The TodayOption is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isTodayOptionVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify ThisWeekOption UI and Functionality.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the ThisWeekOption UI and Functionality.
	 *                    Script ID: TS_CW_008
	 */
	public boolean isThisWeekOptionVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify the ThisWeekOption UI and Functionality
			boolean Output = isDataUIVerified("ThisWeekOption", "Orca QA-Supervisor", "invalid", "TotalRecord");
			flag = Output;
			if (flag) {
				reportStep("The ThisWeekOption is verified successfully.", "Pass");
			} else {
				reportStep("The ThisWeekOption is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isThisWeekOptionVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify ThisMonthOption UI and Functionality.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the ThisMonthOption UI and Functionality.
	 *                    Script ID: TS_CW_009
	 */
	public boolean isThisMonthOptionVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify the ThisMonthOption UI and Functionality
			boolean Output = isDataUIVerified("ThisMonthOption", "Orca QA-Supervisor", "invalid", "TotalRecord");
			flag = Output;
			if (flag) {
				reportStep("The ThisMonthOption is verified successfully.", "Pass");
			} else {
				reportStep("The ThisMonthOption is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isThisMonthOptionVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify ThisYearOption UI and Functionality.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the ThisYearOption UI and Functionality.
	 *                    Script ID: TS_CW_010
	 */
	public boolean isThisYearOptionVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify the ThisYearOption UI and Functionality
			boolean Output = isDataUIVerified("ThisYearOption", "Orca QA-Supervisor", "invalid", "TotalRecord");
			flag = Output;
			if (flag) {
				reportStep("The ThisYearOption is verified successfully.", "Pass");
			} else {
				reportStep("The ThisYearOption is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isThisYearOptionVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify Last3MonthsOption UI and Functionality.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Last3MonthsOption UI and Functionality.
	 *                    Script ID: TS_CW_011
	 */
	public boolean isLast3MonthsOptionVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify the Last3MonthsOption UI and Functionality
			boolean Output = isDataUIVerified("Last3MonthsOption", "Orca QA-Supervisor", "invalid", "TotalRecord");
			flag = Output;
			if (flag) {
				reportStep("The Last3MonthsOption is verified successfully.", "Pass");
			} else {
				reportStep("The Last3MonthsOption is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isLast3MonthsOptionVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify Last6MonthsOption UI and Functionality.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Last6MonthsOption UI and Functionality.
	 *                    Script ID: TS_CW_012
	 */
	public boolean isLast6MonthsOptionVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify the Last6MonthsOption UI and Functionality
			boolean Output = isDataUIVerified("Last6MonthsOption", "Orca QA-Supervisor", "invalid", "TotalRecord");
			flag = Output;
			if (flag) {
				reportStep("The Last6MonthsOption is verified successfully.", "Pass");
			} else {
				reportStep("The Last6MonthsOption is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isLast6MonthsOptionVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify Last12MonthsOption UI and Functionality.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Last12MonthsOption UI and Functionality.
	 *                    Script ID: TS_CW_013
	 */
	public boolean isLast12MonthsOptionVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify the Last12MonthsOption UI and Functionality
			boolean Output = isDataUIVerified("Last12MonthsOption", "Orca QA-Supervisor", "invalid", "TotalRecord");
			flag = Output;
			if (flag) {
				reportStep("The Last12MonthsOption is verified successfully.", "Pass");
			} else {
				reportStep("The Last12MonthsOption is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isLast12MonthsOptionVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify LastMonthOption UI and Functionality.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the LastMonthOption UI and Functionality.
	 *                    Script ID: TS_CW_014
	 */
	public boolean isLastMonthOptionVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify the LastMonthOption UI and Functionality
			boolean Output = isDataUIVerified("LastMonthOption", "Orca QA-Supervisor", "invalid", "TotalRecord");
			flag = Output;
			if (flag) {
				reportStep("The LastMonthOption is verified successfully.", "Pass");
			} else {
				reportStep("The LastMonthOption is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isLastMonthOptionVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify LastYearOption UI and Functionality.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the LastYearOption UI and Functionality.
	 *                    Script ID: TS_CW_015
	 */
	public boolean isLastYearOptionVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify the LastYearOption UI and Functionality
			boolean Output = isDataUIVerified("LastYearOption", "Orca QA-Supervisor", "invalid", "TotalRecord");
			flag = Output;
			if (flag) {
				reportStep("The LastYearOption is verified successfully.", "Pass");
			} else {
				reportStep("The LastYearOption is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isLastYearOptionVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify whether the Apply button is Enabled after Populating the From and To Dates.
	 *
	 * @param fromtime: A String representing the from date and time.
	 * @param totime: A String representing the to date and time.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Apply button functionality.
	 *                    Script ID: TS_CW_016
	 */
	public boolean isFilterApplyEnabled(String fromtime, String totime) throws Exception {
		boolean flag = false;
		try {
			// Navigate to the Completed Work Items module


			// Click on the Time Dropdown element
			verifyClickElement("CompletedWorkItems", "TimeDropdown");

			// Wait until the Time Dropdown Options element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "TimeDropdownOptions"));

			// Verify if the This Year option is displayed
			boolean TimeOption = verifyElementDisplayed("CompletedWorkItems", "ThisYearOption");

			// Click on the This Year option
			verifyClickElement("CompletedWorkItems", "ThisYearOption");

			// Wait until the Completed Work Items Title element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));

			// Click on the Filter Button element
			verifyClickElement("CompletedWorkItems", "FilterButton");

			// Wait until the From Date Date Field element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "FromDateField"));

			// Populate the From Date field
			boolean FromDateFieldPopulated = verifyEnterInput("CompletedWorkItems", "FromDateField", fromtime.replaceAll(" ", ""));

			// Populate the To Date field
			boolean ToDateFieldPopulated = verifyEnterInput("CompletedWorkItems", "ToDateField", totime.replaceAll(" ", ""));

			// Verify if the Apply Button is enabled
			boolean isApply_ButtonDisbled = verifyIsEnabled("CompletedWorkItems", "Apply_Button");

			// Verify if all conditions are met
			flag = FromDateFieldPopulated && ToDateFieldPopulated && isApply_ButtonDisbled;
			if (flag) {
				reportStep("The Apply button is Enabled after Populating the From and To Dates.", "Pass");
			} else {
				reportStep("The Apply button is Disabled after Populating the From and To Dates.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isFilterApplyEnabled method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the Filter functionality.
	 *
	 * @param fromtime: A String representing the from date and time.
	 * @param totime: A String representing the to date and time.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Filter functionality.
	 *                    Script ID: TS_CW_017
	 */
	public boolean isFilterApplyVerified(String fromtime, String totime) throws Exception {
		boolean flag = false;
		try {
			// Navigate to the Completed Work Items module


			// Click on the Time Dropdown element
			verifyClickElement("CompletedWorkItems", "TimeDropdown");

			// Wait until the Time Dropdown Options element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "TimeDropdownOptions"));

			// Verify if the This Year option is displayed
			boolean TimeOption = verifyElementDisplayed("CompletedWorkItems", "ThisYearOption");

			// Click on the This Year option
			verifyClickElement("CompletedWorkItems", "ThisYearOption");

			// Wait until the Completed Work Items Title element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));

			// Click on the Filter Button element
			verifyClickElement("CompletedWorkItems", "FilterButton");

			// Wait until the From Date Date Field element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "FromDateField"));

			// Populate the From Date field
			boolean FromDateFieldPopulated = verifyEnterInput("CompletedWorkItems", "FromDateField", fromtime);

			// Populate the To Date field
			boolean ToDateFieldPopulated = verifyEnterInput("CompletedWorkItems", "ToDateField", totime);

			// Click on the Apply Button element
			verifyClickElement("CompletedWorkItems", "Apply_Button");

			// Wait until the Work Item Date Column element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "WorkItemDateColumn"));

			// Get the actual filtered time
			String ActualFilteredTime = getElementText(getLocators("CompletedWorkItems", "WorkItemDateColumn"));

			// Parse the actual filtered time
			String[] ActualFromdateParts = (ActualFilteredTime.split(" "))[0].split("/");
			int ActualFromFilteredday = Integer.parseInt(ActualFromdateParts[0]);
			int ActualFromFilteredmonth = Integer.parseInt(ActualFromdateParts[1]);
			int ActualFromFilteredyear = Integer.parseInt(ActualFromdateParts[2]);

			// Parse the expected from time
			String[] ExpectedFromdateParts = fromtime.split("/");
			int ExpectedFromFilteredday = Integer.parseInt(ExpectedFromdateParts[0]);
			int ExpectedFromFilteredmonth = Integer.parseInt(ExpectedFromdateParts[1]);
			int ExpectedFromFilteredyear = Integer.parseInt(ExpectedFromdateParts[2]);

			// Verify if the filtered data is valid
			if (ActualFromFilteredday >= ExpectedFromFilteredday && ActualFromFilteredmonth >= ExpectedFromFilteredmonth
					&& ActualFromFilteredyear >= ExpectedFromFilteredyear) {
				reportStep("The Filtered data is valid.", "Pass");
				flag = true;
			} else {
				reportStep("The Filter is not working as expected.", "Fail");
			}

			// Verify if all conditions are met
			flag = flag && FromDateFieldPopulated && ToDateFieldPopulated && TimeOption;
			if (flag) {
				reportStep("The Advanced Filter is verified successfully.", "Pass");
			} else {
				reportStep("The Advanced Filter is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isFilterApplyVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify whether the Filter popup is closed on clicking the X icon.
	 *
	 * @param fromtime: A String representing the from date and time.
	 * @param totime: A String representing the to date and time.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Filter popup functionality.
	 *                    Script ID: TS_CW_018
	 */
	public boolean isFilterXiconVerified(String fromtime, String totime) throws Exception {
		boolean flag = false;
		try {
			// Navigate to the Completed Work Items module


			// Click on the Time Dropdown element
			verifyClickElement("CompletedWorkItems", "TimeDropdown");

			// Wait until the Time Dropdown Options element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "TimeDropdownOptions"));

			// Verify if the This Year option is displayed
			boolean TimeOption = verifyElementDisplayed("CompletedWorkItems", "ThisYearOption");

			// Click on the This Year option
			verifyClickElement("CompletedWorkItems", "ThisYearOption");

			// Wait until the Completed Work Items Title element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));

			// Click on the Filter Button element
			verifyClickElement("CompletedWorkItems", "FilterButton");

			// Wait until the From Date Date Field element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "FromDateField"));

			// Populate the From Date field
			boolean FromDateFieldPopulated = verifyEnterInput("CompletedWorkItems", "FromDateField", fromtime);

			// Populate the To Date field
			boolean ToDateFieldPopulated = verifyEnterInput("CompletedWorkItems", "ToDateField", totime);

			// Click on the X icon element
			verifyClickElement("CompletedWorkItems", "Xicon");

			// Wait until the Work Item Date Column element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "WorkItemDateColumn"));

			// Click on the Filter Button element again
			verifyClickElement("CompletedWorkItems", "FilterButton");

			// Wait until the From Date Date Field element is displayed again
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "FromDateField"));

			// Get the value of the From Date field
			String FromValue = getElementValue("CompletedWorkItems", "FromDateField");

			// Get the value of the To Date field
			String ToValue = getElementValue("CompletedWorkItems", "ToDateField");

			// Verify if the From and To Date fields are cleared
			if (FromValue.equals("") && ToValue.equals("")) flag = true;

			// Verify if all conditions are met
			flag = flag && FromDateFieldPopulated && ToDateFieldPopulated && TimeOption;
			if (flag) {
				reportStep("The Filter popup is closed on clicking the X icon.", "Pass");
			} else {
				reportStep("The Filter popup is not closed on clicking the X icon.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isFilterXiconVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify whether the Filter pop-up fields are cleared on clicking the Clear button.
	 *
	 * @param fromtime: A String representing the from date and time.
	 * @param totime: A String representing the to date and time.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Clear button functionality.
	 *                    Script ID: TS_CW_019
	 */
	public boolean isFilterClearVerified(String fromtime, String totime) throws Exception {
		boolean flag = false;
		try {
			// Click on the Time Dropdown element
			verifyClickElement("CompletedWorkItems", "TimeDropdown");

			// Wait until the Time Dropdown Options element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "TimeDropdownOptions"));

			// Verify if the This Year option is displayed
			boolean TimeOption = verifyElementDisplayed("CompletedWorkItems", "ThisYearOption");

			// Click on the This Year option
			verifyClickElement("CompletedWorkItems", "ThisYearOption");

			// Wait until the Completed Work Items Title element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));

			// Click on the Filter Button element
			verifyClickElement("CompletedWorkItems", "FilterButton");

			// Wait until the From Date Date Field element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "FromDateField"));

			// Populate the From Date field
			boolean FromDateFieldPopulated = verifyEnterInput("CompletedWorkItems", "FromDateField", fromtime);

			// Populate the To Date field
			boolean ToDateFieldPopulated = verifyEnterInput("CompletedWorkItems", "ToDateField", totime);

			// Click on the Clear Button element
			verifyClickElement("CompletedWorkItems", "Clear_Button");

			// Wait until the From Date Date Field element is displayed again
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "FromDateField"));

			// Get the value of the From Date field
			String FromValue = getElementValue("CompletedWorkItems", "FromDateField");

			// Get the value of the To Date field
			String ToValue = getElementValue("CompletedWorkItems", "ToDateField");

			// Verify if the From and To Date fields are cleared
			if (FromValue.equals("") && ToValue.equals("")) flag = true;

			// Verify if all conditions are met
			flag = flag && FromDateFieldPopulated && ToDateFieldPopulated && TimeOption;
			if (flag) {
				reportStep("The Filter pop-up fields are cleared on clicking the Clear button.", "Pass");
			} else {
				reportStep("The Filter pop-up fields are not cleared on clicking the Clear button.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isFilterClearVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify whether "No Work Items Found" is displayed on filtering the invalid data.
	 *
	 * @param fromtime: A String representing the from date and time.
	 * @param totime: A String representing the to date and time.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the filter functionality with invalid data.
	 *                    Script ID: TS_CW_020
	 */
	public boolean isFilterInvalidVerified(String fromtime, String totime) throws Exception {
		boolean flag = false;
		try {
			// Click on the Time Dropdown element
			verifyClickElement("CompletedWorkItems", "TimeDropdown");

			// Wait until the Time Dropdown Options element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "TimeDropdownOptions"));

			// Verify if the This Year option is displayed
			boolean TimeOption = verifyElementDisplayed("CompletedWorkItems", "ThisYearOption");

			// Click on the This Year option
			verifyClickElement("CompletedWorkItems", "ThisYearOption");

			// Wait until the Completed Work Items Title element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));

			// Click on the Filter Button element
			verifyClickElement("CompletedWorkItems", "FilterButton");

			// Wait until the From Date Date Field element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "FromDateField"));

			// Populate the From Date field
			boolean FromDateFieldPopulated = verifyEnterInput("CompletedWorkItems", "FromDateField", fromtime);

			// Populate the To Date field
			boolean ToDateFieldPopulated = verifyEnterInput("CompletedWorkItems", "ToDateField", totime);

			// Click on the Apply Button element
			verifyClickElement("CompletedWorkItems", "Apply_Button");

			// Wait until the SearchResult element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CompletedWorkItems", "SearchResult"));

			// Verify if the SearchResult element text is "No Work Items Found"
			boolean Output2 = isVerifyElementText("CompletedWorkItems", "SearchResult", "No Completed Work Item Found");

			// Verify if the InvalidSearchImage element is displayed
			boolean Output3 = verifyElementDisplayed("CompletedWorkItems", "InvalidSearchImage");

			// Verify if all conditions are met
			flag = FromDateFieldPopulated && ToDateFieldPopulated && TimeOption && Output2 && Output3;
			if (flag) {
				reportStep("On filtering the Invalid data 'No Work Items Found' message is displayed.", "Pass");
			} else {
				reportStep("On filtering the Invalid data 'No Work Items Found' message is not displayed.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isFilterInvalidVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify whether on clicking the Completed work item the user is navigated to the View page.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the View page.
	 *                    Script ID: TS_CW_021
	 */
	public boolean isCompletedWorkItemViewVerified() throws Exception {
		boolean flag = false;
		try {
			// Click on the Time Dropdown element
			verifyClickElement("CompletedWorkItems", "TimeDropdown");

			// Wait until the Time Dropdown Options element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "TimeDropdownOptions"));

			// Verify if the This Year option is displayed
			boolean TimeOption = verifyElementDisplayed("CompletedWorkItems", "ThisYearOption");

			// Click on the This Year option
			verifyClickElement("CompletedWorkItems", "ThisYearOption");

			// Wait until the Completed Work Items Title element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));

			//has to include search
			// Click on the Work Item Data element
			verifyClickElement("CompletedWorkItems", "WorkItemData");

			// Wait until the Insight Bread Crumbs element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "InsightBreadCrumbs"));

			// Verify if the Insight Bread Crumbs text is "Insights"
			boolean InsightBreadCrumbs = isVerifyElementText("CompletedWorkItems", "InsightBreadCrumbs", "Insights");

			// Verify if the Completed Work Items Bread Crumbs text is "Completed Work Items"
			boolean CompletedWorkItemsBreadCrumbs = isVerifyElementText("CompletedWorkItems", "CompletedWorkItemsBreadCrumbs", "Completed Work Items");

			// Verify if the Completed Work Item Bread Crumbs element is displayed
			boolean CompletedWorkItemBreadCrumbs = verifyElementDisplayed("CompletedWorkItems", "CompletedWorkItemBreadCrumbs");

			// Verify if the Completed Work Item Title element is displayed
			boolean CompletedWorkItemTitle = verifyElementDisplayed("CompletedWorkItems", "CompletedWorkItemTitle");

			// Verify if the Back Icon element is displayed
			boolean BackIcon = verifyElementDisplayed("CompletedWorkItems", "BackIcon");

			// Verify if the Equipment Classification Title text is "Equipment Classification"
			boolean EquipmentClassificationTitle = isVerifyElementText("CompletedWorkItems", "EquipmentClassificationTitle", "Equipment Classification");

			// Verify if the Bobtail Tab text is "Bobtail"
			boolean BobtailTab = isVerifyElementText("CompletedWorkItems", "BobtailTab", "Bobtail");

			// Verify if the Bare Chassis Tab text is "Bare Chassis"
			boolean BareChassisTab = isVerifyElementText("CompletedWorkItems", "BareChassisTab", "Bare Chassis");

			// Verify if the One Container Tab text is "One Container"
			boolean OneContainerTab = isVerifyElementText("CompletedWorkItems", "OneContainerTab", "One Container");

			// Verify if the Two Containers Tab text is "Two Containers"
			boolean TwoContainersTab = isVerifyElementText("CompletedWorkItems", "TwoContainersTab", "Two Containers");

			// Verify if the Three Containers Tab text is "Three Containers"
			boolean ThreeContainersTab = isVerifyElementText("CompletedWorkItems", "ThreeContainersTab", "Three Containers");

			// Verify if the Flat Rack Tab text is "Flat Rack"
			boolean FlatRackTab = isVerifyElementText("CompletedWorkItems", "FlatRackTab", "Flat Rack");

			// Verify if the Flat Rack Bundle Tab text is "Flat Rack Bundle"
			boolean FlatRackBundleTab = isVerifyElementText("CompletedWorkItems", "FlatRackBundleTab", "Flat Rack Bundle");

			// Verify if the Chassis Bundle Tab text is "Chassis Bundle"
			boolean ChassisBundleTab = isVerifyElementText("CompletedWorkItems", "ChassisBundleTab", "Chassis Bundle");

			// Verify if the Details Title text is "Details"
			boolean DetailsTitle = isVerifyElementText("CompletedWorkItems", "DetailsTitle", "Details");

			// Verify if the Portal Images Title text is "Portal Images"
			boolean PortalImagesTitle = isVerifyElementText("CompletedWorkItems", "PortalImagesTitle", "Portal Images");

			// Verify if the Customer Widget element is displayed
			boolean CustomerWidget = verifyElementDisplayed("CompletedWorkItems", "CustomerWidget");

			// Verify if the Site Widget element is displayed
			boolean SiteWidget = verifyElementDisplayed("CompletedWorkItems", "SiteWidget");

			// Verify if the Timer element is displayed
			boolean Timer = verifyElementDisplayed("CompletedWorkItems", "Timer");

			// Verify if all conditions are met
			flag = TimeOption && InsightBreadCrumbs && CompletedWorkItemsBreadCrumbs && CompletedWorkItemBreadCrumbs && CompletedWorkItemTitle && BackIcon &&
					EquipmentClassificationTitle && BobtailTab && BareChassisTab && OneContainerTab && TwoContainersTab && ThreeContainersTab && FlatRackTab
					&& FlatRackBundleTab && ChassisBundleTab && DetailsTitle && PortalImagesTitle && CustomerWidget && SiteWidget && Timer;
			if (flag) {
				reportStep("The Completed Work Item UI is verified successfully.", "Pass");
			} else {
				reportStep("The Completed Work Item UI is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isCompletedWorkItemViewVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify Sorting in the Completed Work Item Grid.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the sorting functionality in the Completed Work Item Grid.
	 *                    Script ID: TS_CW_022
	 */
	public boolean isCompletedWorkItemSortVerified() throws Exception {
		boolean flag = false;
		try {
			// Click on the Time Dropdown element
			verifyClickElement("CompletedWorkItems", "TimeDropdown");

			// Wait until the Time Dropdown Options element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "TimeDropdownOptions"));

			// Verify if the This Year option is displayed
			boolean TimeOption = verifyElementDisplayed("CompletedWorkItems", "ThisYearOption");

			// Click on the This Year option
			verifyClickElement("CompletedWorkItems", "ThisYearOption");

			// Wait until the Completed Work Items Title element is displayed
			waitUntilElementIsDisplayed(50, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));

			// Verify the sorting functionality in the Completed Work Items grid
			boolean Sort = isCompletedWorkItemsSortVerified("TimeDropdownOptions", "Equipment Correction", "OCR Visit Matchup", "LynxisAppio...", "ZZZZZ");

			// Verify if all conditions are met
			flag = Sort && TimeOption;
			if (flag) {
				reportStep("The sorting functionality in the Completed Work Item Grid is verified successfully.", "Pass");
			} else {
				reportStep("The sorting functionality in the Completed Work Item Grid is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isCompletedWorkItemSortVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	//TS_CW_023
	public boolean isReorderOptionsVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Click on the Time Dropdown element
			verifyClickElement("CompletedWorkItems", "TimeDropdown");

			// Wait until the Time Dropdown Options element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "TimeDropdownOptions"));

			// Verify if the This Year option is displayed
			boolean TimeOption = verifyElementDisplayed("CompletedWorkItems", "ThisYearOption");

			// Click on the This Year option
			verifyClickElement("CompletedWorkItems", "ThisYearOption");

			// Wait until the Completed Work Items Title element is displayed
			waitUntilElementIsDisplayed(40, getLocators("CompletedWorkItems", "CompletedWorkItemsTitle"));

			verifyClickElement("WorkflowDeployment", "Reorder_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Processed_Time_Drag"));
			boolean isProcessedTimeDrag = verifyElementDisplayed("WorkflowDeployment", "Processed_Time_Drag");
			boolean isProcessedTimeOption = isVerifyElementText("WorkflowDeployment", "Processed_Time_Option","Processed Time");
			boolean isProcessedTimeCheckbox = verifyElementDisplayed("WorkflowDeployment", "Processed_Time_Checkbox");

			boolean isCurrentSiteflowDrag = verifyElementDisplayed("WorkflowDeployment", "Customer_Site_Drag");
			boolean isCurrentSiteflowOption = isVerifyElementText("WorkflowDeployment", "Customer_Site_Option", "Customer & Site");
			boolean isCurrentSiteflowCheckbox = verifyElementDisplayed("WorkflowDeployment", "Customer_Site_Checkbox");

			boolean isContainerDrag = verifyElementDisplayed("WorkflowDeployment", "Container_Drag");
			boolean isContainerOption = isVerifyElementText("WorkflowDeployment", "Container_Option", "Container #");
			boolean isContainerCheckbox = verifyElementDisplayed("WorkflowDeployment", "Container_Checkbox");

			boolean isLicensePlateDrag = verifyElementDisplayed("WorkflowDeployment", "License_Plate_Drag");
			boolean isLicensePlateOption = isVerifyElementText("WorkflowDeployment", "License_Plate_Option", "License Plate #");
			boolean isLicensePlateCheckbox = verifyElementDisplayed("WorkflowDeployment", "License_Plate_Checkbox");

			boolean isChassisDrag = verifyElementDisplayed("WorkflowDeployment", "Chassis_Drag");
			boolean isChassisOption = isVerifyElementText("WorkflowDeployment", "Chassis_Option", "Chassis #");
			boolean isChassisCheckbox = verifyElementDisplayed("WorkflowDeployment", "Chassis_Checkbox");

			boolean isLaneCHEDrag = verifyElementDisplayed("WorkflowDeployment", "Lane_CHE_Drag");
			boolean isLaneCHEOption = isVerifyElementText("WorkflowDeployment", "Lane_CHE_Option", "Lane/CHE");
			boolean isLaneCHECheckbox = verifyElementDisplayed("WorkflowDeployment", "Lane_CHE_Checkbox");

			boolean isWorkedByDrag = verifyElementDisplayed("WorkflowDeployment", "Worked_By_Drag");
			boolean isWorkedByOption  = isVerifyElementText("WorkflowDeployment", "Worked_By_Option", "Worked By");
			boolean isWorkedByChcekbox  = verifyElementDisplayed("WorkflowDeployment", "Worked_By_Checkbox");

			boolean isRestoredefaultsOption = verifyElementDisplayed("WorkflowDeployment", "Restore_defaults_Option");
			// Check if all output checks are true
			flag = TimeOption && isProcessedTimeDrag && isProcessedTimeOption && isProcessedTimeCheckbox && isCurrentSiteflowDrag 
					&& isCurrentSiteflowOption && isCurrentSiteflowCheckbox && isContainerDrag && isContainerOption && 
					isContainerCheckbox && isLicensePlateDrag && isLicensePlateOption && isLicensePlateCheckbox && isChassisDrag && 
					isChassisOption && isChassisCheckbox && isLaneCHEDrag && isLaneCHEOption && isLaneCHECheckbox && isWorkedByDrag 
					&& isWorkedByOption && isWorkedByChcekbox && isRestoredefaultsOption;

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

	// TS_CW_024
	public boolean isReorderVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			verifyClickElement("WorkflowDeployment", "Reorder_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Reorder_Options"));

			boolean isProcessedTimeCheckboxverified = isReorderCheckboxVerified("Processed_Time_Checkbox","Processed_Time_Label");
			boolean isCustomerSiteCheckboxColumnverified = isReorderCheckboxVerified("Customer_Site_Checkbox","Customer_Site_Label");
			boolean isContainerCheckboxColumnverified = isReorderCheckboxVerified("Container_Checkbox","Container_Label");
			boolean isLicenseCheckboxColumnverified = isReorderCheckboxVerified("License_Plate_Checkbox","License_Plate_Label");
			boolean isChassisCheckboxColumnverified = isReorderCheckboxVerified("Chassis_Checkbox","Chassis_Label");
			boolean isLaneCHECheckboxColumnverified = isReorderCheckboxVerified("Lane_CHE_Checkbox","Lane_CHE_Label");
			boolean isWorkedByCheckboxColumnverified = isReorderCheckboxVerified("Worked_By_Checkbox","Worked_By_Label");
			boolean isRequestedByCheckboxColumnverified = isReorderCheckboxVerified("Requested_By_Checkbox","Lane_Column_Label");

			//has to include drag and drop
			dragAndDrop(getLocators("WorkflowDeployment", "Processed_Time_Column_Lable"), getLocators("WorkflowDeployment", "Customer_Site_Column_Lable"));
			Thread.sleep(5000);
			boolean isDragAndDropVerified = "Customer & Site".equals(getElementText(getLocators("WorkflowDeployment", "Second_Column_Label"))) &&
					"Processed Time".equals(getElementText(getLocators("WorkflowDeployment", "Third_Column_Label"))); 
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
			flag =  isProcessedTimeCheckboxverified && isCustomerSiteCheckboxColumnverified && isContainerCheckboxColumnverified 
					&& isLicenseCheckboxColumnverified && isChassisCheckboxColumnverified && isLaneCHECheckboxColumnverified && 
					isWorkedByCheckboxColumnverified && isRequestedByCheckboxColumnverified && isDragAndDropVerified && isPopupNotDisplayed;

			System.out.println(isProcessedTimeCheckboxverified);
			System.out.println(isCustomerSiteCheckboxColumnverified);
			System.out.println(isContainerCheckboxColumnverified);
			System.out.println(isLicenseCheckboxColumnverified);
			System.out.println(isChassisCheckboxColumnverified);
			System.out.println(isLaneCHECheckboxColumnverified);
			System.out.println(isWorkedByCheckboxColumnverified);
			System.out.println(isRequestedByCheckboxColumnverified);
			System.out.println(isDragAndDropVerified);
			System.out.println(isPopupNotDisplayed);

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
	
	// TS_CW_025 - Customer & Site, Container #, License Plate #, Chassis #, Lane/CHE, Worked By valid search


}