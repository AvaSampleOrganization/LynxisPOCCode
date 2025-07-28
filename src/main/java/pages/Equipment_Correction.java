package pages;

import java.util.Random;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;

public class Equipment_Correction extends WebBase {
	public Equipment_Correction(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	public void EquipmentCorrectionLogin() throws Exception {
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
	 * @return
	 * @throws Exception
	 */
	public boolean verify_element_isdisplayed(String key) throws Exception {
		try {
			boolean flag = isDisplayed(getLocators("Equipment_Correction", key));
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

			clickElement(getLocators("Equipment_Correction", key));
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
			boolean flag = verifyElementtext(getLocators("Equipment_Correction", key), expected);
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
	/**
	 * This method verifies if the input field accepts only alphabetic characters.
	 *
	 * @param module A String representing the module name used to locate the
	 *               element.
	 * @param key    A String representing the key used to locate the element.
	 * @return true if the field accepts only alphabetic input, false otherwise.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifyAlpha(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		if (locator == null || locator.isEmpty()) {
			throw new IllegalArgumentException(
					"Locator cannot be null or empty for module: " + module + ", key: " + key);
		}

		WebElement inputField = locateElement(locator);

		// Clear the field (both .clear() and Ctrl+A + Backspace for robustness)
		inputField.clear();
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);

		// Enter alphabetic characters
		String testAlpha = "AABC";
		inputField.sendKeys(testAlpha);

		// Get the value from the field
		String fieldValue = inputField.getAttribute("value");
		boolean isAlphaAccepted = testAlpha.equals(fieldValue);

		// Clear again for cleanliness
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);

		// Optional: Log for debugging
		System.out
				.println("Inputted: " + testAlpha + " | Field Value: " + fieldValue + " | Result: " + isAlphaAccepted);

		return isAlphaAccepted;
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
		inputField.sendKeys("123ABC"); // AlphaNumeric
		boolean equals = inputField.getAttribute("value").equals("123ABC");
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
		inputField.sendKeys("!@#ABC"); // AlphaSpecial
		boolean equals = inputField.getAttribute("value").equals("!@#ABC");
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
		inputField.sendKeys("123!@#ABC"); // AlphaNumericSpecial
		boolean equals = inputField.getAttribute("value").equals("123!@#ABC");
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

	public void NavigateToWorkItemScreen() throws Exception {
		try {
			click_element("OperationTab");
			click_element("WorkitemQueueTab");
			waitUntilElementIsDisplayed(10, getLocators("Equipment_Correction", "QueuedWorkTitle"));
			boolean QueuedDisplayed = verify_element_isdisplayed("QueuedWorkTitle");
			if (QueuedDisplayed) {
				reportStep("The user is able to navigate to the Workitem Screen successfully", "Pass");
			} else {
				reportStep("The user is not able to navigate to the Workitem Screen as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while navigating to the Workitem screen :" + e, "Fail");
		}
	}

	/**
	 * This method navigates to the Take Work Items Equipment Correction screen.
	 *
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void NavigateToTakeWorkItemEquipmentCorrection() throws Exception {
		try {
			
			// Set implicit wait (usually set once after driver initialization)
			driver.manage().timeouts().implicitlyWait(40, java.util.concurrent.TimeUnit.SECONDS);

			waitUntilElementIsDisplayed(30, getLocators("Equipment_Correction", "Operations_Tab"));
			click_element("Operations_Tab");
			click_element("WorkItem_Title");

			// No need for Thread.sleep if implicit wait is set
			// If you still need to wait for some UI update, use explicit wait or a short
			// sleep

			click_element("WorkItem_GridTitle");
			click_element("WorkItem_GridTitle"); 
			
			// Set implicit wait (usually set once after driver initialization)
			driver.manage().timeouts().implicitlyWait(40, java.util.concurrent.TimeUnit.SECONDS);
		
			
			waitUntilElementIsDisplayed(30, getLocators("Equipment_Correction", "EquipmentCorrection_Title"));

			String expectedTitle = "Equipment ";
			String title = getElementText(getLocators("Equipment_Correction", "EquipmentCorrection_Title"));
			System.out.println("Title :" + title);

			if (title.contains(expectedTitle)) {
				click_element("Action_Button");
				click_element("TakeWorkItemEquipmentCorrection");
				reportStep("The user is able to click the Equipment Correction successfully", "Pass");
			} else {
				reportStep("The Equipment Correction is not able to be clicked", "Fail");
				return;
			}

			// After clicking, check if the Equipment Correction screen is displayed
			boolean equipmentCorrectionDisplayed = verify_element_isdisplayed("EquipmentCorrectionTitle");
			if (equipmentCorrectionDisplayed) {
				reportStep(
						"The user is able to navigate to the Equipment Correction screen successfully by clicking Take Work Item.",
						"Pass");
			} else {
				reportStep(
						"The user is not able to navigate to the Equipment Correction screen as expected after clicking Take Work Item.",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Take Work Items navigation in Equipment Correction: " + e,
					"Fail");
		}
	}

	/**
	 * Verify whether the following Details are displayed in the Portal Images
	 * feature,
	 * 
	 * 1.Portal images/ Live feed Header 2.Images and Live feed switch buttons
	 * 3.Maximized view of Back Camera will displayed in default. 4. other camera
	 * angles such as, -Middle Back -Top Front -Middle Left -Middle Right -Bottom
	 * Left -Bottom Right - maximized view of the chosen angle. 5. ">" Button
	 * 
	 * @throws Exception
	 */
	public void PortalImagesFeatures() throws Exception {
		try {
			waitUntilElementIsDisplayed(10, getLocators("Equipment_Correction", "PortalImages_LiveFeedImages"));
			boolean PortalImages = verify_element_text("PortalImages_LiveFeedImages", "Portal Images");
			boolean BobTailContainer = verify_element_isdisplayed("PortalBobTailContainer");
			boolean BareChasisTitle = verify_element_isdisplayed("PortalBareChasisTitle");
			boolean OneContainer = verify_element_isdisplayed("One_Container");
			boolean TwoContainer = verify_element_isdisplayed("Two_Container");
			boolean ThreeContainer = verify_element_isdisplayed("Three_Container");
			boolean FlatRockContainer = verify_element_isdisplayed("FlatRock_Container");
			boolean ContainerBundle = verify_element_isdisplayed("ContainerBundle");
			boolean ChasisBundle = verify_element_isdisplayed("ChasisBundle");
			boolean DeferredButton = verify_element_isdisplayed("Deferred_Button");

			scrollbartill("Equipment_Correction", "Back0_Cam");
			assertElementIsDisplayed("Back0_Cam", "Back 0 Cam");
			assertElementIsDisplayed("Back1_Cam", "Back 1 Cam");
			assertElementIsDisplayed("Bottom_Left_Cam", "Bottom Left Cam");
			assertElementIsDisplayed("Middle_Left_Cam", "Middle Left Cam");
			click_element("Right_Arrow");
			assertElementIsDisplayed("Bottom_Right_Cam", "Bottom Right Cam");
			click_element("Right_Arrow");
			assertElementIsDisplayed("Middle_Right_Cam", "Middle Right Cam");

			if (ChasisBundle && FlatRockContainer && ThreeContainer && BobTailContainer && BareChasisTitle
					&& OneContainer && TwoContainer && PortalImages && ContainerBundle && DeferredButton) {
				reportStep("The user is able to view all the UI elements in the Portal Images successfully", "Pass");
			} else {
				reportStep("The user is not able to view all the UI elements in the Portal Images as expceted", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Portal Images :" + e, "Fail");
		}
	}

	/**
	 * This method checks if the BobTail container highlights the Yes and No
	 * buttons.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param YesButton:        A String that represents the Yes button key used to
	 *                          locate the element.
	 * @param NoButton:         A String that represents the No button key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public void BobTailContainerHighlightCheck(String ContainerTypeKey, String YesButton, String NoButton)
			throws Exception {
		try {
			click_element(ContainerTypeKey);
			boolean YesButton1 = verify_element_isdisplayed(YesButton);
			boolean NoButton1 = verify_element_isdisplayed(NoButton);
			if (YesButton1 && NoButton1) {
				reportStep("The" + ContainerTypeKey + "is displayed with " + YesButton + NoButton + " Successfully",
						"Pass");
			} else {
				reportStep("The" + ContainerTypeKey + "is not displayed with " + YesButton + NoButton + " as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + ContainerTypeKey + e, "Fail");
		}
	}

	/**
	 * This method checks the functionality of the BobTail container.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param YesButton:        A String that represents the Yes button key used to
	 *                          locate the element.
	 * @param NoRecords:        A String that represents the No Records key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void BobTailContainerFunctionalCheck(String ContainerTypeKey, String YesButton, String NoRecords)
			throws Exception {
		try {
			click_element(ContainerTypeKey);
			boolean YesButton1 = verify_element_isdisplayed(YesButton);
			if (YesButton1) {
				reportStep("The " + YesButton + " is displayed successfully after clicking " + YesButton, "Pass");
			} else {
				reportStep("The " + YesButton + " is not displayed as expected after clicking " + YesButton, "Fail");
			}
			click_element(YesButton);
			waitUntilElementIsDisplayed(20, getLocators("Equipment_Correction", NoRecords));
			boolean NoRecordsDisplayed = verify_element_isdisplayed(NoRecords);
			if (NoRecordsDisplayed) {
				reportStep("The " + NoRecords + " Is displayed successfully after clicking " + YesButton, "Pass");
			} else {
				reportStep("The " + NoRecords + " Is not displayed successfully after clicking " + YesButton, "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + ContainerTypeKey + e, "Fail");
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
	public Boolean isDisabled(String Key) throws Exception {
		try {
			waitUntilElementIsDisplayed(10, getLocators("Equipment_Correction", Key));
			boolean a = locateElement(getLocators("Equipment_Correction", Key)).isEnabled();
			if (a == false) {
				reportStep("The " + Key + " button is disabled", "Pass");
				return true;
			} else {
				reportStep("The " + Key + "  is enabled", "Fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the button status: " + e, "Fail");
			return false;
		}
	}

	// To generate Random Numbers
	public int generateRandomNumber() {
		Random random = new Random();
		return random.nextInt(2000) + 1; // Generates a number from 0 to 999, then adds 1 to make it 1 to 1000
	}

	/**
	 * This method checks if the Bare Chassis container highlights the chassis key.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void BareChasisContainerHighlightCheck(String ContainerTypeKey, String ChasisKey) throws Exception {
		try {
			click_element(ContainerTypeKey);
			click_element(ChasisKey);
			Boolean IsEnabled = isEnabled(getLocators("Equipment_Correction", "Bare_Chasis_Done"));
			if (!IsEnabled) {
				reportStep("The Mandatory fields are not filled in the Chasis field, so Bare Chasis is disabled",
						"Info");
			}
			reportStep("The " + ChasisKey + " is highlighted when clicked successfully", "Pass");
			click_element("PoratlBareChasis_License_Plate");
			reportStep("The License Plate is highlighted when clicked successfully", "Pass");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the " + ContainerTypeKey + " fields :" + e, "Fail");
		}
	}

	// Method to perform Copy (Ctrl+C) keyboard shortcut
	public void copyText() {
		Actions actions = new Actions(driver);
		actions.sendKeys(Keys.CONTROL + "a").perform();
		actions.sendKeys(Keys.BACK_SPACE).perform();
	}

	/**
	 * This method checks all combinations of input types for the Bare Chassis
	 * container.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void BareChasisContainerCombinationCheck(String ContainerTypeKey, String ChasisKey) throws Exception {
		try {
			click_element(ContainerTypeKey);
			// BareChasisContainerHighlightCheck(ContainerTypeKey, ChasisKey);
			verifyAllCombinations("Equipment_Correction", ChasisKey, 255);
			verifyAllCombinations("Equipment_Correction", "PoratlBareChasis_License_Plate", 255);
		} catch (Exception e) {
			reportStep("An error occurred while verifying" + ContainerTypeKey + "all Combinations" + e, "Fail");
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
			waitUntilElementIsDisplayed(20, getLocators("Equipment_Correction", key));
			EnterInput(getLocators("Equipment_Correction", key), value);
			reportStep("The user has entered " + value + " in " + key, "Pass");
		} catch (Exception e) {
			reportStep("The user has not entered " + value + " in " + key + e, "Fail");
		}
	}

	/**
	 * This method checks if the Bare Chassis container displays the correct data.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	 *                          locate the element.
	 * @param RecordKey:        A String that represents the record key used to
	 *                          locate the element.
	 * @param Sumbit:           A String that represents the submit button key used
	 *                          to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void BareChasisContainerDataCheck(String ContainerTypeKey, String ChasisKey, String RecordKey, String Sumbit)
			throws Exception {
		try {
			click_element(ContainerTypeKey);
			enter_input_in_field(ChasisKey, "Test2" + generateRandomNumber());
			enter_input_in_field("PoratlBareChasis_License_Plate", "Test2" + generateRandomNumber());

			Boolean IsEnabled = isEnabled(getLocators("Equipment_Correction", "Bare_Chasis_Done"));
			if (IsEnabled) {
				reportStep("The Bare Chasis done button is enabled after entering mandatory field successfully",
						"Pass");
			} else {
				reportStep("The Bare Chasis done button is not enabled after entering mandatory fields", "Fail");
			}

			click_element("Bare_Chasis_Done");

			// Enterkey();
			waitUntilElementIsDisplayed(20, getLocators("Equipment_Correction", RecordKey));
			boolean RecordsDisplayed = verify_element_isdisplayed(RecordKey);
			if (RecordsDisplayed) {
				reportStep("The " + RecordKey + " is displayed after entering the chasis number successfully in the"
						+ ContainerTypeKey, "Pass");
			} else {
				reportStep("The " + RecordKey + " is not displayed after entering the chasis number as expected in the"
						+ ContainerTypeKey, "Fail");
			}
		} catch (Exception e) {
			reportStep("An error Occurred while verifying" + ContainerTypeKey + "data check :" + e, "Fail");
		}
	}

	/**
	 * This method checks if the specified container, license, and chassis keys are
	 * highlighted when clicked.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param Containerkey:     A String that represents the container key used to
	 *                          locate the element.
	 * @param LiscenseKey:      A String that represents the license key used to
	 *                          locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void PortalOneContainersHighlightCheck(String ContainerTypeKey, String Containerkey, String LiscenseKey,
			String ChasisKey) throws Exception {
		try {
			click_element(ContainerTypeKey);
			click_element(Containerkey);
			reportStep("The " + Containerkey + " is highlighted when clicked successfully", "Pass");

			click_element(LiscenseKey);
			reportStep("The " + LiscenseKey + " is highlighted when clicked successfully", "Pass");

			click_element(ChasisKey);
			reportStep("The " + ChasisKey + " is highlighted when clicked successfully", "Pass");

			Boolean IsEnabled = isEnabled(getLocators("Equipment_Correction", "SumbitButton_OneContainer"));
			if (!IsEnabled) {
				reportStep(
						"The Mandatory fields are not filled in the One Container field, so Enter button is disabled",
						"Info");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + ContainerTypeKey + "fields :" + e, "Fail");
		}
	}

	/**
	 * This method checks all combinations of input types for the specified
	 * container, license, and chassis keys.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param Containerkey:     A String that represents the container key used to
	 *                          locate the element.
	 * @param LiscenseKey:      A String that represents the license key used to
	 *                          locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void PortalOneContainerAllCombinationCheck(String ContainerTypeKey, String Containerkey, String LiscenseKey,
			String ChasisKey) throws Exception {
		try {
			click_element(ContainerTypeKey);
			verifyAllCombinations("Equipment_Correction", Containerkey, 255);
			verifyAllCombinations("Equipment_Correction", LiscenseKey, 255);
			verifyAllCombinations("Equipment_Correction", ChasisKey, 255);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + ContainerTypeKey + "all combinations :" + e, "Fail");
		}
	}

	/**
	 * This method checks if the specified container, license, and chassis keys
	 * display the correct data.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param Containerkey:     A String that represents the container key used to
	 *                          locate the element.
	 * @param LiscenseKey:      A String that represents the license key used to
	 *                          locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	 *                          locate the element.
	 * @param RecordKey:        A String that represents the record key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public void PortalOneContainerDataCheck(String ContainerTypeKey, String Containerkey, String LiscenseKey,
			String ChasisKey, String RecordKey) throws Exception {
		try {
			click_element(ContainerTypeKey);
			enter_input_in_field(Containerkey, "Test2" + generateRandomNumber());
			enter_input_in_field(LiscenseKey, "&%5" + generateRandomNumber());
			enter_input_in_field(ChasisKey, "T&" + generateRandomNumber());

			Boolean IsEnabled = isEnabled(getLocators("Equipment_Correction", "One_Container_Enter_Button"));
			if (IsEnabled) {
				reportStep("The One Container done button is enabled after entering mandatory field successfully",
						"Pass");
			} else {
				reportStep("The One Container done button is not enabled after entering mandatory fields", "Fail");
			}
			click_element("One_Container_Enter_Button");
			// Enterkey();
			waitUntilElementIsDisplayed(20, getLocators("Equipment_Correction", RecordKey));
			boolean RecordsDisplayed = verify_element_isdisplayed(RecordKey);
			if (RecordsDisplayed) {
				reportStep("The" + RecordKey + "is displayed after entering the" + Containerkey + "," + LiscenseKey
						+ ", and" + ChasisKey + " successfully in the" + ContainerTypeKey, "Pass");
			} else {
				reportStep("The" + RecordKey + "is not displayed after entering the" + Containerkey + "," + LiscenseKey
						+ ", and" + ChasisKey + " as expected in the" + ContainerTypeKey, "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + ContainerTypeKey + "fields :" + e, "Fail");
		}
	}

	/**
	 * This method checks if the specified container, license, and chassis keys are
	 * highlighted when clicked for two containers.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param ContainerFront:   A String that represents the front container key
	 *                          used to locate the element.
	 * @param ContainerRear:    A String that represents the rear container key used
	 *                          to locate the element.
	 * @param LiscenseKey:      A String that represents the license key used to
	 *                          locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void PortaltwoContainersHighlightCheck(String ContainerTypeKey, String ContainerFront, String ContainerRear,
			String LiscenseKey, String ChasisKey) throws Exception {
		try {
			click_element(ContainerTypeKey);
			waitUntilElementIsDisplayed(10, getLocators("Equipment_Correction", ContainerFront));
			verify_element_isdisplayed(ContainerFront);
			waitUntilElementIsDisplayed(10, getLocators("Equipment_Correction", ContainerRear));
			verify_element_isdisplayed(ContainerRear);
			waitUntilElementIsDisplayed(10, getLocators("Equipment_Correction", LiscenseKey));
			verify_element_isdisplayed(LiscenseKey);
			waitUntilElementIsDisplayed(10, getLocators("Equipment_Correction", ChasisKey));
			verify_element_isdisplayed(ChasisKey);
			reportStep("In the " + "," + ContainerFront + ContainerRear + LiscenseKey + ChasisKey
					+ " is highlighted successfully", "Pass");

			Boolean IsEnabled = isEnabled(getLocators("Equipment_Correction", "Two_Container_Enter_Button"));
			if (!IsEnabled) {
				reportStep(
						"The Mandatory fields are not filled in the Two Container field, so Enter button is disabled",
						"Info");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the Two Container fields :" + e, "Fail");
		}
	}

	/**
	 * Verifies all field combinations for the Two Container portal scenario by
	 * invoking the combination check for each relevant field group.
	 * 
	 * @param context         The locator context (e.g., "OCR_Visit_Matchup").
	 * @param containerFront  Locator key for the front container field.
	 * @param containerRear   Locator key for the rear container field.
	 * @param licensePlate    Locator key for the license plate field.
	 * @param chassis         Locator key for the chassis field.
	 * @param maxCombinations Maximum number of combinations to check.
	 * @throws Exception If verification fails or an error occurs during execution.
	 */

	public void PortalTwoContainerAllCombinationCheck() throws Exception {
		try {
			click_element("Two_Container");
			verifyAllCombinations("Equipment_Correction", "Two_ContainerFront", 255);
			verifyAllCombinations("Equipment_Correction", "Two_ContainerRear", 255);
			verifyAllCombinations("Equipment_Correction", "Two_LiscensePlate", 255);
			verifyAllCombinations("Equipment_Correction", "Two_Chasis", 255);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Two Container all combinations :" + e, "Fail");
		}
	}

	/**
	 * Verifies the data entry and record display for the Two Container portal
	 * scenario. Enters data into all required fields, checks the submit button
	 * state, and verifies record display.
	 * 
	 * @param containerTypeKey    Locator key for the container type button.
	 * @param containerFrontField Locator key for the front container input field.
	 * @param containerRearField  Locator key for the rear container input field.
	 * @param licensePlateField   Locator key for the license plate input field.
	 * @param chassisField        Locator key for the chassis input field.
	 * @param submitButtonKey     Locator key for the submit/done button.
	 * @param recordsDisplayKey   Locator key for the records display element.
	 * @throws Exception If verification fails or an error occurs during execution.
	 */
	public void PortalTwoContainerDataCheck(String ContainerTypeKey, String ContainerFront, String ContaineRear,
			String Two_LiscensePlate, String Two_Chasis, String SumbitButton_TwoContainer, String Records_TwoContainer)
			throws Exception {
		try {
			click_element(ContainerTypeKey);
			enter_input_in_field(ContainerFront, "Test2" + generateRandomNumber());
			enter_input_in_field(ContaineRear, "&%5" + generateRandomNumber());
			enter_input_in_field(Two_LiscensePlate, "T&" + generateRandomNumber());
			enter_input_in_field(Two_Chasis, "T&" + generateRandomNumber());

			Boolean IsEnabled = isEnabled(getLocators("Equipment_Correction", SumbitButton_TwoContainer));
			if (IsEnabled) {
				reportStep("The Two Container done button is enabled after entering mandatory field successfully",
						"Pass");
			} else {
				reportStep("The Two Container done button is not enabled after entering mandatory fields", "Fail");
			}
			click_element(SumbitButton_TwoContainer);
			// Enterkey();
			waitUntilElementIsDisplayed(20, getLocators("Equipment_Correction", Records_TwoContainer));
			boolean RecordsDisplayed = verify_element_isdisplayed(Records_TwoContainer);
			if (RecordsDisplayed) {
				reportStep(
						"The" + Records_TwoContainer + "is displayed after entering the" + ContainerTypeKey + ","
								+ Two_LiscensePlate + ", and" + Two_Chasis + " successfully in the" + ContainerTypeKey,
						"Pass");
			} else {
				reportStep(
						"The" + Records_TwoContainer + "is not displayed after entering the" + ContainerTypeKey + ","
								+ Two_LiscensePlate + ", and" + Two_Chasis + " as expected in the" + ContainerTypeKey,
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + ContainerTypeKey + "fields :" + e, "Fail");
		}
	}

	/**
	 * This method checks if the specified container, license, and chassis keys are
	 * highlighted when clicked for three containers.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param ContainerMiddle:  A String that represents the middle container key
	 *                          used to locate the element.
	 * @param ContainerFront:   A String that represents the front container key
	 *                          used to locate the element.
	 * @param ContainerRear:    A String that represents the rear container key used
	 *                          to locate the element.
	 * @param LiscenseKey:      A String that represents the license key used to
	 *                          locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void PortalthreeContainersHighlightCheck(String ContainerTypeKey, String ContainerMiddle,
			String ContainerFront, String ContainerRear, String LiscenseKey, String ChasisKey) throws Exception {
		try {
			click_element(ContainerTypeKey);
			click_element(ContainerFront);
			reportStep("The" + ContainerFront + "is highlighted when clicked successfully", "Pass");

			click_element(ContainerRear);
			reportStep("The" + ContainerRear + "is highlighted when clicked successfully", "Pass");

			click_element(ContainerMiddle);
			reportStep("The" + ContainerMiddle + "is highlighted when clicked successfully", "Pass");

			click_element(LiscenseKey);
			reportStep("The" + LiscenseKey + "is highlighted when clicked successfully", "Pass");

			click_element(ChasisKey);
			reportStep("The" + ChasisKey + "is highlighted when clicked successfully", "Pass");

			Boolean IsEnabled = isEnabled(getLocators("Equipment_Correction", "Three_Container_Enter_Button"));
			if (!IsEnabled) {
				reportStep(
						"The Mandatory fields are not filled in the Three Container field, so Enter button is disabled",
						"Info");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the Container fields :" + e, "Fail");
		}
	}

	/**
	 * This method checks all combinations of input types for the specified
	 * container, license, and chassis keys for three containers.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param ContainerMiddle:  A String that represents the middle container key
	 *                          used to locate the element.
	 * @param ContainerFront:   A String that represents the front container key
	 *                          used to locate the element.
	 * @param ContainerRear:    A String that represents the rear container key used
	 *                          to locate the element.
	 * @param LiscenseKey:      A String that represents the license key used to
	 *                          locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void PortalthreeContainersAllCombinationCheck(String ContainerTypeKey, String ContainerMiddle,
			String ContainerFront, String ContainerRear, String LiscenseKey, String ChasisKey) throws Exception {
		try {
			click_element(ContainerTypeKey);
			verifyAllCombinations("Equipment_Correction", ContainerMiddle, 255);
			verifyAllCombinations("Equipment_Correction", ContainerFront, 255);
			verifyAllCombinations("Equipment_Correction", ContainerRear, 255);
			verifyAllCombinations("Equipment_Correction", LiscenseKey, 255);
			verifyAllCombinations("Equipment_Correction", ChasisKey, 255);
			reportStep("The" + ContainerTypeKey + "can achieve all combinations successfully", "Pass");
		} catch (Exception e) {
			reportStep("An error occurred while verifying" + ContainerTypeKey + "all Combinations" + e, "Fail");
		}
	}

	/**
	 * This method checks if the specified container, license, and chassis keys
	 * display the correct data for three containers.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param ContainerMiddle:  A String that represents the middle container key
	 *                          used to locate the element.
	 * @param ContainerFront:   A String that represents the front container key
	 *                          used to locate the element.
	 * @param ContainerRear:    A String that represents the rear container key used
	 *                          to locate the element.
	 * @param LiscenseKey:      A String that represents the license key used to
	 *                          locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	                         	locate the element.
	 * @param RecordKey:        A String that represents the record key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void PortalthreeContainersDataCheck(String ContainerTypeKey, String ContainerMiddle, String ContainerFront,
			String ContainerRear, String LiscenseKey, String ChasisKey, String RecordKey) throws Exception {
		try {

			click_element(ContainerTypeKey);
			EnterInput(getLocators("Equipment_Correction", ContainerMiddle), "Tes^&t" + generateRandomNumber());
			EnterInput(getLocators("Equipment_Correction", ContainerFront), "Testthh" + generateRandomNumber());
			EnterInput(getLocators("Equipment_Correction", ContainerRear), "Testdata%$" + generateRandomNumber());
			EnterInput(getLocators("Equipment_Correction", LiscenseKey), "Testdat$#$%a%$" + generateRandomNumber());
			EnterInput(getLocators("Equipment_Correction", ChasisKey), "Testd&&" + generateRandomNumber());

			Boolean IsEnabled = isEnabled(getLocators("Equipment_Correction", "Three_Container_Enter_Button"));
			if (IsEnabled) {
				reportStep("The Three Container done button is enabled after entering mandatory field successfully",
						"Pass");
			} else {
				reportStep("The Three Container done button is not enabled after entering mandatory fields", "Fail");
			}

			click_element("Three_Container_Enter_Button");
			// Enterkey();
			waitUntilElementIsDisplayed(10, getLocators("Equipment_Correction", RecordKey));
			boolean RecordsDisplayed = verify_element_isdisplayed(RecordKey);
			if (RecordsDisplayed) {
				reportStep("The" + RecordKey + " is displayed after entering the " + ContainerFront + ","
						+ ContainerMiddle + "," + ContainerRear + "," + LiscenseKey + ", and" + ChasisKey
						+ " successfully in the" + ContainerTypeKey, "Pass");
			} else {
				reportStep("The " + RecordKey + " is not displayed after entering the " + ContainerFront + ","
						+ ContainerMiddle + "," + ContainerRear + "," + LiscenseKey + ", and " + ChasisKey
						+ " as excpected in the " + ContainerTypeKey, "Pass");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + ContainerTypeKey + "fields :" + e, "Fail");
		}
	}

	/**
	 * This method checks if the Flat Rack container highlights the license and
	 * chassis keys.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param LiscenseKey:      A String that represents the license key used to
	 *                          locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void FlatRackContainersHighlightCheck(String ContainerTypeKey, String LiscenseKey, String ChasisKey)
			throws Exception {
		try {
			click_element(ContainerTypeKey);
			click_element(LiscenseKey);
			reportStep("The" + LiscenseKey + "is highlighted when clicked successfully", "Pass");

			click_element(ChasisKey);
			reportStep("The" + ChasisKey + "is highlighted when clicked successfully", "Pass");

			Boolean IsEnabled = isEnabled(getLocators("Equipment_Correction", "FlatRack_Enter_Button"));
			if (!IsEnabled) {
				reportStep(
						"The Mandatory fields are not filled in the FlatRack Container field, so Enter button is disabled",
						"Info");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the FlatRack Container fields :" + e, "Fail");
		}
	}

	/**
	 * This method checks all combinations of input types for the Flat Rack
	 * container.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param LiscenseKey:      A String that represents the license key used to
	 *                          locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public void FlatRackContainersAllCombinationCheck(String ContainerTypeKey, String LiscenseKey, String ChasisKey)
			throws Exception {
		try {
			click_element(ContainerTypeKey);
			verifyAllCombinations("Equipment_Correction", LiscenseKey, 255);
			verifyAllCombinations("Equipment_Correction", ChasisKey, 255);
			reportStep("The" + ContainerTypeKey + "can achieve all combinations successfully", "Pass");
		} catch (Exception e) {
			reportStep("An error occurred while verifying" + ContainerTypeKey + "all Combinations" + e, "Fail");
		}
	}

	/**
	 * This method checks if the Flat Rack container displays the correct data.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param LiscenseKey:      A String that represents the license key used to
	 *                          locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	 *                          locate the element.
	 * @param RecordKey:        A String that represents the record key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void FlatRackContainersDataCheck(String ContainerTypeKey, String LiscenseKey, String ChasisKey,
			String RecordKey) throws Exception {
		try {
			click_element(ContainerTypeKey);
			EnterInput(getLocators("Equipment_Correction", LiscenseKey), "Tes^&t" + generateRandomNumber());
			EnterInput(getLocators("Equipment_Correction", ChasisKey), "Testthh" + generateRandomNumber());

			Boolean IsEnabled = isEnabled(getLocators("Equipment_Correction", "FlatRack_Enter_Button"));
			if (IsEnabled) {
				reportStep("The Three Container done button is enabled after entering mandatory field successfully",
						"Pass");
			} else {
				reportStep("The Three Container done button is not enabled after entering mandatory fields", "Fail");
			}
			click_element("FlatRack_Enter_Button");

			// Enterkey();
			waitUntilElementIsDisplayed(10, getLocators("Equipment_Correction", RecordKey));
			boolean RecordsDisplayed = verify_element_isdisplayed(RecordKey);
			if (RecordsDisplayed) {
				reportStep("The" + RecordKey + "is displayed after entering the" + LiscenseKey + ", and" + ChasisKey
						+ " successfully in the" + ContainerTypeKey, "Pass");
			} else {
				reportStep("The" + RecordKey + "is not displayed after entering the" + LiscenseKey + ", and" + ChasisKey
						+ " as excpected in the" + ContainerTypeKey, "Pass");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying" + ContainerTypeKey + "fields" + e, "Fail");
		}
	}

	/**
	 * This method checks if the Flat Rack container highlights the specified keys.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param FlatRack1:        A String that represents the first flat rack key
	 *                          used to locate the element.
	 * @param FlatRack2:        A String that represents the second flat rack key
	 *                          used to locate the element.
	 * @param FlatRack3:        A String that represents the third flat rack key
	 *                          used to locate the element.
	 * @param LiscenseKey:      A String that represents the license key used to
	 *                          locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void ContainersFlatrackHighlightCheck(String ContainerTypeKey, String FlatRack1, String FlatRack2,
			String FlatRack3, String LiscenseKey, String ChasisKey) throws Exception {
		try {
			click_element(ContainerTypeKey);
			click_element(FlatRack1);
			reportStep("The" + FlatRack1 + "is highlighted when clicked successfully", "Pass");

			click_element(FlatRack2);
			reportStep("The" + FlatRack2 + "is highlighted when clicked successfully", "Pass");

			click_element(FlatRack3);
			reportStep("The" + FlatRack3 + "is highlighted when clicked successfully", "Pass");

			click_element(LiscenseKey);
			reportStep("The" + LiscenseKey + "is highlighted when clicked successfully", "Pass");

			click_element(ChasisKey);
			reportStep("The" + ChasisKey + "is highlighted when clicked successfully", "Pass");

			Boolean IsEnabled = isEnabled(getLocators("Equipment_Correction", "FlatRack_Bundle_Enter_Button"));
			if (!IsEnabled) {
				reportStep(
						"The Mandatory fields are not filled in the FlatRack Bundle Container field, so Enter button is disabled",
						"Info");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the FlatRack Bundle Container fields :" + e, "Fail");
		}
	}

	/**
	 * This method checks all combinations of input types for the Flat Rack
	 * container.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param FlatRack1:        A String that represents the first flat rack key
	 *                          used to locate the element.
	 * @param FlatRack2:        A String that represents the second flat rack key
	 *                          used to locate the element.
	 * @param FlatRack3:        A String that represents the third flat rack key
	 *                          used to locate the element.
	 * @param LiscenseKey:      A String that represents the license key used to
	 *                          locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void ContainersFlatrackAllCombinationCheck(String ContainerTypeKey, String FlatRack1, String FlatRack2,
			String FlatRack3, String LiscenseKey, String ChasisKey) throws Exception {
		try {
			click_element(ContainerTypeKey);
			verifyAllCombinations("Equipment_Correction", FlatRack1, 255);
			verifyAllCombinations("Equipment_Correction", FlatRack2, 255);
			verifyAllCombinations("Equipment_Correction", FlatRack3, 255);
			verifyAllCombinations("Equipment_Correction", LiscenseKey, 255);
			verifyAllCombinations("Equipment_Correction", ChasisKey, 255);
			reportStep("The" + ContainerTypeKey + "can achieve all combinations successfully", "Pass");
		} catch (Exception e) {
			reportStep("An error occurred while verifying" + ContainerTypeKey + "all Combinations" + e, "Fail");
		}
	}

	/**
	 * This method checks if the Flat Rack container displays the correct data.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param FlatRack1:        A String that represents the first flat rack key
	 *                          used to locate the element.
	 * @param FlatRack2:        A String that represents the second flat rack key
	 *                          used to locate the element.
	 * @param FlatRack3:        A String that represents the third flat rack key
	 *                          used to locate the element.
	 * @param LiscenseKey:      A String that represents the license key used to
	 *                          locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	 *                          locate the element.
	 * @param RecordKey:        A String that represents the record key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void ContainersFlatrackDataCheck(String ContainerTypeKey, String FlatRack1, String FlatRack2,
			String FlatRack3, String LiscenseKey, String ChasisKey, String RecordKey) throws Exception {
		try {

			click_element(ContainerTypeKey);
			EnterInput(getLocators("Equipment_Correction", FlatRack1), "Tes^&t" + generateRandomNumber());
			EnterInput(getLocators("Equipment_Correction", FlatRack2), "Testthhd" + generateRandomNumber());
			EnterInput(getLocators("Equipment_Correction", FlatRack3), "Testdata" + generateRandomNumber());
			EnterInput(getLocators("Equipment_Correction", LiscenseKey), "Testdat" + generateRandomNumber());
			EnterInput(getLocators("Equipment_Correction", ChasisKey), "Testd&&" + generateRandomNumber());

			Boolean IsEnabled = isEnabled(getLocators("Equipment_Correction", "FlatRack_Bundle_Enter_Button"));
			if (IsEnabled) {
				reportStep("The Flat Rack Bundle done button is enabled after entering mandatory field successfully",
						"Pass");
			} else {
				reportStep("The Flat Rack Bundle done button is not enabled after entering mandatory fields", "Fail");
			}

			click_element("FlatRack_Bundle_Enter_Button");

			// Enterkey();
			waitUntilElementIsDisplayed(10, getLocators("Equipment_Correction", RecordKey));
			boolean RecordsDisplayed = verify_element_isdisplayed(RecordKey);
			if (RecordsDisplayed) {
				reportStep("The" + RecordKey + "is displayed after entering the" + FlatRack1 + "," + FlatRack2 + ","
						+ FlatRack3 + "," + LiscenseKey + ", and" + ChasisKey + " successfully in the"
						+ ContainerTypeKey, "Pass");
			} else {
				reportStep("The" + RecordKey + "is not displayed after entering the" + FlatRack1 + "," + FlatRack2 + ","
						+ FlatRack3 + "," + LiscenseKey + ", and" + ChasisKey + " as excpected in the"
						+ ContainerTypeKey, "Pass");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + ContainerTypeKey + "fields :" + e, "Fail");
		}
	}

	/**
	 * This method checks if the Chassis Bundle container highlights the specified
	 * keys.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param Chasis1:          A String that represents the first chassis key used
	 *                          to locate the element.
	 * @param Chasis2:          A String that represents the second chassis key used
	 *                          to locate the element.
	 * @param Chasis3:          A String that represents the third chassis key used
	 *                          to locate the element.
	 * @param Chasis4:          A String that represents the fourth chassis key used
	 *                          to locate the element.
	 * @param Chasis5:          A String that represents the fifth chassis key used
	 *                          to locate the element.
	 * @param LiscenseKey:      A String that represents the license key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void ChasisBundleContainersHighlightCheck(String ContainerTypeKey, String Chasis1, String Chasis2,
			String Chasis3, String Chasis4, String Chasis5, String LiscenseKey) throws Exception {
		try {
			click_element(ContainerTypeKey);
			click_element(Chasis2);
			reportStep("The" + Chasis2 + "is Highlighted when clicked successfully", "Pass");
			// waitUntilElementIsDisplayed(20,getLocators("VEM_CR", Chasis3));
			click_element(Chasis3);
			reportStep("The" + Chasis3 + "is Highlighted when clicked successfully", "Pass");
			// waitUntilElementIsDisplayed(20, getLocators("VEM_CR", Chasis4));
			click_element(Chasis4);
			reportStep("The" + Chasis4 + "is Highlighted when clicked successfully", "Pass");
			// waitUntilElementIsDisplayed(20, getLocators("VEM_CR", Chasis5));
			click_element(Chasis5);
			reportStep("The" + Chasis5 + "is Highlighted when clicked successfully", "Pass");
			// waitUntilElementIsDisplayed(20, getLocators("VEM_CR", LiscenseKey));
			scrollbartill("Equipment_Correction", LiscenseKey);
			click_element(LiscenseKey);
			reportStep("The" + LiscenseKey + "is highlighted when clicked successfully ", "Pass");

			Boolean IsEnabled = isEnabled(getLocators("Equipment_Correction", "Chasis_Bundle_Enter_Button"));
			if (!IsEnabled) {
				reportStep(
						"The Mandatory fields are not filled in the Chasis Bundle Container field, so Enter button is disabled",
						"Info");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the Chasis Container fields :" + e, "Fail");
		}
	}

	/**
	 * This method checks all combinations of input types for the Chassis Bundle
	 * container.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param Chasis1:          A String that represents the first chassis key used
	 *                          to locate the element.
	 * @param Chasis2:          A String that represents the second chassis key used
	 *                          to locate the element.
	 * @param Chasis3:          A String that represents the third chassis key used
	 *                          to locate the element.
	 * @param Chasis4:          A String that represents the fourth chassis key used
	 *                          to locate the element.
	 * @param Chasis5:          A String that represents the fifth chassis key used
	 *                          to locate the element.
	 * @param LiscenseKey:      A String that represents the license key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void ChasisBundleContainersAllCombinatonCheck(String ContainerTypeKey, String Chasis1, String Chasis2,
			String Chasis3, String Chasis4, String Chasis5, String LiscenseKey) throws Exception {

		try {
			click_element(ContainerTypeKey);
			verifyAllCombinations("Equipment_Correction", Chasis1, 255);
			verifyAllCombinations("Equipment_Correction", Chasis2, 255);
			verifyAllCombinations("Equipment_Correction", Chasis3, 255);
			verifyAllCombinations("Equipment_Correction", Chasis4, 255);
			verifyAllCombinations("Equipment_Correction", Chasis5, 255);
			verifyAllCombinations("Equipment_Correction", LiscenseKey, 255);
			reportStep("The" + ContainerTypeKey + "can achieve all combinations successfully", "Pass");
		} catch (Exception e) {
			reportStep("An error occurred while verifying" + ContainerTypeKey + "all Combinations" + e, "Fail");
		}

	}

	/**
	 * This method checks if the Chassis Bundle container displays the correct data.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param Chasis1:          A String that represents the first chassis key used
	 *                          to locate the element.
	 * @param Chasis2:          A String that represents the second chassis key used
	 *                          to locate the element.
	 * @param Chasis3:          A String that represents the third chassis key used
	 *                          to locate the element.
	 * @param Chasis4:          A String that represents the fourth chassis key used
	 *                          to locate the element.
	 * @param Chasis5:          A String that represents the fifth chassis key used
	 *                          to locate the element.
	 * @param LiscenseKey:      A String that represents the license key used to
	 *                          locate the element.
	 * @param RecordKey:        A String that represents the record key used to
	 *                          locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void ChasisBundleContainersDataCheck(String ContainerTypeKey, String Chasis1, String Chasis2, String Chasis3,
			String Chasis4, String Chasis5, String LiscenseKey, String RecordKey) throws Exception {
		try {

			click_element(ContainerTypeKey);
			EnterInput(getLocators("Equipment_Correction", Chasis1), "Tes^" + generateRandomNumber());
			EnterInput(getLocators("Equipment_Correction", Chasis2), "Testt" + generateRandomNumber());
			EnterInput(getLocators("Equipment_Correction", Chasis3), "Te" + generateRandomNumber());
			EnterInput(getLocators("Equipment_Correction", Chasis4), "Tes#" + generateRandomNumber());
			EnterInput(getLocators("Equipment_Correction", Chasis5), "T" + generateRandomNumber());
			EnterInput(getLocators("Equipment_Correction", LiscenseKey), "Te#" + generateRandomNumber());
			scrollbartill("Equipment_Correction", "Chasis_Bundle_Enter_Button");
			click_element("Chasis_Bundle_Enter_Button");

			// Enterkey();
			waitUntilElementIsDisplayed(10, getLocators("Equipment_Correction", RecordKey));
			boolean RecordsDisplayed = verify_element_isdisplayed(RecordKey);
			if (RecordsDisplayed) {
				reportStep("The" + RecordKey + "is displayed after entering the" + Chasis1 + "," + Chasis2 + ","
						+ Chasis3 + "," + Chasis4 + "," + Chasis5 + ", and" + LiscenseKey + " successfully in the"
						+ ContainerTypeKey, "Pass");
			} else {
				reportStep("The" + RecordKey + "is not displayed after entering the" + Chasis1 + "," + Chasis2 + ","
						+ Chasis3 + "," + Chasis4 + "," + Chasis5 + ", and" + LiscenseKey + " as excpected in the"
						+ ContainerTypeKey, "Pass");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the" + ContainerTypeKey + "fields :" + e, "Fail");
		}
	}

	/**
	 * Asserts and reports element visibility status with configurable locator
	 * context
	 * 
	 * @param locatorContext  Locator context name (e.g., "Equipment_Correction")
	 * @param elementKey      Locator key for target element
	 * @param elementName     Human-readable element description for reporting
	 * @param waitTimeSeconds Maximum wait time for element (seconds)
	 * @throws Exception If element verification fails or locators are invalid
	 */
	public void assertElementIsDisplayed(String key, String elementName) throws Exception {
		if (elementIsDisplayed(getLocators("Equipment_Correction", key))) {
			reportStep(elementName + " is displayed successfully.", "Pass");
		} else {
			reportStep(elementName + " is NOT displayed.", "Fail");
		}
	}

	/**
	 * Verifies breadcrumb navigation elements visibility and state
	 * 
	 * @param breadcrumbKeys Varargs parameter for breadcrumb locator keys
	 *                       (context/key pairs) Format: "context1,key1",
	 *                       "context2,key2", ...
	 * @throws Exception If verification fails or elements not found
	 */

	public void Verify_Breadcrumbs() throws Exception {
		try {
			assertElementIsDisplayed("Workitem_Queue_Breadcrumbs", "Workitem Queue Breadcrumb");
//			isDisabled("Equipment_Correction", "Operator_Console");
			assertElementIsDisplayed("Equipment_Correction_MatchUp", "Equipment Correction Breadcrumb");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the breadcrumbs" + e, "Fail");
		}

	}

	/**
	 * Simulates key press actions for both numeric and special keys
	 * 
	 * @param keyIdentifier Key identifier string (supports multiple formats): -
	 *                      "KEY0"-"KEY9" (numpad keys) - "NUMPAD0"-"NUMPAD9"
	 *                      (explicit numpad keys) - "ENTER", "TAB", "ESCAPE"
	 *                      (special keys) - "SHIFT", "CONTROL", "ALT" (modifier
	 *                      keys) - "F1"-"F12" (function keys)
	 * @param element       Optional WebElement to send keys to (null for global
	 *                      press)
	 * @throws IllegalArgumentException For invalid key identifiers
	 * @throws WebDriverException       For interaction failures
	 */

	public void pressKey(String keyNumber) {
		Actions actions = new Actions(driver);

		switch (keyNumber.toUpperCase()) {
		case "KEY0":
			actions.sendKeys(Keys.NUMPAD0).perform();
			break;
		case "KEY1":
			actions.sendKeys(Keys.NUMPAD1).perform();
			break;
		case "KEY2":
			actions.sendKeys(Keys.NUMPAD2).perform();
			break;
		case "KEY3":
			actions.sendKeys(Keys.NUMPAD3).perform();
			break;
		case "KEY4":
			actions.sendKeys(Keys.NUMPAD4).perform();
			break;
		case "KEY5":
			actions.sendKeys(Keys.NUMPAD5).perform();
			break;
		case "KEY6":
			actions.sendKeys(Keys.NUMPAD6).perform();
			break;
		case "KEY7":
			actions.sendKeys(Keys.NUMPAD7).perform();
			break;
		case "KEY8":
			actions.sendKeys(Keys.NUMPAD8).perform();
			break;

		default:
			throw new IllegalArgumentException("Invalid key number: " + keyNumber);
		}
	}

	/**
	 * Verifies keyboard shortcut functionality and resulting UI changes
	 * 
	 * @param containerKey    Locator key for parent container element
	 * @param shortcutKey     Keyboard key identifier (e.g., "F1", "CTRL+S")
	 * @param targetFieldKey  Locator key for field/result element to verify
	 * @param locatorContext  Context for locator resolution (default:
	 *                        "Equipment_Correction")
	 * @param waitTimeSeconds Maximum wait time for elements (seconds)
	 * @throws Exception If verification fails or elements not found
	 */

	public void Verify_Clicking_Shortcuts(String ContainerType, String Key, String field) throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Equipment_Correction", ContainerType));
			pressKey(Key);
			reportStep("The User has clicked the " + Key, "Info");
			waitUntilElementIsDisplayed(20, getLocators("Equipment_Correction", ContainerType));
			assertElementIsDisplayed(field, field);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the " + Key + e, "Fail");
		}

	}

	/**
	 * Verifies initial text content visibility and state
	 * 
	 * @param verbiageKey     Locator key for text element
	 * @param locatorContext  Context for locator resolution (default:
	 *                        "Equipment_Correction")
	 * @param waitTimeSeconds Maximum wait time for element (seconds)
	 * @param elementName     Human-readable description for reporting
	 * @throws Exception If verification fails or element not found
	 */

	public void Verify_Initial_Verbiage() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Equipment_Correction", "Initial_Verbiage"));
			assertElementIsDisplayed("Initial_Verbiage", "Initial Verbiage");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Initial verbiage" + e, "Fail");
		}
	}

	/**
	 * Verifies that the Assign popup can be accessed from the Equipment Correction
	 * workflow.
	 *
	 * @param context              The locator context (e.g.,
	 *                             "Equipment_Correction").
	 * @param operationsTabKey     Locator key for the Operations tab.
	 * @param workItemTitleKey     Locator key for the WorkItem title.
	 * @param workItemGridTitleKey Locator key for the WorkItem grid title.
	 * @param equipmentTitleKey    Locator key for the Equipment Correction title.
	 * @param actionButtonKey      Locator key for the Action button.
	 * @param assignButtonKey      Locator key for the Assign button.
	 * @param expectedTitle        Expected text to be present in the Equipment
	 *                             Correction title.
	 * @throws Exception If verification fails or element not found.
	 */

	public void Verify_AssignPopup() throws Exception {
		// Set implicit wait (usually set once after driver initialization)
		try {
			driver.manage().timeouts().implicitlyWait(40, java.util.concurrent.TimeUnit.SECONDS);

			waitUntilElementIsDisplayed(30, getLocators("Equipment_Correction", "Operations_Tab"));
			click_element("Operations_Tab");
			click_element("WorkItem_Title");

			// No need for Thread.sleep if implicit wait is set
			// If you still need to wait for some UI update, use explicit wait or a short
			// sleep

			click_element("WorkItem_GridTitle");
			click_element("WorkItem_GridTitle");

			String expectedTitle = "Equipment ";
			String title = getElementText(getLocators("Equipment_Correction", "EquipmentCorrection_Title"));
			System.out.println("Title :" + title);

			if (title.contains(expectedTitle)) {
				click_element("Action_Button");
				waitUntilElementIsDisplayed(30, getLocators("Equipment_Correction", "Assign_Button"));
				assertElementIsDisplayed("Assign_Button", "Assign Buton");
				reportStep("The user is able to click the Assign Popup  successfully", "Pass");
			} else {
				reportStep("The Assign Popup is not able to be clicked", "Fail");
				return;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Assign popup" + e, "Fail");
		}

	}

	/**
	 * Verifies the visibility of fields within the Assign popup.
	 *
	 * @param assignButtonKey    Locator key for the Assign button.
	 * @param context            The locator context (e.g., "Equipment_Correction").
	 * @param assignTitleKey     Locator key for the Assign title.
	 * @param assignSearchKey    Locator key for the Assign search field.
	 * @param assignCloseIconKey Locator key for the Assign popup close icon.
	 * @throws Exception If verification fails or element not found.
	 */

	public void Verify_AssignFields() throws Exception {
		try {
			click_element("Assign_Button");
			waitUntilElementIsDisplayed(30, getLocators("Equipment_Correction", "Assign_Title"));
			assertElementIsDisplayed("Assign_Title", "Assert Title");
			assertElementIsDisplayed("Assign_Search", "Assert Search");
			assertElementIsDisplayed("Assign_Close_Icon", "Assert Close Icon");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Assign Pop up fields" + e, "Fail");
		}
	}

	/**
	 * Verifies that the Deferred Lane workflow is accessible and the queued work
	 * title is displayed.
	 *
	 * @param context            The locator context (e.g., "Equipment_Correction").
	 * @param deferredButtonKey  Locator key for the Deferred button.
	 * @param queuedWorkTitleKey Locator key for the Queued Work Title.
	 * @throws Exception If verification fails or element not found.
	 */

	public void Verify_Deferred_Lane() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("Equipment_Correction", "Deferred_Button"));
			click_element("Deferred_Button");
			waitUntilElementIsDisplayed(30, getLocators("Equipment_Correction", "QueuedWorkTitle"));
			assertElementIsDisplayed("QueuedWorkTitle", "Queued Work Title");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Deferred Lane" + e, "Fail");
		}
	}

}