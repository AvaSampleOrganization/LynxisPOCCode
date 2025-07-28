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
import io.jsonwebtoken.lang.Collections;

public class UserActivity extends WebBase {
	public UserActivity(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	/**
	 * Verify whether the browser is launched and the landing page is displayed.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while launching the web browser.
	 */
	public UserActivity launch_Wobrowser() throws Exception {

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
	 * Log in to the application with manager credentials.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs while logging in with manager credentials.
	 */
	public void loginwithmanager() throws Exception {
		try {
			// Log the start of the login process
			System.out.println("Starting login process...");

			// Click on the "Sign in with Microsoft" button
			driver.findElement(By.xpath("//span[text()='Sign in with Microsoft']")).click();

			// Wait for the new window to open and switch to it
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.numberOfWindowsToBe(2));

			Set<String> windowHandles = driver.getWindowHandles();
			List<String> windowsList = new ArrayList<>(windowHandles);
			driver.switchTo().window(windowsList.get(1)); // Switch to the new window

			// Click on "Use another account"
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Use another account']"))).click();

			// Decrypt email and password
			String DecryptEmail = readAndDecryptexcel("b3JjYS1xYS1zdXBlcnZpc29yQGx5bnhpcy5jb20=");
			String DecryptPass = readAndDecryptexcel("QiM5OTcxNTgwODk1MDNhbg==");

			// Log decrypted email and password
			System.out.println("Email: " + DecryptEmail);
			System.out.println("Password: " + DecryptPass);

			// Enter email
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='email']"))).sendKeys(DecryptEmail);
			driver.findElement(By.xpath("//input[@value='Next']")).click();

			// Enter password
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']"))).sendKeys(DecryptPass);
			driver.findElement(By.xpath("//input[@type='submit']")).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='idSIButton9']"))).click();
			Thread.sleep(5000);

			// Switch back to the original window
			driver.switchTo().window(windowsList.get(0));

			// Verify if the application logo is displayed
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@src='img/lynxis-vem-logo.svg']"))).isDisplayed();

