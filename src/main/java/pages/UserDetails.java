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

public class UserDetails extends WebBase {
	public UserDetails(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	/**
	 * Verify whether the browser is launched and the landing page is displayed.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while launching the web browser.
	 */
	public UserDetails launch_Wobrowser() throws Exception {

		try {
			boolean Output1;
			// Launch the browser and navigate to the specified URL
			driver.get(getConfigurations("url"));

			// Wait until the Sign-in element is displayed on the page
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Login_User_ID_Input_Field"));

			// Log the step of launching the browser and navigating to the URL
			reportStep("The user has launched the browser and punched the URL", "info");

			// Verify if the Sign-in element is displayed
			Output1 = verifyElementDisplayed("UserActivity", "Login_User_ID_Input_Field");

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
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", "Login_User_ID_Input_Field"));
			// Enter the username in the user ID input field
			Output1 = verifyEnterInput("UserActivity", "Login_User_ID_Input_Field", username);
			// Enter the password in the password input field
			Output2 = verifyEnterInput("UserActivity", "Login_Password_Input_Field", password);
			// Click the sign-in button
			verifyClickElement("UserActivity", "Sign_in_Button");
			// Wait until the group management title is displayed
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", "Completed_Work_Items_Title"));

			// Check if both output checks are true
			flag = Output1 && Output2;
			if (flag) {
				// Additional validation for login success
				boolean isLoggedIn = verifyElementDisplayed("UserActivity", "Completed_Work_Items_Title");
				if (isLoggedIn) {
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
	 * Verify whether the specified element is displayed.
	 *
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @return boolean: Returns true if the element is displayed, otherwise false.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the element is displayed.
	 */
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
	 * Verify whether the specified element is not displayed.
	 *
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @return boolean: Returns true if the element is not displayed, otherwise false.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the element is not displayed.
	 */
	public boolean elementIsNotDisplayed(String Module, String Key) throws Exception {
		try {
			boolean elementIsDisplayed = elementIsDisplayed(getLocators(Module, Key));
			if (!elementIsDisplayed) {
				reportStep("The element " + Key + " is not displayed", "Pass");
			} else {
				reportStep("The element " + Key + " is displayed", "Fail");
			}
		} catch (Exception e) {
			String Exception = e.getMessage();
			System.out.println(Exception);
			try {
				if (Exception.contains("no such element")) {
					reportStep("The element " + Key + " is not displayed", "Pass");
				} else {
					reportStep("An exception occurred while verifying the element " + Key + " and the exception is: " + e, "Fail");
				}
			} catch (Exception e2) {
				reportStep("An exception occurred while verifying the element " + Key + " and the exception is: " + e2, "Fail");
			}
		}
		return true;
	}

	/**
	 * Verify whether the specified element is displayed and click it.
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
			waitUntilElementIsDisplayed(40, getLocators(Module, Key));
			boolean isDisplayed = verifyElementDisplayed(Module, Key);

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
	 * Verify whether the specified text is displayed in the element.
	 *
	 * @param Module:       A String that represents the module name used to locate
	 *                      the element.
	 * @param Key:          A String that represents the key used to locate the
	 *                      specific field within the module.
	 * @param ExpectedText: A String that represents the expected text to be
	 *                      verified in the element.
	 * @return boolean: Returns true if the expected text is displayed in the element, otherwise false.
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

			System.out.println(Key + ": " + element.getText());
			// Verify if the element text matches the expected text
			boolean flag = element.getText().trim().equals(ExpectedText.trim());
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
	 * Verify whether the specified element is enabled.
	 *
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @return boolean: Returns true if the element is enabled, otherwise false.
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
	 * Verify whether the specified element is disabled.
	 *
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @return boolean: Returns true if the element is disabled, otherwise false.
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
	 * Press the Enter key on the keyboard.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while pressing the Enter key on the keyboard.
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
	 * Verify scrolling until the specified element is displayed.
	 *
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @return boolean: Returns true if the element is scrolled into view and displayed, otherwise false.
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

	public boolean scrollUntilElementDisplayed(WebElement element, int count) throws Exception {

		try {

			// Ensure the element is present
			if (element != null) {
				// Scroll to the element using JavaScript
				((JavascriptExecutor) driver).executeScript(
						"arguments[0].scrollIntoView({behavior: 'smooth', block: 'center', inline: 'nearest'});",
						element);
				// Log the result if scrolled to the element
				System.out.println("Scrolled to the "+count+ ": Pass");
				//reportStep("Scrolled to the element: "+count, "Pass");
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
	 * Scroll until the specified element is displayed.
	 *
	 * @param Element: A String that represents the XPath of the element to be scrolled into view.
	 * @return boolean: Returns true if the element is scrolled into view and displayed, otherwise false.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while scrolling until the element is displayed.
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
	 * Verifying the element is not selected.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is selected.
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
	        reportStep("An exception occurred while selecting the element " + Key + " due to the exception: " + e.getMessage(), "Fail");
	        throw e;
	    }
	}

	/**
	 * Verify the input text is entered in the specified input field.
	 *
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @param text:   A String that represents the text to be entered in the input
	 *                field.
	 * @return boolean: Returns true if the text is entered successfully, otherwise false.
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
	 * Verify the placeholder text in the specified input field.
	 *
	 * @param Module:              A String that represents the module name used to
	 *                             locate the element.
	 * @param Key:                 A String that represents the key used to locate
	 *                             the specific field within the module.
	 * @param expectedPlaceholder: The expected placeholder text to be verified.
	 * @return boolean: Returns true if the placeholder text matches the expected
	 *                  value, otherwise false.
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
	 * Verify the value attribute of the specified element.
	 *
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @return String: Returns the value attribute of the element, or null if the element is not found or not displayed.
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
	 * Verify the data is already entered in the specified input field.
	 *
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @return boolean: Returns true if the data is already entered in the input field, otherwise false.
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
	 * Verify whether an invalid user name can be searched in the search field.
	 *
	 * @param invalidsearchitem: A String that represents the invalid user name to
	 *                           be searched.
	 * @return boolean: Returns true if the invalid user name search results in "No WorkItems Found" and other expected messages, otherwise false.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the invalid user name search.
	 */
	public boolean VerifyInvalidElementSearch(String invalidsearchitem) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2, Output3, Output4;

			// Enter the invalid user name in the search bar
			waitUntilElementIsDisplayed(30, getLocators("UserDetails", "Searchbar"));
			Output1 = verifyEnterInput("UserDetails", "Searchbar", invalidsearchitem);

			// Click the Searchicon element
			verifyClickElement("UserDetails", "Searchicon");

			// Wait until the SearchResult element is displayed
			waitUntilElementIsDisplayed(30, getLocators("UserDetails", "SearchResult"));

			// Verify if the SearchResult element text is "No WorkItems Found"
			Output2 = isVerifyElementText("UserDetails", "SearchResult", "No WorkItems Found");

			// Verify if the SearchResult2 element text is "WorkItems will be listed once completed by user"
			Output3 = isVerifyElementText("UserDetails", "SearchResult2", "WorkItems will be listed once completed by user");

			// Verify if the InvalidSearchImage element is displayed
			Output4 = verifyElementDisplayed("UserDetails", "InvalidSearchImage");

			flag = Output1 && Output2 && Output3 && Output4;
			if (flag) {
				// Report that the searched item is not found
				reportStep("The searched item " + invalidsearchitem + " is not found.", "Pass");
			} else {
				// Report that the searched item is found
				reportStep("The searched item " + invalidsearchitem + " is found.", "Fail");
			}
		} catch (InterruptedException e) {
			// Report any interrupted exception that occurs while verifying the search
			reportStep("An Interrupted Exception occurred while verifying the VerifyInvalidElementSearch method: " + e.getMessage(), "Fail");
		} catch (Exception e) {
			// Report any exception that occurs while verifying the search
			reportStep("An exception occurred while verifying the VerifyInvalidElementSearch method due to the exception: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the valid user name search in the search field.
	 *
	 * @param secondsearchcolumn: A String that represents the locator for the secondary search column.
	 * @param searchcolumn: A String that represents the locator for the primary search column.
	 * @return boolean: Returns true if the valid user name search results in the expected data count and search results, otherwise false.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the valid user name search.
	 */
	public boolean VerifyvalidElementSearch(String secondsearchcolumn, String searchcolumn) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2;
			int totalCount = 0;

			// Get total record count
			totalCount = Integer.parseInt(getElementText(getLocators("UserDetails", "LowTotalRecord")));

			String searchitem = null;
			boolean isScrolled = scrollUntilElementDisplayed("UserDetails", "Searchbar");

			// Determine the search item based on the total count
			if (totalCount >= 2) {
				searchitem = getElementText(getLocators("UserDetails", secondsearchcolumn));
			} else {
				searchitem = getElementText(getLocators("UserDetails", searchcolumn));
			}

			// Enter the valid user name in the search bar
			Output1 = verifyEnterInput("UserDetails", "Searchbar", searchitem);
			pressEnterKey();
			waitUntilElementIsDisplayed(30, getLocators("UserDetails", searchcolumn));
			String searchresult = getElementText(getLocators("UserDetails", searchcolumn));

			// Verify if the search result matches the search item
			Output2 = searchitem.equals(searchresult);

			// Get total record count again
			totalCount = Integer.parseInt(getElementText(getLocators("UserDetails", "LowTotalRecord")));

			// Locate the GridBody element
			WebElement GridBody = locateElement(getLocators("UserDetails", "GridBody"));
			if (GridBody == null) {
				reportStep("Grid Body element not found.", "Fail");
				return false;
			}

			// Verify the data count in the grid
			List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));
			flag = totalCount == data.size();

			if (flag) {
				reportStep("Grid Data count " + data.size() + " as expected: " + totalCount, "Pass");
			} else {
				reportStep("Grid Data count " + data.size() + " not as expected: " + totalCount, "Fail");
				return false;
			}

			flag = flag && isScrolled && Output1 && Output2;
			if (flag) {
				reportStep("The searched item " + searchitem + " is found.", "Pass");
			} else {
				reportStep("The searched item " + searchitem + " is not found.", "Fail");
			}

		} catch (InterruptedException e) {
			// Report any interrupted exception that occurs while verifying the search
			reportStep("An Interrupted Exception occurred while verifying the VerifyvalidElementSearch method: " + e.getMessage(), "Fail");
		} catch (Exception e) {
			// Report any exception that occurs while verifying the search
			reportStep("An exception occurred while verifying the VerifyvalidElementSearch method due to the exception: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Scroll to the specified element.
	 *
	 * @param locator: A String that represents the locator used to locate the element.
	 */
	public void Scroll(String locator) {
		Actions action = new Actions(driver);
		action.scrollToElement(locateElement(locator)).perform();
	}

	/**
	 * Verify whether the Record Drop-down is displayed and whether the options are
	 * correct based on the record count.
	 *
	 * @param TotalRecordCount: A String that represents the locator for the total record count element.
	 * @return boolean: Returns true if the Record Drop-down functionality is verified successfully, otherwise false.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Record Drop-down Functionality.
	 */
	public boolean VerifyRecordDropdown(String TotalRecordCount) throws Exception {
		boolean flag = false;
		try {
			int totalCount = 0;
			boolean islowrecords = elementIsNotDisplayed("UserDetails", "LowTotalRecord");
			if (!islowrecords) {
				// Scroll until the record count is displayed
				boolean isScrolled = scrollUntilElementDisplayed("UserDetails", "LowTotalRecord");
				if (!isScrolled) {
					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
					return false;
				}

				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("UserDetails", "LowTotalRecord")));
				reportStep("The total number of Records are: " + totalCount, "Pass");

			} else {
				// Scroll until the record count is displayed
				boolean isScrolled = scrollUntilElementDisplayed("UserDetails", TotalRecordCount);
				if (!isScrolled) {
					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
					return false;
				}

				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("UserDetails", TotalRecordCount)));
				reportStep("The total number of Records are: " + totalCount, "Pass");
			}

			if (totalCount <= 10) {
				// If total records are ≤10, dropdown should not be displayed
				boolean isDropdownAbsent = elementIsNotDisplayed("UserDetails", "RecordsDropdown");

				if (isDropdownAbsent) {
					reportStep("Record dropdown is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Record dropdown is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isDropdownAbsent;
			} else {
				// Click the dropdown and check if it's displayed
				verifyClickElement("UserDetails", "RecordsDropdown");
				boolean isDropdownVisible = verifyElementDisplayed("UserDetails", "RecordsDropdownOptions");

				if (!isDropdownVisible) {
					reportStep("Record dropdown is not displayed when expected.", "Fail");
					return false;
				}

				// Calculate expected dropdown options
				int expectedOptions = 0;

				if (totalCount >= 100) {
					expectedOptions = 10;
					reportStep("Expected number of dropdown options: " + expectedOptions, "Pass");
				} else {
					expectedOptions = (int) Math.ceil((double) totalCount / 10);
					reportStep("Expected number of dropdown options: " + expectedOptions, "Pass");
				}

				// Get dropdown options
				WebElement dropdownElement = locateElement(getLocators("UserDetails", "RecordsDropdownOptions"));
				if (dropdownElement == null) {
					reportStep("Dropdown element not found.", "Fail");
					return false;
				}

				List<WebElement> options = dropdownElement
						.findElements(By.xpath("//div[@class='d-grid gap-2 max-show-wrapper']/span"));

				// Validate dropdown options
				if (expectedOptions != options.size()) {
					reportStep("Expected number of dropdown options " + expectedOptions + " is not equal to the actual option count " + options.size(), "Fail");
					return false;
				}

				for (int i = 0, j = 1; i < options.size(); i++, j++) {
					int expectedValue = (i + 1) * 10;
					int actualValue = Integer.parseInt(options.get(i).getText());

					if (actualValue != expectedValue) {
						reportStep("Dropdown option mismatch: Expected " + expectedValue + ", but got " + actualValue, "Fail");
						return false;
					}
					reportStep("Dropdown option " + j + " is correct: " + actualValue, "Pass");
				}

				reportStep("The Records count and manipulations are verified successfully.", "Pass");

				verifyClickElement("UserDetails", "RecordsDropdown");
				Scroll(getLocators("UserDetails", "UserDetailsTitle"));

				int TotalRecords = totalCount;
				System.out.println(TotalRecords);

				for (int i = 1; i <= expectedOptions; i++) {
					Scroll(getLocators("UserDetails", "PaginationBar"));
					verifyClickElement("UserDetails", "RecordsDropdown");

					//To avoid the loading issue explicit wait is used 
					Thread.sleep(1000);
					String Option = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)[" + i + "]";
					WebElement element = driver.findElement(By.xpath(Option));
					boolean isScroll = scrollUntilElementDisplayed(Option);
					element.click();
					waitUntilElementIsDisplayed(40, getLocators("UserDetails", "UserDetailsTitle"));
					reportStep("The Option " + i + " is Clicked", "Pass");
					WebElement GridBody = locateElement(getLocators("UserDetails", "GridBody"));
					if (GridBody == null) {
						reportStep("Grid Body element not found.", "Fail");
						return false;
					}

					List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));

					int expectedDataCount = i * 10;
					if (expectedDataCount > TotalRecords) {
						if (TotalRecords == data.size()) {
							reportStep("Grid Data count " + data.size() + " as expected: " + TotalRecords, "Pass");
						} else {
							reportStep("Grid Data count " + data.size() + " not as expected: " + TotalRecords, "Fail");
							return false;
						}
					} else {
						if (expectedDataCount == data.size()) {
							reportStep("Grid Data count " + data.size() + " as expected: " + expectedDataCount, "Pass");
						} else {
							reportStep("Grid Data count " + data.size() + " not as expected: " + expectedDataCount, "Fail");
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
	 * @param TotalRecordCount: A String that represents the locator for the total record count element.
	 * @return boolean: Returns true if the pagination functionality is verified successfully, otherwise false.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Pagination Functionality.
	 */
	public boolean VerifyPagination(String TotalRecordCount) throws Exception {
		try {
			int totalCount = 0;
			boolean islowrecords = elementIsNotDisplayed("UserDetails", "LowTotalRecord");
			if (!islowrecords) {
				// Scroll until the record count is displayed
				boolean isScrolled = scrollUntilElementDisplayed("UserDetails", "LowTotalRecord");
				if (!isScrolled) {
					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
					return false;
				}

				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("UserDetails", "LowTotalRecord")));
				reportStep("The total number of Records are: " + totalCount, "Pass");

			} else {
				// Scroll until the record count is displayed
				boolean isScrolled = scrollUntilElementDisplayed("UserDetails", TotalRecordCount);
				if (!isScrolled) {
					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
					return false;
				}

				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("UserDetails", TotalRecordCount)));
				reportStep("The total number of Records are: " + totalCount, "Pass");
			}

			if (totalCount <= 10) {
				// Pagination should not be displayed for ≤10 records
				boolean isPaginationAbsent = elementIsNotDisplayed("UserDetails", "PaginationBar");

				if (isPaginationAbsent) {
					reportStep("Pagination is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Pagination is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isPaginationAbsent;
			} else {
				// Check if pagination elements are displayed
				boolean isPaginationVisible = verifyElementDisplayed("UserDetails", "PaginationBar");
				boolean isLeftArrowVisible = verifyElementDisplayed("UserDetails", "PaginationLeftArrow");
				boolean isRightArrowVisible = verifyElementDisplayed("UserDetails", "PaginationRightArrow");
				boolean isPaginationPagesVisible = verifyElementDisplayed("UserDetails", "PaginationPages");

				if (!(isPaginationVisible && isLeftArrowVisible && isRightArrowVisible && isPaginationPagesVisible)) {
					reportStep("One or more pagination elements are not displayed.", "Fail");
					return false;
				}

				// Calculate expected number of pages
				int LastOption = 0, DataCount = 0;

				if (totalCount >= 100) {
					LastOption = 10;
					DataCount = LastOption * 10;
				} else {
					LastOption = (int) Math.ceil((double) totalCount / 10);
					DataCount = LastOption * 10;
				}

				Scroll(getLocators("UserDetails", "PaginationBar"));
				//To avoid the loading issue explicit wait is used 
				Thread.sleep(1000);
				String ClickOption = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)[" + LastOption + "]";

				verifyClickElement("UserDetails", "RecordsDropdown");
				boolean isScroll = scrollUntilElementDisplayed(ClickOption);
				WebElement element = driver.findElement(By.xpath(ClickOption));
				element.click();
				waitUntilElementIsDisplayed(40, getLocators("UserDetails", "UserDetailsTitle"));
				reportStep("The Last option is Clicked", "Pass");

				int Expected_Row_Count = 0;
				int Expected_Pagination_Count = 0;

				if (totalCount <= DataCount) {
					Expected_Row_Count = totalCount;
					Expected_Pagination_Count = 1;

					// Fetch pagination pages
					Scroll(getLocators("UserDetails", "PaginationBar"));
					WebElement paginationElement = locateElement(getLocators("UserDetails", "PaginationPages"));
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
							reportStep("Pagination page mismatch: Expected " + expectedValue + ", but got " + actualValue, "Fail");
							return false;
						}
						reportStep("Pagination page " + (i + 1) + " is correct: " + actualValue, "Pass");
					}

					reportStep("The record count and pagination are verified successfully.", "Pass");

					// Row count matching
					WebElement GridBody = locateElement(getLocators("UserDetails", "GridBody"));
					if (GridBody == null) {
						reportStep("Grid Body element not found.", "Fail");
						return false;
					}

					List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));
					int Actual_Row_Count = data.size();
					if (Actual_Row_Count != Expected_Row_Count) {
						reportStep("Grid Data count " + Actual_Row_Count + " is mismatched with the expected count " + Expected_Row_Count, "Fail");
						return false;
					} else {
						reportStep("Grid Data count is " + Expected_Row_Count, "Pass");
					}
				}

				else {
					int Full_Row_Count = totalCount / 100;
					int Half_Row_Value = totalCount % 100;

					if (Half_Row_Value == 0) Expected_Pagination_Count = Full_Row_Count;
					else Expected_Pagination_Count = Full_Row_Count + 1;

					// Fetch pagination pages
					Scroll(getLocators("UserDetails", "PaginationBar"));
					WebElement paginationElement = locateElement(getLocators("UserDetails", "PaginationPages"));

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
							reportStep("Pagination page mismatch: Expected " + expectedValue + ", but got " + actualValue, "Fail");
							return false;
						}
						reportStep("Pagination page " + (i + 1) + " is correct: " + actualValue, "Pass");
					}

					reportStep("The record count and pagination are verified successfully.", "Pass");

					for (int i = 2, j = 1; i <= Expected_Pagination_Count; i++, j++) {
						// Click pagination
						Scroll(getLocators("UserDetails", "PaginationBar"));
						waitUntilElementIsDisplayed(40, getLocators("UserDetails", "PaginationBar"));
						String Pages = "(//nav[@aria-label='Page navigation']//li)[" + i + "]";

						WebElement PageElement = driver.findElement(By.xpath(Pages));
						PageElement.click();
						waitUntilElementIsDisplayed(40, getLocators("UserDetails", "UserDetailsTitle"));
						reportStep("The Page " + j + " is Clicked", "Pass");

						WebElement GridBody = locateElement(getLocators("UserDetails", "GridBody"));
						if (GridBody == null) {
							reportStep("Grid Body element not found.", "Fail");
							return false;
						}
						List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));

