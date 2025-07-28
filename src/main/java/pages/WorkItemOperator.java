package pages;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;

public class WorkItemOperator extends WebBase {
	public WorkItemOperator(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	/**
	 * This method is used to verify element is displayed
	 *
	 * @param key:      A String that represents the key used to locate the element
	 *                  whose text needs to be verified.
	 * @param expected: A String that represents the expected text value that the
	 *                  element should display.
	 * @return
	 * @throws Exception
	 */
	public boolean verify_element_isdisplayed(String key) throws Exception {
		try {

			waitUntilElementIsDisplayed(30, getLocators("Operator", key));
			boolean flag = isDisplayed(getLocators("Operator", key));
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
	 * This method is used to the Click element
	 *
	 * @param key: A String that represents the key used to locate the element to be
	 *             clicked.
	 * @throws Exception
	 */
	public void click_element(String key) throws Exception {
		try {
			waitUntilElementIsClickable(30, getLocators("Operator", key));
			clickElement(getLocators("Operator", key));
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
			waitUntilElementIsDisplayed(30, getLocators("Operator", key));
			boolean flag = verifyElementtext(getLocators("Operator", key), expected);
			if (flag) {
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
	 * This method is used to verify if a button is disabled.
	 *
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public void isDisabled(String Module, String Key) throws Exception {
		try {
			boolean a = locateElement(getLocators(Module, Key)).isEnabled();
			if (a == false) {
				reportStep("The button is disabled", "Pass");
			} else {
				reportStep("The button is enabled", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the button status: " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify if the input field accepts only alphabetic
	 * characters.
	 *
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifyAlpha(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);

		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);

		inputField.sendKeys("abcABC");
		boolean equals = inputField.getAttribute("value").equals("abcABC"); // Alpha

		// Clear again using the same method
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);

		return equals;
	}

	/**
	 * This method is used to verify if the input field contains only numeric
	 * characters.
	 *
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifyNumeric(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		inputField.sendKeys("123456");
		boolean equals = inputField.getAttribute("value").equals("123456"); // Numeric
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		return equals;
	}

	/**
	 * This method is used to verify if the input field contains only special
	 * characters.
	 *
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifySpecial(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		inputField.sendKeys("!@#$%^"); // Special
		boolean equals = inputField.getAttribute("value").equals("!@#$%^");
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		return equals;
	}

	/**
	 * This method is used to verify if the input field contains a combination of
	 * alphabetic and numeric characters.
	 *
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifyAlphaNumeric(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		inputField.sendKeys("abc123ABC"); // AlphaNumeric
		boolean equals = inputField.getAttribute("value").equals("abc123ABC");
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		return equals;
	}

	/**
	 * This method is used to verify if the input field contains a combination of
	 * alphabetic and special characters.
	 *
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifyAlphaSpecial(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		inputField.sendKeys("abc!@#ABC"); // AlphaSpecial
		boolean equals = inputField.getAttribute("value").equals("abc!@#ABC");
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		return equals;
	}

	/**
	 * This method is used to verify if the input field contains a combination of
	 * numeric and special characters.
	 *
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifyNumericSpecial(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		inputField.sendKeys("123!@#456"); // NumericSpecial
		boolean equals = inputField.getAttribute("value").equals("123!@#456");
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		return equals;
	}

	/**
	 * This method is used to verify if the input field contains a combination of
	 * alphabetic, numeric, and special characters.
	 *
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifyAlphaNumericSpecial(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		inputField.sendKeys("abc123!@#ABC"); // AlphaNumericSpecial
		boolean equals = inputField.getAttribute("value").equals("abc123!@#ABC");
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		return equals;
	}

	/**
	 * This method is used to verify the maximum input length of the input field.
	 *
	 * @param module:    A String that represents the module name used to locate the
	 *                   element.
	 * @param key:       A String that represents the key used to locate the
	 *                   element.
	 * @param maxLength: An int that represents the maximum allowed length of the
	 *                   input.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifyMaxLength(String module, String key, int maxLength) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		String maxInput = "";
		for (int i = 0; i < maxLength + 1; i++) {
			maxInput += "a"; // Adding characters beyond the maximum allowed length
		}
		inputField.clear();
		inputField.sendKeys(maxInput);
		String actualText = inputField.getAttribute("value");
		int actualTextLength = actualText.length();
		reportStep("The user can enter " + actualTextLength + " characters in the input field", "info");
		return actualTextLength == maxLength;
	}

	/**
	 * This method verifies all combinations of input types and the maximum input
	 * length.
	 *
	 * @param module:    A String that represents the module name used to locate the
	 *                   element.
	 * @param key:       A String that represents the key used to locate the
	 *                   element.
	 * @param maxLength: An int that represents the maximum allowed length of the
	 *                   input.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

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
	public boolean verifyAllCombinations(String module, String key, int maxLength) {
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
				reportStep("User can enter more than the maximum length in " + key + " field", "fail");
				allPassed = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
			allPassed = false;
		}
		return allPassed;
	}

	/**
	 * Launches the browser, navigates to the URL, and verifies navigation success.
	 * 
	 * @return Operator instance for further use.
	 * @throws RuntimeException If navigation fails.
	 */
	public WorkItemOperator openBrowserAndNavigate() {
		try {
			driver.get(getConfigurations("url"));
			waitUntilElementIsDisplayed(40, getLocators("Operator", "LynxisLogo"));
			reportStep("The user has launched the browser and navigated to the URL", "info");
		} catch (Exception e) {
			try {
				reportStep("The user was not able to navigate to the application: " + e, "fail");
			} catch (Exception e1) {
				e1.printStackTrace();
			}
			throw new RuntimeException();
		}
		return this;
	}

	/**
	 * Enters the User ID into the specified element after ensuring it is displayed.
	 * 
	 * @return the current instance of Operator
	 * @throws Exception if an error occurs during the input action
	 */
	public WorkItemOperator enterUserId() throws Exception {
		try {
			// Wait until the UserID element is displayed
			waitUntilElementIsDisplayed(30, getLocators("Operator", "UserID"));

			// Enter the User ID
			EnterInput(getLocators("Operator", "UserID"), "Automation01");

			// Report successful entry of the User ID
			reportStep("The user has entered the User ID", "pass");
		} catch (Exception e) {
			// Report failure to enter the User ID
			reportStep("The user was not able to enter the User ID. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Enters the password into the specified element after ensuring it is
	 * displayed.
	 * 
	 * @return the current instance of Operator
	 * @throws Exception if an error occurs during the input action
	 */
	public WorkItemOperator enter_Password() throws Exception {
		try {
			// Wait until the Password element is displayed
			waitUntilElementIsDisplayed(30, getLocators("Operator", "Password"));

			// Enter the password
			EnterInput(getLocators("Operator", "Password"), "Testing@123");

			// Report successful entry of the password
			reportStep("The user has entered the password", "pass");

			click_element("SignIn");
			verify_element_isdisplayed("Admin");
		} catch (Exception e) {
			// Report failure to enter the password
			reportStep("The user was not able to enter the password. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	public void LoginFlow() throws Exception {

		openBrowserAndNavigate();
		enterUserId();
		enter_Password();

	}

	/**
	 * Navigates to the Operator UI, verifies each element is displayed, scrolls to
	 * it, parses its text, splits into segments, and reports each segment.
	 * 
	 * @throws Exception if any error occurs during element processing
	 */
	public void OperatorUI() throws Exception {
		try {
			// Navigate to Operator UI
			click_element("Operations");
			click_element("OperatorConsole");

			// Verify that the Operator header is displayed
			if (verify_element_isdisplayed("OperatorHeader")) {
				reportStep("OperatorHeader is displayed successfully.", "pass");
			} else {
				reportStep("OperatorHeader is not displayed.", "fail");
			}

			verify_element_isdisplayed("OperatorLogo");
			verify_element_isdisplayed("Insight");
			verify_element_isdisplayed("Operations");
			verify_element_isdisplayed("UserIcon");
			verify_element_isdisplayed("PauseQueuing");
//			verify_element_isdisplayed("NoWorkItem");
//			verify_element_isdisplayed("ReceiveNotification");
//			verify_element_isdisplayed("ReceiveNotification");
			
			// Locate the element
			WebElement locateElement = locateElement(getLocators("Operator", "IdleColor"));

			// Get the background color CSS value
			String cssValue = locateElement.getCssValue("background-color");

			// Print the retrieved value
			System.out.println("Background color: " + cssValue);

			// Verify if the background color matches the expected value
			if (cssValue.equals("rgba(51, 196, 117, 1)")) {
			    reportStep("IdleColor matches the expected value: " + cssValue, "pass");
			} else {
			    reportStep("IdleColor does NOT match the expected value. Found: " + cssValue, "fail");
			}

		} catch (Exception e) {
			// Handle overall exception
			reportStep("An error occurred while processing Operator UI elements: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Scrolls to the specified web element to make it visible on the screen.
	 * 
	 * @param element The web element to scroll to
	 * @throws Exception
	 */
	public void scrollToElement(WebElement element) throws Exception {
		try {
			// Use JavaScriptExecutor to scroll to the element
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true);", element);
		} catch (Exception e) {
			// Handle any errors during scrolling
			reportStep("An error occurred while scrolling to the element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public void navigateToOperator() throws Exception {
		click_element("Operations");
		click_element("OperatorConsole");

		// Verify that the Operator header is displayed
		if (verify_element_isdisplayed("OperatorHeader")) {
			reportStep("OperatorHeader is displayed successfully.", "pass");
		} else {
			reportStep("OperatorHeader is not displayed.", "fail");
		}

	}
	
	
	
	public void verifylogoutfunctionality() throws Exception {
		
		click_element("UserIcon");
		click_element("Logout");
		verify_element_isdisplayed("UserID");

	}

	
	public void verifypausequeueingbutton() throws Exception {
		
		click_element("PauseQueuing");
		verify_element_isdisplayed("YouareDND");
		verify_element_isdisplayed("DNDNotification");
		

	}
	
	
	
	public void verifyDNDActivityINUserActivity() throws Exception {
		
		click_element("PauseQueuing");
		verify_element_isdisplayed("YouareDND");
		click_element("Operations");
		click_element("UserActivity");

	}
	
	
	
	/**
	 * This method enters "Automation Team" into the UserActivitySearch field and presses Enter.
	 *
	 * @throws Exception if there is an issue locating or interacting with the element.
	 */
	public void searchUserActivity() throws Exception {
	    try {
	        // Locate the search field
	    	waitUntilElementIsDisplayed(30, (getLocators("Operator", "UserActivitySearch")));
	        WebElement searchField = locateElement(getLocators("Operator", "UserActivitySearch"));

	        // Ensure the search field is available
	        if (searchField != null) {
	            // Clear existing text, enter "Automation Team", and press Enter
	            searchField.sendKeys(Keys.CONTROL, "a"); // Select all text
	            searchField.sendKeys(Keys.BACK_SPACE); // Delete existing input
	            searchField.sendKeys("Automation Team"); // Enter new text
	            searchField.sendKeys(Keys.ENTER); // Press Enter
	            
	            reportStep("Entered 'Automation Team' into UserActivitySearch and pressed Enter.", "Pass");
	        } else {
	            reportStep("UserActivitySearch field not found.", "Fail");
	        }
	    } catch (Exception e) {
	        reportStep("An error occurred while searching: " + e.getMessage(), "Fail");
	    }
	}
	
	
	
	/**
	 * This method simulates a space key press using the Actions class.
	 * @throws Exception 
	 */
	public void pressSpaceKey() throws Exception {
	    try {
	    	 Robot robot = new Robot();
	            robot.keyPress(KeyEvent.VK_SPACE);
	            robot.keyRelease(KeyEvent.VK_SPACE);

	        reportStep("Space key pressed successfully.", "Pass");
	    } catch (Exception e) {
	        reportStep("An error occurred while pressing the space key: " + e.getMessage(), "Fail");
	    }
	}
	
	
	public void pressEnterKey() throws Exception {
	    try {
	    	 Robot robot = new Robot();
	            robot.keyPress(KeyEvent.VK_ENTER);
	            robot.keyRelease(KeyEvent.VK_ENTER);

	        reportStep("Space key pressed successfully.", "Pass");
	    } catch (Exception e) {
	        reportStep("An error occurred while pressing the space key: " + e.getMessage(), "Fail");
	    }
	}
	
	
	
	
	
	/**
	 * This method verifies whether the "AcceptButton" is displayed on the UI.
	 *
	 * @return true if the button is visible, false otherwise.
	 * @throws Exception if there is an issue locating the element.
	 */
	public boolean isAcceptButtonDisplayed() throws Exception {
	    try {
	        // Wait for the element to appear within 30 seconds
	        
	        // Check if the element is displayed
	        boolean flag = isDisplayed(getLocators("Operator", "AcceptButton"));
	        
	        // Log result and return status
	        if (flag) {
	            reportStep("AcceptButton is successfully displayed in UI", "fail");
	            return true;
	        } else {
	            reportStep(" user will not receive any work item notification when the user is on DND", "pass");
	            return false;
	        }
	    } catch (Exception e) {
	        // Handle exception and log failure
	        reportStep(" user will not receive any work item notification when the user is on DND " , "pass");
	        return false;
	    }
	}
	
	
	
	/**
	 * This method verifies whether the "DNDTiming" element is displayed and retrieves its text.
	 *
	 * @return The text of the DNDTiming element if displayed, otherwise an empty string.
	 * @throws Exception if there is an issue locating the element.
	 */
	public String getDNDTimingText() throws Exception {
	    try {
	        // Wait for the element to be displayed
	        waitUntilElementIsDisplayed(30, getLocators("Operator", "DNDTiming"));

	        // Check if the element is displayed
	        WebElement dndElement = locateElement(getLocators("Operator", "DNDTiming"));
	        if (dndElement.isDisplayed()) {
	            String text = dndElement.getText();
	            reportStep("DNDTiming is displayed with text: " + text, "Pass");
	            return text;
	        } else {
	            reportStep("DNDTiming is not displayed", "Fail");
	            return "";
	        }
	    } catch (Exception e) {
	        reportStep("Error retrieving DNDTiming text: " + e.getMessage(), "Fail");
	        return "";
	    }
	}
	
	
	/**
	 * This method verifies whether the "UserActivityUserName" element is displayed and retrieves its text.
	 *
	 * @return The text of the UserActivityUserName element if displayed, otherwise an empty string.
	 * @throws Exception if there is an issue locating the element.
	 */
	public String getUserActivityUserNameText() throws Exception {
	    try {
	        // Wait for the element to be displayed
	        waitUntilElementIsDisplayed(30, getLocators("Operator", "UserActivityUserName"));

	        // Locate the element
	        WebElement userNameElement = locateElement(getLocators("Operator", "UserActivityUserName"));

	        // Check if the element is displayed
	        if (userNameElement.isDisplayed()) {
	            String text = userNameElement.getText();
	            reportStep("UserActivityUserName is displayed with text: " + text, "Pass");
	            return text;
	        } else {
	            reportStep("UserActivityUserName is not displayed", "Fail");
	            return "";
	        }
	    } catch (Exception e) {
	        reportStep("Error retrieving UserActivityUserName text: " + e.getMessage(), "Fail");
	        return "";
	    }
	}
}
