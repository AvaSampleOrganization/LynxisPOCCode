package pages;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;
import io.jsonwebtoken.security.Keys;

public class Role_Management extends WebBase {
	public Role_Management(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	public void login_as_local() throws Exception {
		Login_Gate obj = new Login_Gate(driver, node);
		obj.launch_webbrowser1();
		obj.verify_valid_Local_login();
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
			boolean flag = isDisplayed(getLocators("Role_Management", key));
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
	 * Navigates to the Role Management page and verifies if the user is
	 * successfully navigated.
	 *
	 * @param adminTabLocator             The locator for the admin tab element
	 * @param roleManagementTabLocator    The locator for the Role Management tab
	 *                                    element
	 * @param roleManagementHeaderLocator The locator for the Role Management header
	 *                                    element
	 * @throws Exception If an error occurs during the navigation and verification
	 *                   process Script ID :TS_RM_001
	 */
	public void Role_Management_Navigation() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Role_Management", "AdminTab"));
			// Click on the admin tab
			click_element("AdminTab");
			// Click on the Role Management tab
			click_element("Role_Management_tab");
			// Wait until the Role Management tab is clickable
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Role_Management_title"));

			// Verify if the Role Management header is displayed
			boolean VerifyManageRolesTitle = elementIsDisplayed(getLocators("Role_Management", "Role_Management_title"));
			
			if (VerifyManageRolesTitle) {
				reportStep("The user is navigated to the Role Management successfully", "Pass");
			} else {
				reportStep("The Role Management screen is not displayed as expected.", "Fail");
			}
		} catch (Exception e) {

			reportStep("An error occurred while verifying Role Management navigation: " + e, "Fail");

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
			Scroll(getLocators("Role_Management", key));
			waitUntilElementIsDisplayed(20, getLocators("Role_Management", key));
			clickElement(getLocators("Role_Management", key));
			reportStep("The user has clicked the " + key + " button", "Info");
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
			boolean flag = verifyElementtext(getLocators("Role_Management", key), expected);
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
	 * "Verify whether the following details displayed to the Manage Role initially
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                button within the module.
	 * @throws Exception Script ID :TS_RM_001
	 */
	public void Verfiy_following_details_displayed_initially() throws Exception {
		try {
			Thread.sleep(4000);
			// Verify if the Role Management Title is displayed
			boolean verifyElementIsDisplayed1 = verify_element_isdisplayed("Role_name_field");

			// Verify if the breadcrumbs indicating "Manage Roles in Admin" is displayed
			boolean verifyElementIsDisplayed2 = verify_element_isdisplayed("Add_new_role_description");
			click_element("Completed_Workitems_Accordion");
			boolean verifyElementIsDisplayed3 = verify_element_isdisplayed("Operation_accordion");
			click_element("Operation_accordion");
			
			boolean verifyElementIsDisplayed4 = verify_element_isdisplayed("Work_Item_Queue");

			
			// Check if all the elements were displayed correctly
			if (verifyElementIsDisplayed1 && verifyElementIsDisplayed2 && verifyElementIsDisplayed3
					&& verifyElementIsDisplayed4) {
				// Report success if all elements are displayed
				reportStep("The user is able to view all the UI elements as mentioned", "Pass");
			} else {
				// Report failure if any element is not displayed
				reportStep("The user is not able to view all the UI elements as mentioned", "Fail");
			}
		} catch (Exception e) {

			reportStep("An error occurred while verifying UI elements in Role Management: " + e, "Fail");
		}
	}

	/**
	 * This method is used to Verify when add new role navigation.
	 * 
	 * @param key: A String that represents the key used to locate the element.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    during the verification of the add new role navigation.
	 *                    Script ID :TS_RM_002
	 */
	public void Verfiy_add_new_role_navigation() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Role_Management", "Add_new_role_button"));
			// Click on the "Add New Role" button
			click_element("Add_new_role_button");
			// Wait until the New Role Title is displayed, with a timeout of 10 seconds
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Add_New_Role_Title"));
			// Verify if the New Role Title is displayed
			boolean isNewroledisplayed = verify_element_isdisplayed("Add_New_Role_Title");
			if (isNewroledisplayed) {
				reportStep("The user is navigated to the add new role screen successfully", "Pass");
			} else {
				reportStep("The navigation to the add new role screen was not done as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying add new role navigation" + e, "Fail");
		}
	}

	/**
	 * Verify whether the details displayed to the user initially.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying UI elements in the add new role screen.
	 *                    Script ID :TS_RM_003
	 */
	public void Verfiy_add_new_role_details_displayed_initially() throws Exception {
		try {
			// Verify if the breadcrumb for "Add New Role" is displayed
			boolean ifbreadcrumbsaddneroledisplayed = verify_element_isdisplayed("Breadcrumbs_add_new_role");
			// Verify if the title for "Add New Role" screen is displayed
			waitUntilVisisblityOfAllElementsLocated(10, getLocators("Role_Management", "Add_New_Role_Title"));
			boolean ifaddnewroletite = verify_element_isdisplayed("Add_New_Role_Title");
			// Check if both elements are displayed
			if (ifbreadcrumbsaddneroledisplayed && ifaddnewroletite) {
				reportStep("The user is able to view all the UI elements as mentioned", "Pass");
			} else {
				reportStep("The user is not able to view all the UI mentioned", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying UI elements in add new role screen: " + e, "Fail");
		}
	}

	/**
	 * Verify whether the user is able to navigate to the Admin page on clicking the
	 * "Admin menu" in the breadcrumbs.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while navigating to the admin screen by clicking the admin
	 *                    breadcrumb. Script ID :TS_RM_004
	 */
	public void Verify_navigate_to_admin_clicking_breadcrumbs() throws Exception {
		try {
			// Click on Admin Breadcrumb
			click_element("Admin_breadcrumb");

			// Wait Until Admin Header is Displayed
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Admin_Title"));

			// Check if Admin Header is Displayed
			boolean isadminheader = verify_element_isdisplayed("Admin_Title");

			// Report the Result
			if (isadminheader) {
				reportStep("The user is able to navigate to admin screen while clicking admin breadcrumbs", "Pass");
			} else {
				reportStep("The user is not able to navigate to admin screen as expected", "Fail");
			}
		} catch (Exception e) {
			// Catch and Report Exceptions
			reportStep("An error occurred while navigating to admin screen while clicking admin breadcrumb: " + e,
					"Fail");
		}
	}

	/**
	 * Verify whether the user is able to navigate to the User management Screen on
	 * clicking the "Manage RoleMenu" in the breadcrumbs.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                button within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while navigating to the role management screen by clicking
	 *                    the role management breadcrumb. Script ID: TS_RM_005
	 */
	public void Verify_navigation_to_rolemanagement_clicking_breadcrumbs() throws Exception {
		try {
			// Click on User Breadcrumb
			click_element("Role_Management_Breadcrumb");

			// Wait Until Role Management Header is Displayed
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Role_Management_title"));

			// Check if Role Management Header is Displayed
			boolean isdisplayedrolemanagementtitle = verify_element_isdisplayed("Role_Management_title");

			// Report the Result
			if (isdisplayedrolemanagementtitle) {
				reportStep(
						"The user is able to navigate to role management screen while clicking role management breadcrumbs",
						"Pass");
			} else {
				reportStep("The user is not able to navigate to role management screen as expected", "Fail");
			}
		} catch (Exception e) {
			// Catch and Report Exceptions
			reportStep(
					"An error occurred while navigating to role management screen while clicking role management breadcrumb: "
							+ e,
					"Fail");
		}
	}

	/**
	 * Verify Whether the "Add New Role Screen menu" is in Read Only Mode
	 * 
	 * @param locator: A String that represents the locator used to find the
	 *                 element.
	 * @return boolean: Returns true if the element is read-only, false otherwise.
	 */
	public boolean isElementReadOnly(String locator) {
		WebElement element = locateElement(locator);
		return element != null && element.getAttribute("readonly") != null;
	}

	/**
	 * Verify whether the Edit Role Screen is in read-only mode.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the read-only status of the Edit Role
	 *                    Screen. Script ID:
	 */

	public void verifyEditRoleScreenIsReadOnly() throws Exception {
		try {
			// Check if the Role Name field is read-only
			boolean isRoleNameFieldReadOnly = isElementReadOnly(getLocators("Role_Management", "Role_name_field"));

			// Check if the Add New Role Description field is read-only
			boolean isDescriptionFieldReadOnly = isElementReadOnly(
					getLocators("Role_Management", "Add_new_role_description"));

			// Report results based on the checks
			if (isRoleNameFieldReadOnly && isDescriptionFieldReadOnly) {
				reportStep("The Edit Role Screen is in read-only mode as expected.", "Pass");
			} else {
				reportStep("The Edit Role Screen is NOT in read-only mode as expected.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Edit Role Screen read-only status: " + e, "Fail");
		}
	}

	/**
	 * Verify whether the user is able to navigate back to the Manage Role screen.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while navigating to the role management screen by clicking
	 *                    the back icon in the add new role screen. Script ID:
	 *                    TS_RM_006
	 */
	public void verify_user_isable_navigates_back_manage_role_screen() throws Exception {
		try {
			// Click on Back Icon in Add New Role Screen
			click_element("Back_icon_Add_new_role");
			Thread.sleep(3000);
			// Wait Until Role Management Header is Displayed
			waitUntilElementIsDisplayed(20, getLocators("Role_Management", "Role_Management_title"));

			// Check if Role Management Header is Displayed
			boolean isrolemanagementdisplayed = verify_element_isdisplayed("Role_Management_title");

			// Report the Result
			if (isrolemanagementdisplayed) {
				reportStep(
						"The user is able to navigate to role management screen while clicking back icon in add new role",
						"Pass");
			} else {
				reportStep("The user is not able to navigate to role management screen as expected", "Fail");
			}
		} catch (Exception e) {
			// Catch and Report Exceptions
			reportStep(
					"An error occurred while navigating to role management screen while clicking back icon in add new role screen: "
							+ e,
					"Fail");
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
	 * Generates a random number between 1 and 2000.
	 * 
	 * @return A random integer.
	 */
	public int generateRandomNumber() {
		Random random = new Random();
		return random.nextInt(2000) + 1; // Generates a number from 0 to 999, then adds 1 to make it 1 to 1000
	}

	/**
	 * Verify whether the user is able to perform the functionalities in Role Field.
	 * 
	 * @param Module:       A String that represents the module name used to locate
	 *                      the element.
	 * @param Key:          A String that represents the key used to locate the
	 *                      specific field within the module.
	 * @param Combinations: An integer that represents the number of combinations to
	 *                      verify.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying all combinations in the role field. Script
	 *                    ID: TS_RM_008
	 */
	public void verify_role_field_perform_all_functions() throws Exception {
		try {
			// Verify all combinations in the Role Name field
			verifyAllCombinations("Role_Management", "Role_name_field", 255);
		} catch (Exception e) {
			reportStep("An error occurred while verifying all combinations in the role field field: " + e, "Fail");
		}
	}

	/**
	 * Verify whether the user cannot enter the existing Role name.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while entering an existing role name. Script ID: TS_RM_009
	 */
	public void verify_user_cannot_enter_existing_role_name() throws Exception {
		try {
			// Enter the existing role name
			EnterInput(getLocators("Role_Management", "Role_name_field"), "Role325");
			EnterInput(getLocators("Role_Management", "Add_new_role_description"), "Testing Scenario");
			Thread.sleep(2000);
			click_element("Completed_Workitems_Accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Operation_accordion"));
			click_element("Operation_accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Work_Item_Queue"));
			// Check if Work Item Queue is Displayed
			boolean isworkitemdisplayed = verify_element_isdisplayed("Work_Item_Queue");

			// Report the Result for Expanding Insights Accordion
			if (isworkitemdisplayed) {
				reportStep("The user is able to expand insights accordion successfully", "Pass");
			} else {
				reportStep("The user is not able to expand work item queue accordion as expected", "Fail");
			}
			click_element("Work_Item_Queue");
			

			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Take_Work_Item"));

			// Check if Handle Work Item is Displayed
			boolean ishandleworkitemdisplayed = verify_element_isdisplayed("Take_Work_Item");

			// Report the Result for Work Item Queue Accordion
			if (ishandleworkitemdisplayed) {
				reportStep("The user is able to expand work item queue accordion successfully", "Pass");
			} else {
				reportStep("The user is not able to expand work item queue accordion as expected", "Fail");
			}

			// Click on Handle Work Item, Pause Work Item, and Escalate
			click_element("Take_Work_Item");

			scrollbartill("Role_Management", "Update_Button");   
			click_element("Update_Button");

			// Wait until the validation message is displayed
			waitUntilElementIsDisplayed(20, getLocators("Role_Management", "Role_name_field_validation"));

			// Check if the validation message is displayed
			boolean isrolenamevalidation = verify_element_isdisplayed("Role_name_field_validation");

			// Report the result
			if (isrolenamevalidation) {
				reportStep("The user is getting a validation message when entering existing role name successfully",
						"Pass");
			} else {
				reportStep("The user is not getting a validation message when entering existing role name as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while entering existing role name: " + e, "Fail");
		}
	}

	/**
	 * "Verify whether the user is able to perform the functionalities in
	 * Description Field"
	 * 
	 * @param Module:       A String that represents the module name used to locate
	 *                      the element.
	 * @param Key:          A String that represents the key used to locate the
	 *                      specific field within the module.
	 * @param Combinations: An integer that represents the number of combinations to
	 *                      verify.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying all combinations in the role field. Script
	 *                    ID: TS_RM_010
	 */
	
	public void verify_description_perform_all_functions() throws Exception {
		try {
			// Verify all combinations in the Role description field
			verifyAllCombinations("Role_Management", "Add_new_role_description", 3000);
		} catch (Exception e) {
			reportStep("An error occurred while verifying all combinations in the description field: " + e, "Fail");
		}
	}

	/**
	 * Verify whether the accordion menu is in "Collapsed" state when entering into
	 * the "Add Role Screen".
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                accordion within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the accordion menu. Script ID: TS_RM_011
	 */
	public void verify_accordion_displayed() throws Exception {
		try {
			Thread.sleep(4000);
//			boolean Bydefault = getAttribute(getLocators("Role_Management", "Operation_accordion"), "aria-expanded",
//					"false");
//			if (Bydefault) {
//				reportStep("By default the insight accordion is closed as expected ", "Info");
//			} else {
//				reportStep("By default the insight accordion is collapsed ", "Fail");
//			}
			// Click on Insights Accordion
			click_element("Completed_Workitems_Accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Operation_accordion"));
			click_element("Operation_accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Work_Item_Queue"));
			click_element("Work_Item_Queue");

			// Wait Until Work Item Queue is Displayed
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Handle_Work_Item"));

			// Check if Work Item Queue is Displayed
			boolean isworkitemdisplayed = verify_element_isdisplayed("Handle_Work_Item");

			// Report the Result for Insights Accordion
			if (isworkitemdisplayed) {
				reportStep("The user is able to expand Operation accordion successfully", "Pass");
			} else {
				reportStep("The user is not able to expand Operation accordion as expected", "Fail");
			}
			//getAttribute(getLocators("Role_Management", "Work_Item_Queue_accordion"), "aria-expanded", "true");

//			// Click on Work Item Queue Accordion
//			click_element("Work_Item_Queue");
//			click_element("Work_Item_Queue");
//
//			// Wait Until Handle Work Item is Displayed
//			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Handle_Work_Item"));
//
//			// Check if Handle Work Item is Displayed
//			boolean ishandleworkitemdisplayed = verify_element_isdisplayed("Handle_Work_Item");
//
//			// Report the Result for Work Item Queue Accordion
//			if (ishandleworkitemdisplayed) {
//				reportStep("The user is able to expand work item queue accordion successfully", "Pass");
//			} else {
//				reportStep("The user is not able to expand work item queue accordion as expected", "Fail");
//			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying insights accordion: " + e, "Fail");
		}
	}

	/**
	 * Verify whether the user can select the functionalities.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                accordion within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the functionalities in the accordion.
	 *                    Script ID: TS_RM_012
	 */
	public void verify_user_can_select_functionalities_in_accordion() throws Exception {
		try {
			Thread.sleep(4000);
//			click_element("Completed_Workitems_Accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Operation_accordion"));
			click_element("Operation_accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Work_Item_Queue"));
			click_element("Work_Item_Queue");

			// Wait Until Work Item Queue is Displayed
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Handle_Work_Item"));

			// Check if Work Item Queue is Displayed
			boolean isworkitemdisplayed = verify_element_isdisplayed("Handle_Work_Item");

			// Report the Result for Insights Accordion
			if (isworkitemdisplayed) {
				reportStep("The user is able to expand Operation accordion successfully", "Pass");
			} else {
				reportStep("The user is not able to expand Operation accordion as expected", "Fail");
			}
			click_element("Handle_Work_Item");

			Boolean handleworkitemselected = isSelected(getLocators("Role_Management", "Handle_Work_Item"));
			if (handleworkitemselected) {
				reportStep("The user is able to select the handle work item checkbox successfully", "Info");
			} else {
				reportStep("The user is not able to select the handle work item checkbox as expected", "Fail");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying insights accordion: " + e, "Fail");
		}

	}

	/**
	 * Verify whether the user can select the multiple functionalities.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                accordion within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the multiple functionalities in the
	 *                    insights accordion. Script ID: TS_RM_014
	 */
	public void Verify_multiple_functionalities_in_insights_accordion() throws Exception {
		try {
			Thread.sleep(4000);

			click_element("Completed_Workitems_Accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Operation_accordion"));
			click_element("Operation_accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Work_Item_Queue"));
			click_element("Work_Item_Queue");

			// Wait Until Work Item Queue is Displayed
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Handle_Work_Item"));

			// Check if Work Item Queue is Displayed
			boolean isworkitemdisplayed = verify_element_isdisplayed("Handle_Work_Item");

			// Report the Result for Insights Accordion
			if (isworkitemdisplayed) {
				reportStep("The user is able to expand Operation accordion successfully", "Pass");
			} else {
				reportStep("The user is not able to expand Operation accordion as expected", "Fail");
			}
			
			click_element("Handle_Work_Item");
			Boolean handleworkitemselected = isSelected(getLocators("Role_Management", "Handle_Work_Item"));
			if (handleworkitemselected) {
				reportStep("The user is able to select the handle work item checkbox successfully", "Info");
			} else {
				reportStep("The user is not able to select the handle work item checkbox as expected", "Fail");
			}
			
			click_element("Take_Work_Item");
			// Check if Multiple Options are Selected
			Boolean isselected1 = isSelected(getLocators("Role_Management", "Take_Work_Item"));
			if (isselected1) {
				reportStep("The Take work item is selected successfully", "Pass");
			} else {
				reportStep("The Take work item is not selected as expected", "Fail");
			}
			
			click_element("Take_Over_Workitem");
			Boolean isselected2 = isSelected(getLocators("Role_Management", "Take_Over_Workitem"));
			if (isselected2) {
				reportStep("The Take Over work item is selected successfully", "Pass");
			} else {
				reportStep("The Take Over work item is not selected as expected", "Fail");
			}
			
			click_element("Assign_Workitem");
			Boolean isselected3 = isSelected(getLocators("Role_Management", "Assign_Workitem"));
			if (isselected3) {
				reportStep("The Assign work item is selected successfully", "Pass");
			} else {
				reportStep("The Assign work item is not selected as expected", "Fail");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the multiple functionalities in the insights accordion: " + e,
					"Fail");
		}
	}

	/**
	 * This method is used to verify that an element is not displayed.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception
	 */
	public boolean ElementIsNotDisplayed(String Module, String Key) throws Exception {
		try {
			boolean elementIsDisplayed = elementIsDisplayed(getLocators(Module, Key));
			if (elementIsDisplayed == false) {
				reportStep("The element " + Key + "is not displayed", "Pass");
				System.out.println("The element " + Key + "is not displayed: Pass");
			} else {
				reportStep("The element " + Key + "is displayed", "Fail");
				System.out.println("The element " + Key + "is displayed: Fail");
			}
		} catch (Exception e) {
			String Exception = e.getMessage();
			if (Exception.contains("no such element")) {
				System.out.println("The element " + Key + "is not displayed: Pass");
				reportStep("The element " + Key + "is not displayed", "Pass");
			} else {
				reportStep("An exception occured while verifying the element " + Key + " and the exception is:" + e,
						"Fail");
			}
		}
		return true;
	}

	/**
	 * Verify whether the user can close the accordion.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                accordion within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while closing the insights accordion. Script ID: TS_RM_015
	 */
	public void close_accordion() throws Exception {
		try {
			Thread.sleep(4000);

			click_element("Completed_Workitems_Accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Operation_accordion"));
			click_element("Operation_accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Work_Item_Queue"));
			click_element("Work_Item_Queue");
			// Wait Until Work Item Queue is Displayed
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Handle_Work_Item"));
			scrollbartill("Role_Management", "Work_Item_Queue");
			click_element("Work_Item_Queue");

			// Check if Work Item Queue is Not Displayed
			boolean elementIsNotDisplayed = ElementIsNotDisplayed("Role_Management", "Handle_Work_Item");

			// Report the Result for Closing Insights Accordion
			if (elementIsNotDisplayed) {
				reportStep("The insights accordion is closed successfully", "Pass");
			} else {
				reportStep("The insights accordion is not closed as expected", "Fail");
			}
		} catch (Exception e) {
			// Handle and report any exceptions that occurred during the process
			reportStep("An error occurred while closing the insights accordion: " + e, "Fail");
		}
	}

	/**
	 * Verify whether the user navigated back to the Manage Role grid without saving
	 * the data by clicking the Cancel Button.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                accordion within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while navigating back to the role management screen by
	 *                    clicking the cancel button in the add new role screen.
	 *                    Script ID: TS_RM_016
	 */
	public void verify_navigated_back_to_manage_role_without_saving() throws Exception {
		try {
			Thread.sleep(4000);
			// Enter the role name
			String ExpectedDataRolename = "Test User";
			EnterInput(getLocators("Role_Management", "Role_name_field"), ExpectedDataRolename);
			// Enter the role description
			String ExpectedRoledescription = "Test User Data";
			EnterInput(getLocators("Role_Management", "Add_new_role_description"), ExpectedRoledescription);

//			boolean Bydefault = getAttribute(getLocators("Role_Management", "Insights_accordion"), "aria-expanded",
//					"false");
//			if (Bydefault) {
//				reportStep("By default the insight accordion is closed as expected ", "Info");
//			} else {
//				reportStep("By default the insight accordion is collapsed ", "Fail");
//			}
			Thread.sleep(2000);
			click_element("Completed_Workitems_Accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Operation_accordion"));
			click_element("Operation_accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Work_Item_Queue"));
			// Check if Work Item Queue is Displayed
			boolean isworkitemdisplayed = verify_element_isdisplayed("Work_Item_Queue");

			// Report the Result for Expanding Insights Accordion
			if (isworkitemdisplayed) {
				reportStep("The user is able to expand insights accordion successfully", "Pass");
			} else {
				reportStep("The user is not able to expand work item queue accordion as expected", "Fail");
			}
			click_element("Work_Item_Queue");
			

			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Handle_Work_Item"));

			// Check if Handle Work Item is Displayed
			boolean ishandleworkitemdisplayed = verify_element_isdisplayed("Handle_Work_Item");

			// Report the Result for Work Item Queue Accordion
			if (ishandleworkitemdisplayed) {
				reportStep("The user is able to expand work item queue accordion successfully", "Pass");
			} else {
				reportStep("The user is not able to expand work item queue accordion as expected", "Fail");
			}

			// Click on Handle Work Item, Pause Work Item, and Escalate
			click_element("Handle_Work_Item");
			

			// Check if Multiple Options are Selected
			Boolean isselected1 = isSelected(getLocators("Role_Management", "Handle_Work_Item"));
			if (isselected1) {
				reportStep("The handle work item is selected successfully", "Pass");
			} else {
				reportStep("The handle work item is not selected as expected", "Fail");
			}

			// Click on back icon in add new role
			click_element("Back_icon_Add_new_role");
			waitUntilElementIsDisplayed(20, getLocators("Role_Management", "Role_name_grid_first_element"));

			// Get element text from the first element in the role column
			String actualrolenamegridtext = getElementText(getLocators("Role_Management", "Role_name_grid_first_element"));
			// Compare entered role name and role grid
			if (!ExpectedDataRolename.equals(actualrolenamegridtext)) {
				reportStep(
						"The entered "+ ExpectedDataRolename +"  in add new role screen is not saved in the role management grid successfully",
						"Pass");
			} else {
				reportStep("The entered"+ ExpectedDataRolename +" in add new role screen is in the role management grid as expected",
						"Fail");
			}
			// Get element text from the first element in the description column
			String actualroledescriptiontext = getElementText(
					getLocators("Role_Management", "Role_description_first_element"));
			// Compare entered role description and grid description
			if (!ExpectedRoledescription.equals(actualroledescriptiontext)) {
				reportStep(
						"The entered" + ExpectedRoledescription + " in add new role screen is not saved in the role management grid successfully",
						"Pass");
			} else {
				reportStep(
						"The entered" + ExpectedRoledescription + " in add new role screen is in the role management grid as expected",
						"Fail");
			}
		} catch (Exception e) {
			// Handle and report any exceptions that occurred during the process
			reportStep("An error occurred while verifying the cancel function in add new role: " + e, "Fail");
		}
	}

	/**
	 * Verify whether the Add Button is in disabled mode until all the mandatory
	 * fields are filled.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                button within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Add Button's disabled state without
	 *                    filling mandatory fields.
	 */
	public void verify_add_new_button_disabled_without_filling_mandatory_fields() throws Exception {
		try {
			EnterInput(getLocators("Role_Management", "Role_name_field"), "Test Data");
			Thread.sleep(2000);
			// Check if the Add Role button is disabled
			isDisabled("Role_Management", "Add_role");
			
		} catch (Exception e) {
			// Handle and report any exceptions that occurred during the process
			reportStep("The add new button is not disabled without filling mandatory fields as expected: " + e, "Fail");
		}
	}

	/**
	 * Verify whether the Add Button is clickable after all the mandatory fields are
	 * filled.
	 * 
	 * @param Module:     A String that represents the module name used to locate
	 *                    the element.
	 * @param Key:        A String that represents the key used to locate the
	 *                    specific field within the module.
	 * @param TestName:   A String that represents the name of the test case.
	 * @param ExecutedBy: A String that represents the user executing the test.
	 * @param Category:   A String that represents the category of the test data.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Add Button's enabled state after
	 *                    filling mandatory fields.
	 */
	public void verify_add_new_button_filling_mandatory_fields() throws Exception {
		try {
			// Enter input in the Role Name field.
			String ExpectedDataRolename = "Sample Data";
			EnterInput(getLocators("Role_Management", "Role_name_field"), ExpectedDataRolename);
			String ExpectedRoledescription = "Sample Test Description Data";
			// Enter input in the Add New Role Description field
			EnterInput(getLocators("Role_Management", "Add_new_role_description"), ExpectedRoledescription);
			
			Thread.sleep(2000);
			click_element("Completed_Workitems_Accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Operation_accordion"));
			click_element("Operation_accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Work_Item_Queue"));
			// Check if Work Item Queue is Displayed
			boolean isworkitemdisplayed = verify_element_isdisplayed("Work_Item_Queue");

			// Report the Result for Expanding Insights Accordion
			if (isworkitemdisplayed) {
				reportStep("The user is able to expand insights accordion successfully", "Pass");
			} else {
				reportStep("The user is not able to expand work item queue accordion as expected", "Fail");
			}
			click_element("Work_Item_Queue");
			

			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Handle_Work_Item"));

			// Check if Handle Work Item is Displayed
			boolean ishandleworkitemdisplayed = verify_element_isdisplayed("Handle_Work_Item");

			// Report the Result for Work Item Queue Accordion
			if (ishandleworkitemdisplayed) {
				reportStep("The user is able to expand work item queue accordion successfully", "Pass");
			} else {
				reportStep("The user is not able to expand work item queue accordion as expected", "Fail");
			}

			// Click on Handle Work Item, Pause Work Item, and Escalate
			click_element("Handle_Work_Item");

			scrollbartill("Role_Management", "Add_role");
			// Check if the Add Role button is enabled
			Boolean addenabled = isEnabled(getLocators("Role_Management", "Add_role"));

			// Report the result
			if (addenabled) {
				reportStep("The add new button is enabled after filling mandatory fields successfully", "Pass");
			} else {
				reportStep("The add new button is not enabled after filling mandatory fields as expected", "Fail");
			}
		} catch (Exception e) {
			// Handle and report any exceptions that occurred during the process
			reportStep("An error occurred while verifying add new button after filling mandatory fields: " + e, "Fail");
		}
	}

	/**
	 * Verify whether the "Role Added Successfully" popup is displayed after adding
	 * the Role successfully.
	 * 
	 * @param Module:      A String that represents the module name used to locate
	 *                     the element.
	 * @param Key:         A String that represents the key used to locate the
	 *                     specific field within the module.
	 * @param testdataload : A string that represents the user to give inputs from
	 *                     the config excel.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the confirmation popup after adding a new
	 *                    role.
	 */
	public void verify_pop_up_after_adding_new_role() throws Exception {
		try {
			// Enter input in the Role Name field
			EnterInput(getLocators("Role_Management", "Role_name_field"), "Role"+generateRandomNumber());

			// Enter input in the Add New Role Description field
			EnterInput(getLocators("Role_Management", "Add_new_role_description"), "Role Description Data");
			
			Thread.sleep(2000);
			click_element("Completed_Workitems_Accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Operation_accordion"));
			click_element("Operation_accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Work_Item_Queue"));
			// Check if Work Item Queue is Displayed
			boolean isworkitemdisplayed = verify_element_isdisplayed("Work_Item_Queue");

			// Report the Result for Expanding Insights Accordion
			if (isworkitemdisplayed) {
				reportStep("The user is able to expand insights accordion successfully", "Pass");
			} else {
				reportStep("The user is not able to expand work item queue accordion as expected", "Fail");
			}
			click_element("Work_Item_Queue");
			

			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Handle_Work_Item"));

			// Check if Handle Work Item is Displayed
			boolean ishandleworkitemdisplayed = verify_element_isdisplayed("Handle_Work_Item");

			// Report the Result for Work Item Queue Accordion
			if (ishandleworkitemdisplayed) {
				reportStep("The user is able to expand work item queue accordion successfully", "Pass");
			} else {
				reportStep("The user is not able to expand work item queue accordion as expected", "Fail");
			}

			// Click on Handle Work Item, Pause Work Item, and Escalate
			click_element("Handle_Work_Item");

			scrollbartill("Role_Management", "Add_role");

			// Click on Add Role button
			click_element("Add_role");

			// Wait Until Add Role Confirmation Popup is Displayed
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Add_role_confirmation_toaster"));

			// Check if Add Role Confirmation Popup is Displayed
			verify_element_isdisplayed("Add_role_confirmation_toaster");
			String confirmationToaster = getElementText(
					getLocators("Role_Management", "Add_role_confirmation_toaster"));
			String actualText = "Role added successfully";

			// Report the result
			if (confirmationToaster.equals(actualText)) {
				reportStep("The confirmation Toaster is displayed successfully after clicking add new role", "Pass");
			} else {
				reportStep("The confirmation Toaster is not displayed as expected after clicking add new role", "Fail");
			}
		} catch (Exception e) {
			// Handle and report any exceptions that occurred during the process
			reportStep("An error occurred while verifying the confirmation pop up after clicking add new role: " + e,
					"Fail");
		}
	}

	/**
	 * Verify whether the details displayed in the Manage Role screen after adding
	 * the Role.
	 * 
	 * @param Module:      A String that represents the module name used to locate
	 *                     the element.
	 * @param Key:         A String that represents the key used to locate the
	 *                     specific field within the module.
	 * @param testdataload : A string that represents the user to give inputs from
	 *                     the config excel.
	 * @param ExecutedBy:  A String that represents the user executing the test.
	 * @param Category:    A String that represents the category of the test data.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the details displayed in the manage role
	 *                    screen after adding a role.
	 */
	public void verify_the_details_displayed_after_adding_role_in_role_management() throws Exception {
		try {
			Thread.sleep(3000);
			// Enter input in the Role Name field
			String ExpectedDataRolename = "Role"+generateRandomNumber();
			EnterInput(getLocators("Role_Management", "Role_name_field"), ExpectedDataRolename);
			String ExpectedRoledescription = "Testing Scenario";

			// Enter input in the Add New Role Description field
			EnterInput(getLocators("Role_Management", "Add_new_role_description"), ExpectedRoledescription);
			
			Thread.sleep(2000);
			click_element("Completed_Workitems_Accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Operation_accordion"));
			click_element("Operation_accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Work_Item_Queue"));
			// Check if Work Item Queue is Displayed
			boolean isworkitemdisplayed = verify_element_isdisplayed("Work_Item_Queue");

			// Report the Result for Expanding Insights Accordion
			if (isworkitemdisplayed) {
				reportStep("The user is able to expand insights accordion successfully", "Pass");
			} else {
				reportStep("The user is not able to expand work item queue accordion as expected", "Fail");
			}
			click_element("Work_Item_Queue");
			

			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Handle_Work_Item"));

			// Check if Handle Work Item is Displayed
			boolean ishandleworkitemdisplayed = verify_element_isdisplayed("Handle_Work_Item");

			// Report the Result for Work Item Queue Accordion
			if (ishandleworkitemdisplayed) {
				reportStep("The user is able to expand work item queue accordion successfully", "Pass");
			} else {
				reportStep("The user is not able to expand work item queue accordion as expected", "Fail");
			}

			// Click on Handle Work Item, Pause Work Item, and Escalate
			click_element("Handle_Work_Item");

			scrollbartill("Role_Management", "Add_role");



			// Click on Add Role button
			click_element("Add_role");

			// Wait Until Add Role Confirmation Popup is Displayed
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Add_role_confirmation_toaster"));

			// Check if Add Role Confirmation Popup is Displayed
			boolean isaddroleconfirmationdisplayed = verify_element_isdisplayed("Add_role_confirmation_toaster");

			// Report the result for confirmation popup
			if (isaddroleconfirmationdisplayed) {
				reportStep("The confirmation pop up is displayed successfully after clicking add new role", "Pass");
			} else {
				reportStep("The confirmation pop up is not displayed as expected after clicking add new role", "Fail");
			}
			// Wait Until Role Management Header is Displayed
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Search_field"));   
			
			EnterInput(getLocators("Role_Management", "Search_field"), ExpectedDataRolename);
			click_element("Search_icon");
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(20, getLocators("Role_Management", "Role_name_grid_first_element"));
			String ActualText = getElementText(getLocators("Role_Management", "Role_name_grid_first_element"));
			if (ActualText.equals(ExpectedDataRolename)) {
				reportStep("The Added Role is displayed in the Role name grid successfully", "Pass");
			} else {
				reportStep("The Added Role is not displayed in the Role name grid as expected", "Fail");
			}