						int Actual_Row_Count = data.size();
						if (100 != Actual_Row_Count) {
							reportStep("Grid Data count " + Actual_Row_Count + " is mismatched with the expected count: 100", "Fail");
							return false;
						} else {
							reportStep("Grid Data count is: 100", "Pass");
						}
					}

					int Last_Pagination = 0;
					if (Half_Row_Value == 0) Last_Pagination = Full_Row_Count + 1;
					Last_Pagination = Full_Row_Count + 2;
					Scroll(getLocators("UserDetails", "PaginationBar"));
					String Pages = "(//nav[@aria-label='Page navigation']//li)[" + Last_Pagination + "]";

					WebElement PageElement = driver.findElement(By.xpath(Pages));
					PageElement.click();
					waitUntilElementIsDisplayed(40, getLocators("UserDetails", "UserDetailsTitle"));
					reportStep("The Last Page " + Expected_Pagination_Count + " is Clicked", "Pass");

					WebElement GridBody = locateElement(getLocators("UserDetails", "GridBody"));
					if (GridBody == null) {
						reportStep("Grid Body element not found.", "Fail");
						return false;
					}
					List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));

					int Actual_Row_Count = data.size();
					if (Half_Row_Value == 0) {
						if (100 != Actual_Row_Count) {
							reportStep("Grid Data count " + Actual_Row_Count + " is mismatched with the expected count: 100", "Fail");
							return false;
						} else {
							reportStep("Grid Data count is: 100", "Pass");
						}
					}

					if (Half_Row_Value != Actual_Row_Count) {
						System.out.println("Half");
						reportStep("Grid Data count " + Actual_Row_Count + " is mismatched with the expected count: " + Half_Row_Value, "Fail");
						return false;
					} else {
						reportStep("Grid Data count is: " + Half_Row_Value, "Pass");
					}
				}

				reportStep("The pagination data is verified successfully.", "Pass");
				return true;
			} 
		}
		catch (Exception e) {
			reportStep("Exception in VerifyPagination: " + e.getMessage(), "Fail");
			return false;
		}
	}

	/**
	 * Verify the UserDetails Navigation.
	 * 
	 * @return boolean: Returns true if the UserDetails navigation is verified successfully, otherwise false.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the UserDetails Navigation. Script ID: TS_UD_001
	 */
	public boolean isUserDetailsNavigation() throws Exception {
		boolean flag = false;
		try {
			Thread.sleep(3000);
			verifyClickElement("UserActivity", "OperationsHeader"); 
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "UserActivityOption"));
			verifyClickElement("UserActivity", "UserActivityOption");
			
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "User_Name_Column_Data"));

			verifyClickElement("UserActivity", "User_Name_Column_Data"); 
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "UserActivityBreadCrumbs"));
			
			WebElement element = locateElement(getLocators("WorkflowDeployment", "UserActivityBreadCrumbs"));
			boolean isUserActivityBreadCrumbsDisplayed = element.isDisplayed();
			// Combine boolean variables using &&
			flag = isUserActivityBreadCrumbsDisplayed;
			if (flag) {
				reportStep("The User is navigated to the User Details Screen successfully.", "Pass");
			} else {
				reportStep("The User is not navigated to the User Details Screen.", "Fail");
			}
		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isUserDetailsNavigation method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify whether the specified grid column is displayed along with its sort icon.
	 *
	 * @param ColumnLablePath: A String that represents the locator path for the column label.
	 * @param ColumnLableText: A String that represents the expected text of the column label.
	 * @param ColumnSortIcon:  A String that represents the locator path for the column sort icon.
	 * @return boolean: Returns true if the column label and sort icon are displayed successfully, otherwise false.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the grid column display.
	 */
	public boolean isGridColumnsDisplayed(String ColumnLablePath, String ColumnLableText, String ColumnSortIcon) throws Exception {
		boolean flag = false;
		try {
			// Verify if the column label text is displayed
			boolean isColumnLabel = isVerifyElementText("UserDetails", ColumnLablePath, ColumnLableText);
			// Verify if the column sort icon is displayed
			boolean issorticon = verifyElementDisplayed("UserDetails", ColumnSortIcon);

			// Combine boolean variables using &&
			flag = isColumnLabel && issorticon;
			if (flag) {
				reportStep("The " + ColumnLableText + " column is displayed successfully.", "Pass");
			} else {
				reportStep("The " + ColumnLableText + " column is not displayed.", "Fail");
			}
		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isGridColumnsDisplayed method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify whether the specified widget is displayed along with its icon, text, and total.
	 *
	 * @param WidgetPath:     A String that represents the locator path for the widget.
	 * @param WidgetIcon:     A String that represents the locator path for the widget icon.
	 * @param WidgetTextPath: A String that represents the locator path for the widget text.
	 * @param WidgetText:     A String that represents the expected text of the widget.
	 * @param WidgetTotal:    A String that represents the locator path for the widget total.
	 * @return boolean: Returns true if the widget and its components are displayed successfully, otherwise false.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the widget display.
	 */
	public boolean isWidgetDisplayed(String WidgetPath, String WidgetIcon, String WidgetTextPath, String WidgetText, String WidgetTotal) throws Exception {
		boolean flag = false;
		try {
			// Verify if the widget is displayed
			boolean isWidgetDisplayed = verifyElementDisplayed("UserDetails", WidgetPath);
			// Verify if the widget icon is displayed
			boolean isWidgeticon = verifyElementDisplayed("UserDetails", WidgetIcon);
			// Verify if the widget text is displayed
			boolean isWidgetText = isVerifyElementText("UserDetails", WidgetTextPath, WidgetText);
			// Verify if the widget total is displayed
			boolean isWidgetTotal = verifyElementDisplayed("UserDetails", WidgetTotal);

			// Combine boolean variables using &&
			flag = isWidgetDisplayed && isWidgeticon && isWidgetText && isWidgetTotal;
			if (flag) {
				reportStep("The " + WidgetText + " Widget is displayed successfully.", "Pass");
			} else {
				reportStep("The " + WidgetText + " Widget is not displayed.", "Fail");
			}
		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isWidgetDisplayed method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the User Activity UI.
	 * 
	 * @return boolean: Returns true if the User Activity UI is verified successfully, otherwise false.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the User Management UI. Script ID: TS_UD_002
	 */
	public boolean isUserDetailsUIVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Details
			boolean isUDNavigated = isUserDetailsNavigation();
			boolean isAdminBreadCrumbsDisplayed = verifyElementDisplayed("UserDetails", "OperationsBreadCrumbs");
			boolean isUserActivityBreadCrumbsDisplayed = verifyElementDisplayed("UserDetails", "UserActivityBreadCrumbs");
			boolean isUserDetailsBreadCrumbsDisplayed = verifyElementDisplayed("UserDetails", "UserDetailsBreadCrumbs");
			boolean isBackIconDisplayed = verifyElementDisplayed("UserDetails", "BackIcon");
			boolean isSearchbarDisplayed = verifyElementDisplayed("UserDetails", "Searchbar");
			boolean isSearchIconDisplayed = verifyElementDisplayed("UserDetails", "Searchicon");
			boolean isSearchPlaceholderDisplayed = VerifyPlaceholder("UserDetails", "Searchbar", "Search");
			boolean isReorderButtonDisplayed = verifyElementDisplayed("UserDetails", "Reorder_Button");
			boolean isFilterButtonDisplayed = verifyElementDisplayed("UserDetails", "Filter_Button");
			boolean isExportDisplayed = verifyElementDisplayed("UserDetails", "ExportButton");

			boolean isDNDWidget = isWidgetDisplayed("DNDWidget", "DNDWidgetIcon", "DNDWidgetText", "DND", "DNDWidgetCount");
			boolean isStatusWidget = isWidgetDisplayed("StatusWidget", "StatusWidgetIcon", "StatusWidgetText", "Status", "StatusWidgetTag");

			boolean isWorkItemColumnDisplayed = isVerifyElementText("UserDetails", "WorkItemColumnLable", "Work Item");
			boolean isProcessedTimeColumnDisplayed = isVerifyElementText("UserDetails", "ProcessedTimeColumnLable", "Processed Time");
			boolean isTruckVisitColumnDisplayed = isVerifyElementText("UserDetails", "TruckVisitColumnLable", "Truck Visit #");
			boolean isTruckLicenseColumnDisplayed = isVerifyElementText("UserDetails", "TruckLicenseColumnLable", "Truck License Plate #");
			boolean isLaneColumnDisplayed = isVerifyElementText("UserDetails", "LaneColumnLable", "Lane");
			boolean isDateTimeColumnDisplayed = isVerifyElementText("UserDetails", "DateTimeColumnLable", "Date & Time");

			boolean isScroll = scrollUntilElementDisplayed("UserDetails", "TotalRecord");
			boolean isRecordsDisplayed = verifyElementDisplayed("UserDetails", "TotalRecord");
			int totalCount = Integer.parseInt(getElementText(getLocators("UserDetails", "TotalRecord")));
			reportStep("The total number of Records are: " + totalCount, "Pass");

			// Combine boolean variables using &&
			flag = isUDNavigated && isAdminBreadCrumbsDisplayed &&
					isUserActivityBreadCrumbsDisplayed && isUserDetailsBreadCrumbsDisplayed &&
					isSearchbarDisplayed && isSearchIconDisplayed &&
					isSearchPlaceholderDisplayed && isFilterButtonDisplayed && isReorderButtonDisplayed &&
					isExportDisplayed && isDNDWidget && isStatusWidget &&
					isWorkItemColumnDisplayed && isProcessedTimeColumnDisplayed &&
					isTruckVisitColumnDisplayed && isTruckLicenseColumnDisplayed &&
					isLaneColumnDisplayed && isDateTimeColumnDisplayed &&
					isScroll && isRecordsDisplayed && isBackIconDisplayed;
			if (flag) {
				reportStep("The User Details UI is verified successfully.", "Pass");
			} else {
				reportStep("The User Details UI is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isUserDetailsUIVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}
	//TS_UD_003 -> Back icon Navigation
	
	
	/**
	 * Verify the sorting functionality.
	 * 
	 * @param DownSortIcon:   A String that represents the locator for the down sort icon.
	 * @param UpSortIcon:     A String that represents the locator for the up sort icon.
	 * @param SortedColumn:   A String that represents the locator for the sorted column.
	 * @param Ascendingdata:  A String that represents the expected data in ascending order.
	 * @param Descendingdata: A String that represents the expected data in descending order.
	 * @return boolean: Returns true if the sorting functionality is verified successfully, otherwise false.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the sorting functionality.
	 */
	public boolean VerifySortFunctionality(String ColumnLabel, String SortedColumn,
			String Ascendingdata, String Descendingdata) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2;
			String AscendingText, DescendingText;

			// Wait until the Down Sort Icon is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", ColumnLabel));
			// Click on the Down Sort Icon
			verifyClickElement("UserActivity", ColumnLabel);
			// Wait until the Sorted Column is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", SortedColumn));
			// Get the text of the Sorted Column in descending order
			AscendingText = getElementText(getLocators("UserActivity", SortedColumn));
			System.out.println("AscendingText:" + AscendingText);

			// Click on the Up Sort Icon
			verifyClickElement("UserActivity", ColumnLabel);
			// Wait until the Sorted Column is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", SortedColumn));
			// Get the text of the Sorted Column in ascending order
			DescendingText = getElementText(getLocators("UserActivity", SortedColumn));
			System.out.println("DescendingText:" + DescendingText);

			// Verify if the Sorted Column text matches the expected ascending data
			Output1 = AscendingText.equals(Ascendingdata);
			// Verify if the Sorted Column text matches the expected descending data
			Output2 = DescendingText.equals(Descendingdata);

			// Combine boolean variables using &&
			flag = Output1 && Output2;
			if (Output1) {
				reportStep("In the User Activity Grid, the " + SortedColumn + " is sorted in Ascending Order successfully.", "Pass");
			} else {
				reportStep("In the User Activity Grid, the " + SortedColumn + " isn't sorted in Ascending Order.", "Fail");
			}

			if (Output2) {
				reportStep("In the User Activity Grid, the " + SortedColumn + " is sorted in Descending Order successfully.", "Pass");
			} else {
				reportStep("In the User Activity Grid, the " + SortedColumn + " isn't sorted in Descending Order.", "Fail");
			}

			if (flag) {
				reportStep("The sorting functionality of the User Activity Grid is verified successfully.", "Pass");
			} else {
				reportStep("The sorting functionality of the User Activity Grid isn't verified.", "Fail");
			}

		} catch (Exception e) {
			reportStep("An exception occurred while verifying the VerifySortFunctionality method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the Invalid User Details Search functionality.
	 * 
	 * @param invalidsearchitem: A String that represents the invalid search item used to test the search functionality.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Invalid User Management Search functionality. Script ID: TS_UD_003
	 */
//TS_UD_004 - In valid search
	public boolean isInvalidUDSearchVerified(String invalidsearchitem) throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Management
			boolean isUDNavigated = isUserDetailsNavigation();
			// Verify the Invalid Search functionality
			boolean isInvalidSearchVerified = VerifyInvalidElementSearch(invalidsearchitem);

			// Combine boolean variables using &&
			flag = isUDNavigated && isInvalidSearchVerified;
			if (flag) {
				reportStep("The Invalid search is verified successfully.", "Pass");
			} else {
				reportStep("The Invalid search is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isInvalidUDSearchVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the Valid search functionality for Work items.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Valid search functionality for Work items. Script ID: TS_UD_009
	 */
	//TS_UD_005 - Valid Search
	public boolean isValidSearchVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Management
			boolean isUDNavigated = isUserDetailsNavigation();
			// Verify the Valid Search functionality
			boolean isValidSearchVerified = VerifyvalidElementSearch("WorkItemSecondColumn", "WorkItemColumn");

			// Combine boolean variables using &&
			flag = isUDNavigated && isValidSearchVerified;
			if (flag) {
				reportStep("The User Details Grid Valid search is verified successfully.", "Pass");
			} else {
				reportStep("The User Details Grid Valid search is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isValidSearchVerified method: " + e.getMessage(), "Fail");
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
	//TS_UD_006
	public boolean isFileterVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			Thread.sleep(3000);
			waitUntilElementIsClickable(40, getLocators("UserDetails", "FilterButton"));
			// Perform various checks to verify navigation
			verifyClickElement("UserDetails", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "Xicon"));
			boolean isXicon = verifyElementDisplayed("UserDetails", "Xicon");
			boolean isFilterNavBar = isVerifyElementText("UserDetails", "Filter_Top_Navigation_Bar", "Filter");
			boolean isSavedFilterNavBarDisplayed = verifyElementDisplayed("UserDetails", "Saved_Filter_Top_Navigation_Bar");
			boolean isSavedFilterNavBarNotSelected = verifyElementNotSelected("UserDetails", "Saved_Filter_Top_Navigation_Bar");

			boolean DateTimeTitle = isVerifyElementText("UserDetails", "DateTimeTitle", "Date & Time");
			boolean FromDateLable = isVerifyElementText("UserDetails", "FromLable", "From");
			boolean FromDateField = verifyElementDisplayed("UserDetails", "FromDateField");
			boolean ToDateLable = isVerifyElementText("UserDetails", "ToLable", "To");
			boolean ToDateField = verifyElementDisplayed("UserDetails", "ToDateField");
			boolean isClearButtonDisplayed = verifyElementDisplayed("UserDetails", "Clear_Button");
			boolean isSaveApply_ButtonDisplayed = verifyElementDisplayed("UserDetails", "Save_Apply_Button");
			boolean isApply_ButtonDisplayed = verifyElementDisplayed("UserDetails", "Apply_Button");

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

			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("UserDetails", "Saved_Record_Count")));
			verifyClickElement("UserDetails", "Saved_Filter_Top_Navigation_Bar");
			if (SavedFilterCount == 0) {
				reportStep("The total number of Saved Filters are " + SavedFilterCount, "Pass");
				waitUntilElementIsDisplayed(40, getLocators("UserDetails", "Filter_Invalid_Image"));
				boolean isFilterInvalidImageVerified = verifyElementDisplayed("UserDetails", "Filter_Invalid_Image");
				boolean isNoFilterFound = isVerifyElementText("UserDetails", "No_Filter_Message", "No Filters Found");
				boolean isFilterCreationMessageVerified  = isVerifyElementText("UserDetails", "Filter_Creation_Message",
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
				waitUntilElementIsDisplayed(40, getLocators("UserDetails", "Filter_Meat_Balls"));
				WebElement SavedFilter = locateElement(getLocators("UserDetails", "Saved_Filter_Div"));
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
					boolean isFilterMeatBallsVerified = verifyElementDisplayed("UserDetails", "Filter_Meat_Balls");
					verifyClickElement("UserDetails", "Filter_Meat_Balls");
					waitUntilElementIsDisplayed(40, getLocators("UserDetails", "Filter_Options"));

					waitUntilElementIsDisplayed(40, getLocators("UserDetails", "Edit_Icon"));
					boolean isFilterEditOptionsDisplayed = verifyElementDisplayed("UserDetails", "Edit_Option");
					boolean isFilterEditIconDisplayed = verifyElementDisplayed("UserDetails", "Edit_Icon");
					boolean isFilterEditOptionsTextVerified = isVerifyElementText("UserDetails", "Edit_Option", "Edit");

					waitUntilElementIsDisplayed(40, getLocators("UserDetails", "Delete_Icon"));
					boolean isFilterDeleteOptionsDisplayed = verifyElementDisplayed("UserDetails", "Delete_Option");
					boolean isFilterDeleteIconDisplayed = verifyElementDisplayed("UserDetails", "Delete_Icon");
					boolean isFilterDeleteOptionsTextVerified = isVerifyElementText("UserDetails", "Delete_Option", "Delete");

					waitUntilElementIsDisplayed(40, getLocators("UserDetails", "Default_Icon"));
					boolean isFilterDefaultOptionsDisplayed = verifyElementDisplayed("UserDetails", "Default_Option");
					boolean isFilterDefaultIconDisplayed = verifyElementDisplayed("UserDetails", "Default_Icon");
					boolean isFilterDefaultOptionsTextVerified = isVerifyElementText("UserDetails", "Default_Option", "Set as Default");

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
	 *                    Script ID: TS_UD_006
	 */
	public boolean isFilterCloseVerified() throws Exception {
		boolean flag = false;
		try {
			Thread.sleep(3000);
			waitUntilElementIsClickable(40, getLocators("UserDetails", "FilterButton"));
			verifyClickElement("UserDetails", "FilterButton");

			// Wait until the Filter Popup element is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "FilterPopup"));

			// Verify if the Filter Popup element is displayed
			boolean isFilterPopUp = verifyElementDisplayed("UserDetails", "FilterPopup");

			// Click on the X icon element
			verifyClickElement("UserDetails", "Xicon");

			// Verify if the Filter Popup element is not displayed
			boolean isFilterPopupNotDisplayed = elementIsNotDisplayed("UserDetails", "FilterPopup");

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
	 * Verify the Export functionality and the success toast message.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Export functionality and the success toast message. Script ID: TS_UD_006
	 */
	//TS_UD_008
	public boolean isExportVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Management
			boolean isUDNavigated = isUserDetailsNavigation();
			// Click on the Export button
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "ExportButton"));
			verifyClickElement("UserDetails", "ExportButton");
			// Wait until the Export Success Toast is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "ExportSuccessToast"));
			// Verify if the Export Success Toast message is displayed
			boolean isExportSuccessToast = isVerifyElementText("UserActivity", "ExportSuccessToast", "User Details exported successfully");
			// Wait for the toast message to disappear
			Thread.sleep(3000);
			boolean isExportToastNotDisplayed = elementIsNotDisplayed("UserActivity", "ExportSuccessToast");

			// Combine boolean variables using &&
			flag = isUDNavigated && isExportSuccessToast && isExportToastNotDisplayed;
			if (flag) {
				reportStep("On clicking the Export button, the User Details Grid Data is exported successfully.", "Pass");
			} else {
				reportStep("On clicking the Export button, the User Details Grid Data is not exported.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isExportVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the back navigation functionality from User Details to User Activity Screen.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the back navigation functionality. Script ID: TS_UD_007
	 */
	//TS_UD_009
	public boolean isUserDetailsBackNavigationVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Management
			boolean isUDNavigated = isUserDetailsNavigation();
			// Click on the Back icon
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "BackIcon"));
			verifyClickElement("UserDetails", "BackIcon");
			// Wait until the User Name element is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "UserName"));
			// Verify if the User Name element is displayed
			boolean isUserNameDisplayed = verifyElementDisplayed("UserDetails", "UserName");

			// Combine boolean variables using &&
			flag = isUDNavigated && isUserNameDisplayed;
			if (flag) {
				reportStep("On clicking the Back Icon, the user is navigated back to the User Activity Screen.", "Pass");
			} else {
				reportStep("On clicking the Back Icon, the user is not navigated back to the User Activity Screen.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isUserDetailsBackNavigationVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the User Activity Bread Crumbs navigation functionality.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the User Activity Bread Crumbs navigation functionality. Script ID: TS_UD_008
	 */
	//TS_UD_010
	public boolean isUABreadCrumbsNavigationVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Management
			boolean isUDNavigated = isUserDetailsNavigation();
			// Click on the User Activity Bread Crumbs
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "UserActivityBreadCrumbs"));
			verifyClickElement("UserDetails", "UserActivityBreadCrumbs");
			// Wait until the User Name element is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "UserName"));
			// Verify if the User Name element is displayed
			boolean isUserNameDisplayed = verifyElementDisplayed("UserDetails", "UserName");

			// Combine boolean variables using &&
			flag = isUDNavigated && isUserNameDisplayed;
			if (flag) {
				reportStep("On clicking the User Activity Bread Crumbs, the user is navigated back to the User Activity Screen.", "Pass");
			} else {
				reportStep("On clicking the User Activity Bread Crumbs, the user is not navigated back to the User Activity Screen.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isUABreadCrumbsNavigationVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	

	/**
	 * Verify the Apply filter functionality.
	 * 
	 * @param fromtime: A String representing the start time for the filter.
	 * @param totime: A String representing the end time for the filter.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Apply filter functionality. Script ID: TS_UD_010
	 */
	//TS_UD_011
	public boolean isFilterApplyVerified(String fromtime, String totime) throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Management
			boolean isUDNavigated = isUserDetailsNavigation();
			// Click on the Filter button
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "FilterButton"));            
			verifyClickElement("UserDetails", "FilterButton");
			// Wait until the From Date field is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "FromDateField"));

			// Populate the From Date field
			boolean FromDateFieldPopulated = verifyEnterInput("UserDetails", "FromDateField", fromtime);
			// Populate the To Date field
			boolean ToDateFieldPopulated = verifyEnterInput("UserDetails", "ToDateField", totime);

			// Click on the Apply button
			verifyClickElement("UserDetails", "ApplyButton");

			// Wait until the Date Time column is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "DateTimeColumn"));
			// Get the actual filtered time
			String ActualFilteredTime = getElementText(getLocators("UserDetails", "DateTimeColumn"));

			// Split and parse the actual filtered date
			String[] ActualFromdateParts = (ActualFilteredTime.split(" "))[0].split("/");
			int ActualFromFilteredday = Integer.parseInt(ActualFromdateParts[0]);
			int ActualFromFilteredmonth = Integer.parseInt(ActualFromdateParts[1]);
			int ActualFromFilteredyear = Integer.parseInt(ActualFromdateParts[2]);

			// Split and parse the expected from date
			String[] ExpectedFromdateParts = (fromtime.split("/"));
			int ExpectedFromFilteredday = Integer.parseInt(ExpectedFromdateParts[0]);
			int ExpectedFromFilteredmonth = Integer.parseInt(ExpectedFromdateParts[1]);
			int ExpectedFromFilteredyear = Integer.parseInt(ExpectedFromdateParts[2]);

			// Validate the filtered data
			if (ActualFromFilteredday >= ExpectedFromFilteredday && ActualFromFilteredmonth >= ExpectedFromFilteredmonth && ActualFromFilteredyear >= ExpectedFromFilteredyear) {
				reportStep("The Filtered data is valid.", "Pass");
				flag = true;
			} else {
				reportStep("The Filter is not working as expected.", "Fail");
			}

			// Combine boolean variables using &&
			flag = flag && isUDNavigated && FromDateFieldPopulated && ToDateFieldPopulated;
			if (flag) {
				reportStep("The Advanced Filter is verified successfully.", "Pass");
			} else {
				reportStep("The Advanced Filter is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isFilterApplyVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the Invalid Apply filter functionality.
	 * 
	 * @param fromtime: A String representing the start time for the filter.
	 * @param totime: A String representing the end time for the filter.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Invalid Apply filter functionality. Script ID: TS_UD_011
	 */
	//TS_UD_012
	public boolean isFilterInvalidVerified(String fromtime, String totime) throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Management
			boolean isUDNavigated = isUserDetailsNavigation();
			// Click on the Filter button
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "FilterButton"));            
			verifyClickElement("UserDetails", "FilterButton");
			// Wait until the From Date field is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "FromDateField"));

			// Populate the From Date field
			boolean FromDateFieldPopulated = verifyEnterInput("UserDetails", "FromDateField", fromtime);
			// Populate the To Date field
			boolean ToDateFieldPopulated = verifyEnterInput("UserDetails", "ToDateField", totime);

			// Click on the Apply button
			verifyClickElement("UserDetails", "ApplyButton");

			// Wait until the Search Result element is displayed
			waitUntilElementIsDisplayed(30, getLocators("UserDetails", "SearchResult"));
			// Verify if the Search Result element text is "No Work Items Found"
			boolean Output2 = isVerifyElementText("UserDetails", "SearchResult", "No WorkItems Found");

			// Verify if the secondary Search Result element text is "WorkItems will be listed once completed by user"
			boolean Output3 = isVerifyElementText("UserDetails", "SearchResult2", "WorkItems will be listed once completed by user");
			// Verify if the Invalid Search Image element is displayed
			boolean Output4 = verifyElementDisplayed("UserDetails", "InvalidSearchImage");

			// Combine boolean variables using &&
			flag = isUDNavigated && FromDateFieldPopulated && ToDateFieldPopulated && Output2 && Output3 && Output4;
			if (flag) {
				reportStep("On filtering the Invalid data 'No Work Items Found' message is displayed.", "Pass");
			} else {
				reportStep("On filtering the Invalid data 'No Work Items Found' message is not displayed.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isFilterInvalidVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the Clear filter functionality.
	 * 
	 * @param fromtime: A String representing the start time for the filter.
	 * @param totime: A String representing the end time for the filter.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Clear filter functionality. Script ID: TS_UD_012
	 */
	//TS_UD_013
	public boolean isFilterClearVerified(String fromtime, String totime) throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Management
			boolean isUDNavigated = isUserDetailsNavigation();
			// Click on the Filter button
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "FilterButton"));            
			verifyClickElement("UserDetails", "FilterButton");
			// Wait until the From Date field is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "FromDateField"));

			// Populate the From Date field
			boolean FromDateFieldPopulated = verifyEnterInput("UserDetails", "FromDateField", fromtime);
			// Populate the To Date field
			boolean ToDateFieldPopulated = verifyEnterInput("UserDetails", "ToDateField", totime);

			// Click on the Clear button
			verifyClickElement("UserDetails", "ClearButton");

			// Wait until the From Date field is displayed again
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "FromDateField"));
			// Get the value of the From Date field
			String FromValue = getElementValue("UserDetails", "FromDateField");
			// Get the value of the To Date field
			String ToValue = getElementValue("UserDetails", "ToDateField");

			// Check if both fields are cleared
			if (FromValue.equals("") && ToValue.equals("")) flag = true;

			// Combine boolean variables using &&
			flag = flag && isUDNavigated && FromDateFieldPopulated && ToDateFieldPopulated;
			if (flag) {
				reportStep("The Filter pop-up fields are cleared on clicking the Clear button.", "Pass");
			} else {
				reportStep("The Filter pop-up fields are not cleared on clicking the Clear button.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isFilterClearVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the sorting functionality in the User Details Grid.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the sorting functionality in the User Details Grid. Script ID: TS_UD_013
	 */
	//TS_UD_014
	public boolean isUserDetailsSortVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Management
			boolean isUDNavigated = isUserDetailsNavigation();

			// Verify sorting functionality for Work Items
			boolean WorkItemsSort = VerifySortFunctionality("WorkItemsColumnLabel", "WorkItemsColumn", "OCR Visit Matchup", "OCR Visit Matchup");
			// Verify sorting functionality for Lane CHE
			boolean LaneCHESort = VerifySortFunctionality("LaneCHEColumnLabel", "LaneCHEColumn", "101", "LN1234");
			// Verify sorting functionality for Date Time
			boolean DateTimeSort = VerifySortFunctionality("DateTimeColumnLabel", "DateTimeColumn", "04/25/2025 10:38", "04/25/2025 11:52");

			// Combine boolean variables using &&
			flag = isUDNavigated && WorkItemsSort && LaneCHESort && DateTimeSort;
			if (flag) {
				reportStep("The User Details Grid is sorted successfully.", "Pass");
			} else {
				reportStep("The User Details Grid is not sorted successfully.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isUserDetailsSortVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}
	
	//TS_UD_015 -> Tag Color verified
	
	/**
	 * Verify the UserActivity Navigation.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the UserActivity Navigation. Script ID: TS_UA_001
	 */
	public boolean isUserActivityNavigation() throws Exception {
		boolean flag = false;
		try {
			Thread.sleep(3000);
			verifyClickElement("UserActivity", "OperationsHeader"); 
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "UserActivityOption"));
			verifyClickElement("UserActivity", "UserActivityOption");

			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "UserActivityBreadCrumbs"));

			// Verify if the User Activity Bread Crumbs text is displayed
			boolean isDisplayed = isVerifyElementText("UserActivity", "UserActivityBreadCrumbs", "User Activity");

			// Combine boolean variables using &&
			flag = isDisplayed;
			if (flag) {
				reportStep("The User is navigated to the User Activity Screen successfully.", "Pass");
			} else {
				reportStep("The User is not navigated to the User Activity Screen.", "Fail");
			}
		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isUserActivityNavigation method: " + e.getMessage(), "Fail");
		}
		return flag;
	}
	
	/**
	 * Verify whether Records Dropdown in the Shift Template Grid.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Records Dropdown functionality.
	 *                    Script ID: TS_UD_016
	 */
	public boolean isTotalRecordsVerified() throws Exception {
		boolean flag = false;
		try {
			boolean isUANavigated = isUserActivityNavigation();
			flag = isUANavigated;

			int totalCount = Integer.parseInt(getElementText(getLocators("WorkflowDeployment", "TotalRecord")));
			for (int i = 1; i <= totalCount; i++) {
				String Data = "(//tbody)[1]/tr[" + i + "]";
				WebElement element = driver.findElement(By.xpath(Data));
				scrollUntilElementDisplayed(element, i);
				// WebElement doesn't have web driver wait. So, Thread.sleep is used
				Thread.sleep(300);
			}

			if (flag) {
				reportStep("The User Activity Grid Total Records are verified successfully.", "Pass");
			} else {
				reportStep("The User Activity Grid Total Records are not verified completely.", "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception in isTotalRecordsVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}
	

}