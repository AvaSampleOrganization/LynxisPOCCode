package pages;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;

public class Manage_Site_Add_Lane extends WebBase {
	public Manage_Site_Add_Lane(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	public void login_as_local() throws Exception {
		Login_Gate obj = new Login_Gate(driver, node);
		obj.launch_webbrowser1();
		obj.verify_valid_Local_login();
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
			
			waitUntilElementIsDisplayed(30, getLocators("Manage_Site_Add_Lane", key));
			Enter_Input("Manage_Site_Add_Lane", "DescriptionField", "Test" + generateRandomNumber());

			clickElement(getLocators("Manage_Site_Add_Lane", key));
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
			boolean flag = verifyElementtext(getLocators("Manage_Site_Add_Lane", key), expected);
			if (flag == true) {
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
			boolean flag = isDisplayed(getLocators("Manage_Site_Add_Lane", key));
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
	 * This method is used to verify if a button is disabled.
	 *
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean isDisabled(String Module, String Key) throws Exception {
		try {
			boolean a = locateElement(getLocators(Module, Key)).isEnabled();
			if (a == false) {
				reportStep("The button is disabled", "Pass");
				return true;
			} else {
				reportStep("The button is enabled", "Fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the button status: " + e, "Fail");
			return false;
		}
	}

	/**
	 * This method is used to verify that an input field accepts alphabetic
	 * characters.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean verifyAlpha(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);

		inputField.clear();
		inputField.sendKeys("abcABC");
		boolean equals = inputField.getAttribute("value").equals("abcABC");// Alpha
		inputField.clear();
		return equals;
	}

	/**
	 * This method is used to verify that an input field accepts only numeric
	 * characters.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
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
	 * This method is used to verify that an input field accepts only special
	 * characters.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean verifySpecial(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		inputField.clear();
		inputField.sendKeys("!@#$%^"); // Special
		boolean equals = inputField.getAttribute("value").equals("!@#$%^");
		inputField.clear();
		return equals;
	}

	/**
	 * This method is used to verify that an input field accepts a combination of
	 * alphabetic and numeric characters.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean verifyAlphaNumeric(String module, String key) throws Exception {

		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		inputField.clear();
		inputField.sendKeys("abc123ABC"); // AlphaNumeric
		boolean equals = inputField.getAttribute("value").equals("abc123ABC");
		inputField.clear();
		return equals;
	}

	/**
	 * This method is used to verify that an input field accepts a combination of
	 * alphabetic and special characters.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean verifyAlphaSpecial(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		inputField.clear();
		inputField.sendKeys("abc!@#ABC");
		// AlphaSpecial
		boolean equals = inputField.getAttribute("value").equals("abc!@#ABC");
		inputField.clear();
		return equals;
	}

	/**
	 * This method is used to verify that an input field accepts a combination of
	 * numeric and special characters.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean verifyNumericSpecial(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		inputField.clear();
		inputField.sendKeys("123!@#456");
		// NumericSpecial
		boolean equals = inputField.getAttribute("value").equals("123!@#456");
		inputField.clear();
		return equals;

	}

	/**
	 * This method is used to verify that an input field accepts a combination of
	 * alphabetic, numeric, and special characters.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean verifyAlphaNumericSpecial(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		inputField.clear();
		inputField.sendKeys("abc123!@#ABC"); // AlphaNumericSpecial
		boolean equals = inputField.getAttribute("value").equals("abc123!@#ABC");
		inputField.clear();
		return equals;
	}

	/**
	 * This method is used to verify the maximum input length of an input field.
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
	public boolean verifyMaxLength(String module, String key, int maxLength) throws Exception {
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
	}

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
	 * This method is used to verify the Navigation of Add Lane
	 *
	 * @throws Exception if an error occurs during navigation verification.
	 */
	public void NavigateToAddLane() throws Exception {
		try {
			Thread.sleep(5000);
			waitUntilElementIsDisplayed(20, getLocators("Manage_Site_Add_Lane", "AdminTab"));
			click_element("AdminTab");
			click_element("ManageSitesTab");
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site_Add_Lane", "FirstSite"));
			click_element("FirstSite");
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site_Add_Lane", "AddLaneTab"));
			click_element("AddLaneTab");
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site_Add_Lane", "AddLaneTitle"));
			boolean AddLaneDisplayed = verify_element_isdisplayed("AddLaneTitle");
			if (AddLaneDisplayed) {
				reportStep(
						"The user is able to navigate to the Add Lane screen by clicking the Site options successfully",
						"Pass");
			} else {
				reportStep(
						"The user is not able to navigate to the Add Lane screen by clicking the Site options as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the add lane navigation :" + e, "Fail");
		}
	}

	/**
	 * This method is used to verify the following UI elements in Add Lane: -
	 * Breadcrumbs Title: Add Lane with back icon - Title: Add Lane - 1. Lane Code -
	 * 2. Lane Type - 3. Lane Name - 4. Description - 5. Server - Cancel Button -
	 * Add Button
	 *
	 * @param Breadcrumbs   The locator for the Breadcrumbs element.
	 * @param BackArrow     The locator for the Back Arrow element.
	 * @param AddLaneTitle  The locator for the Add Lane Title element.
	 * @param LaneNameField The locator for the Lane Name field.
	 * @param Description   The locator for the Description field.
	 * @param Lanecode      The locator for the Lane Code field.
	 * @param Lanetype      The locator for the Lane Type field.
	 * @param Cancel        The locator for the Cancel button.
	 * @param AddButton     The locator for the Add button.
	 * @throws Exception if an error occurs during UI verification.
	 */
	public void VerfiyUIAddLane(String Breadcrumbs, String BackArrow, String AddLaneTitle, String LaneNameField,
			String Description, String Lanecode, String Lanetype, String Cancel, String AddButton) throws Exception {
		try {
			boolean BreadcrumbsDisplayed = verify_element_isdisplayed(Breadcrumbs);
			boolean BackArrowDisplayed = verify_element_isdisplayed(BackArrow);
			boolean AddLaneTitleDisplayed = verify_element_isdisplayed(AddLaneTitle);
			boolean LaneNameDisplayed = verify_element_isdisplayed(LaneNameField);
			boolean DescriptionFieldDisplayed = verify_element_isdisplayed(Description);
			boolean LaneCodeFieldDisplayed = verify_element_isdisplayed(Lanecode);
			boolean LanetypeDisplayed = verify_element_isdisplayed(Lanetype);
			boolean CancelDisplayed = verify_element_isdisplayed(Cancel);
			boolean AddButtonDisplayed = verify_element_isdisplayed(AddButton);
			if (BreadcrumbsDisplayed && BackArrowDisplayed && AddLaneTitleDisplayed && LaneNameDisplayed
					&& DescriptionFieldDisplayed && LaneCodeFieldDisplayed && LanetypeDisplayed && CancelDisplayed
					&& AddButtonDisplayed) {
				reportStep("The user is able to verify : " + Breadcrumbs + BackArrow + AddLaneTitle + LaneNameField
						+ Description + Lanecode + Lanetype + Cancel + AddButton, "Pass");
			} else {
				reportStep("The user is not able to verify : " + Breadcrumbs + BackArrow + AddLaneTitle + LaneNameField
						+ Description + Lanecode + Lanetype + Cancel + AddButton, "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the UI details :" + e, "Fail");
		}
	}

	/**
	 * This method is used to verify the Breadcrumbs
	 *
	 * @param AdminBreadcrumbs      The locator for Admin Breadcrumb element.
	 * @param ManageSitesBreadcumbs The locator for Manage Sites Breadcrumb element.
	 * @param AddLaneBreadcrumbs    The locator for Add Lane Breadcrumb element.
	 * @param AdminScreen           The locator for Admin Screen element.
	 * @throws Exception if an error occurs during breadcrumb verification.
	 */
	public void VerifyBreadcrumbs(String AdminBreadcrumbs, String ManageSitesBreadcumbs, String AddLaneBreadcrumbs,
			String AdminScreen) throws Exception {

		try {
			boolean AdminBreadcrumbDisplayed = verify_element_isdisplayed(AdminBreadcrumbs);
			boolean ManageSiteBreadcrumbDisplayed = verify_element_isdisplayed(ManageSitesBreadcumbs);
			boolean AddLaneBreadcrumbsDisplayed = verify_element_isdisplayed(AddLaneBreadcrumbs);
			if (AdminBreadcrumbDisplayed && ManageSiteBreadcrumbDisplayed && AddLaneBreadcrumbsDisplayed) {
				reportStep(
						"The user is able to verify : " + AdminBreadcrumbs + ManageSitesBreadcumbs + AddLaneBreadcrumbs,
						"Pass");
			} else {
				reportStep("The user is not able to verify : " + AdminBreadcrumbs + ManageSitesBreadcumbs
						+ AddLaneBreadcrumbs, "Fail");
			}
			click_element(AddLaneBreadcrumbs);
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site_Add_Lane", AdminScreen));
			boolean AdminScreensDisplayed = verify_element_isdisplayed(AdminScreen);
			if (AdminScreensDisplayed) {
				reportStep("The user is able to verify : " + AdminScreen, "Pass");
			} else {
				reportStep("The user is not able to verify : " + AdminScreen, "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying Breadcrumbs :" + e, "Fail");
		}
	}

	/**
	 * This method is used to verify Manage site back screen.
	 *
	 * @param BackIconAddLane  The locator for the Back Icon element in the Add Lane
	 *                         screen.
	 * @param ManageSitesTitle The locator for the Manage Sites title element.
	 * @throws Exception if an error occurs while verifying the back icon
	 *                   functionality.
	 */
	public void VerifyBackicon(String BackIconAddLane, String ManageSitesTitle) throws Exception {
		try {
			click_element(BackIconAddLane);
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site_Add_Lane", ManageSitesTitle));
			boolean ManageSiteDisplayed = verify_element_isdisplayed(ManageSitesTitle);
			if (ManageSiteDisplayed) {
				reportStep("The user is able to verify : " + ManageSitesTitle, "Pass");
			} else {
				reportStep("The user is not able to verify : " + ManageSitesTitle, "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while veriifying BackIconAddLane : " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify all combinations in the fields.
	 *
	 * @param FieldName The name of the field to verify combinations for.
	 * @throws Exception if an error occurs while verifying functionalities in
	 *                   fields.
	 */
	public void VerifyFunctionalitiesInFields(String FieldName, int Length) throws Exception {
		try {
			verifyAllCombinations("Manage_Site_Add_Lane", FieldName, Length);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Functionalities : " + FieldName, "Pass");
		}
	}

	/**
	 * This method is used to verify the validation messages.
	 *
	 * @param LaneName    The locator for the Lane Name field.
	 * @param Description The locator for the Description field.
	 * @param Lanecode    The locator for the Lane Code field.
	 * @param LaneType    The locator for the Lane Type field.
	 * @param Server      The locator for the Server dropdown.
	 * @param Add         The locator for the Add button.
	 * @throws Exception if an error occurs while verifying validation messages.
	 */
	public void ValidationMessageCheck(String LaneName, String Description, String Lanecode, String LaneType,
			String Server, String Add) throws Exception {
		try {
			EnterInput(getLocators("Manage_Site_Add_Lane", LaneName), "T" + generateRandomNumber());
			EnterInput(getLocators("Manage_Site_Add_Lane", Description), "Testing Sample" + generateRandomNumber());
			EnterInput(getLocators("Manage_Site_Add_Lane", Lanecode), "AAAA");
			click_element(LaneType);
			click_element("Lane_Type_FirstOption");
			click_element(Server);
			click_element("Server1stOption");
			click_element(Add);
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site_Add_Lane", "ValidationMessage"));
			boolean ValidationDisplayed = verify_element_isdisplayed("ValidationMessage");
			if (ValidationDisplayed) {
				reportStep(
						"The user is Displayed with the Validation Message successfully after entering same Lane name in the add lane",
						"Pass");
			} else {
				reportStep(
						"The user is not Displayed with the Validation Message as expceted after entering same Lane name in the add lane",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Validation Message :" + e, "Fail");
		}
	}  

	/**
	 * This method is used to verify the cancel button functionality.
	 *
	 * @param Cancel    The locator for the Cancel button.
	 * @param SiteTitle The locator for the Site Title element.
	 * @throws Exception if an error occurs while verifying cancel button
	 *                   functionality.
	 */
	public void CancelButtonFunctionality(String Cancel) throws Exception {
		try {
			Thread.sleep(3000);
			click_element(Cancel);
			Thread.sleep(3000);
			//waitUntilElementIsDisplayed(20, getLocators("Manage_Site_Add_Lane", SiteTitle));
			boolean SiteTitleDisplatedAfterCancel = verify_element_isdisplayed(
					getLocators("Manage_Site_Add_Lane", "LaneTitle"));
			if (SiteTitleDisplatedAfterCancel) {
				reportStep("The user is able to navaigate to the " + "LaneTitle" + "By clicking" + Cancel
						+ "button successfully", "Pass");
			} else {
				reportStep("The user is not able to navaigate to the " + "LaneTitle" + "By clicking" + Cancel
						+ "button as expected", "Fail");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + Cancel + "function :" + e, "Fail");
		}  
	}

	public String Enter_Input(String Module, String Key, String ExpectedText) throws Exception {
		try {
			String Text = ExpectedText;
			EnterInput(getLocators(Module, Key), Text);
			reportStep("The user has entered the data: " + Text + " in " + Key, Text);
			return Text;

		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + Key + "function :" + e, "Fail");
		}
		return ExpectedText;

	}

	/**
	 * Generates a random number between 1 and 2000.
	 * 
	 * @return A random integer.
	 */
	public int generateRandomNumber() {
		Random random = new Random();
		return random.nextInt(2000) + 1; // Generates a number from 0 to 999, then adds 1 to make it 1 to 1000
	}

	/**
	 * This method is used to verify the Add button functionality.
	 *
	 * @param AddButton   The locator for the Add button.
	 * @param LaneName    The locator for the Lane Name field.
	 * @param Description The locator for the Description field.
	 * @param Lanecode    The locator for the Lane Code field.
	 * @param LaneType    The locator for the Lane Type field.
	 * @param Server      The locator for the Server dropdown.
	 * @param Toaster     The locator for the toaster message element.
	 * @throws Exception if an error occurs while verifying the Add button
	 *                   functionality.
	 */
	public void AddbuttonFunctionality(String AddButton, String LaneName, String Description, String Lanecode,
			String LaneType, String Server, String Toaster, String Search, String SearchIcon, String FirstLane)
			throws Exception {
		try {
			Boolean AddDisabled = isDisabled("Manage_Site_Add_Lane", AddButton);
			if (AddDisabled) {
				reportStep(
						"The" + AddButton + " Remains disabled as expected when there Mandatory fields are not filled",
						"Pass");
			} else {
				reportStep(
						"The" + AddButton + " is not disabled as expected when there Mandatory fields are not filled",
						"Fail");
			}

			String LaneNameText = Enter_Input("Manage_Site_Add_Lane", LaneName,
					"Te" + generateRandomNumber());
			String DescriptionText = Enter_Input("Manage_Site_Add_Lane", Description,
					"Sample" + generateRandomNumber());
			String LaneCodeText = Enter_Input("Manage_Site_Add_Lane", Lanecode, "A"+generateRandomNumber());
			click_element(LaneType);
			click_element("Lane_Type_FirstOption");
			click_element(Server);
			click_element("Server1stOption");

			Boolean AddEnabled = isEnabled(getLocators("Manage_Site_Add_Lane", AddButton));
			if (AddEnabled) {
				reportStep("The " + AddButton + " Remains enabled as expected when the Mandatory fields are filled",
						"Pass");
			} else {
				reportStep("The " + AddButton + " is not  enabled as expected when the Mandatory fields are filled",
						"Pass");
			}

			click_element(AddButton);

			waitUntilElementIsDisplayed(20, getLocators("Manage_Site_Add_Lane", Toaster));

			boolean AddToasterDisplayed = verify_element_isdisplayed(Toaster);

			if (AddToasterDisplayed == true) {
				reportStep("The " + Toaster + " is displayed successfully when user clicks " + AddButton, "Pass");
			} else {
				reportStep("The " + Toaster + " is not displayed as expected when user clicks " + AddButton, "Fail");
			}
			click_element(Search);
			Enter_Input("Manage_Site_Add_Lane", Search, LaneNameText);
			click_element(SearchIcon);
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site_Add_Lane", FirstLane));
			String FirstLaneDisplayedAfterSearch = getElementText(getLocators("Manage_Site_Add_Lane", FirstLane));
			if (FirstLaneDisplayedAfterSearch.equals(LaneNameText)) {
				reportStep("The " + FirstLane + " is displayed successfully when user clicks " + Search, "Pass");
			} else {
				reportStep("The " + FirstLane + " is not displayed as expected when user clicks " + Search, "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Add button functionality :" + e, "Fail");
		}
	}

	/**
	 * This method is used to verify delete functionality.
	 *
	 * @param Delete        The locator for the Delete button.
	 * @param DeleteMessage The locator for the delete confirmation message.
	 * @param YesButton     The locator for the Yes button in the confirmation
	 *                      dialog.
	 * @param DeleteConfirm The locator for the delete confirmation message after
	 *                      deletion.
	 * @throws Exception if an error occurs while verifying delete functionality.
	 */
	public void DeleteFunctionality(String Delete, String DeleteMessage, String YesButton, String DeleteConfirm)
			throws Exception {
		try {
			click_element(Delete);
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site_Add_Lane", DeleteMessage));
			boolean DeleteMessageDisplayed = verify_element_isdisplayed(DeleteMessage);
			if (DeleteMessageDisplayed) {
				reportStep("The user is able to click" + Delete + "button successfully", "Pass");
			} else {
				reportStep("The user is not able to click" + Delete + "button as expected", "Fail");
			}
			click_element(YesButton);
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site_Add_Lane", DeleteConfirm));
			boolean DeleteconfirmationDisplayed = verify_element_isdisplayed(DeleteConfirm);
			if (DeleteconfirmationDisplayed) {
				reportStep("The user is able to click" + Delete
						+ "button and displayed with confirmation message successfully", "Pass");
			} else {
				reportStep("The user is not able to click" + Delete
						+ "button and not displayed with confirmation message as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + Delete + "button" + e, "Fail");
		}
	}

	/**
	 * This method is used to verify edit functionality.
	 *
	 * @throws Exception if an error occurs while verifying edit functionality.
	 */
	public void EditNavigation() throws Exception {
		try {
			Thread.sleep(5000);
			waitUntilElementIsDisplayed(20, getLocators("Manage_Site_Add_Lane", "AdminTab"));
			click_element("AdminTab");
			click_element("ManageSitesTab");
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site_Add_Lane", "FirstSite"));
			click_element("FirstSite");
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site_Add_Lane", "EditAddLane"));
			click_element("EditAddLane");
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site_Add_Lane", "EditTitle"));
			boolean EditScreenDisplayed = verify_element_isdisplayed("EditTitle");
			if (EditScreenDisplayed) {
				reportStep("The user is able to click edit button and navigated to the edit screen successfully",
						"Pass");
			} else {
				reportStep("The user is not able to click edit button and navigated to the edit screen as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the edit screen navigation :" + e, "Fail");
		}
	}

	/**
	 * This method is used to verify Update button functionality.
	 *
	 * @param UpdateButton The locator for the Update button.
	 * @param LaneName     The locator for the Lane Name field.
	 * @param Description  The locator for the Description field.
	 * @param Lanecode     The locator for the Lane Code field.
	 * @param Toaster      The locator for the toaster message element after update.
	 * @throws Exception if an error occurs while verifying update functionality.
	 */
	public void UpdateButtonFunctionality(String UpdateButton, String LaneName, String Description, String Lanecode,
			String Toaster) throws Exception {
		try {
			Boolean AddDisabled = isDisabled("Manage_Site_Add_Lane", UpdateButton);
			if (AddDisabled) {
				reportStep("The" + UpdateButton
						+ " Remains disabled as expected when there Mandatory fields are not filled", "Pass");
			} else {
				reportStep("The" + UpdateButton
						+ " is not disabled as expected when there Mandatory fields are not filled", "Fail");
			}
			EnterInput(getLocators("Manage_Site_Add_Lane", LaneName), testdataload(LaneName, LaneName, LaneName));
			EnterInput(getLocators("Manage_Site_Add_Lane", Description), testdataload(LaneName, LaneName, LaneName));
			EnterInput(getLocators("Manage_Site_Add_Lane", Lanecode), testdataload(LaneName, LaneName, LaneName));
			Boolean AddEnabled = isEnabled(getLocators("Manage_Site_Add_Lane", UpdateButton));
			if (AddEnabled) {
				reportStep("The" + UpdateButton + " Remains enabled as expected when the Mandatory fields are filled",
						"Pass");
			} else {
				reportStep("The" + UpdateButton + " is not  enabled as expected when the Mandatory fields are filled",
						"Fail");
			}
			click_element(UpdateButton);
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site_Add_Lane", Toaster));
			boolean AddToasterDisplayed = verify_element_isdisplayed(getLocators("Manage_Site_Add_Lane", Toaster));
			if (AddToasterDisplayed) {
				reportStep("The" + UpdateButton + " Remains enabled as expected when the Mandatory fields are filled",
						"Pass");
			} else {
				reportStep("The" + UpdateButton + " is not  enabled as expected when the Mandatory fields are filled",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the update functionality :" + e, "Fail");
		}
	}
//	public List<String> getLaneNamesFromTable(String Module, String Key) {
//		 String Element = getLocators(Module, Key);
//	    List<String> laneNames = new ArrayList<>();
//	    
//	    WebElement table = driver.findElement(getLocators("Manage_Site_Add_Lane", Element)); 
//	    
//	    WebElement element = locateElement(Element);
//	    List<WebElement> rows = table.findElements(By.tagName("tr")); 
//
//	    // Iterate, skipping the header row (if any)
//	    for (int i = 1; i < rows.size(); i++) {  
//	        WebElement row = rows.get(i);
//	        List<WebElement> cells = row.findElements(By.tagName("td"));
//	        String laneName = cells.get(0).getText(); 
//	        laneNames.add(laneName);
//	    }
//
//	    return laneNames;
//	}
//	/**
//	 * This method is used to verify the count of the lane.
//	 * @throws Exception 
//	 */
//	public void VerifyLaneCount(By laneTableLocator) throws Exception {
//		try {
//			String laneCountText = getElementText(getLocators("Manage_Site_Add_Lane", "LaneCount"));
//			int expectedLaneCount = Integer.parseInt(laneCountText);
//			
//			List<String> actualLaneList = getLaneNamesFromTable(laneTableLocator);
//   
//			int actualLaneCount = actualLaneList.size();
//
//			if (actualLaneCount == expectedLaneCount) {
//			    reportStep("The lane count matches the expected count: " + expectedLaneCount, "Pass");
//			} else {
//			    reportStep("The lane count (" + actualLaneCount + ") does NOT match the expected count: " + expectedLaneCount, "Fail");
//			}
//		} catch (Exception e) {
//			reportStep("An error occurred while verifying the Lane Count :" + e, "Fail");
//		}
//	}

}