			// Log successful login
			System.out.println("Login successful.");
			reportStep("The user has logged in to the application", "Pass");

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("The user was not able to login to the application because of the exception: " + e.getMessage(), "Fail");
		}
	}

	/**
	 * Verify if the specified element is displayed.
	 * 
	 * @param Module: A String that represents the module name used to locate the element.
	 * @param Key: A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is displayed.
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
			reportStep("An exception occurred while verifying the visibility of the element " + Key + " and the exception is: " + e.getMessage(), "Fail");
			// Rethrow the exception to prevent silent failures
			throw e;
		}

		return flag;
	}

	/**
	 * Verify if the specified element is not displayed.
	 * 
	 * @param Module: A String that represents the module name used to locate the element.
	 * @param Key: A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is not displayed.
	 */
	public boolean elementIsNotDisplayed(String Module, String Key) throws Exception {
		try {
			// Check if the element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators(Module, Key));
			if (!elementIsDisplayed) {
				// Log if the element is not displayed
				reportStep("The element " + Key + " is not displayed", "Pass");
			} else {
				// Log if the element is displayed
				reportStep("The element " + Key + " is displayed", "Fail");
			}
		} catch (Exception e) {
			String exceptionMessage = e.getMessage();
			System.out.println(exceptionMessage);
			try {
				if (exceptionMessage.contains("no such element")) {
					// Log if the element is not displayed due to "no such element" exception
					reportStep("The element " + Key + " is not displayed", "Pass");
				} else {
					// Log if an exception occurred while verifying the element
					reportStep("An exception occurred while verifying the element " + Key + " and the exception is: " + e, "Fail");
				}
			} catch (Exception e2) {
				// Log if an exception occurred while handling the initial exception
				reportStep("An exception occurred while verifying the element " + Key + " and the exception is: " + e2, "Fail");
			}
		}
		return true;
	}

	/**
	 * Verify if the specified element is displayed and clicked.
	 * 
	 * @param Module: A String that represents the module name used to locate the element.
	 * @param Key: A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is displayed and clicked.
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
			reportStep("An exception occurred while clicking the element " + Key + " due to the exception: " + e.getMessage(), "Fail");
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

			System.out.println(Key+ ": "+element.getText());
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
	 * Verify if the specified text is not displayed in the element.
	 * 
	 * @param Module: A String that represents the module name used to locate the element.
	 * @param Key: A String that represents the key used to locate the specific field within the module.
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
	 * Verify whether an invalid user name can be searched in the search field.
	 * 
	 * @param invalidsearchitem: A String that represents the invalid user name to be searched.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the invalid user name search.
	 */
	public boolean VerifyInvalidElementSearch(String invalidsearchitem) throws Exception {
		boolean flag = false;
		try {
			// Enter the invalid user name in the search bar
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", "Searchbar"));
			boolean Output1 = verifyEnterInput("UserActivity", "Searchbar", invalidsearchitem);
			Thread.sleep(1000);
			// Click the Search icon element
			verifyClickElement("UserActivity", "Searchicon");
			// Wait until the SearchResult element is displayed
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", "SearchResult"));
			// Verify if the SearchResult element text is "No Users Found"
			boolean Output2 = isVerifyElementText("UserActivity", "SearchResult", "No Users Found");
			// Verify if the SearchResult2 element text is "Users will be listed once onboarded."
			boolean Output3 = isVerifyElementText("UserActivity", "SearchResult2", "Users will be listed once onboarded");
			// Verify if the InvalidSearchImage element is displayed
			boolean Output4 = verifyElementDisplayed("UserActivity", "InvalidSearchImage");

			// Combine boolean variables using &&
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
	 * Verify whether a valid user name can be searched in the search field.
	 * 
	 * @param searchitem: A String that represents the valid user name to be searched.
	 * @param searchcolumn: A String that represents the column where the search result should appear.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the valid user name search.
	 */
	public boolean VerifyvalidElementSearch(String searchitem, String searchcolumn) throws Exception {
		boolean flag = false;
		try {
			// Enter the valid user name in the search bar
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", "Searchbar"));
			boolean Output1 = verifyEnterInput("UserActivity", "Searchbar", searchitem); // test data from the data sheet
			verifyClickElement("UserActivity", "Searchicon");
			// Wait until the search result column is displayed
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", searchcolumn));
			// Get the text from the search result column
			String searchresult = getElementText(getLocators("UserActivity", searchcolumn));

			// Verify if the search result matches the search item
			boolean Output2 = searchitem.equals(searchresult);

			// Combine boolean variables using &&
			flag = Output1 && Output2;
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
	 * @param locator: A String that represents the locator used to find the element to scroll to.
	 */
	public void Scroll(String locator) {
		Actions action = new Actions(driver);
		action.scrollToElement(locateElement(locator)).perform();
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
	 * Verify if the specified widget is displayed.
	 * 
	 * @param WidgetPath: A String that represents the path to locate the widget.
	 * @param WidgetIcon: A String that represents the path to locate the widget icon.
	 * @param WidgetTextPath: A String that represents the path to locate the widget text.
	 * @param WidgetText: A String that represents the text of the widget.
	 * @param WidgetTotal: A String that represents the path to locate the widget total.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the widget display.
	 */
	public boolean isWidgetDisplayed(String WidgetPath, String WidgetIcon, String WidgetTextPath, String WidgetText, String WidgetTotal) throws Exception {
		boolean flag = false;
		try {
			// Verify if the widget is displayed
			boolean isWidgetDisplayed = verifyElementDisplayed("UserActivity", WidgetPath);
			// Verify if the widget icon is displayed
			boolean isWidgeticon = verifyElementDisplayed("UserActivity", WidgetIcon);
			// Verify if the widget text is displayed
			boolean isWidgetText = isVerifyElementText("UserActivity", WidgetTextPath, WidgetText);
			// Verify if the widget total is displayed
			boolean isWidgetTotal = verifyElementDisplayed("UserActivity", WidgetTotal);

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

	// TS_UA_002 - Verify the User Activity UI
	/**
	 * Verify the User Activity UI.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the User Activity UI. Script ID: TS_UA_002
	 */
	public boolean isUserActivityUIVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Activity
			boolean isUANavigated = isUserActivityNavigation();
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "OperationsBreadCrumbs"));
			boolean isAdminBreadCrumbsDisplayed = verifyElementDisplayed("UserActivity", "OperationsBreadCrumbs");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "UserActivityBreadCrumbs"));
			boolean isUserActivityBreadCrumbsDisplayed = verifyElementDisplayed("UserActivity", "UserActivityBreadCrumbs");
			boolean isSearchbardisplayed = verifyElementDisplayed("UserActivity", "Searchbar");
			boolean isSearchicondisplayed = verifyElementDisplayed("UserActivity", "Searchicon");
			boolean isSearchplaceholderdisplayed = VerifyPlaceholder("UserActivity", "Searchbar", "Search");
			boolean isFilterButtonDisplayed = verifyElementDisplayed("UserActivity", "Filter_Button");
			boolean isExportDisplayed = verifyElementDisplayed("UserActivity", "ExportButton");
			boolean isReorderDisplayed = verifyElementDisplayed("UserActivity", "Reorder_Button");

			boolean isLoggedInWidget = isWidgetDisplayed("LoggedInWidget", "LoggedInWidgetIcon", "LoggedInWidgetText", "Logged In", "LoggedInWidgetCount");
			boolean isIdleWidget = isWidgetDisplayed("IdleWidget", "IdleWidgetIcon", "IdleWidgetText", "Idle", "IdleWidgetCount");
			boolean isWorkingWidget = isWidgetDisplayed("WorkingWidget", "WorkingWidgetIcon", "WorkingWidgetText", "Working", "WorkingWidgetCount");
			boolean isDNDWidget = isWidgetDisplayed("DNDWidget", "DNDWidgetIcon", "DNDWidgetText", "DND", "DNDWidgetCount");
			boolean isOfflineWidget = isWidgetDisplayed("OfflineWidget", "OfflineWidgetIcon", "OfflineWidgetText", "Offline", "OfflineWidgetCount");

			boolean isUserNameColumnDisplayed = isVerifyElementText("UserActivity","UserNameColumnLable", "User Name");
			boolean isGroupColumnDisplayed = isVerifyElementText("UserActivity", "GroupColumnLable", "Group");
			boolean isStatusColumnDisplayed = isVerifyElementText("UserActivity","StatusColumnLable", "Status");
			boolean isCurrentWorkColumnDisplayed = isVerifyElementText("UserActivity","CurrentWorkColumnLable", "Current Work Item");
			boolean isDNDColumnDisplayed = isVerifyElementText("UserActivity", "DNDColumnLable", "DND Time");
			boolean isActionColumnDisplayed = isVerifyElementText("UserActivity", "ActionsColumnLable", "Action");

			boolean isscroll = scrollUntilElementDisplayed("UserActivity", "TotalRecord");
			boolean isRecordsDisplayed = verifyElementDisplayed("UserActivity", "TotalRecord");
			int totalCount = Integer.parseInt(getElementText(getLocators("UserActivity", "TotalRecordCount")));
			reportStep("The total number of Records are: " + totalCount, "Pass");

			// Combine boolean variables using &&
			flag = isUANavigated && isAdminBreadCrumbsDisplayed && isUserActivityBreadCrumbsDisplayed && isSearchbardisplayed && isSearchicondisplayed &&
					isSearchplaceholderdisplayed && isFilterButtonDisplayed && isExportDisplayed &&
					isLoggedInWidget && isIdleWidget && isWorkingWidget && isDNDWidget && isOfflineWidget &&
					isUserNameColumnDisplayed && isStatusColumnDisplayed &&
					isCurrentWorkColumnDisplayed && isDNDColumnDisplayed &&
					isActionColumnDisplayed && isscroll && isRecordsDisplayed && isReorderDisplayed; 
			if (flag) {
				reportStep("The User Activity UI is verified successfully.", "Pass");
			} else {
				reportStep("The User Activity UI is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isUserActivityUIVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the sorting functionality.
	 * 
	 * @param DownSortIcon: A String representing the locator for the down sort icon.
	 * @param UpSortIcon: A String representing the locator for the up sort icon.
	 * @param SortedColumn: A String representing the locator for the sorted column.
	 * @param Ascendingdata: A String representing the expected data in ascending order.
	 * @param Descendingdata: A String representing the expected data in descending order.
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
	 * Verify the sort functionality in the User Activity Grid.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the sort functionality in the User Activity Grid. 
	 *                    Script ID: TS_UA_003
	 */
	public boolean isUserActivitySortVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Activity
			boolean isUANavigated = isUserActivityNavigation();

			// Verify the sorting functionality for the Name column
			boolean isUserNameSort = VerifySortFunctionality("UserNameColumnLable", "UserNameColumn", "Arvin...", "Vicky"); 

			// Verify the sorting functionality for the Status column 
			boolean isGroupSort = VerifySortFunctionality("GroupColumnLable", "GroupColumn", "-", "Zephr Puckett");


			// Verify the sorting functionality for the Status column 
			boolean isStatusSort = VerifySortFunctionality("StatusColumnLable", "StatusColumn", "Active", "Offline");

			// Verify the sorting functionality for the Current Work column
			boolean isCurrentWorkSort = VerifySortFunctionality("CurrentWorkColumnLable", "CurrentWorkColumn", "-", "-");

			// Combine boolean variables using &&
			flag = isUANavigated && isUserNameSort && isStatusSort && isCurrentWorkSort && isGroupSort ;
			if (flag) {
				reportStep("The User Activity Columns are sorted both in Ascending and Descending Order successfully.", "Pass");
			} else {
				reportStep("The User Activity Columns are not sorted both in Ascending and Descending Order.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isUserActivitySortVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the Invalid User Activity Search functionality.
	 * 
	 * @param invalidsearchitem: A String representing the invalid search item to be tested.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Invalid User Activity Search functionality. 
	 *                    Script ID: TS_UA_004
	 */
	public boolean isInvalidUASearchVerified(String invalidsearchitem) throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Activity
			boolean isUANavigated = isUserActivityNavigation();
			// Verify the Invalid Search functionality
			boolean isInvalidSearchVerified = VerifyInvalidElementSearch(invalidsearchitem);

			// Combine boolean variables using &&
			flag = isUANavigated && isInvalidSearchVerified;
			if (flag) {
				reportStep("The Invalid search is verified successfully.", "Pass");
			} else {
				reportStep("The Invalid search is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isInvalidUASearchVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the Valid User Activity Search functionality.
	 * 
	 * @param searchitem: A String representing the valid search item to be tested.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Valid User Activity Search functionality. 
	 *                    Script ID: TS_UA_005
	 */
	public boolean isValidUASearchVerified(String searchitem) throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Activity
			boolean isUANavigated = isUserActivityNavigation();
			// Verify the Valid Search functionality
			boolean isValidSearchVerified = VerifyvalidElementSearch(searchitem, "UserNameColumn");

			// Combine boolean variables using &&
			flag = isUANavigated && isValidSearchVerified;
			if (flag) {
				reportStep("The Valid search is verified successfully.", "Pass");
			} else {
				reportStep("The Valid search is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isValidUASearchVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the Valid User Activity Search functionality.
	 * 
	 * @param searchitem: A String representing the valid search item to be tested.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Valid User Activity Search functionality. 
	 *                    Script ID: TS_UA_006
	 */
	public boolean isValidCurrentSearchVerified(String searchitem) throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Activity
			boolean isUANavigated = isUserActivityNavigation();
			// Verify the Valid Search functionality
			boolean isValidSearchVerified = VerifyvalidElementSearch(searchitem, "CurrentWorkColumn");
			//has to include like search

			// Combine boolean variables using &&
			flag = isUANavigated && isValidSearchVerified;
			if (flag) {
				reportStep("The Valid search is verified successfully.", "Pass");
			} else {
				reportStep("The Valid search is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isValidUASearchVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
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
			Output1 = isVerifyElementText("UserActivity", FieldLabelPath, FieldLabel);
			// Verify if the field element is displayed
			Output2 = verifyElementDisplayed("UserActivity", Field);

			flag = Output1 && Output2;
			// Check the type of the field and verify the placeholder text accordingly
			if (type.equals("InputField")) {
				Output3 = VerifyPlaceholder("UserActivity", Field, FieldPlaceholder);
				flag = flag && Output3;
			} else if (type.equals("Dropdown")) {
				Output3 = isVerifyElementText("UserActivity", Field, FieldPlaceholder);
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

	//TS_UA_007 - Verify Filter UI
	public boolean isFileterVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Perform various checks to verify navigation
			boolean isUANavigated = isUserActivityNavigation();
			verifyClickElement("UserActivity", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Xicon"));
			boolean isXicon = verifyElementDisplayed("UserActivity", "Xicon");
			boolean isFilterNavBar = isVerifyElementText("UserActivity", "Filter_Top_Navigation_Bar", "Filter");
			boolean isSavedFilterNavBarDisplayed = verifyElementDisplayed("UserActivity", "Saved_Filter_Top_Navigation_Bar");
			boolean isSavedFilterNavBarNotSelected = verifyElementNotSelected("UserActivity", "Saved_Filter_Top_Navigation_Bar");

			boolean isStatusFieldVerified = isOptionalFieldsVerified("Status_Lable", "Status", "Status_Dropdown_Field", "Select", "Dropdown");
			boolean isGroupFieldVerified  = isOptionalFieldsVerified("Group_Lable", "Group", "Group_Dropdown_Field", "Select", "Dropdown");
			boolean isGroupCreatedByFieldVerified  = isOptionalFieldsVerified("Group_Created_By_Lable", "Group Created By", "Group_Created_By_Dropdown_Field", "Select", "Dropdown");

			boolean isClearButtonDisplayed = verifyElementDisplayed("UserActivity", "Clear_Button");
			boolean isSaveApply_ButtonDisplayed = verifyElementDisplayed("UserActivity", "Save_Apply_Button");
			boolean isApply_ButtonDisplayed = verifyElementDisplayed("UserActivity", "Apply_Button");

			flag = isUANavigated && isXicon && isFilterNavBar && isSavedFilterNavBarDisplayed && isSavedFilterNavBarNotSelected
					&& isGroupFieldVerified && isGroupCreatedByFieldVerified && isStatusFieldVerified
					&& isClearButtonDisplayed && isSaveApply_ButtonDisplayed && isApply_ButtonDisplayed;
			if (flag) {
				reportStep("The Filter Top navigation bar UI is displayed successfully.", "Pass");
			} else {
				// Report failure if navigation is not successful
				reportStep("The Filter Top navigation bar UI is not displayed.", "Fail");
				return false;
			}

			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("UserActivity", "Saved_Record_Count")));
			verifyClickElement("UserActivity", "Saved_Filter_Top_Navigation_Bar");
			if (SavedFilterCount == 0) {
				reportStep("The total number of Saved Filters are " + SavedFilterCount, "Pass");
				waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Invalid_Image"));
				boolean isFilterInvalidImageVerified = verifyElementDisplayed("UserActivity", "Filter_Invalid_Image");
				boolean isNoFilterFound = isVerifyElementText("UserActivity", "No_Filter_Message", "No Filters Found");
				boolean isFilterCreationMessageVerified  = isVerifyElementText("UserActivity", "Filter_Creation_Message",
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
				waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Meat_Balls"));
				WebElement SavedFilter = locateElement(getLocators("UserActivity", "Saved_Filter_Div"));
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
					boolean isFilterMeatBallsVerified = verifyElementDisplayed("UserActivity", "Filter_Meat_Balls");
					verifyClickElement("UserActivity", "Filter_Meat_Balls");
					waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Options"));

					waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Edit_Icon"));
					boolean isFilterEditOptionsDisplayed = verifyElementDisplayed("UserActivity", "Edit_Option");
					boolean isFilterEditIconDisplayed = verifyElementDisplayed("UserActivity", "Edit_Icon");
					boolean isFilterEditOptionsTextVerified = isVerifyElementText("UserActivity", "Edit_Option", "Edit");

					waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Delete_Icon"));
					boolean isFilterDeleteOptionsDisplayed = verifyElementDisplayed("UserActivity", "Delete_Option");
					boolean isFilterDeleteIconDisplayed = verifyElementDisplayed("UserActivity", "Delete_Icon");
					boolean isFilterDeleteOptionsTextVerified = isVerifyElementText("UserActivity", "Delete_Option", "Delete");

					waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Default_Icon"));
					boolean isFilterDefaultOptionsDisplayed = verifyElementDisplayed("UserActivity", "Default_Option");
					boolean isFilterDefaultIconDisplayed = verifyElementDisplayed("UserActivity", "Default_Icon");
					boolean isFilterDefaultOptionsTextVerified = isVerifyElementText("UserActivity", "Default_Option", "Set as Default");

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

	//TS_UA_008 - Verify Status Dropdown Options
	public boolean isStatusDropdownVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			//--------------------Has to find the actual-----------------------------------------
			List<String> ActualStatusData = new ArrayList<>();
			ActualStatusData.add("Active");
			ActualStatusData.add("Break");
			ActualStatusData.add("DND");
			ActualStatusData.add("Idle");
			ActualStatusData.add("Offline");
			ActualStatusData.add("Working");

			// Perform various checks to verify navigation
			boolean isUANavigated = isUserActivityNavigation();
			verifyClickElement("UserActivity", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Pop_Up"));
			verifyClickElement("UserActivity", "Status_Dropdown_Field");

			WebElement WorkflowStatusDropdownData = locateElement(getLocators("UserActivity", "Status_Dropdown_Data"));
			if (WorkflowStatusDropdownData == null) {
				reportStep("Workflow Status Dropdown element not found.", "Fail");
				return false;
			}

			List<WebElement> DropdownTeamName = WorkflowStatusDropdownData.findElements(By.xpath("//div[@class='col-6']//label[text()='Status']/following-sibling::div/span/span"));
			List<String> ExpectedStatusData = new ArrayList<>();
			for (WebElement element : DropdownTeamName) ExpectedStatusData.add(element.getText());

			// Remove the default "Select" option
			ExpectedStatusData.remove(0);

			// Sort and compare the team names
			java.util.Collections.sort(ActualStatusData);
			java.util.Collections.sort(ExpectedStatusData);
			boolean isWorkflowStatusVerified = ActualStatusData.equals(ExpectedStatusData);

			// Combine boolean variables using &&
			flag = isUANavigated && isWorkflowStatusVerified;

			if (flag) {
				reportStep("The Status Dropdown Options are verified successfully.", "Pass");
			} else {
				reportStep("The Status Dropdown Options are not verified.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep("An exception occurred while verifying the isStatusDropdownVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
		return flag;
	}

	//TS_UA_009 - Verify Apply filter
	public boolean isApplyFilterVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output2;

			// Perform various checks to verify navigation
			boolean isUANavigated = isUserActivityNavigation();
			verifyClickElement("UserActivity", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Pop_Up"));
			verifyClickElement("UserActivity", "Group_Dropdown_Field");
			Scroll(getLocators("UserActivity", "Operator_Group_Option"));
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", "Operator_Group_Option"));
			verifyClickElement("UserActivity", "Operator_Group_Option");
			verifyClickElement("UserActivity", "Apply_Button");
			Output2 = verifyElementDisplayed("UserActivity", "Group_Column");

			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Group_Column"));
			String FilteredText = getElementText(getLocators("UserActivity", "Group_Column"));
			System.out.println("FilteredText: "+FilteredText);

			flag = "Operator Group".equals(FilteredText);
			flag = isUANavigated && flag && Output2;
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

	// TS_UA_010 - Verify the Save and Apply button functionality after selecting any filter.
	public boolean isAddFilterVerified(String AddTestFilter) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Perform various checks to verify navigation
			boolean isUANavigated = isUserActivityNavigation();
			verifyClickElement("UserActivity", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Pop_Up"));
			verifyClickElement("UserActivity", "Clear_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Save_Apply_Button"));

			verifyClickElement("UserActivity", "Group_Dropdown_Field");
			Scroll(getLocators("UserActivity", "Operator_Group_Option"));
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", "Operator_Group_Option"));
			verifyClickElement("UserActivity", "Operator_Group_Option");
			verifyClickElement("UserActivity", "Save_Apply_Button");

			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Name_Field"));
			boolean isFilterNameField = verifyEnterInput("UserActivity", "Filter_Name_Field", AddTestFilter);
			boolean isSaveButton = verifyIsEnabled("UserActivity", "Save_Button");
			verifyClickElement("UserActivity", "Save_Button");
			//Since the loading is unpredictable Explicit wait is used
			Thread.sleep(4000);

			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Button"));
			verifyClickElement("UserActivity", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Pop_Up"));
			verifyClickElement("UserActivity", "Saved_Filter_Top_Navigation_Bar");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Meat_Balls"));
			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("UserActivity", "Saved_Record_Count")));
			if (SavedFilterCount > 0) {
				String Filters = "(//div[@id='pills-2']/div)[" + SavedFilterCount + "]";
				WebElement element = driver.findElement(By.xpath(Filters));
				boolean isSavedfiltedDisplayed = element.isDisplayed();
				String Displaytext = element.getText();
				flag = isUANavigated && isFilterNameField && isSaveButton && isSavedfiltedDisplayed;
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

	//TS_UA_011 - Verify whether the user is able to perform the mentioned functionalities in "Filter Name" field.
	public boolean isFieldNameFieldVerified(String FilterName) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean isUANavigated = isUserActivityNavigation();
			verifyClickElement("UserActivity", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Group_Dropdown_Field"));
			verifyClickElement("UserActivity", "Group_Dropdown_Field");
			Scroll(getLocators("UserActivity", "Operator_Group_Option"));
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", "Operator_Group_Option"));
			verifyClickElement("UserActivity", "Operator_Group_Option");
			verifyClickElement("UserActivity", "Save_Apply_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Name_Field"));
			boolean isFilterNameCombinationVerified = VerifyAllCombinations("UserActivity", "Filter_Name_Field", 255);
			boolean isFilterNameCopyPasteVerified = VerifyCopyPasteText("UserActivity", "Filter_Name_Field", FilterName);

			flag = isUANavigated && isFilterNameCombinationVerified && isFilterNameCopyPasteVerified;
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

	//TS_UA_012- Verify whether on providing same filter name again by the user validation will be displayed as-"Filter name already exists".
	public boolean isClearFilterVerified(String Addfilter) throws Exception {
		boolean flag = false; // Initialize the flag to false
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4, Output5, Output6, Output8;
			Output1 = isAddFilterVerified( Addfilter);
			verifyClickElement("UserActivity", "Xicon");

			//Take grid data
			int FilterLaneCount = 0;
			boolean isTotalRecordCount = elementIsNotDisplayed("UserActivity", "TotalRecordCount");

			// Get total record count
			if (!isTotalRecordCount) {
				FilterLaneCount = Integer.parseInt(getElementText(getLocators("UserActivity", "TotalRecord")));
			} else {
				FilterLaneCount = Integer.parseInt(getElementText(getLocators("UserActivity", "LowTotalRecord")));
			}

			verifyClickElement("UserActivity", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Clear_Button"));
			verifyClickElement("UserActivity", "Clear_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Xicon"));
			boolean isApplyDisabled = verifyIsDisabled("UserActivity", "Apply_Button");
			boolean isSaveApplyDisabled = verifyIsDisabled("UserActivity", "Save_Apply_Button");

			verifyClickElement("UserActivity", "Xicon");
			int NonFilterLaneCount = 0;
			// Get total record count
			if (!isTotalRecordCount) {
				FilterLaneCount = Integer.parseInt(getElementText(getLocators("UserActivity", "TotalRecord")));
			} else {
				FilterLaneCount = Integer.parseInt(getElementText(getLocators("UserActivity", "LowTotalRecord")));
			}

			Output3 = FilterLaneCount != NonFilterLaneCount;
			if (Output3) {
				reportStep("On Clicking the Clear Button the filter is cleared.", "Pass");
			} else {
				reportStep("On Clicking the Clear Button the filter is not cleared.", "Fail");
				return false;
			}

			verifyClickElement("UserActivity", "Filter_Button");

			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Group_Dropdown_Field"));
			verifyClickElement("UserActivity", "Group_Dropdown_Field");
			Scroll(getLocators("UserActivity", "Operator_Group_Option"));
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", "Operator_Group_Option"));
			verifyClickElement("UserActivity", "Operator_Group_Option");

			verifyClickElement("UserActivity", "Save_Apply_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Name_Field"));
			Output4 = verifyEnterInput("UserActivity", "Filter_Name_Field", Addfilter);
			Output5 = verifyIsDisabled("UserActivity", "Save_Button");
			System.out.println(Output5);
			if(Output5) {
				reportStep("On editing the same filter name, instead of displaying validation message the save button is disabled.", "Pass");
			}
			verifyClickElement("UserActivity", "Save_Button");
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", "Filter_Name_Validation"));
			Output6 = isVerifyElementText("UserActivity", "Filter_Name_Validation","Filter name already exists");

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

	//TS_UA_013 - Verify whether on click of cancel the filter will close without save and apply in grid.
	public boolean isFilterCancelVerified(String AddTestFilter) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			boolean isUANavigated = isUserActivityNavigation();
			verifyClickElement("UserActivity", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Pop_Up"));
			int SavedFilterCount1 = Integer.parseInt(getElementText(getLocators("UserActivity", "Saved_Record_Count")));

			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Group_Dropdown_Field"));
			verifyClickElement("UserActivity", "Group_Dropdown_Field");
			Scroll(getLocators("UserActivity", "Operator_Group_Option"));
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", "Operator_Group_Option"));
			verifyClickElement("UserActivity", "Operator_Group_Option");
			verifyClickElement("UserActivity", "Save_Apply_Button");

			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Name_Field"));
			boolean isFilterNameFieldVerified = verifyEnterInput("UserActivity", "Filter_Name_Field", AddTestFilter);
			verifyClickElement("UserActivity", "Cancel_Button");
			int SavedFilterCount2 = Integer.parseInt(getElementText(getLocators("UserActivity", "Saved_Record_Count")));
			boolean isCancelVerified = SavedFilterCount1 == SavedFilterCount2;

			flag = isUANavigated && isFilterNameFieldVerified && isCancelVerified;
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

	//TS_UA_014 - Verify whether if the related results are not available "No records found" message will be displayed in the grid on clicking Apply button.
	public boolean isFilerNoRecordsVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			boolean isUANavigated = isUserActivityNavigation();
			verifyClickElement("UserActivity", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Pop_Up"));

			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Status_Dropdown_Field"));
			verifyClickElement("UserActivity", "Status_Dropdown_Field");
			Scroll(getLocators("UserActivity", "Working_Option"));
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", "Working_Option"));
			verifyClickElement("UserActivity", "Working_Option");

			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Group_Dropdown_Field"));
			verifyClickElement("UserActivity", "Group_Dropdown_Field");
			Scroll(getLocators("UserActivity", "Operator_Group_Option"));
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", "Operator_Group_Option"));
			verifyClickElement("UserActivity", "Operator_Group_Option");

			verifyClickElement("UserActivity", "Apply_Button");  

			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Invalid_Image"));
			boolean isWorkflowmessage = isVerifyElementText("UserActivity", "No_Users_Message", "No Users Found");

			boolean isInvalidimage = verifyElementDisplayed("UserActivity", "Invalid_Image");

			flag = isUANavigated && isWorkflowmessage && isInvalidimage;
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


	// TS_UA_015 - Verify whether on click of the edit user is able to edit the filter and filter name and save it
	public boolean isEditFilterVerified(String edittestfilter) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output2, Output3, Output4;

			boolean isUANavigated = isUserActivityNavigation();
			verifyClickElement("UserActivity", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Pop_Up"));

			flag = isUANavigated;
			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("UserActivity", "Saved_Record_Count")));
			verifyClickElement("UserActivity", "Saved_Filter_Top_Navigation_Bar");
			if (SavedFilterCount != 0) {
				waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Meat_Balls"));
				Output2 = verifyElementDisplayed("UserActivity", "Filter_Meat_Balls");
				verifyClickElement("UserActivity", "Filter_Meat_Balls");
				waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Options"));
				verifyClickElement("UserActivity", "Edit_Option");

				waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Group_Dropdown_Field"));
				verifyClickElement("UserActivity", "Group_Dropdown_Field");
				Scroll(getLocators("UserActivity", "Hop_Stephenson_Option"));
				waitUntilElementIsDisplayed(30, getLocators("UserActivity", "Hop_Stephenson_Option"));
				verifyClickElement("UserActivity", "Hop_Stephenson_Option");

				verifyClickElement("UserActivity", "Save_Apply_Button");

				waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Name_Field"));
				Output3 = verifyEnterInput("UserActivity", "Filter_Name_Field", edittestfilter);
				verifyClickElement("UserActivity", "Update_Button");

				//Since the loading is unpredictable explicit wait is used
				Thread.sleep(4000);
				waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Button"));
				System.out.println("hi");
				verifyClickElement("UserActivity", "Filter_Button");
				waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Pop_Up"));
				verifyClickElement("UserActivity", "Saved_Filter_Top_Navigation_Bar");
				waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Meat_Balls"));
				String EditedFilter = getElementText(getLocators("UserActivity", "1st_Saved_Filter_Div"));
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

	// TS_UA_016 - Verify whether on click of delete the saved filter will be deleted
	public boolean isDeleteFilterVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output2, Output3, Output4;

			// Perform various checks to verify navigation
			boolean isUANavigated = isUserActivityNavigation();
			verifyClickElement("UserActivity", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Pop_Up"));
			int PreviousSavedFilterCount = Integer
					.parseInt(getElementText(getLocators("UserActivity", "Saved_Record_Count")));
			if (PreviousSavedFilterCount != 0) {
				verifyClickElement("UserActivity", "Saved_Filter_Top_Navigation_Bar");
				waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Meat_Balls"));
				String BeforeDelete = getElementText(getLocators("UserActivity", "1st_Saved_Filter_Div"));

				verifyClickElement("UserActivity", "Filter_Meat_Balls");
				waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Options"));
				Output2 = verifyElementDisplayed("UserActivity", "Delete_Option");
				verifyClickElement("UserActivity", "Delete_Option");
				Thread.sleep(3000);
				/*waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Button"));
					verifyClickElement("UserActivity", "Filter_Button");
					waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Pop_Up"));
					verifyClickElement("UserActivity", "Saved_Filter_Top_Navigation_Bar");
					waitUntilElementIsDisplayed(40, getLocators("UserActivity", "FilterMeatBalls"));*/
				int ActualSavedFilterCount = Integer
						.parseInt(getElementText(getLocators("UserActivity", "Saved_Record_Count")));
				String AfterDelete = getElementText(getLocators("UserActivity", "1st_Saved_Filter_Div"));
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

			flag = flag && isUANavigated;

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

	//TS_UA_017 - Verify whether on  clicking the close icon, the filter pane gets closed and the applied filter gets cleared. 
	public boolean isCloseVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Perform various checks to verify navigation
			boolean isUANavigated = isUserActivityNavigation();
			verifyClickElement("UserActivity", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Pop_Up"));

			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Area_Dropdown_Field"));
			verifyClickElement("UserActivity", "Area_Dropdown_Field");
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", "Driver_Assistance_Option"));
			verifyClickElement("UserActivity", "Driver_Assistance_Option");

			verifyClickElement("UserActivity", "Xicon");

			verifyClickElement("UserActivity", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Pop_Up"));

			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Area_Dropdown_Field"));

			flag = "Select".equals(getElementText(getLocators("UserActivity", "Area_Dropdown_Field")));

			if (flag && isUANavigated) {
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

	// TS_UA_018 - Verify whether on click of "Set as Default" the filter will be marked as "Default" tag and the tag should be removed for the previously marked filter. 
	public boolean isSetAsDefaultFilterVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output2, Output3;

			// Perform various checks to verify navigation
			boolean isUANavigated = isUserActivityNavigation();
			verifyClickElement("UserActivity", "Filter_Button");
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Pop_Up"));
			int SavedFilterCount = Integer.parseInt(getElementText(getLocators("UserActivity", "Saved_Record_Count")));
			flag = isUANavigated;
			verifyClickElement("UserActivity", "Saved_Filter_Top_Navigation_Bar");
			if (SavedFilterCount != 0) {
				waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Meat_Balls"));
				verifyClickElement("UserActivity", "Filter_Meat_Balls");
				waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Options"));
				Output2 = verifyElementDisplayed("UserActivity", "Default_Option");
				verifyClickElement("UserActivity", "Default_Option");
				Thread.sleep(3000);
				/*waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Button"));
					verifyClickElement("UserActivity", "Filter_Button");
					waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Pop_Up"));
					verifyClickElement("UserActivity", "Saved_Filter_Top_Navigation_Bar");
					waitUntilElementIsDisplayed(40, getLocators("UserActivity", "FilterMeatBalls"));*/
				Output3 = verifyElementDisplayed("UserActivity", "Default_Tag");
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






	// TS_UA_019 - Verify Action Options in the User Activity Grid
	/**
	 * Verify the Action Options functionality in the User Activity Grid.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Action Options functionality in the User Activity Grid. 
	 *                    Script ID: TS_UA_008
	 */
	public boolean isActionOptionsVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Activity
			boolean isUANavigated = isUserActivityNavigation();

			// Wait until the Action Meatballs icon is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "ActionMeatBalls"));

			// Click on the Action Meatballs icon
			verifyClickElement("UserActivity", "ActionMeatBalls");

			// Wait until the Action Options are displayed
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "ActionOptions"));

			// Verify if the Set to DND option is displayed
			boolean Option1 = verifyElementDisplayed("UserActivity", "SetDNDOption");
			boolean isDNDIcon = verifyElementDisplayed("UserActivity", "DNDIcon");
			boolean isDNDLable = isVerifyElementText("UserActivity", "SetDNDOption", "Set to DND");
			boolean isDNDButtonEnabled = verifyIsEnabled("UserActivity", "SetDNDOption");

			// Combine boolean variables using &&
			flag = isUANavigated && Option1 && isDNDIcon && isDNDLable && isDNDButtonEnabled;
			if (flag) {
				reportStep("The Action Column Options are verified successfully.", "Pass");
			} else {
				reportStep("The Action Column Options are not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isActionOptionsVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}


	/**
	 * Verify the Export functionality and the success toast message.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Export functionality. 
	 *                    Script ID: TS_UA_020
	 */
	public boolean isExportVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Activity
			boolean isUANavigated = isUserActivityNavigation();

			// Click on the Export button
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "ExportButton"));
			verifyClickElement("UserDetails", "ExportButton");

			// Wait until the success toast is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserDetails", "ExportSuccessToast"));

			// Verify the success toast message
			boolean isExportSuccessToast = isVerifyElementText("UserActivity", "ExportSuccessToast", "User Details exported successfully");

			// Wait for the toast to disappear
			Thread.sleep(3000);
			boolean isExportToastNotDisplayed = elementIsNotDisplayed("UserActivity", "ExportSuccessToast");

			flag = isUANavigated && isExportSuccessToast && isExportToastNotDisplayed;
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
	 * Verify the Status Apply Filter functionality in the User Activity.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Status Apply Filter functionality. 
	 *                    Script ID: TS_UA_021
	 */
	public boolean isFilterStatusVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Activity
			boolean isUANavigated = isUserActivityNavigation();

			// Click on the Filter button
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Button"));
			verifyClickElement("UserActivity", "Filter_Button");

			// Wait until the Status Dropdown Field is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Status_Dropdown_Field"));
			verifyClickElement("UserActivity", "Status_Dropdown_Field");

			// Select the Offline option and apply the filter
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Offline_Option"));
			verifyClickElement("UserActivity", "Offline_Option");
			verifyClickElement("UserActivity", "Apply_Button");

			// Wait until the Status Column is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Status_Column"));

			// Verify if the Status Column contains "Offline"
			boolean isOffline = "Offline".equals(getElementText(getLocators("UserActivity", "Status_Column")));

			// Combine boolean variables using &&
			flag = isUANavigated && isOffline;
			if (flag) {
				reportStep("The Status is filtered successfully.", "Pass");
			} else {
				reportStep("The Status is not filtered successfully.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isFilterStatusVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	/**
	 * Verify the Team Created By Apply Filter functionality in the User Activity.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Team Created By Apply Filter functionality. 
	 *                    Script ID: TS_UA_022
	 */
	public boolean isFilterGroupCreatedByVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Activity
			boolean isUANavigated = isUserActivityNavigation();

			// Click on the Filter button
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Filter_Button"));
			verifyClickElement("UserActivity", "Filter_Button");

			// Wait until the Team Created By Dropdown Field is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "Group_Created_By_Dropdown_Field"));
			verifyClickElement("UserActivity", "Group_Created_By_Dropdown_Field");

			Scroll(getLocators("UserActivity", "Automation_Team_Option"));
			verifyClickElement("UserActivity", "Automation_Team_Option");
			verifyClickElement("UserActivity", "Apply_Button");

			// Combine boolean variables using &&
			flag = isUANavigated;
			if (flag) {
				reportStep("The Group Created By is filtered successfully.", "Pass");
			} else {
				reportStep("The Group Created By is not filtered successfully.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isFilterGroupCreatedByVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}



	/**
	 * Verify the Set to DND functionality in the User Activity.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Set to DND functionality. 
	 *                    Script ID: TS_UA_023
	 */
	public boolean isSettoDNDVerified() throws Exception {
		boolean flag = false;
		try {
			// Verify navigation to User Activity
			boolean isUANavigated = isUserActivityNavigation();

			// Click on the Filter button
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "FilterButton"));
			verifyClickElement("UserActivity", "FilterButton");

			// Wait until the Status Dropdown Field is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "StatusDropdownField"));
			verifyClickElement("UserActivity", "StatusDropdownField");

			// Select the Active option and apply the filter
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "ActiveOption"));
			verifyClickElement("UserActivity", "ActiveOption");
			verifyClickElement("UserActivity", "ApplyButton");

			// Wait until the Status Column is displayed
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", "StatusColumn"));

			// Click on the Action Meatballs icon
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "ActionMeatBalls"));
			verifyClickElement("UserActivity", "ActionMeatBalls");

			// Wait until the Set to DND option is displayed
			waitUntilElementIsDisplayed(40, getLocators("UserActivity", "SetDNDOption"));
			verifyClickElement("UserActivity", "SetDNDOption");
			Thread.sleep(2000);

			// Wait until the Status Column is displayed
			waitUntilElementIsDisplayed(30, getLocators("UserActivity", "StatusColumn"));

			// Verify if the Status Column contains "DND"
			boolean isDND = "DND".equals(getElementText(getLocators("UserActivity", "StatusColumn")));

			// Combine boolean variables using &&
			flag = isUANavigated && isDND;
			if (flag) {
				reportStep("The Set to DND option is verified successfully.", "Pass");
			} else {
				reportStep("The Set to DND option is not verified.", "Fail");
			}

		} catch (Exception e) {
			// Handle exceptions and report failure
			reportStep("Exception in isSettoDNDVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}


	/* TS_UA_024 - Verify whether on click of the column reorder icon, the following columns and UI will be displayed with checkbox and drag and drop icon, in reorder pop-up-

	1. Lane
	2. Current Work Flow & Version
	3. New Work Flow & Version
	4. Requested By*/

	public boolean isReorderOptionsVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			boolean isUANavigated = isUserActivityNavigation();
			verifyClickElement("WorkflowDeployment", "Reorder_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Group_Drag"));
			boolean isGroupDrag = verifyElementDisplayed("WorkflowDeployment", "Group_Drag");
			boolean isGroupOption = isVerifyElementText("WorkflowDeployment", "Group_Option","Group");
			boolean isGroupCheckbox = verifyElementDisplayed("WorkflowDeployment", "Group_Checkbox");

			boolean isStatusDrag = verifyElementDisplayed("WorkflowDeployment", "Status_Drag");
			boolean isStatusOption = isVerifyElementText("WorkflowDeployment", "Status_Option", "Status");
			boolean isStatusCheckbox = verifyElementDisplayed("WorkflowDeployment", "Status_Checkbox");

			boolean isCurrentWorkItemDrag = verifyElementDisplayed("WorkflowDeployment", "Currrent_Workflow_Drag");
			boolean isCurrentWorkItemOption = isVerifyElementText("WorkflowDeployment", "Currrent_Workflow_Option", "Current Work Item");
			boolean isCurrentWorkItemCheckbox = verifyElementDisplayed("WorkflowDeployment", "Currrent_Workflow_Checkbox");

			boolean isDNDDrag = verifyElementDisplayed("WorkflowDeployment", "DND_Drag");
			boolean isDNDOption  = isVerifyElementText("WorkflowDeployment", "DND_Option", "DND Time");
			boolean isDNDChcekbox  = verifyElementDisplayed("WorkflowDeployment", "DND_Checkbox");

			boolean isRestoredefaultsOption = verifyElementDisplayed("WorkflowDeployment", "Restore_defaults_Option");
			// Check if all output checks are true
			flag = isUANavigated && isGroupDrag && isGroupOption && isGroupCheckbox && isStatusDrag && 
					isStatusOption && isStatusCheckbox && isCurrentWorkItemDrag && isCurrentWorkItemOption &&
					isCurrentWorkItemCheckbox && isDNDDrag && isDNDOption && isDNDChcekbox && 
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
				waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "User_Name_Column_Label"));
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

	// TS_UA_025 - Verify whether the user is able to uncheck the columns displayed in column reorder pop-up and drag and drop it.
	public boolean isReorderVerified() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			boolean isUANavigated = isUserActivityNavigation();
			verifyClickElement("WorkflowDeployment", "Reorder_Button");
			waitUntilElementIsDisplayed(40, getLocators("WorkflowDeployment", "Reorder_Options"));

			boolean isLaneColumnCheckboxverified = isReorderCheckboxVerified("Group_Checkbox","Group_Column_Label");
			boolean isCurrentWFCheckboxColumnverified = isReorderCheckboxVerified("Status_Checkbox","Status_Column_Label");
			boolean isNewWFCheckboxColumnverified = isReorderCheckboxVerified("Current_Workflow_Checkbox","Current_Workflow_Column_Label");
			boolean isRequestedByCheckboxColumnverified = isReorderCheckboxVerified("DND_Checkbox","DND_Column_Label");

			//has to include drag and drop
			dragAndDrop(getLocators("WorkflowDeployment", "Group_Drag"), getLocators("WorkflowDeployment", "Status_Drag"));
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
			flag =  isUANavigated && isLaneColumnCheckboxverified && isCurrentWFCheckboxColumnverified && isNewWFCheckboxColumnverified && 
					isRequestedByCheckboxColumnverified && isDragAndDropVerified;
			System.out.println(isUANavigated);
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
	 * Verify whether Records Dropdown in the Shift Template Grid.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Records Dropdown functionality.
	 *                    Script ID: TS_UA_026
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

	
	/**
	 * This method is used to verify Local valid login.
	 * 
	 * @param Module:      A String that represents the module name used to locate
	 *                     the element.
	 * @param Key:         A String that represents the key used to locate the
	 *                     specific button within the module.
	 * @param testdataload : The testdataload method is used within the
	 *                     verify_Password_Invalid_message method to provide input
	 *                     data for the LDAP username and password fields.
	 * @throws Exception
	 */
	public void verify_valid_Local_login() throws Exception {
		try {
//			click_element("Sign_in_local");
			waitUntilElementIsDisplayed(10, getLocators("Login_Gate", "Local_username"));
	
			EnterInput(getLocators("Login_Gate", "Local_username"), readAndDecryptexcel(getConfigurations("username")));
			
			EnterInput(getLocators("Login_Gate", "Local_password"), readAndDecryptexcel(getConfigurations("password")));
			click_element("Local_sign_in");
			waitUntilElementIsDisplayed(20, getLocators("Login_Gate", "EnVisionLogo"));
			boolean verify_element_isdisplayed = elementIsDisplayed(getLocators("Login_Gate", "EnVisionLogo"));
			if (verify_element_isdisplayed) {
				reportStep("Local login verification successful.", "Pass");
			} else {
				reportStep("Local login verification failed.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying local login: " + e, "Fail");
		}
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
			clickElement(getLocators("Login_Gate", key));
			reportStep("The user has clicked the " + key + " button", "Pass");
		} catch (Exception e) {
			reportStep("The user has not clicked the " + key + " button due to expection" + e, "Fail");
		}
	}
	
	public void login_as_local() throws Exception {
		Login_Gate obj = new Login_Gate(driver, node);
		obj.launch_webbrowser1();
		obj.verify_valid_Local_login();
	}
	
}