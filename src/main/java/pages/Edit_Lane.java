package pages;

import java.io.IOException;
import java.util.Random;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.github.fge.jsonschema.main.cli.Main;

import ProjectSpecificBase.WebBase;

public class Edit_Lane extends WebBase {
	public Edit_Lane(RemoteWebDriver driver, ExtentTest node) {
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

			clickElement(getLocators("Edit_Lane", key));  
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
			boolean flag = verifyElementtext(getLocators("Edit_Lane", key), expected);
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
			boolean flag = isDisplayed(getLocators("Edit_Lane", key));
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
	}
	/**
	 * This method is used to verify edit functionality.
	 *
	 * @throws Exception if an error occurs while verifying edit functionality.
	 */
	public void EditNavigation() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Edit_Lane", "AdminTab"));
			click_element("AdminTab");
			click_element("ManageSitesTab");
			waitUntilElementIsDisplayed(10, getLocators("Edit_Lane", "FirstArea"));
			click_element("FirstLane");
			click_element("FirstLaneOptions");
			click_element("EditLaneTab");      
			waitUntilElementIsDisplayed(10, getLocators("Edit_Lane", "LaneNameField"));
			boolean EditScreenDisplayed = verify_element_isdisplayed("LaneNameField");
			if (EditScreenDisplayed) {
				reportStep("The user is able to click edit button and navigated to the edit screen successfully", "Pass");
			} else {
				reportStep("The user is not able to click edit button and navigated to the edit screen as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the edit screen navigation :" + e, "Fail");
		}
	}
	/**
	 * This method verifies the UI elements on the Edit screen.
	 * 
	 * @param updateButtonLocator Locator for the Update Button.
	 * @param cancelButtonLocator Locator for the Cancel Button.
	 * @param adminBreadCrumbLocator Locator for the Admin Breadcrumb.
	 * @param manageSiteBreadCrumbLocator Locator for the Manage Site Breadcrumb.
	 * @param laneBreadCrumbLocator Locator for the Lane Breadcrumb.
	 * @throws Exception if an error occurs while verifying the Edit screen UI.
	 */
	public void VerifyUIEditScreen() throws Exception {
		try {
			boolean UpdateDisplayed = verify_element_isdisplayed("UpdateButton");
			boolean CancelDisplayed = verify_element_isdisplayed("CancelButton");
			boolean AdminBreadCrumbDisplayed = verify_element_isdisplayed("AdminBreadCrumb");
			boolean ManageSiteBreadCrumbDisplayed = verify_element_isdisplayed("ManageSiteBreadCrumb");
			boolean LaneBreadCrumbDisplayed = verify_element_isdisplayed("LaneBreadCrumb");
			
			if (UpdateDisplayed && CancelDisplayed && AdminBreadCrumbDisplayed && ManageSiteBreadCrumbDisplayed && LaneBreadCrumbDisplayed) {
				reportStep("The User is able to view all the UI in Edit screen successfully", "Pass");
			} else {
				reportStep("The User is not able to view all the UI in Edit screen as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the UI of edit screen :" + e, "Fail");
		}
	}
	/**
	 * Generates a random number between 1 and 2000.
	 * 
	 * @return A random integer.
	 */
			public int generateRandomNumber() {
				Random random = new Random();
				return random.nextInt(2000) + 1;  // Generates a number from 0 to 999, then adds 1 to make it 1 to 1000
			}
	/**
	 * This method is used to verify Update button functionality.
	 *
	 * @param UpdateButton  The locator for the Update button.
	 * @param LaneName      The locator for the Lane Name field.
	 * @param Description   The locator for the Description field.
	 * @param Lanecode      The locator for the Lane Code field.
	 * @param Toaster       The locator for the toaster message element after update.
	 * @throws Exception if an error occurs while verifying update functionality.
	 */
	public void UpdateButtonFunctionality(String UpdateButton, String LaneName, String Description ,String Lanecode, String LaneType) throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Edit_Lane", "AdminTab"));
			click_element("AdminTab");
			click_element("ManageSitesTab");
			waitUntilElementIsDisplayed(10, getLocators("Edit_Lane", "FirstArea"));
			click_element("FirstLane");
			click_element("FirstLaneOptions");
			click_element("EditLaneTab");
			waitUntilElementIsDisplayed(10, getLocators("Edit_Lane", UpdateButton));
			Boolean AddDisabled = isDisabled("Edit_Lane", UpdateButton);
			if (AddDisabled) {
				reportStep("The" +   UpdateButton  + " Remains disabled as expected when there Mandatory fields are not filled", "Pass");
			} else {
				reportStep("The" +   UpdateButton  + " is not disabled as expected when there Mandatory fields are not filled", "Fail");
			}
			EnterInput(getLocators("Edit_Lane", LaneName), "InGate_Lane"+generateRandomNumber());
			EnterInput(getLocators("Edit_Lane", Description), "InGate_Lane"+generateRandomNumber());
			EnterInput(getLocators("Edit_Lane", Lanecode), "InGate_Lane06");
			EnterInput(getLocators("Edit_Lane", LaneType), "InGate_Lane06");
			
			
			Boolean AddEnabled = isEnabled(getLocators("Edit_Lane", UpdateButton));
			if (AddEnabled) {
				reportStep("The" +   UpdateButton  + " Remains enabled as expected when the Mandatory fields are filled", "Pass");
			} else {
				reportStep("The" +   UpdateButton  + " is not  enabled as expected when the Mandatory fields are filled", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the update functionality :" + e, "Fail");
		}
	}
	/**
	 * This method verifies the edit functionality in the Edit Lane screen.
	 * 
	 * @param updateButtonLocator Locator for the Update Button.
	 * @param laneNameLocator Locator for the Lane Name Field.
	 * @param descriptionLocator Locator for the Description Field.
	 * @param laneCodeLocator Locator for the Lane Code Field.
	 * @param laneTypeLocator Locator for the Lane Type Field.
	 * @param toasterLocator Locator for the Toaster.
	 * @param firstLaneLocator Locator for the First Lane.
	 * @throws Exception if an error occurs while verifying the edit functionality.
	 */
	public void EditFunctionality(String UpdateButton, String LaneName, String Description ,String Lanecode,String LaneType, String Toaster) throws Exception {
		try {
			String ExpectedData = "Lane"+generateRandomNumber();
			EnterInput(getLocators("Edit_Lane", LaneName), ExpectedData);
			EnterInput(getLocators("Edit_Lane", Description), "Sample Data");
			EnterInput(getLocators("Edit_Lane", Lanecode), "5"+generateRandomNumber());
			
			
			click_element(UpdateButton);
			waitUntilElementIsDisplayed(10, getLocators("Edit_Lane", Toaster));
			boolean AddToasterDisplayed = verify_element_isdisplayed(Toaster);
			if (AddToasterDisplayed) {
				reportStep("The" +   UpdateButton  + " Remains enabled as expected when the Mandatory fields are filled", "Pass");
			} else {
				reportStep("The" +   UpdateButton  + " is not  enabled as expected when the Mandatory fields are filled", "Fail");
			}
			
			Thread.sleep(3000);
			String ActualData = getElementText(getLocators("Edit_Lane", "First_LaneText"));
			System.out.println("ActualData :" + ActualData);
			if (ExpectedData.equals(ActualData)) {
				reportStep("The edited name is reflected in the application successfully", "Pass");
			} else {
				reportStep("The edited name is not reflected in the application as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Edit Functionality :" + e, "Fail");
		}  
	}
	/**
	 * This method is used to verify all combinations in the fields.
	 *
	 * @param FieldName The name of the field to verify combinations for.
	 * @throws Exception if an error occurs while verifying functionalities in fields.
	 */
	public void VerifyFunctionalitiesInFields(String FieldName, int Length) throws Exception {
		try {
			verifyAllCombinations("Edit_Lane", FieldName, Length);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Functionalities : " +  FieldName, "Pass");
		}
	}
	/**
	 * This method verifies the Cancel button functionality in the Edit Lane screen.
	 * 
	 * @param cancelButtonLocator Locator for the Cancel Button.
	 * @param editButtonLocator Locator for the Edit Button.
	 * @throws Exception if an error occurs while verifying the Cancel button functionality.
	 */
	public void VerifyCancelButton() throws Exception {
		try {
			waitUntilElementIsDisplayed(10, getLocators("Edit_Lane", "CancelButton"));
			click_element("CancelButton");
			waitUntilElementIsDisplayed(20, getLocators("Edit_Lane", "EditButton"));
			boolean LaneScreenDisplayed = verify_element_isdisplayed("EditButton");
			if (LaneScreenDisplayed) {
				reportStep("The user is able to navigated to the Lane screen successfully by clicking Cancel button", "Pass");
			} else {
				reportStep("The user is not able to navigated to the Lane screen as expected by clicking Cancel button", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Cancel button :" + e, "Fail");
		}
	}
	/**
	 * Verify the data is already entered in the input field.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the data is already entered in the input field.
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
	            reportStep("The "+Text+" data is entered by default in the "+Key+" field.", "Pass");
	        } else {
	            // Log the result if the data is not entered by default
	            reportStep("The data is not entered by default in the "+Key+" field.", "Fail");
	        }
	        return flag;
	    } catch (Exception e) {
	        // Log the exception if an error occurs while verifying the data entered
	        reportStep("An exception occurred while verifying the VerifyDataEntered method due to the exception: " + e.getMessage(), "Fail");
	        throw e;
	    }
	}
	/**
	 * This method verifies the Back Icon navigation functionality.
	 * 
	 * @param backIconLocator Locator for the Back Icon.
	 * @param laneTitleLocator Locator for the Lane Title.
	 * @throws Exception if an error occurs while verifying the Back Icon navigation.
	 */
	public void VerifyBackIconNavigation(String BackIcon, String LaneTitle) throws Exception {
		try {
			waitUntilElementIsClickable(10, getLocators("Edit_Lane", BackIcon));
			click_element(BackIcon);
			waitUntilElementIsDisplayed(10, getLocators("Edit_Lane", LaneTitle));
			boolean LaneTitleDisplayed = verify_element_isdisplayed(LaneTitle);
			if (LaneTitleDisplayed) {
				reportStep("The User is able to navigate to the  " + LaneTitle + " clicking the " + BackIcon + "Successfully", "Pass");
			} else {
				reportStep("The User is not able to navigate to the  " + LaneTitle + " clicking the " + BackIcon + "as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Back Icon navigation :" + e, "Fail");
		}
	}
	
}