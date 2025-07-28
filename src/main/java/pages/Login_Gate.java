package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import ProjectSpecificBase.WebBase;

public class Login_Gate extends WebBase {
	public Login_Gate(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	/**
	 * This method is used to launch the web browser
	 *
	 * @param locatorpath - The locator path is used.
	 * @throws Exception
	 */
	public void launch_Wobrowser() throws Exception {
//		try {
		String a = "url1";
		driver.get(a);
		Thread.sleep(4000);
//			// waitUntilElementIsDisplayed(40, getLocators("Login_Gate", "LynxisGateLogo"));
//			boolean b = elementIsDisplayed(getLocators("Login_Gate", "LynxisGateLogo"));
//			if (b) {
//				reportStep("The user has launch the browser and punched the URL", "Pass");
//			} else {
//				reportStep("The user is not able to launch the browser and punched the URL", "Fail");
//			}
//		} catch (Exception e) {
//			reportStep("The user can not launch the browser" + e, "Fail");
//		}
		// return null;
	}
	
	public void launch_Kafkawebbrowser() {
		try {
			driver.get(getConfigurations("KAFKA"));
			waitUntilElementIsDisplayed(40, getLocators("Login_Gate", "Kafka_Title"));
			verify_element_isdisplayed("Kafka_Title");
		} catch (Exception e) {
			try {
				reportStep("The user has not able to punch in into the application", "fail");
			} catch (Exception e1) {
				e1.printStackTrace();
			}
			throw new RuntimeException();
		}
	}
	public void launch_Kioskwebbrowser() {
		try {
			driver.get(getConfigurations("KIOSK"));
			waitUntilElementIsDisplayed(40, getLocators("Login_Gate", "Kafka_Title"));
			verify_element_isdisplayed("Kafka_Title");
		} catch (Exception e) {
			try {
				reportStep("The user has not able to punch in into the application", "fail");
			} catch (Exception e1) {
				e1.printStackTrace();
			}
			throw new RuntimeException();
		}
	}
	
	

	public void launch_webbrowser1() {
		try {
			driver.get(getConfigurations("url1"));
			waitUntilElementIsDisplayed(40, getLocators("Login_Gate", "ORCA_Logo"));
			reportStep("The user has launch the browser and punched the URL", "info");
		} catch (Exception e) {
			try {
				reportStep("The user has not able to punch in into the application" + e, "fail");
			} catch (Exception e1) {
				e1.printStackTrace();
			}
			throw new RuntimeException();
		}
	}

	public void launch_Wobrowser(String Application) throws Exception {

		try {
			boolean Output1;
			// Launch the browser and navigate to the specified URL
			if (Application.equals("Kafka")) {
				driver.get(getConfigurations("kafka_url"));

				// Wait until the Sign-in element is displayed on the page
				waitUntilElementIsDisplayed(40, getLocators("WorkFlowDataBase", "Kafka_Dashboard_Title"));

				// Log the step of launching the browser and navigating to the URL
				reportStep("The user has launched the browser and punched the URL", "info");

				// Verify if the Sign-in element is displayed
				Output1 = verify_element_isdisplayed("Kafka_Dashboard_Title");

				// Check if the Sign-in element is displayed and log the result
				if (Output1) {
					reportStep("The user has successfully landed on the Kafka Dashboard page.", "Pass");
				} else {
					reportStep("The user has not landed on the Kafka Dashboard page.", "Fail");
				}
			}

			else if (Application.equals("Gate")) {
				driver.get(getConfigurations("gate_url"));

				// Wait until the Sign-in element is displayed on the page
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Sign_in_Local_Button"));

				// Log the step of launching the browser and navigating to the URL
				reportStep("The user has launched the browser and punched the URL", "info");

				// Verify if the Sign-in element is displayed
				Output1 = verify_element_isdisplayed("Sign_in_Local_Button");

				// Check if the Sign-in element is displayed and log the result
				if (Output1) {
					reportStep("The user has successfully landed on the login page.", "Pass");
				} else {
					reportStep("The user has not landed on the login page.", "Fail");
				}

			}

		} catch (Exception e) {
			// Log the failure to punch into the application
			reportStep("The user was not able to punch into the application" + e.getMessage(), "Fail");
		}
		return;
	}

	public void launch_webbrowser2() {
		try {
			driver.get(getConfigurations("url"));
			waitUntilElementIsDisplayed(40, getLocators("Role_Management", "Add_New_Role_Title"));
			reportStep("The user has launch the browser and punched the URL", "info");
		} catch (Exception e) {
			try {
				reportStep("The user has not able to punch in into the application", "fail");
			} catch (Exception e1) {
				e1.printStackTrace();
			}
			throw new RuntimeException();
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
	public void verify_element_text(String key, String expected) throws Exception {
		try {
			boolean flag = verifyElementtext(getLocators("Login_Gate", key), expected);
			if (flag == true) {
				reportStep(key + " is displayed sucessfully in UI", "Pass");
			} else {
				reportStep(key + " is not displayed sucessfully in UI", "Fail");
			}

		} catch (Exception e) {
			reportStep(key + " is not displayed sucessfully in UI due to exception" + e, "Fail");
		}
	}

	/**
	 * This method is used to verify element is displayed
	 *
	 * @param key:      A String that represents the key used to locate the element
	 *                  whose text needs to be verified.
	 * @param expected: A String that represents the expected text value that the
	 *                  element should display.
	 * @throws Exception
	 */
	public boolean verify_element_isdisplayed(String key) throws Exception {
		try {
			boolean flag = isDisplayed(getLocators("Login_Gate", key));
			if (flag == true) {
				reportStep(key + " is displayed sucessfully in UI", "Pass");
			} else {
				reportStep(key + " is not displayed sucessfully in UI", "Fail");
			}

		} catch (Exception e) {
			reportStep(key + " is not displayed sucessfully in UI " + e, "Fail");
		}
		return false;
	}

	/**
	 * This method is used to verify Verify login UI elements
	 *
	 * @param key: A String that represents the key used to locate the element whose
	 *             text needs to be verified.
	 * @throws Exception
	 */
	public void verify_UI_elements() throws Exception {
		try {
			boolean verify_element_isdisplayed1 = verify_element_isdisplayed("ORCA_Logo");
			// boolean verify_element_isdisplayed2 =
			// verify_element_isdisplayed("Sign_in_LDAP");
			boolean verify_element_isdisplayed3 = verify_element_isdisplayed("Sign_in_local");
			boolean verify_element_isdisplayed4 = verify_element_isdisplayed("Terms_Privacy");
			if (verify_element_isdisplayed1 && verify_element_isdisplayed3 && verify_element_isdisplayed4) {
				reportStep("The mentioned UI elements are displayed in the login page", "Pass");
			} else {
				reportStep("The mentioned UI elements is not displayed in the login page", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying login UI elements" + e, "Fail");
		}
	}

	/**
	 * This method is used to Verify when clicking Sign in LDAP navigates to LDAP
	 * login
	 * 
	 * @param key: A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public void verify_LDAP_Navigation() throws Exception {
		try {
			click_element("Sign_in_LDAP");
			waitUntilElementIsDisplayed(10, getLocators("Login_Gate", "LDAP_page"));
			boolean verify_element_isdisplayed = verify_element_isdisplayed("LDAP_page");
			if (verify_element_isdisplayed) {
				reportStep("User is successfully navigated to the LDAP login page.", "Pass");
			} else {
				reportStep("User is not navigated to the LDAP login page.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying navigation to the LDAP login page:" + e, "Fail");
		}
	}

	/**
	 * This method is used to Verify the UI elements of LDAP
	 * 
	 * @param key: A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public void verify_UI_LDAP_login() throws Exception {
		try {
			boolean verify_element_isdisplayed1 = verify_element_isdisplayed("ORCA_Logo");
			boolean verify_element_isdisplayed2 = verify_element_isdisplayed("LDAP_Header");
			boolean verify_element_isdisplayed3 = verify_element_isdisplayed("LDAP_Backicon");
			boolean verify_element_isdisplayed4 = verify_element_isdisplayed("LDAP_Username");
			boolean verify_element_isdisplayed5 = verify_element_isdisplayed("LDAP_Password");
			boolean verify_element_isdisplayed6 = verify_element_isdisplayed("LDAP_Password_eye");
			boolean verify_element_isdisplayed7 = verify_element_isdisplayed("LDAP_Sign_in");
			boolean verify_element_isdisplayed8 = verify_element_isdisplayed("LDAP_Terms_page");
			boolean verify_element_isdisplayed9 = verify_element_isdisplayed("LDAP_Privacy_page");
			if (verify_element_isdisplayed1 && verify_element_isdisplayed2 && verify_element_isdisplayed3
					&& verify_element_isdisplayed4 && verify_element_isdisplayed5 && verify_element_isdisplayed6
					&& verify_element_isdisplayed7 && verify_element_isdisplayed8 && verify_element_isdisplayed9) {
				reportStep("The mentioned UI elements are displayed in the LDAP login page", "Pass");
			} else {
				reportStep("The mentioned UI elements is not displayed in the LDAP login page", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying LDAP login UI elements" + e, "Fail");
		}
	}

	/**
	 * This method is used to Verify the back navigation of LDAP Navigation
	 * 
	 * @param key: A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public void verify_LDAP_Back_Navigation() throws Exception {
		try {
			click_element("LDAP_Backicon");
			waitUntilElementIsDisplayed(10, getLocators("Login_Gate", "Sign_in_local"));
			boolean verify_element_isdisplayed = verify_element_isdisplayed("Sign_in_LDAP");
			if (verify_element_isdisplayed) {
				reportStep("LDAP back icon navigated as expected.", "Pass");
			} else {
				reportStep("The LDAP back icon is not navigated as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying LDAP back icon navigation:" + e, "Fail");
		}
	}

	/**
	 * This method is used to Verify the verifyAlpha.
	 * 
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the specific
	 *                input field within the module.
	 * @throws Exception
	 */
	public boolean verifyAlpha(String module, String key) throws Exception {
		try {
			String locator = getLocators(module, key);
			WebElement inputField = locateElement(locator);

			inputField.clear();
			inputField.sendKeys("abcABC");
			boolean equals = inputField.getAttribute("value").equals("abcABC");// Alpha
			inputField.clear();
			return equals;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	/**
	 * This method is used to verify if input field contains only numeric
	 * characters.
	 * 
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the specific
	 *                input field within the module.
	 * @throws Exception
	 */
	public boolean verifyNumeric(String module, String key) throws Exception {

		try {
			String locator = getLocators(module, key);
			WebElement inputField = locateElement(locator);
			inputField.clear();
			inputField.sendKeys("123456");
			boolean equals = inputField.getAttribute("value").equals("123456");// Numeric
			inputField.clear();
			return equals;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;

	}

	/**
	 * This method is used to verify if input field contains only special
	 * characters.
	 * 
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the specific
	 *                input field within the module.
	 * @throws Exception
	 */

	public boolean verifySpecial(String module, String key) throws Exception {
		try {
			String locator = getLocators(module, key);
			WebElement inputField = locateElement(locator);
			inputField.clear();
			inputField.sendKeys("!@#$%^"); // Special
			boolean equals = inputField.getAttribute("value").equals("!@#$%^");
			inputField.clear();
			return equals;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	/**
	 * This method is used to verify if input field contains a combination of
	 * alphabetic and numeric characters.
	 * 
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the specific
	 *                input field within the module.
	 * @throws Exception
	 */
	public boolean verifyAlphaNumeric(String module, String key) throws Exception {

		try {
			String locator = getLocators(module, key);
			WebElement inputField = locateElement(locator);
			inputField.clear();
			inputField.sendKeys("abc123ABC"); // AlphaNumeric
			boolean equals = inputField.getAttribute("value").equals("abc123ABC");
			inputField.clear();
			return equals;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;

	}

	/**
	 * This method is used to verify if input field contains a combination of
	 * alphabetic and special characters
	 * 
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the specific
	 *                input field within the module.
	 * @throws Exception
	 */
	public boolean verifyAlphaSpecial(String module, String key) throws Exception {
		try {
			String locator = getLocators(module, key);
			WebElement inputField = locateElement(locator);
			inputField.clear();
			inputField.sendKeys("abc!@#ABC");
			// AlphaSpecial
			boolean equals = inputField.getAttribute("value").equals("abc!@#ABC");
			inputField.clear();
			return equals;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	/**
	 * This method is used to verify if input field contains a combination of
	 * numeric and special characters
	 * 
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the specific
	 *                input field within the module.
	 * @throws Exception
	 */
	public boolean verifyNumericSpecial(String module, String key) throws Exception {
		try {
			String locator = getLocators(module, key);
			WebElement inputField = locateElement(locator);
			inputField.clear();
			inputField.sendKeys("123!@#456");
			// NumericSpecial
			boolean equals = inputField.getAttribute("value").equals("123!@#456");
			inputField.clear();
			return equals;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;

	}

	/**
	 * This method is used to verify if input field contains a combination of
	 * alphabetic, numeric, and special characters
	 * 
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the specific
	 *                input field within the module.
	 * @throws Exception
	 */
	public boolean verifyAlphaNumericSpecial(String module, String key) throws Exception {
		try {
			String locator = getLocators(module, key);
			WebElement inputField = locateElement(locator);
			inputField.clear();
			inputField.sendKeys("abc123!@#ABC"); // AlphaNumericSpecial
			boolean equals = inputField.getAttribute("value").equals("abc123!@#ABC");
			inputField.clear();
			return equals;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	/**
	 * This method is used to verify maximum input length.
	 * 
	 * @param module:    A String that represents the module name used to locate the
	 *                   element.
	 * @param key:       A String that represents the key used to locate the
	 *                   specific input field within the module.
	 * @param maxLength: An int that represents the maximum allowed length for the
	 *                   input field.
	 * @throws Exception
	 */
	public boolean verifyMaxLength(String module, String key, int maxLength) throws Exception {
		try {
			String locator = getLocators(module, key);
			WebElement inputField = locateElement(locator);
			String maxInput = "80";
			for (int i = 0; i < maxLength + 1; i++) {
				maxInput += "a"; // Adding characters beyond the maximum allowed length
			}
			inputField.clear();
			inputField.sendKeys(maxInput);
			String actualText = inputField.getAttribute("value");
			int ActualText = Integer.parseInt(String.valueOf(actualText.length()));
			reportStep("The user can able to enter" + ActualText + "charecter in email field", "info");
			return ActualText == maxLength;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	/**
	 * This method is used to verify all the combinations.
	 * 
	 * @param module:    A String that represents the module name used to locate the
	 *                   element.
	 * @param key:       A String that represents the key used to locate the
	 *                   specific input field within the module.
	 * @param maxLength: An int that represents the maximum allowed length for the
	 *                   input field.
	 * @throws Exception
	 */
	public void verifyAllCombinations(String module, String key, int maxLength) {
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
				reportStep("User can able to enter more the maximum length in " + key + " field", "fail");
				allPassed = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
			allPassed = false;
		}

		// return allPassed;
	}

	/**
	 * This method is used to verify invalid password validation message.
	 * 
	 * @param key:         A String that represents the key used to locate the
	 *                     specific input field within the module.
	 * @param testdataload : The testdataload method is used within the
	 *                     verify_Password_Invalid_message method to provide input
	 *                     data for the LDAP username and password fields.
	 * @throws Exception
	 */
	public void verify_Password_Invalid_message(String ExpectedValidation) throws Exception {
		try {

			EnterInput(getLocators("Login_Gate", "LDAP_Username"), testdataload("Login", "TS_LG_011", "LDAP Username"));
			EnterInput(getLocators("Login_Gate", "LDAP_Password"),
					testdataload("Login", "TS_LG_011", "LDAP Invalid Password"));
			click_element("LDAP_Sign_in");
			waitUntilElementIsDisplayed(10, getLocators("Login_Gate", "Invalid_password"));
			String elementText = getElementText(getLocators("Login_Gate", "Invalid_password"));

			if (ExpectedValidation.equals(elementText)) {
				reportStep("The expected validation message: " + ExpectedValidation + "  is displayed correctly as: "
						+ elementText, "Pass");
			} else {
				reportStep("The expected validation message: " + ExpectedValidation + "  is displayed wrongly as: "
						+ elementText, "Fail");
			}
		} catch (Exception e) {
			reportStep("An exception occured while verifying the validation and the exception is " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify invalid username validation message.
	 * 
	 * @param key:         A String that represents the key used to locate the
	 *                     specific input field within the module.
	 * @param testdataload : The testdataload method is used within the
	 *                     verify_Password_Invalid_message method to provide input
	 *                     data for the LDAP username and password fields.
	 * @throws Exception
	 */
	public void verify_username_Invalid_message(String ExpectedValidation) throws Exception {
		try {
			EnterInput(getLocators("Login_Gate", "LDAP_Username"),
					testdataload("Login", "TS_LG_011", "LDAP Invalid Username"));
			EnterInput(getLocators("Login_Gate", "LDAP_Password"), testdataload("Login", "TS_LG_011", "LDAP Password"));
			click_element("LDAP_Sign_in");
			waitUntilElementIsDisplayed(10, getLocators("Login_Gate", "Invalid_username"));
			String elementText = getElementText(getLocators("Login_Gate", "Invalid_username"));
			if (ExpectedValidation.equals(elementText)) {
				reportStep("The expected validation message: " + ExpectedValidation + "  is displayed correctly as: "
						+ elementText, "Pass");
			} else {
				reportStep("The expected validation message: " + ExpectedValidation + "  is displayed wrongly as: "
						+ elementText, "Fail");
			}
		} catch (Exception e) {
			reportStep("The validation message for the username is not displayed" + e, "Fail");
		}
	}

	/**
	 * This method is used to verify invalid username and invalid password
	 * 
	 * @param key:         A String that represents the key used to locate the
	 *                     specific input field within the module.
	 * @param testdataload : The testdataload method is used within the
	 *                     verify_Password_Invalid_message method to provide input
	 *                     data for the LDAP username and password fields.
	 * @throws Exception
	 */
	public void verify_Invalid_message(String ExpectedValidation) throws Exception {
		try {
			EnterInput(getLocators("Login_Gate", "LDAP_Username"),
					testdataload("Login", "TS_LG_011", "LDAP Invalid Username"));
			EnterInput(getLocators("Login_Gate", "LDAP_Password"),
					testdataload("Login", "TS_LG_011", "LDAP Invalid Password"));
			click_element("LDAP_Sign_in");
			waitUntilElementIsDisplayed(10, getLocators("Login_Gate", "invalid_username_password"));
			String elementText = getElementText(getLocators("Login_Gate", "invalid_username_password"));
			if (ExpectedValidation.equals(elementText)) {
				reportStep("The expected validation message: " + ExpectedValidation + "  is displayed correctly as: "
						+ elementText, "Pass");
			} else {
				reportStep("The expected validation message: " + ExpectedValidation + "  is displayed wrongly as: "
						+ elementText, "Fail");
			}
		} catch (Exception e) {
			reportStep("The validation message for the username and password is not displayed" + e, "Fail");
		}
	}

	/**
	 * This method is used to verify inactive user login using valid creds
	 * 
	 * @param key:         A String that represents the key used to locate the
	 *                     specific input field within the module.
	 * @param testdataload : The testdataload method is used within the
	 *                     verify_Password_Invalid_message method to provide input
	 *                     data for the LDAP username and password fields.
	 * @throws Exception
	 */
	public void verify_inactive_user_login(String ExpectedValidation) throws Exception {
		try {
			EnterInput(getLocators("Login_Gate", "LDAP_Username"),
					testdataload("Login", "TS_LG_011", "LDAP Inactive usename"));
			EnterInput(getLocators("Login_Gate", "LDAP_Password"),
					testdataload("Login", "TS_LG_011", "LDAP Inactive Password"));
			click_element("LDAP_Sign_in");
			waitUntilElementIsDisplayed(10, getLocators("Login_Gate", "Invalid_user_login"));
			String elementText = getElementText(getLocators("Login_Gate", "Invalid_user_login"));
			if (ExpectedValidation.equals(elementText)) {
				reportStep("The expected validation message: " + ExpectedValidation + "  is displayed correctly as: "
						+ elementText, "Pass");
			} else {
				reportStep("The expected validation message: " + ExpectedValidation + "  is displayed wrongly as: "
						+ elementText, "Fail");
			}
		} catch (Exception e) {
			reportStep("The validation message for the inactive user login is displayed" + e, "Fail");
		}
	}

	/**
	 * Is disabled method
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                button within the module.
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
			// TODO Auto-generated catch block
			reportStep("The button is enabled" + e, "Fail");
		}
	}

	/**
	 * This method is used to verify sign-in button is disabled.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                button within the module.
	 * @throws Exception
	 */
	public void verify_signin_isdisabled(String module, String key) throws Exception {
		try {
			isDisabled(module, key);
		} catch (Exception e) {
			reportStep("The sign in button is enabled without filling mand fields" + e, "Fail");
		}
	}

	/**
	 * This method is used to verify LDAP password is entered and clicked eye icon.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                button within the module.
	 * @throws Exception
	 */
	public void enter_LDAP_password_click_password_eye_field() throws Exception {
		try {
			EnterInput(getLocators("Login_Gate", "LDAP_Password"), "David@123");
			boolean attribute1 = getAttribute(getLocators("Login_Gate", "LDAP_Password"), "type", "password");
			if (attribute1) {
				reportStep("Entered password is displayed in encrypted format.", "Pass");
			} else {
				reportStep("Entered password is not displayed in encrypted format.", "Fail");
			}
			click_element("LDAP_Password_eye");
			boolean attribute2 = getAttribute(getLocators("Login_Gate", "LDAP_Password"), "type", "text");
			if (attribute2) {
				reportStep("Entered password is displayed in decrypted format.", "Pass");
			} else {
				reportStep("Entered password is not displayed in decrypted format.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying password eye icon: " + e, "Fail");
		}

	}

	/**
	 * This method is used to verify Local password is entered and clicked eye icon.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                button within the module.
	 * @throws Exception
	 */
	public void enter_Local_password_click_password_eye_field() throws Exception {
		try {
			EnterInput(getLocators("Login_Gate", "Local_password"), "David@123");
			boolean attribute1 = getAttribute(getLocators("Login_Gate", "Local_password"), "type", "password");
			if (attribute1) {
				reportStep("Entered password is displayed in encrypted format.", "Pass");
			} else {
				reportStep("Entered password is not displayed in encrypted format.", "Fail");
			}
			click_element("Local_password_eye");
			boolean attribute2 = getAttribute(getLocators("Login_Gate", "Local_password"), "type", "text");
			if (attribute2) {
				reportStep("Entered password is displayed in decrypted format.", "Pass");
			} else {
				reportStep("Entered password is not displayed in decrypted format.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying password eye icon: " + e, "Fail");
		}

	}

	/**
	 * This method is used to verify Local password is encrypted.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                button within the module.
	 * @throws Exception
	 */
	public void verify_encrypted_attribute_password_field(String module, String key) throws Exception {
		try {
			boolean flag = getAttribute(getLocators(module, key), "type", "password");
			if (flag == true) {
				reportStep("Entered password is displayed in encrypted format.", "Pass");
			} else {
				reportStep("Entered password is not displayed in encrypted format.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying " + key + "encryption: " + e, "Fail");
		}

	}

	/**
	 * This method is used to verify Local password is decrypted.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                button within the module.
	 * @throws Exception
	 */
	public void verify_decrypted_attribute_password_field(String module, String key) throws Exception {
		try {
			boolean flag = getAttribute(getLocators(module, key), "type", "text");
			if (flag == true) {
				reportStep("Entered password is displayed in decrypted format.", "Pass");
			} else {
				reportStep("Entered password is not displayed in decrypted format.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying " + key + "decryption: " + e, "Fail");
		}

	}

	/**
	 * This method is used to verify LDAP valid login.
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
	public void verify_valid_LDAP_login() throws Exception {
		try {
			EnterInput(getLocators("Login_Gate", "LDAP_Username"),
					testdataload("Login", "TS_LG_015", "LDAP Valid username"));
			EnterInput(getLocators("Login_Gate", "LDAP_Password"),
					testdataload("Login", "TS_LG_015", "LDAP Valid password"));
			click_element("LDAP_Sign_in");
			waitUntilElementIsDisplayed(20, getLocators("Login_Gate", "homepage"));
			boolean verify_element_isdisplayed = verify_element_isdisplayed("homepage");
			if (verify_element_isdisplayed) {
				reportStep("The user is able to login into the application and navigated to the homepage", "Pass");
			} else {
				reportStep("The user is able to not login into the application using valid creds", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying LDAP login: " + e, "Fail");
		}
	}

	/**
	 * This method is used to Verify when clicking Sign in Local sign in navigates
	 * to Local login.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                button within the module.
	 * @throws Exception
	 */
	public void verify_Localsignin_Navigation() throws Exception {
		try {
			click_element("Sign_in_local");
			waitUntilElementIsDisplayed(10, getLocators("Login_Gate", "Local_sign_in_page"));
			boolean isdisplayed = elementIsDisplayed(getLocators("Login_Gate", "Local_sign_in_page"));
			if (isdisplayed) {
				reportStep("The user is navigated to the Local login page", "Pass");
			} else {
				reportStep("The user is not navigated to the Local login page", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while navigating local sign in" + e, "Fail");
		}
	}

	/**
	 * This method is used to verify UI elements of Local sign in page.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                button within the module.
	 * @throws Exception
	 */
	public void verify_UI_local_signin() throws Exception {
		try {
			boolean verify_element_isdisplayed1 = elementIsDisplayed(getLocators("Login_Gate", "ORCA_Logo"));
			boolean verify_element_isdisplayed2 = elementIsDisplayed(getLocators("Login_Gate", "Local_Header"));
			boolean verify_element_isdisplayed3 = elementIsDisplayed(getLocators("Login_Gate", "Local_backicon"));
			boolean verify_element_isdisplayed4 = elementIsDisplayed(getLocators("Login_Gate", "Local_username"));
			boolean verify_element_isdisplayed5 = elementIsDisplayed(getLocators("Login_Gate", "Local_password"));
			boolean verify_element_isdisplayed6 = elementIsDisplayed(getLocators("Login_Gate", "Local_password_eye"));
			boolean verify_element_isdisplayed7 = elementIsDisplayed(getLocators("Login_Gate", "Local_sign_in"));
			boolean verify_element_isdisplayed8 = elementIsDisplayed(getLocators("Login_Gate", "Local_Terms_page"));
			boolean verify_element_isdisplayed9 = elementIsDisplayed(getLocators("Login_Gate", "Local_Privacy_page"));
			if (verify_element_isdisplayed1 && verify_element_isdisplayed2 && verify_element_isdisplayed3
					&& verify_element_isdisplayed4 && verify_element_isdisplayed5 && verify_element_isdisplayed6
					&& verify_element_isdisplayed7 && verify_element_isdisplayed8 && verify_element_isdisplayed9) {
				reportStep("The user is able to view all the UI elements as mentioned", "Pass");
			} else {
				reportStep("The user is not able to view all the UI mentioned", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying UI elements in Local sign in: " + e, "Fail");
		}

	}

	/**
	 * This method is used to verify back navigation for Local sign in.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                button within the module.
	 * @throws Exception
	 */
	public void verify_Local_signin_Back_Navigation() throws Exception {
		try {
			click_element("Local_backicon");
			waitUntilElementIsDisplayed(10, getLocators("Login_Gate", "Sign_in_local"));
			boolean verify_element_isdisplayed = elementIsDisplayed(getLocators("Login_Gate", "Sign_in_local"));
			if (verify_element_isdisplayed) {
				reportStep("Back navigation for Local sign in verified successfully.", "Pass");
			} else {
				reportStep("Back navigation for Local sign in failed.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying back navigation for Local sign in: " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify all combination for local sign in username.
	 * 
	 * @param module:    A String that represents the module name used to locate the
	 *                   element.
	 * @param key:       A String that represents the key used to locate the
	 *                   specific input field within the module.
	 * @param maxLength: An int that represents the maximum allowed length for the
	 *                   input field.
	 * @throws Exception
	 */
	public void verify_username(String module, String key) throws Exception {
		try {
			verifyAllCombinations(module, key, 255);
		} catch (Exception e) {
			reportStep("An error occurred while verifying all combination in: " + key + e, "Fail");
		}
	}

	/**
	 * This method is used to verify all combination for local sign in password.
	 * 
	 * @param module:    A String that represents the module name used to locate the
	 *                   element.
	 * @param key:       A String that represents the key used to locate the
	 *                   specific input field within the module.
	 * @param maxLength: An int that represents the maximum allowed length for the
	 *                   input field.
	 * @throws Exception
	 */
	public void verify_password(String module, String key) throws Exception {
		try {
			verifyAllCombinations(module, key, 50);
		} catch (Exception e) {
			reportStep("An error occurred while verifying all combination in: " + key + e, "Fail");
		}
	}

	/**
	 * This method is used to verify Local invalid password validation message.
	 * 
	 * @param Module:      A String that represents the module name used to locate
	 *                     the element.
	 * @param Key:         A String that represents the key used to locate the
	 *                     specific button within the module.
	 * @param testdataload : The testdataload method is used within the
	 *                     verify_Password_Invalid_message method to provide input
	 *                     data for the Local username and password fields.
	 * @throws Exception
	 */
	public void verify_Local_Password_Invalid_message(String ExpectedValidation) throws Exception {
		try {
			EnterInput(getLocators("Login_Gate", "Local_username"), "David123");
			EnterInput(getLocators("Login_Gate", "Local_password"), "Testpass");
			click_element("Local_sign_in");
			waitUntilElementIsDisplayed(10, getLocators("Login_Gate", "Local_Invalid_password"));
			String elementText = getElementText(getLocators("Login_Gate", "Local_Invalid_password"));

			if (ExpectedValidation.equals(elementText)) {
				reportStep("The expected validation message: " + ExpectedValidation + "  is displayed correctly as: "
						+ elementText, "Pass");
			} else {
				reportStep("The expected validation message: " + ExpectedValidation + "  is displayed wrongly as: "
						+ elementText, "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying local password invalidation message: " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify invalid username validation message.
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
	public void verify_Local_username_Invalid_message(String ExpectedValidation) throws Exception {
		try {
			EnterInput(getLocators("Login_Gate", "Local_username"), "Testuser");
			EnterInput(getLocators("Login_Gate", "Local_password"), "David@123");
			click_element("Local_sign_in");
			waitUntilElementIsDisplayed(10, getLocators("Login_Gate", "Local_Invalid_username"));
			String elementText = getElementText(getLocators("Login_Gate", "Local_Invalid_username"));

			if (ExpectedValidation.equals(elementText)) {
				reportStep("The expected validation message: " + ExpectedValidation + "  is displayed correctly as: "
						+ elementText, "Pass");
			} else {
				reportStep("The expected validation message: " + ExpectedValidation + "  is displayed wrongly as: "
						+ elementText, "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying local username invalidation message: " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify invalid username and invalid password.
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
	public void verify_Local_Invalid_message(String ExpectedValidation) throws Exception {
		try {
			EnterInput(getLocators("Login_Gate", "Local_username"), "Sampleuser");
			EnterInput(getLocators("Login_Gate", "Local_password"), "Samplepass");
			click_element("Local_sign_in");
			waitUntilElementIsDisplayed(10, getLocators("Login_Gate", "Local_invalid_username_password"));
			String elementText = getElementText(getLocators("Login_Gate", "Local_invalid_username_password"));

			if (ExpectedValidation.equals(elementText)) {
				reportStep("The expected validation message: " + ExpectedValidation + "  is displayed correctly as: "
						+ elementText, "Pass");
			} else {
				reportStep("The expected validation message: " + ExpectedValidation + "  is displayed wrongly as: "
						+ elementText, "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying local ivalid login details: " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify inactive user login using valid creds.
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
	public void verify_Local_inactive_user_login(String ExpectedValidation) throws Exception {
		try {
			EnterInput(getLocators("Login_Gate", "Local_username"), "invalid user");
			EnterInput(getLocators("Login_Gate", "Local_password"), "invalid pass");
			click_element("Local_sign_in");
			waitUntilElementIsDisplayed(10, getLocators("Login_Gate", "Local_Invalid_user_login"));
			String elementText = getElementText(getLocators("Login_Gate", "Local_Invalid_user_login"));

			if (ExpectedValidation.equals(elementText)) {
				reportStep("The expected validation message: " + ExpectedValidation + "  is displayed correctly as: "
						+ elementText, "Pass");
			} else {
				reportStep("The expected validation message: " + ExpectedValidation + "  is displayed wrongly as: "
						+ elementText, "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying local inactive user login: " + e, "Fail");
		}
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
	 * This method is used to verify terms and condition page displayed.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                button within the module.
	 * @throws Exception
	 */
	public void verify_terms_displayed(String module, String key) throws Exception {
		try {
			click_element(key);
			waitUntilElementIsDisplayed(10, getLocators(module, key));
			boolean verify_element_isdisplayed = verify_element_isdisplayed(key);
			if (verify_element_isdisplayed) {
				reportStep("The user is able to navigate to" + key, "Pass");
			} else {
				reportStep("The user is able to navigate to" + key, "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying: " + key + e, "Fail");
		}
	}

	/**
	 * This method is used to verify privacy page is displayed.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                button within the module.
	 * @throws Exception
	 */
	public void verify_privacypage_displayed(String module, String key) throws Exception {
		try {
			click_element(key);
			waitUntilElementIsDisplayed(10, getLocators(module, key));
			boolean verify_element_isdisplayed = elementIsDisplayed(getLocators(module, key));
			if (verify_element_isdisplayed) {
				reportStep("The user is able to navigate to" + key, "Pass");
			} else {
				reportStep("The user is not able to navigate to" + key, "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying: " + key + e, "Fail");
		}

	}

	
}