//			// Verify all UI elements in the Role Management screen
//			boolean verify_element_isdisplayed1 = verify_element_isdisplayed("Search_field");
//			boolean verify_element_isdisplayed2 = verify_element_isdisplayed("Filter");
//			boolean verify_element_isdisplayed3 = verify_element_isdisplayed("Add_new_role_button");
//			boolean verify_element_isdisplayed4 = verify_element_isdisplayed("Role_header_grid_column");
//			boolean verify_element_isdisplayed5 = verify_element_isdisplayed("Description_grid_column");
//			boolean verify_element_isdisplayed6 = verify_element_isdisplayed("Created_By");
//			boolean verify_element_isdisplayed7 = verify_element_isdisplayed("Created_On");
//			boolean verify_element_isdisplayed8 = verify_element_isdisplayed("Last_modified_By");
//			boolean verify_element_isdisplayed9 = verify_element_isdisplayed("Last_modified_On");
//			boolean verify_element_isdisplayed10 = verify_element_isdisplayed("edit");
//			boolean verify_element_isdisplayed11 = verify_element_isdisplayed("delete");
//			boolean verify_element_isdisplayed12 = verify_element_isdisplayed("sort");
//			boolean verify_element_isdisplayed13 = verify_element_isdisplayed("record count");
//			boolean verify_element_isdisplayed14 = verify_element_isdisplayed("pagination");
//
//			// Report the result for UI elements
//			if (verify_element_isdisplayed1 && verify_element_isdisplayed2 && verify_element_isdisplayed3
//					&& verify_element_isdisplayed4 && verify_element_isdisplayed5 && verify_element_isdisplayed6
//					&& verify_element_isdisplayed7 && verify_element_isdisplayed8 && verify_element_isdisplayed9
//					&& verify_element_isdisplayed10 && verify_element_isdisplayed11 && verify_element_isdisplayed12
//					&& verify_element_isdisplayed13 && verify_element_isdisplayed14) {
//				reportStep("The user is able to view all the UI elements as mentioned", "Pass");
//			} else {
//				reportStep("The user is not able to view all the UI elements as mentioned", "Fail");
//			}
		} catch (Exception e) {

			reportStep(
					"An error occurred while verifying the details displayed in the manage role screen after adding role: "
							+ e,
					"Fail");
		}
	}

	/**
	 * Verify whether the search results are displayed by clicking the search icon.
	 * 
	 * @param Module:         A String that represents the module name used to
	 *                        locate the element.
	 * @param Key:            A String that represents the key used to locate the
	 *                        specific field within the module.
	 * @param ExpectedResult: A String that represents the expected result after
	 *                        performing the search.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the search functionality in the role
	 *                    management screen.
	 */
	public void verify_search_field_in_manage_role_screen() throws Exception {
		try {
			Thread.sleep(4000);
			verify_search_result("SecondElementInRole", "First_element_after_search");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the search functionality in the role management screen: " + e,
					"Fail");
		}
	}

	/**
	 * Verify whether the search results are displayed by clicking the enter key.
	 * 
	 * @param Module:     A String that represents the module name used to locate
	 *                    the element.
	 * @param Key:        A String that represents the key used to locate the
	 *                    specific field within the module.
	 * @param SearchTerm: A String that represents the term to be searched.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the search results by clicking the enter
	 *                    key.
	 */
	public void verify_search_results_are_displayed_clicking_enter_key(String SecondData,String key) throws Exception {
		try {
			// Extract First element from the role management grid
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", SecondData));
			String expectedRoleResult = getElementText(getLocators("Role_Management", SecondData));
			System.out.println("expectedRoleResult :" + expectedRoleResult);
			// Enter values in search field
			EnterInput(getLocators("Role_Management", "Search_field"), expectedRoleResult);
			reportStep("The user has entered " +  expectedRoleResult  + "in the Search Field", "Info");
			// Click Search Icon
			Enterkey();
			Thread.sleep(3000);
			// Wait until element is displayed
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", key));
			// Extract first element after searched
			String actualRolegrid = getElementText(getLocators("Role_Management", key));
			System.out.println("actualRolegrid :" + actualRolegrid);
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", key));
			// Compare expected result to actual result
			if (expectedRoleResult.equals(actualRolegrid)) {
				reportStep("The searched" + key + " is displayed in" + key + " successfully", "Pass");
			} else {
				reportStep("The searched" + key + " is not displayed in" + key + "role grid as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying" + key + e, "Fail");
		}
	}

	public void verify_search_result(String SecondData,String key) throws Exception {
		try {
			// Extract First element from the role management grid
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", SecondData));
			String expectedRoleResult = getElementText(getLocators("Role_Management", SecondData));
			System.out.println("expectedRoleResult :" + expectedRoleResult);
			// Enter values in search field
			EnterInput(getLocators("Role_Management", "Search_field"), expectedRoleResult);
			reportStep("The user has entered " +  expectedRoleResult  + "in the Search Field", "Info");
			// Click Search Icon
			click_element("Search_icon");
			Thread.sleep(3000);
			// Wait until element is displayed
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", key));
			// Extract first element after searched
			String actualRolegrid = getElementText(getLocators("Role_Management", key));
			System.out.println("actualRolegrid :" + actualRolegrid);
			Thread.sleep(3000);
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", key));
			// Compare expected result to actual result
			if (expectedRoleResult.equals(actualRolegrid)) {
				reportStep("The searched" + key + " is displayed in" + key + " successfully", "Pass");
			} else {
				reportStep("The searched" + key + " is not displayed in" + key + "role grid as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying" + key + e, "Fail");
		}
	}

	/**
	 * Verify whether the search can be applied for the following columns in the
	 * grid - Role Name, Created By, Last Modified By.
	 * 
	 * @param Module:     A String that represents the module name used to locate
	 *                    the element.
	 * @param Key:        A String that represents the key used to locate the
	 *                    specific field within the module.
	 * @param SearchTerm: A String that represents the term to be searched.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the search functionality for the specified
	 *                    columns.
	 */
	public void verify_search_applied_in_createdby_Lastmodified() throws Exception {
		try {
			// Verify Role Name search
			verify_search_result("SecondElementInRole", "First_element_after_search");
			
			
		} catch (Exception e) {
			// Handle and report any exceptions that occurred during the process
			reportStep("An error occurred while verifying the role name, last modified and created by values: " + e,
					"Fail");
		}
	}

	/**
	 * Verify whether the "No record found" message is displayed if there are no
	 * records found.
	 * 
	 * @param Module:     A String that represents the module name used to locate
	 *                    the element.
	 * @param Key:        A String that represents the key used to locate the
	 *                    specific field within the module.
	 * @param SearchTerm: A String that represents the term to be searched.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the "No record found" message.
	 */
	public void verify_no_records_found_if_there_is_no_records_found() throws Exception {
		try {
			Thread.sleep(3000);
			String ExpectedData = "2"+generateRandomNumber();
			// Enter input in the Search field
			EnterInput(getLocators("Role_Management", "Search_field"), ExpectedData);

			// Click on Search icon
			click_element("Search_icon");

			// Wait Until "No records found" Message is Displayed
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "No_record_message"));

			// Check if "No records found" Message is Displayed
			boolean NoRecordsMessage = verify_element_isdisplayed("No_record_message");
			boolean NoRecordsImage = verify_element_isdisplayed("No_record_image");

			// Report the result
			if (NoRecordsMessage && NoRecordsImage) {
				reportStep(
						"The user is displayed with 'No records found' when there are no elements related to the searched term",
						"Pass");
			} else {
				reportStep(
						"The user is not displayed with 'No records found' when there are no elements related to the searched term",
						"Fail");
			}
		} catch (Exception e) {
			// Handle and report any exceptions that occurred during the process
			reportStep("An error occurred while verifying the 'No records found' message: " + e, "Fail");
		}
	}

	/**
	 * Verify whether the Role Name of the added Role is displayed.
	 * 
	 * @param Module:      A String that represents the module name used to locate
	 *                     the element.
	 * @param Key:         A String that represents the key used to locate the
	 *                     specific field within the module.
	 * @param testdataload : A string that represents the user to give inputs from
	 *                     the config excel.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the role name column after adding a new
	 *                    role.
	 */
	public void verify_newly_role_added_in_role_name_column() throws Exception {
		try {
			// Enter input in the Role Name field
			String ExpectedDataRolename = "Test"+generateRandomNumber();
			EnterInput(getLocators("Role_Management", "Role_name_field"), ExpectedDataRolename);

			// Enter input in the Add New Role Description field
			String ExpectedDateroledescription = "Sample Date"+generateRandomNumber();
			EnterInput(getLocators("Role_Management", "Add_new_role_description"), ExpectedDateroledescription);
			
			Thread.sleep(2000);
			click_element("Completed_Workitems_Accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Operation_accordion"));
			click_element("Operation_accordion");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Work_Item_Queue"));
			// Check if Work Item Queue is Displayed
			boolean isworkitemdisplayed = verify_element_isdisplayed("Work_Item_Queue");

			// Report the Result for Expanding Insights Accordion
			if (isworkitemdisplayed) {
				reportStep("The user is able to expand insights accordion successfully", "Pass");
			} else {
				reportStep("The user is not able to expand work item queue accordion as expected", "Fail");
			}
			click_element("Work_Item_Queue");
			

			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Handle_Work_Item"));

			// Check if Handle Work Item is Displayed
			boolean ishandleworkitemdisplayed = verify_element_isdisplayed("Handle_Work_Item");

			// Report the Result for Work Item Queue Accordion
			if (ishandleworkitemdisplayed) {
				reportStep("The user is able to expand work item queue accordion successfully", "Pass");
			} else {
				reportStep("The user is not able to expand work item queue accordion as expected", "Fail");
			}

			// Click on Handle Work Item, Pause Work Item, and Escalate
			click_element("Handle_Work_Item");

			scrollbartill("Role_Management", "Add_role");


			// Click on Add Role button
			click_element("Add_role");
			Thread.sleep(5000);

			// Wait Until Role Management Header is Displayed
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Role_Management_title"));

			// Get the text of the Role Name column in the grid
			String actualRolenameText = getElementText(getLocators("Role_Management", "Role_name_grid_first_element"));

			// Report the result for Role Name column
			if (ExpectedDataRolename.equals(actualRolenameText)) {
				reportStep("The new role added name is displayed in the role name column", "Pass");
			} else {
				reportStep("The new role added name is not displayed in the role name column", "Fail");
			}

		} catch (Exception e) {
			// Handle and report any exceptions that occurred during the process
			reportStep("An error occurred while verifying the role name column: " + e, "Fail");
		}
	}

	/**
	 * Verify whether the description of the added Role is displayed.
	 * 
	 * @param Module:      A String that represents the module name used to locate
	 *                     the element.
	 * @param Key:         A String that represents the key used to locate the
	 *                     specific field within the module.
	 * @param testdataload : A string that represents the user to give inputs from
	 *                     the config excel.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the description column after adding a new
	 *                    role.
	 */
	public void verify_newly_added_description_added_in_description_column() throws Exception {
		try {
			// Enter input in the Role Name field
						String ExpectedDataRolename = "Test"+generateRandomNumber();
						EnterInput(getLocators("Role_Management", "Role_name_field"), ExpectedDataRolename);

						// Enter input in the Add New Role Description field
						String ExpectedDateroledescription = "Sample Date"+generateRandomNumber();
						System.out.println("ExpectedDateroledescription :" + ExpectedDateroledescription);
						EnterInput(getLocators("Role_Management", "Add_new_role_description"), ExpectedDateroledescription);
						
						Thread.sleep(2000);
						click_element("Completed_Workitems_Accordion");
						waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Operation_accordion"));
						click_element("Operation_accordion");
						waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Work_Item_Queue"));
						// Check if Work Item Queue is Displayed
						boolean isworkitemdisplayed = verify_element_isdisplayed("Work_Item_Queue");

						// Report the Result for Expanding Insights Accordion
						if (isworkitemdisplayed) {
							reportStep("The user is able to expand insights accordion successfully", "Pass");
						} else {
							reportStep("The user is not able to expand work item queue accordion as expected", "Fail");
						}
						click_element("Work_Item_Queue");
						

						waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Handle_Work_Item"));

						// Check if Handle Work Item is Displayed
						boolean ishandleworkitemdisplayed = verify_element_isdisplayed("Handle_Work_Item");

						// Report the Result for Work Item Queue Accordion
						if (ishandleworkitemdisplayed) {
							reportStep("The user is able to expand work item queue accordion successfully", "Pass");
						} else {
							reportStep("The user is not able to expand work item queue accordion as expected", "Fail");
						}

						// Click on Handle Work Item, Pause Work Item, and Escalate
						click_element("Handle_Work_Item");

						scrollbartill("Role_Management", "Add_role");


						// Click on Add Role button
						click_element("Add_role");
						Thread.sleep(5000);

						// Wait Until Role Management Header is Displayed
						waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Role_Management_title"));

						// Get the text of the Role Name column in the grid
						String actualRolenameText = getElementText(getLocators("Role_Management", "Role_description_first_element"));
						System.out.println("actualRolenameText :" + actualRolenameText);

						// Report the result for Role Name column
						if (ExpectedDateroledescription.equals(actualRolenameText)) {
							reportStep("The new role description  is displayed in the role description column", "Pass");
						} else {
							reportStep("The new role description  is not displayed in the role description column", "Fail");
						}
		} catch (Exception e) {
			// Handle and report any exceptions that occurred during the process
			reportStep("An error occurred while verifying the newly added description: " + e, "Fail");
		}
	}

	/**
	 * Verify whether by clicking the edit icon user navigates to the "Edit Role"
	 * page.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the edit role page.
	 */
	public void verify_clicking_edit_navigates_edit_role() throws Exception {
		try {
			Thread.sleep(3000);
			// Click on Edit Role icon
			click_element("Edit_role");

			// Wait Until Edit Role Header is Displayed
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Edit_role_header"));

			// Check if Edit Role Header is Displayed
			boolean elementIsDisplayed = verify_element_isdisplayed("Edit_role_header");

			// Report the result
			if (elementIsDisplayed) {
				reportStep("The user is navigated to the edit screen successfully after clicking edit icon", "Pass");
			} else {
				reportStep("The user is not navigated to the edit screen as expected after clicking edit icon", "Fail");
			}
		} catch (Exception e) {
			// Handle and report any exceptions that occurred during the process
			reportStep("An error occurred while verifying the edit navigation: " + e, "Fail");
		}
	}

	/**
	 * Verify whether the details displayed to the user.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the details displayed in the edit screen.
	 */
	public void verify_details_displayed_in_edit_screen() throws Exception {
		try {
			// Check if Admin Breadcrumb is displayed
			boolean breadcrumb = verify_element_isdisplayed("Admin_breadcrumb");

			// Check if Add New Role Title is displayed
			boolean addnewtitle = verify_element_isdisplayed("Add_new_role_title");

			// Check if Role Name Field is displayed
			boolean rolenamefield = elementIsDisplayed(getLocators("Role_Management", "Role_name_field"));

			// Check if Add New Role Description is displayed
			boolean description = elementIsDisplayed(getLocators("Role_Management", "Add_new_role_description"));

			// Check if Entitlement is displayed
			boolean entitlement = elementIsDisplayed(getLocators("Role_Management", "Entitlement"));

			// Check if Cancel Button is displayed
			boolean cancelbutton = elementIsDisplayed(getLocators("Role_Management", "Cancel_button_add_new_role"));

			// Check if Add Role Button is displayed
			boolean addrole = elementIsDisplayed(getLocators("Role_Management", "Add_role"));

			// Report the result
			if (breadcrumb && addnewtitle && rolenamefield && description && entitlement && cancelbutton && addrole) {
				reportStep("The user is displayed with the following details in edit screen successfully", "Pass");
			} else {
				reportStep("The user is not displayed with the following details in edit screen as expected", "Fail");
			}
		} catch (Exception e) {
			// Handle and report any exceptions that occurred during the process
			reportStep("An error occurred while verifying the details displayed in the edit screen: " + e, "Fail");
		}
	}

	/**
	 * Verify whether the user is able to select "In Active".
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the selection of "In Active".
	 */
	public void verify_user_is_able_to_select_In_Active() throws Exception {
		try {
			// Click on In Active
			click_element("In_Active");

			// Check if In Active is selected
			Boolean selected = isSelected(getLocators("Role_Management", "In_Active"));

			// Report the result
			if (selected) {
				reportStep("The user is able to select the In active successfully", "Pass");
			} else {
				reportStep("The user is not able to select the In active as expected", "Fail");
			}
		} catch (Exception e) {
			// Handle and report any exceptions that occurred during the process
			reportStep("An error occurred while selecting in active: " + e, "Fail");
		}
	}

	/**
	 * Verify the user is able to add Role by selecting active.
	 * 
	 * @param Module:      A String that represents the module name used to locate
	 *                     the element.
	 * @param Key:         A String that represents the key used to locate the
	 *                     specific field within the module.
	 * @param testdataload : A string that represents the user to give inputs from
	 *                     the config excel.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while adding a new active role in role management.
	 */
	public void verify_user_is_able_to_add_by_selecting_active() throws Exception {
		try {
			// Enter input in the Role Name field
			EnterInput(getLocators("Role_Management", "Role_name_field"), testdataload("", "", ""));

			// Enter input in the Add New Role Description field
			EnterInput(getLocators("Role_Management", "Add_new_role_description"), testdataload("", "", ""));

			// Click on Active
			click_element("Active");

			// Get the text of the Role Name field
			String givenText = getElementText(getLocators("Role_Management", "Role_name_field"));

			// Click on Add Role button
			click_element("Add_role");

			// Wait Until Add Role Confirmation Popup is Displayed
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Add_role_confirmation_pop_up"));

			// Check if Role Management Header is Displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("Role_Management", "Role_Management_header"));

			// Report the result for adding active role
			if (elementIsDisplayed) {
				reportStep("The user has added the active role successfully", "Pass");
			} else {
				reportStep("The user has not added the active role as expected", "Fail");
			}

			// Get the text of the Role Name column in the grid
			String actualText = getElementText(getLocators("Role_Management", "Role_name_grid_column"));

			// Report the result for Role Name column
			if (givenText.equals(actualText)) {
				reportStep("The active role is added and verified successfully", "Pass");
			} else {
				reportStep("The active role is not added as expected", "Fail");
			}
		} catch (Exception e) {
			// Handle and report any exceptions that occurred during the process
			reportStep("An error occurred while adding new active role in role management: " + e, "Fail");
		}
	}

	/**
	 * Verify the user is able to add Role by selecting in active
	 * 
	 * @param roleName        The name of the role to be added
	 * @param roleDescription A brief description of the role
	 * @param isActive        A boolean value indicating whether the role is active
	 *                        or inactive
	 * @throws Exception If an error occurs during the execution of the method
	 */
	public void verify_user_is_able_to_add_inactive_role(String roleName, String roleDescription, boolean isActive)
			throws Exception {
		try {
			EnterInput(getLocators("Role_Management", "Role_name_field"), roleName);
			EnterInput(getLocators("Role_Management", "Add_new_role_description"), roleDescription);
			if (!isActive) {
				click_element("In_Active");
			}
			String givenText = getElementText(getLocators("Role_Management", "Role_name_field"));
			click_element("Add_role");
			waitUntilElementIsDisplayed(10, getLocators("Role_Management", "Add_role_confirmation_pop_up"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("Role_Management", "Role_Management_header"));
			if (elementIsDisplayed) {
				reportStep("The user has added the role successfully", "Pass");
			} else {
				reportStep("The user has not added the role as expected", "Fail");
			}
			String actualText = getElementText(getLocators("Role_Management", "Role_name_grid_column"));
			if (givenText.equals(actualText)) {
				reportStep("The role is added and verified successfully", "Pass");
			} else {
				reportStep("The role is not added as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while adding new role in role management: " + e, "Fail");
		}
	}
	
	/**
	 * This method is used to export the excel from the user management screen.
	 */
	public void verify_RoleManagement_ExcelExport() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Role_Management", "ExportIcon"));
			click_element("ExportIcon");

			waitUntilElementIsDisplayed(20, getLocators("Role_Management", "Exported_Popup_Message"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("Role_Management", "Exported_Popup_Message"));
			if (elementIsDisplayed) {
				reportStep("The record is downloaded successfully and a \"Date exported successfully!\" toast message is displayed to the user.", "Pass");
			} else {
				reportStep("The record is not downloaded successfully and a \"Date exported successfully!\" toast message is not displayed to the user.", "Fail");

			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying User Management excel export toast message. " + e, "Fail");
		}
	}
	
	/**
	 * This Method passes the input in web element
	 *
	 * @param Key: A String that represents the key used to locate the specific
	 *             field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while performing Send Keys.
	 */
	public void enter_input_in_field(String key, String value) throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("User_Management", key));
			EnterInput(getLocators("User_Management", key), value);
			reportStep("The user has entered " + value + " in " + key, "Pass");
		} catch (Exception e) {
			reportStep("The user has not entered " + value + " in " + key + e, "Fail");
		}
	}
	
	/**
	 * This method is used to verify the sort icon verification.
	 */
	public void VerifySort_NotDisplayed(String Module, String ColumnKey, String SortKey) throws Exception {
		try {
			enter_input_in_field("Search_Field", "Test" + generateRandomNumber());
			click_element("Search_Box_Icon");
			waitUntilElementIsDisplayed(30, getLocators(Module, ColumnKey));
			click_element(ColumnKey);

			boolean ElementIsNotDisplayed = ElementIsNotDisplayed(Module, SortKey);

			if (ElementIsNotDisplayed) {
				reportStep("Sort icon is not displayed when there is no records in the grid on clickng on the: "+ColumnKey, "Pass");
			} else {
				reportStep("Sort icon is displayed when there is no records in the grid on clickng on the: "+ColumnKey, "Fail");
			}

		} catch (Exception e) {
			reportStep("Exception occured while checking the sort functionality in user management page." + e, "Fail");
		}
	}
	
	/**
	 * This method is used to verify the sort icon verification when more than 2 data.
	 */
	public void VerifySort_MoreRecords(String Module, String ColumnKey) throws Exception {
		try {
			String Count = getElementText(getLocators(Module, "TotalRecordCount"));
			int RecordsCount = Integer.parseInt(Count);

			if (RecordsCount > 1) {
				
				click_element(ColumnKey);
				waitUntilElementIsDisplayed(20, getLocators(Module, "Role_SORT_Arrow"));
				boolean elementIsDisplayed = elementIsDisplayed(getLocators(Module, "Role_SORT_Arrow"));
				
				// Checking the sort icon is displayed or not
				if (elementIsDisplayed) {
					reportStep("Sort functionality is applicable in" + ColumnKey + "when there is more than one record in the grid in user management page.", "Pass");
				} else {
					reportStep("Sort functionality is not applicable in" + ColumnKey + "when there is more than one record in the grid in user management page.", "Fail");
				}
			} 
			
			// Checking if record count less than 2, then sort icon is not displayed.
			else {
				reportStep("Records count is less than 2. So, user can't able to perofrm the sort functionality in user management.", "Info");
			}

		} catch (Exception e) {
			reportStep("Exception occured while checking the sort functionality in user management page." + e, "Fail");
		}
	}
	
	// Verify sorting functionality
			public boolean verifySortFunctionality(String LanecodeGridTitle, String FirstElementAftersort) throws Exception {
				try {

					// Click the down sort icon for descending order
					click_element(LanecodeGridTitle);
					Thread.sleep(5000);

					// Wait until the sorted column text is updated
					waitUntilElementIsDisplayed(30, getLocators("Role_Management", FirstElementAftersort));
					String descendingText = getElementText(getLocators("Role_Management", FirstElementAftersort));
					System.out.println("DescendingText: " + descendingText);

					// Click the up sort icon for ascending order
					click_element(LanecodeGridTitle);
					Thread.sleep(5000);

					// Wait until the sorted column text is updated again
					waitUntilElementIsDisplayed(30, getLocators("Role_Management", FirstElementAftersort));

					String ascendingText = getElementText(getLocators("Role_Management", FirstElementAftersort));
					System.out.println("AscendingText: " + ascendingText);

					// Verify sorting results
					if (!ascendingText.equals(descendingText)) {
						reportStep("The ascending and descending texts are not equal. Sorting is functioning correctly.",
								"Pass");
					} else {
						reportStep("The ascending and descending texts are equal. Sorting may not be functioning correctly.",
								"Fail");
					}

				} catch (Exception e) {
					reportStep("An exception occurred while verifying the sort functionality: " + e, "Fail");
				}
				return false;
			}
			
			// Verify ascending sort functionality
			public boolean verifyAscendingSortFunctionality(String LanecodeGridTitle) throws Exception {
				try {

					// Click the down sort icon for descending order
					click_element(LanecodeGridTitle);
					Thread.sleep(5000);
					
					// Verify Sort icon is displayed or not
					boolean elementIsDisplayed = elementIsDisplayed(getLocators("Role_Management", "Role_SORT_Arrow"));
					

					if (elementIsDisplayed) {
						reportStep("The column is sorted in ascending order and a down arrow is displayed beside the column name - " + LanecodeGridTitle, "Pass");
					} else {
						reportStep("The column is not sorted in ascending order and a down arrow is not displayed beside the column name - " + LanecodeGridTitle, "Fail");
					}

				} catch (Exception e) {
					reportStep("An exception occurred while verifying the sort functionality: " + e, "Fail");
				}
				return false;
			}
			
			// Verify Descending sort functionality
			public boolean verifyDescendingSortFunctionality(String LanecodeGridTitle) throws Exception {
				try {

					// Click the down sort icon for descending order
					click_element(LanecodeGridTitle);
					Thread.sleep(5000);
					click_element(LanecodeGridTitle);
					Thread.sleep(5000);
					
					// Verify Sort icon is displayed or not
					boolean elementIsDisplayed = elementIsDisplayed(getLocators("Role_Management", "Role_SORT_Arrow"));
					

					if (elementIsDisplayed) {
						reportStep("The column is sorted in desending order and a down arrow is displayed beside the column name - " + LanecodeGridTitle, "Pass");
					} else {
						reportStep("The column is not sorted in desending order and a down arrow is not displayed beside the column name - " + LanecodeGridTitle, "Fail");
					}

				} catch (Exception e) {
					reportStep("An exception occurred while verifying the sort functionality: " + e, "Fail");
				}
				return false;
			}
	
}
