package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;
import net.bytebuddy.asm.Advice.Enter;

public class Manage_Site extends WebBase {
	public Manage_Site(RemoteWebDriver driver, ExtentTest node) {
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

			clickElement(getLocators("Manage_Site", key));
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
			boolean flag = verifyElementtext(getLocators("Manage_Site", key), expected);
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
			boolean flag = isDisplayed(getLocators("Manage_Site", key));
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
			if (a = false) {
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
	 * @throws Exception
	 */
	public void NavigateToSite() throws Exception {
		try {
			Thread.sleep(5000);
			waitUntilElementIsDisplayed(30, getLocators("Manage_Site", "AdminTab"));
			click_element("AdminTab");
			click_element("ManageSitesTab");
			waitUntilElementIsDisplayed(20, getLocators("Manage_Site", "FirstArea"));
			click_element("FirstArea");
			waitUntilElementIsDisplayed(20, getLocators("Manage_Site", "LaneTitle"));
			boolean LaneDisplayed = verify_element_isdisplayed("LaneTitle");
			if (LaneDisplayed) {
				reportStep("The user is able to navigate to the Site screen by clicking the Site options successfully",
						"Pass");
			} else {
				reportStep(
						"The user is not able to navigate to the Site screen screen by clicking the Site options as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Site screen navigation :" + e, "Fail");
		}
	}

	/**
	 * This method verifies the UI elements on the Manage Sites screen.
	 * 
	 * @param laneCodeGridTitleLocator Locator for the Lane Code Grid Title.
	 * @param typeGridTitleLocator Locator for the Type Grid Title.
	 * @param deviceGridTitleLocator Locator for the Device Grid Title.
	 * @param ipAddressGridTitleLocator Locator for the IP Address Grid Title.
	 * @param ioGridTitleLocator Locator for the IO Grid Title.
	 * @throws Exception if an error occurs while verifying the UI elements.
	 */
	public void VerifyUIManageSites() throws Exception {
		try {
			boolean LanecodeGridTitleDisplayed = verify_element_isdisplayed("LanecodeGridTitle");
			boolean TypeGridTitleDisplayed = verify_element_isdisplayed("TypeGridTitle");
			boolean DeviceGridTitleDisplayed = verify_element_isdisplayed("DeviceGridTitle");
			boolean IpAddressDisplayed = verify_element_isdisplayed("IpAddressGridTitle");
			boolean IOGridDisplayed = verify_element_isdisplayed("IOGridTitle");
			if (LanecodeGridTitleDisplayed && TypeGridTitleDisplayed && DeviceGridTitleDisplayed && IpAddressDisplayed
					&& IOGridDisplayed) {
				reportStep("The User is able to verify the UI elements of the Manage Sites successfully", "Pass");
			} else {
				reportStep("The User is not able to verify the UI elements of the Manage Sites as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the UI elements :" + e, "Fail");
		}
	}
	/**
	 * This method verifies that the specified element does not contain the expected text.
	 * 
	 * @param module The module where the element is located.
	 * @param key The key for the element locator.
	 * @param expectedText The text that should not be displayed.
	 * @param elementLocator Locator for the element.
	 * @return True if the expected text is not displayed, false otherwise.
	 * @throws Exception if an error occurs during verification.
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
	 * This method verifies the sorting functionality for a specified column.
	 * 
	 * @param columnHeaderLocator Locator for the column header to sort.
	 * @param firstElementLocator Locator for the first element in the sorted column.
	 * @param expectedAscendingText Expected text for the first element in ascending order.
	 * @param expectedDescendingText Expected text for the first element in descending order.
	 * @throws Exception if an error occurs during verification.
	 */
	// Verify sorting functionality
	public boolean verifySortFunctionality(String LanecodeGridTitle, String FirstElementAftersort) throws Exception {
		try {
			// Click the down sort icon for descending order
			click_element(LanecodeGridTitle);
			Thread.sleep(3000);

			// Wait until the sorted column text is updated
			waitUntilElementIsDisplayed(30, getLocators("Manage_Site", FirstElementAftersort));
			String descendingText = getElementText(getLocators("Manage_Site", FirstElementAftersort));
			System.out.println("DescendingText: " + descendingText);

			// Click the up sort icon for ascending order
			click_element(LanecodeGridTitle);
			Thread.sleep(3000);

			// Wait until the sorted column text is updated again
			waitUntilElementIsDisplayed(30, getLocators("Manage_Site", FirstElementAftersort));

			String ascendingText = getElementText(getLocators("Manage_Site", FirstElementAftersort));
			System.out.println("AscendingText: " + ascendingText);

			// Verify sorting results
			if (!ascendingText.equals(descendingText)) {
				reportStep("The ascending and descending texts are not equal. Sorting is functioning correctly.",
						"Pass");
			} else {
				reportStep("The ascending and descending texts are equal. Sorting may not be functioning correctly.",
						"Fail");
			}

//				boolean isAscendingCorrect = ascendingText.equals(ExpectedLaneNameAscending);
//				boolean isDescendingCorrect = descendingText.equals(ExpectedLaneNameDescendinng);
//
//				// Report results for ascending order
//				if (isAscendingCorrect) {
//					reportStep("In the Input Grid, the " + FirstElementAftersort + " is sorted in Ascending Order successfully.",
//							"Pass");
//				} else {
//					reportStep("The Input Grid " + FirstElementAftersort + " isn't sorted in Ascending Order.", "Fail");
//				}
//
//				// Report results for descending order
//				if (isDescendingCorrect) {
//					reportStep("The Input Grid " + FirstElementAftersort + " is sorted in Descending Order successfully.", "Pass");
//				} else {
//					reportStep("The Input Grid " + FirstElementAftersort + " isn't sorted in Descending Order.", "Fail");
//				}
//
//				return isAscendingCorrect && isDescendingCorrect;

		} catch (Exception e) {
			reportStep("An exception occurred while verifying the sort functionality: " + e, "Fail");
		}
		return false;
	}

	/**
	 * This method verifies the UI elements in the Input and Output Device popup.
	 * 
	 * @param searchFieldLocator Locator for the Search Field.
	 * @param ioGridElementLocator Locator for the IO Grid Element.
	 * @param inputDeviceCodeLocator Locator for the Input Device Code.
	 * @param inputDeviceNameLocator Locator for the Input Device Name.
	 * @param inputGridNameLocator Locator for the Input Grid Name.
	 * @param inputReverseStateLocator Locator for the Input Reverse State.
	 * @param inputInitiallyHighLocator Locator for the Input Initially High.
	 * @param inputPortGridNameLocator Locator for the Input Port Grid Name.
	 * @param outputDeviceCodeLocator Locator for the Output Device Code.
	 * @param outputDeviceNameLocator Locator for the Output Device Name.
	 * @param outputGridNameLocator Locator for the Output Grid Name.
	 * @param outputReverseStateLocator Locator for the Output Reverse State.
	 * @param outputInitiallyHighLocator Locator for the Output Initially High.
	 * @param outputPortGridNameLocator Locator for the Output Port Grid Name.
	 * @throws Exception if an error occurs during verification.
	 */
	public void IOandDevicePopUpUICheck() throws Exception {
		try {

			click_element("IOGridElement");
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site", "InputDeviceCode"));
			boolean DeviceCodeDisplayed = verify_element_isdisplayed("InputDeviceCode");
			boolean DeviceNameDisplayed = verify_element_isdisplayed("InputDeviceName");
			boolean InputDisplayed = verify_element_isdisplayed("InputGridName");
			boolean InputReverseDisplayed = verify_element_isdisplayed("InputReverseState");
			boolean InputInitiallyDisplayed = verify_element_isdisplayed("InputInitiallyHight");
			boolean InputPortDisplayed = verify_element_isdisplayed("InputPortGridName");
			boolean OutputDeviceCodeDisplayed = verify_element_isdisplayed("OutputDeviceCode");
			boolean OutputDeviceNameDisplayed = verify_element_isdisplayed("OutputDeviceName");
			boolean OutputDisplayed = verify_element_isdisplayed("OutputGridName");
			boolean OutputReverseDisplayed = verify_element_isdisplayed("OutputReverseState");
			boolean OutputInitiallyHightDisplayed = verify_element_isdisplayed("OutputInitiallyHight");
			boolean OutputPortDisplayed = verify_element_isdisplayed("OutputPortGridName");
			if (DeviceCodeDisplayed && DeviceNameDisplayed && InputDisplayed && InputReverseDisplayed
					&& InputInitiallyDisplayed && InputPortDisplayed && OutputDeviceCodeDisplayed
					&& OutputDeviceNameDisplayed && OutputDisplayed && OutputReverseDisplayed
					&& OutputInitiallyHightDisplayed && OutputPortDisplayed) {
				reportStep("The user is able to View all the UI elements in the Input an Output Device successfully",
						"Pass");
			} else {
				reportStep("The user is not able to View all the UI elements in the Input an Output Device as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the IO and Device UI :" + e, "Fail");
		}
	}

	/**
	 * This method verifies the Close icon functionality in the Device Name popup.
	 * 
	 * @param searchFieldLocator Locator for the Search Field.
	 * @param ioGridElementLocator Locator for the IO Grid Element.
	 * @param closeIconDevicePopUpLocator Locator for the Close Icon in the Device popup.
	 * @param laneTitleLocator Locator for the Lane Title.
	 * @throws Exception if an error occurs during verification.
	 */
	public void CloseIconDevicePoPUp() throws Exception {
		try {
//			click_element("SearchField");
//			EnterInput(getLocators("Manage_Site", "SearchField"), "005");
//			Enterkey();
			Thread.sleep(3000);
			click_element("IOGridElement");
			waitUntilElementIsClickable(10, getLocators("Manage_Site", "CloseIconDevicePopUp"));
			Thread.sleep(3000);
			click_element("CloseIconDevicePopUp");
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site", "LaneTitle"));
			boolean LaneTiteDisplayed = verify_element_isdisplayed("LaneTitle");
			if (LaneTiteDisplayed) {
				reportStep(
						"The User can be able to click the X icon in te Device PoP up and navigated to the Lane grid successfully",
						"Pass");
			} else {
				reportStep(
						"The User can not be able to click the X icon in te Device PoP up and not navigated to the Lane grid as expected",
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Close icon in the Device pop up :" + e, "Fail");
		}
	}

	/**
	 * This method verifies the search functionality for the Lane Name in the grid.
	 * 
	 * @param searchFieldLocator Locator for the Search Field.
	 * @param secondElementLaneNameLocator Locator for the Second Element Lane Name.
	 * @param searchIconLocator Locator for the Search Icon.
	 * @param firstElementAfterSearchLocator Locator for the First Element After Search.
	 * @throws Exception if an error occurs during verification.
	 */
	public void SearchFunction(String SearchField, String SecondElementLanenameGrid, String SearchIcon,
			String FirstElementAfterSearch) throws Exception {
		try {
			click_element("FirstElementAccordion");
			Thread.sleep(3000);
			String ExpectedText = getElementText(getLocators("Manage_Site", SecondElementLanenameGrid));
			System.out.println("ExpectedText :" + ExpectedText);
			click_element(SearchField);
			EnterInput(getLocators("Manage_Site", SearchField), ExpectedText);
			click_element(SearchIcon);
			Thread.sleep(5000);
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site", FirstElementAfterSearch));
			String ActualText = getElementText(getLocators("Manage_Site", FirstElementAfterSearch));
			System.out.println("ActualText :" + ActualText);
			if (ExpectedText.equals(ActualText)) {
				reportStep("The user is able to Search the" + ExpectedText + "and displayed with " + ActualText
						+ "as Search result successfully", "Pass");
			} else {
				reportStep("The user is not able to Search the" + ExpectedText + "and not displayed with " + ActualText
						+ "as Search result as expected", "Fail");
			}
		} catch (Exception e) { 
			reportStep("An error occurred while verifying the Search field :" + e, "Fail");
		}

	}

	/**
	 * This method verifies the search functionality using the Enter key.
	 * 
	 * @param searchFieldLocator Locator for the Search Field.
	 * @param secondElementLaneNameLocator Locator for the Second Element Lane Name.
	 * @param firstElementAfterSearchLocator Locator for the First Element After Search.
	 * @throws Exception if an error occurs during verification.
	 */
	public void SearchUsingEnterKey(String SearchField, String SecondElementLanenameGrid, String FirstElementAfterSearch) throws Exception {
		try {
			click_element("FirstElementAccordion");
			Thread.sleep(3000);
			String ExpectedText = getElementText(getLocators("Manage_Site", SecondElementLanenameGrid));
			System.out.println("ExpectedText :" + ExpectedText);
			click_element(SearchField);
			EnterInput(getLocators("Manage_Site", SearchField), ExpectedText);
			Enterkey();
			Thread.sleep(5000);
			waitUntilElementIsDisplayed(10, getLocators("Manage_Site", FirstElementAfterSearch));
			String ActualText = getElementText(getLocators("Manage_Site", FirstElementAfterSearch));
			System.out.println("ActualText :" + ActualText);
			if (ExpectedText.equals(ActualText)) {
				reportStep("The user is able to Search the" + ExpectedText + "and displayed with " + ActualText
						+ "as Search result successfully", "Pass");
			} else {
				reportStep("The user is not able to Search the" + ExpectedText + "and not displayed with " + ActualText
						+ "as Search result as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Search field :" + e, "Fail");
		}
	}

	/**
	 * This method verifies that a hyphen is displayed when there are no records.
	 * 
	 * @param totalCountLocator Locator for the Total Count.
	 * @param noRecordsFoundLocator Locator for the No Records Found indicator.
	 * @throws Exception if an error occurs during verification.
	 */
	public void verifyHyphenDisplayedWhenNoRecords() throws Exception {
		EnterInput(getLocators("Manage_Site", ""), category);
	}
}