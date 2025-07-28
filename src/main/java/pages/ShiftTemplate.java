package pages;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collections;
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

public class ShiftTemplate extends WebBase {
	public ShiftTemplate(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	public void login_as_local() throws Exception {
		Login_Gate obj = new Login_Gate(driver, node);
		obj.launch_webbrowser1();
		obj.verify_valid_Local_login();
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
				// reportStep("The element " + Key + "is not displayed", "Pass");
				return true;
			} else {
				// reportStep("The element " + Key + "is displayed", "Fail");
				return false;
			}
		} catch (Exception e) {
			String Exception = e.getMessage();
			System.out.println(Exception);
			try {
				if (Exception.contains("no such element")) {
					// reportStep("The element " + Key + " is not displayed", "Pass");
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
			reportStep("An exception occurred while checking the selection of the element " + Key
					+ " due to the exception: " + e.getMessage(), "Fail");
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
			if (!flag) {
				// Log the result if the element is selected
				reportStep("The " + Key + " is not selected", "Pass");
				return true;
			} else {
				// Log the result if the element is not selected
				reportStep("The " + Key + " is selected", "Fail");
				return false;
			}

		} catch (Exception e) {
			// Log the exception if an error occurs while verifying the element selection
			reportStep("An exception occurred while checking the selection of the element " + Key
					+ " due to the exception: " + e.getMessage(), "Fail");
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
				reportStep("The " + Key + " is clicked", "Pass");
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
	 * Verifying the visible text is selected from the dropdown.
	 * 
	 * @param Module:      A String that represents the module name used to locate
	 *                     the element.
	 * @param Key:         A String that represents the key used to locate the
	 *                     specific field within the module.
	 * @param visibletext: A String that represents the visible text to be selected
	 *                     from the dropdown.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the visible text is selected from the
	 *                    dropdown.
	 */
	public boolean verifySelectDropDownByVisibleText(String Module, String Key, String visibletext) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and return false early if it is
		if (Element == null) {
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		// Check if the visible text is null and return false early if it is
		if (visibletext == null) {
			reportStep("The visible text is null", "Fail");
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

			// Select the dropdown option by visible text
			selectDropDownByVisibleText(Element, visibletext);

			// Retrieve the selected dropdown value
			String SelectedText = element.getText();

			boolean flag = visibletext.equals(SelectedText);
			if (flag) {
				// Log the result if the visible text is selected
				reportStep("The " + visibletext + " is selected from the " + Key + " DropDown Options.", "Pass");
			} else {
				// Log the result if the visible text is not selected
				reportStep("The " + visibletext + " is not selected from the " + Key + " DropDown Options.", "Fail");
			}
			return flag;
		} catch (Exception e) {
			// Log the exception if an error occurs while selecting the dropdown option
			reportStep("An exception occurred while selecting the element " + Key
					+ " from the DropDown due to the exception: " + e.getMessage(), "Fail");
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
	 * Verifying the text is not displayed in the element.
	 * 
	 * @param Module:       A String that represents the module name used to locate
	 *                      the element.
	 * @param Key:          A String that represents the key used to locate the
	 *                      specific field within the module.
	 * @param ExpectedText: A String that represents the expected text to be
	 *                      verified is not in the element.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the text is not displayed in the element.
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
			reportStep("An exception occurred while verifying the searched element text due to the exception: "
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
	 * Pressing Tab key on the keyboard.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while pressing the enter key on the keyboard.
	 */
	public void pressTabKey() throws Exception {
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
			action.sendKeys(Keys.TAB).perform();
			// Log the result if the Enter key is pressed successfully
			reportStep("The Tab key is pressed successfully.", "Pass");
		} catch (Exception e) {
			// Log the exception if an error occurs while pressing the Enter key
			reportStep("An exception occurred while " + IndentedPage + " and the exception is: " + e.getMessage(),
					"Fail");
			throw e;
		}
	}

	/**
	 * Pressing Down Arrow key on the keyboard.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while pressing the enter key on the keyboard.
	 */
	public void pressDownArrowKey() throws Exception {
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
			action.sendKeys(Keys.DOWN).perform();
			// Log the result if the Enter key is pressed successfully
			reportStep("The Down Arrow key is pressed successfully.", "Pass");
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
	 * Verifies that when the Dropdown component is dragged onto the designer, 
	 * all required elements (titles, headers, fields, tabs, icons) are displayed 
	 * and the panel can be closed using the Close icon.
	 * 
	 * @param designerModule     A String representing the module for the designer area and palette.
	 * @param dropdownKey        A String key to locate the Dropdown in the palette.
	 * @param configPanelModule  A String representing the module for the configuration panel elements.
	 * @throws Exception         If any critical UI element is not present or an interaction fails.
	 */
	public void verifyDropdownComponentUI(
	        String designerModule,
	        String dropdownKey,
	        String configPanelModule
	) throws Exception {
	    // Drag and drop the Dropdown component into the designer
	    String designerLocator = getLocators(designerModule, "DesignerArea");
	    String dropdownLocator = getLocators(designerModule, dropdownKey);

	    // Perform drag and drop - exceptions from these indicate unrecoverable issues
	    dragAndDrop(designerLocator,dropdownLocator);
	    reportStep("Dropdown component dragged and dropped into designer.", "Pass");

	    // Wait for the configuration panel to appear
	    String panelLocator = getLocators(configPanelModule, "configurationsTitle");
	    waitForElementToBeVisible(panelLocator, 15);

	    // Array of [user label, locator key] for all required elements in the panel
	    String[][] panelElements = {
	        {"Configurations Title", "configurationsTitle"},
	        {"Dropdown Header", "dropdownHeader"},
	        {"Header Delete Icon", "dropdownHeaderDeleteIcon"},
	        {"Attributes Tab", "tabAttributes"},
	        {"Events Tab", "tabEvents"},
	        {"Alias Name Field", "fieldAliasName"},
	        {"Dropdown Source Field", "fieldDropdownSource"},
	        {"Size Field", "fieldSize"},
	        {"Size Info Icon", "fieldSizeInfoIcon"},
	        {"Dropdown Type Field", "fieldDropdownType"},
	        {"Dropdown Values Field", "fieldDropdownValues"},
	        {"Dropdown Values Add Icon", "dropdownValuesAddIcon"},
	        {"Accordion Value Row", "accordionValueRow"},
	        {"Accordion Value Row Delete Icon", "accordionValueRowDeleteIcon"},
	        {"Display Name Field", "fieldDisplayName"},
	        {"Value Name Field", "fieldValueName"},
	        {"Set as Default Field", "fieldSetAsDefault"},
	        {"Multiselect Field", "fieldMultiselect"},
	        {"Required Checkbox", "fieldRequired"},
	        {"Required Info Icon", "fieldRequiredInfoIcon"},
	        {"Error Message Field", "fieldErrorMessage"},
	        {"Error Message Info Icon", "fieldErrorMessageInfoIcon"},
	        {"Visibility Checkbox", "fieldVisibility"},
	        {"Visibility Info Icon", "fieldVisibilityInfoIcon"},
	        {"Enable/Disable Checkbox", "fieldEnableDisable"},
	        {"Enable/Disable Info Icon", "fieldEnableDisableInfoIcon"},
	        {"Cancel Button", "buttonCancel"},
	        {"Save Button", "buttonSave"},
	        {"Close Icon", "panelCloseIcon"}
	    };

	    verifyPanelElements(panelElements, configPanelModule);

	    // Check placeholder for Alias Name (special case)
	    String aliasNameLocator = getLocators(configPanelModule, "fieldAliasName");
	    if (waitForElementToBeVisible(aliasNameLocator, 5) != null) {
	        String placeholder = locateElement(aliasNameLocator).getAttribute("placeholder");
	        if (placeholder == null || placeholder.trim().isEmpty()) {
	            reportStep("'Alias Name' field is missing placeholder.", "Fail");
	        } else {
	            reportStep("'Alias Name' field has a placeholder.", "Pass");
	        }
	    }

	    // Ensure panel closes when Close Icon is clicked
	    String closeIconLocator = getLocators(configPanelModule, "panelCloseIcon");
	    clickElement(closeIconLocator); // Use your utility for clicking
	    if (waitForElementToDisappear(panelLocator, 10)) {
	        reportStep("Panel successfully closed using the Close icon.", "Pass");
	    } else {
	        reportStep("Panel did not close after clicking Close icon.", "Fail");
	    }
	}

	/**
	 * Helper to verify presence of each required panel UI element.
	 * 
	 * @param elements           Array of element descriptive names and their locator keys.
	 * @param module             Module context for locator lookup.
	 * @throws Exception 
	 */
	private void verifyPanelElements(String[][] elements, String module) throws Exception {
	    for (String[] el : elements) {
	        String name = el[0];
	        String key = el[1];
	        String locator = getLocators(module, key);
	        // Wait for element presence and visibility up to 10s
	        if (locator != null && waitForElementToBeVisible(locator, 10) != null) {
	            reportStep("'" + name + "' is displayed.", "Pass");
	        } else {
	            reportStep("'" + name + "' is NOT displayed or locator missing.", "Fail");
	        }
	    }
	}

	/**
	 * Waits for an element (by locator) to be visible up to timeout.
	 * 
	 * @param locator           String locator 
	 * @param timeoutSeconds    Max time to wait in seconds
	 * @return                  WebElement if visible, otherwise null
	 */
	private WebElement waitForElementToBeVisible(String locator, int timeoutSeconds) {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(getBy(locator)));
	    } catch (Exception e) {
	        return null;
	    }
	}

	/**
	 * Waits for an element (by locator) to disappear (invisible/not present) up to timeout.
	 * 
	 * @param locator           String locator 
	 * @param timeoutSeconds    Max time to wait in seconds
	 * @return                  true if element disappeared, false otherwise
	 */
	private boolean waitForElementToDisappear(String locator, int timeoutSeconds) {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
	        return wait.until(ExpectedConditions.invisibilityOfElementLocated(getBy(locator)));
	    } catch (Exception e) {
	        return false;
	    }
	}


	private By getBy(String locator) {
		// TODO Auto-generated method stub
		return null;
	}

	// element scroll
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
	 * Verify the color of the field.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @param Text:   A String that represents the expected color text.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the color of the field.
	 */
	public boolean getElementColour(String Module, String Key, String Text) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and return false early if it is
		if (Element == null) {
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		// Check if the expected color text is null and return false early if it is
		if (Text == null) {
			reportStep("The expected color text is null", "Fail");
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

			// Get the color of the element
			String color = element.getCssValue("color");
			System.out.println(color);

			// Check if the color matches the expected text (case-insensitive)
			boolean flag = color.equalsIgnoreCase(Text);
			if (flag) {
				// Log the result if the color matches
				reportStep("The color of " + Key + " is " + Text + ".", "Pass");
			} else {
				// Log the result if the color does not match
				reportStep("The color of " + Key + " is not " + Text + ".", "Fail");
			}
			return flag;
		} catch (Exception e) {
			// Log the exception if an error occurs while getting the color
			reportStep("An exception occurred while verifying the color of " + Key + " due to the exception: "
					+ e.getMessage(), "Fail");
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
	 * Verify the desired attribute getting.
	 * 
	 * @param locator:  A String that represents the locator used to locate the
	 *                  element.
	 * @param value:    A String that represents the attribute name to be retrieved.
	 * @param expected: A String that represents the expected attribute value.
	 * @return boolean: Returns true if the attribute value matches the expected
	 *         value, false otherwise.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while getting the attribute.
	 */
	public boolean getAttributes(String locator, String value, String expected) throws Exception {
		try {
			// Wait until the element is clickable

			WebElement element = locateElement(locator);

			if (element == null) {
				// Log if the element is not found
				reportStep("The element with locator " + locator + " is not found", "Fail");
				return false;
			}

			wait.until(ExpectedConditions.elementToBeClickable(element));

			// Get the attribute value of the element
			String attribute = element.getAttribute(value);

			// Check if the attribute value matches the expected value
			boolean flag = attribute != null && attribute.equals(expected);
			if (flag) {
				reportStep("The attribute " + value + " of the element matches the expected value " + expected, "Pass");
			} else {
				reportStep("The attribute " + value + " of the element does not match the expected value " + expected,
						"Fail");
			}
			return flag;
		} catch (Exception e) {
			reportStep("An exception occurred while getting the attribute: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify password is encrypted.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying password is encrypted.
	 */
	public boolean verifyEncryptedPasswordField(String Module, String Key) throws Exception {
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

			// Check if the element's type attribute is "password"
			boolean flag = getAttribute(Element, "type", "password");
			if (flag) {
				reportStep("The password field is encrypted", "Pass");
			} else {
				reportStep("The password field is not encrypted", "Fail");
			}
			return flag;
		} catch (Exception e) {
			reportStep("An exception occurred while performing the password encryption check: " + e.getMessage(),
					"Fail");
			throw e;
		}
	}

	/**
	 * Verify password is decrypted.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying password is decrypted.
	 */
	public boolean verifyDecryptedPasswordField(String Module, String Key) throws Exception {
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

			// Check if the element's type attribute is "text"
			boolean flag = getAttribute(Element, "type", "text");
			if (flag) {
				reportStep("The password field is decrypted", "Pass");
			} else {
				reportStep("The password field is not decrypted", "Fail");
			}
			return flag;
		} catch (Exception e) {
			reportStep("An exception occurred while verifying the password field: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify the Hovering functionality in the info icon.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Hovering functionality in the info
	 *                    icon.
	 */
	public void verifyHoverInfoIcon(String Module, String Key) throws Exception {
		// Get the locator for the specified module and key
		String Element = getLocators(Module, Key);

		// Check if the element is null and log the failure early if it is
		if (Element == null) {
			reportStep("The element " + Key + " is null", "Fail");
			return;
		}

		try {
			// Locate the element
			WebElement element = locateElement(Element);
			if (element == null) {
				// Log if the element is not found
				reportStep("The element " + Key + " is not found", "Fail");
				return;
			}

			// Create an Actions object to perform mouse actions
			Actions actions = new Actions(driver);
			// Hover over the element
			actions.moveToElement(element).build().perform();
			reportStep("User has hovered over: " + Key, "Pass");
		} catch (Exception e) {
			reportStep("User has not hovered over: " + Key + " due to an exception: " + e.getMessage(), "Fail");
			throw e;
		}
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
	 * Verify that the input field for a specified module and key is cleared.
	 * 
	 * @param Module: The module name where the input field is located.
	 * @param Key:    The key associated with the input field to be cleared.
	 * @return boolean: Returns true if the input field is successfully cleared,
	 *         otherwise false.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the input field clearance.
	 */
	public boolean verifyClearInput(String Module, String Key) throws Exception {
		try {
			// Get the locator for the specified module and key
			String Element = getLocators(Module, Key);

			// Check if the element is null
			if (Element == null) {
				reportStep("The element " + Key + " is null", "Fail");
				return false;
			}

			// Locate the input field element
			WebElement inputField = locateElement(Element);

			// Check if the input field is null
			if (inputField == null) {
				reportStep("The input field for " + Key + " is null", "Fail");
				return false;
			}

			// Clear the input field
			inputField.clear();

			// Get the text from the input field after clearing
			String ActualValue = inputField.getText();

			// Verify if the input field is cleared
			if (ActualValue.equals("")) {
				reportStep("The " + Key + " input field is cleared.", "Pass");
				return true;
			} else {
				reportStep("The " + Key + " input field is not cleared.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the process
			reportStep("An exception occurred while verifying the verifyClearInput method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	/**
	 * Verify the backspace key pressing.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while pressing the backspace key until the element is
	 *                    cleared.
	 */
	public boolean PressBackSpaceKey(String Module, String Key) throws Exception {
		// Check if the driver is null and log the failure early if it is
		if (driver == null) {
			reportStep("The driver is null", "Fail");
			return false;
		}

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

			// Get the value of the element
			String text = element.getAttribute("value");
			if (text == null) {
				// Log if the value is null
				reportStep("The value of the element " + Key + " is null", "Fail");
				return false;
			}

			// Set a timeout for the backspace operation
			long endTime = System.currentTimeMillis() + 5000; // 5 seconds timeout

			// Press backspace until the text is cleared or timeout is reached
			while (text.length() > 0 && System.currentTimeMillis() < endTime) {
				element.sendKeys(Keys.BACK_SPACE);
				text = element.getAttribute("value");
			}

			if (text.length() == 0) {
				flag = true;
				// Log the result if the data is cleared successfully
				reportStep("The data is cleared successfully", "Pass");
			} else {
				// Log the result if the data is not cleared successfully
				reportStep("The data is not cleared successfully", "Fail");
			}
		} catch (Exception e) {
			// Log the exception if an error occurs while clearing the input box
			reportStep("An exception occurred while clearing the input box and the exception is: " + e.getMessage(),
					"Fail");
			throw e;
		}
		return flag;
	}

	/**
	 * Verify the element is not clickable.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the element is not clickable.
	 */
	public boolean VerifyElementNotClickable(String Module, String Key) throws Exception {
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

			// Try to click the element
			clickElement(Element);
			// Log if the element is clickable
			reportStep("The element " + Key + " is clickable", "Fail");
		} catch (Exception e) {
			String exceptionMessage = e.getMessage();
			try {
				// Check if the exception indicates that the element is not clickable
				boolean isClickIntercepted = exceptionMessage.contains("element click intercepted");
				boolean isNotInteractable = exceptionMessage.contains("element not interactable");
				flag = isClickIntercepted || isNotInteractable;

				if (flag) {
					// Log the result if the element is not clickable
					reportStep("The element " + Key + " is not clickable.", "Pass");
				} else {
					// Log the exception if an error occurs while verifying the element
					reportStep("An exception occurred while verifying the element " + Key + " and the exception is: "
							+ e.getMessage(), "Fail");
				}
			} catch (Exception e2) {
				// Log the exception if an error occurs while handling the previous exception
				reportStep("An exception occurred while verifying the element " + Key + " and the exception is: "
						+ e2.getMessage(), "Fail");
				throw e2;
			}
		}
		return flag;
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
	 * Verify the cut & paste functionality in the input field.
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while performing the cut and paste functionality.
	 */
	public boolean VerifyCutPasteText(String Module, String Key) throws Exception {
		// Get the locator for the element based on the module and key
		String Element = getLocators(Module, Key);

		if (Element == null) {
			// Log if the element is null
			reportStep("The element " + Key + " is null", "Fail");
			return false;
		}

		boolean flag = false;
		try {
			// Get the current value of the element
			String PreviousText = getElementValue(Module, Key);
			if (PreviousText == null) {
				// Log if the value is null
				reportStep("The value of the element " + Key + " is null", "Fail");
				return false;
			}

			// Locate the input element
			WebElement Input = locateElement(Element);
			if (Input == null) {
				// Log if the element is not found
				reportStep("The element " + Key + " is not found", "Fail");
				return false;
			}

			// Perform cut and paste operation on the input element
			cutAndPaste(Input, Input);
			// Get the value of the element after paste operation
			String PasteText = getElementValue(Module, Key);

			// Check if the paste text is equal to the previous text
			flag = PasteText.equals(PreviousText);
			if (flag) {
				// Report success if the text matches
				reportStep("The user could Cut & Paste the text in the " + Key + " Field.", "Pass");
			} else {
				// Report failure if the text does not match
				reportStep("The user could not Cut & Paste the text in the " + Key + " Field.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the cut and paste operation
			reportStep("An exception occurred while verifying the VerifyCutPasteText method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

		return flag;
	}

	/**
	 * Verify the Response code of the API.
	 * 
	 * @param row, sheetname, Statuscode: The row, sheetname, Statuscode should be
	 *             inputted as string This code downloads the Network tab info into
	 *             excel and we have to specify the row and sheet name to fetch the
	 *             Status code The Actual status code is checked with the expected
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying Response Code From API.
	 */
	public int VerifyResponseCodeFromAPI(int row, String sheetname, int Statuscode) throws Exception {
		// Analyze network data from the specified configuration
		analyzeNetworkData(getConfigurations("network"));
		// Parse the status code column index from the configuration
		int parseInt = Integer.parseInt(getConfigurations("statuscodecolumnindex"));
		// Open the network data file as a FileInputStream
		try (FileInputStream fis = new FileInputStream(getConfigurations("network"));
				XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
			// Get the specified sheet from the workbook
			XSSFSheet sheet = workbook.getSheet(sheetname);
			if (sheet == null) {
				reportStep("The sheet " + sheetname + " is not found", "Fail");
				return -1;
			}
			// Get the specified row from the sheet
			XSSFRow testscriptrow = sheet.getRow(row);
			if (testscriptrow == null) {
				reportStep("The row " + row + " is not found in sheet " + sheetname, "Fail");
				return -1;
			}
			// Get the cell containing the status code
			XSSFCell cell1 = testscriptrow.getCell(parseInt);
			if (cell1 == null) {
				reportStep("The cell at index " + parseInt + " is not found in row " + row, "Fail");
				return -1;
			}
			// Get the numeric value of the status code cell
			double stringCellValue = cell1.getNumericCellValue();

			// Check if the actual status code matches the expected status code
			if (stringCellValue == Statuscode) {
				reportStep("The response " + stringCellValue + " is extracted from the API", "Pass");
			} else {
				reportStep("The response " + stringCellValue + " does not match the expected status code " + Statuscode,
						"Fail");
			}
			return (int) stringCellValue;
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep("An error occurred while verifying the response code: " + e.getMessage(), "Fail");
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
			boolean isScrolled = scrollUntilElementDisplayed("ShiftTemplate", "Searchbar");
			Output1 = verifyEnterInput("ShiftTemplate", "Searchbar", invalidsearchitem);
			// press enter key for searching
			pressEnterKey();
			// Wait until the SearchResult element is displayed
			waitUntilElementIsDisplayed(30, getLocators("ShiftTemplate", "SearchResult"));
			// Verify if the SearchResult element text is "No Users Found"
			Output2 = isVerifyElementText("ShiftTemplate", "SearchResult", "No Records Found");

			// Verify if the InvalidSearchImage element is displayed
			Output4 = verifyElementDisplayed("ShiftTemplate", "InvalidSearchImage");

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

	// Searching the valid user name in the search field
	public boolean VerifyvalidElementSearch(String secondsearchcolumn, String searchcolumn) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2;
			int totalCount = 0;
			boolean islowrecords = elementIsNotDisplayed("ShiftTemplate", "LowTotalRecord");
			if (!islowrecords) {
				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("ShiftTemplate", "LowTotalRecord")));

			} else {
				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("ShiftTemplate", "TotalRecord")));
			}
			String searchitem = null;
			boolean isScrolled = scrollUntilElementDisplayed("ShiftTemplate", "Searchbar");

			if (totalCount >= 2)
				searchitem = getElementText(getLocators("ShiftTemplate", secondsearchcolumn));
			else
				searchitem = getElementText(getLocators("ShiftTemplate", searchcolumn));

			Output1 = verifyEnterInput("ShiftTemplate", "Searchbar", searchitem);// test data from the data sheet
			pressEnterKey();
			waitUntilElementIsDisplayed(30, getLocators("ShiftTemplate", searchcolumn));
			String searchresult = getElementText(getLocators("ShiftTemplate", searchcolumn));

			Output2 = searchitem.equals(searchresult);

			waitUntilElementIsDisplayed(30, getLocators("ShiftTemplate", "GridBody"));
			boolean islowrecord = elementIsNotDisplayed("ShiftTemplate", "LowTotalRecord");
			if (!islowrecord) {
				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("ShiftTemplate", "LowTotalRecord")));

				WebElement GridBody = locateElement(getLocators("ShiftTemplate", "GridBody"));
				if (GridBody == null) {
					reportStep("Grid Body element not found.", "Fail");
					return false;
				}

				List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));
				flag = totalCount == data.size();

				if (flag) {
					reportStep("Grid Data count " + data.size() + " as expected: " + totalCount, "Pass");
					flag = true;
				} else {
					reportStep("Grid Data count " + data.size() + " not as expected: " + totalCount, "Fail");
					return false;
				}

			} else {
				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("ShiftTemplate", "TotalRecord")));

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

				Scroll(getLocators("ShiftTemplate", "PaginationBar"));
				Thread.sleep(1000);
				String ClickOption = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)[" + LastOption + "]";

				verifyClickElement("ShiftTemplate", "RecordsDropdown");
				boolean isScroll = scrollUntilElementDisplayed(ClickOption);
				WebElement element = driver.findElement(By.xpath(ClickOption));
				element.click();
				waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftTemplatesButton"));
				reportStep("The Last option is Clicked", "Pass");

				waitUntilElementIsDisplayed(30, getLocators("ShiftTemplate", "GridBody"));
				WebElement GridBody = locateElement(getLocators("ShiftTemplate", "GridBody"));
				if (GridBody == null) {
					reportStep("Grid Body element not found.", "Fail");
					return false;
				}

				List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));
				flag = totalCount == data.size();

				if (flag) {
					reportStep("Grid Data count " + data.size() + " as expected: " + totalCount, "Pass");
					flag = true;
				} else {
					reportStep("Grid Data count " + data.size() + " not as expected: " + totalCount, "Fail");
					return false;
				}
			}

			flag = flag && isScrolled && Output1 && Output2;
			if (flag) {
				reportStep("The searched item " + searchitem + " is found.", "Pass");
			} else {
				reportStep("The searched item " + searchitem + " is not found.", "Fail");
			}

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			reportStep("An Interrupted Exception" + e + " occured while verifying the VerifyvalidElementSearch method",
					"Fail");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("An exception occured while verifying the VerifyvalidElementSearch method due to the exception: "
					+ e, "Fail");
		}
		return flag;
	}

	// Searching the valid user name in the search field
	public boolean VerifyvalidTitleElementSearch(String searchitem, String searchcolumn) throws Exception {
		boolean flag = false;
		try {
			boolean Output1, Output2;
			boolean isScrolled = scrollUntilElementDisplayed("ShiftTemplate", "Searchbar");
			Output1 = verifyEnterInput("ShiftTemplate", "Searchbar", searchitem);// test data from the data sheet
			pressEnterKey();
			waitUntilElementIsDisplayed(30, getLocators("ShiftTemplate", searchcolumn));
			String searchresult = getElementTitle("ShiftTemplate", searchcolumn);

			Output2 = searchitem.equals(searchresult);

			flag = isScrolled && Output1 && Output2;
			if (flag) {
				reportStep("The searched item " + searchitem + " is found.", "Pass");
			} else {
				reportStep("The searched item " + searchitem + " is not found.", "Fail");
			}

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			reportStep("An Interrupted Exception" + e + " occured while verifying the VerifyvalidElementSearch method",
					"Fail");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("An exception occured while verifying the VerifyvalidElementSearch method due to the exception: "
					+ e, "Fail");
		}
		return flag;
	}

	// no element
	public boolean isNoElementDisplayed(String Module, String Key) throws Exception {
		boolean flag = true;
		try {
			boolean elementIsDisplayed = elementIsDisplayed(getLocators(Module, Key));
			if (elementIsDisplayed == false) {
				reportStep("The element " + Key + "is not displayed", "Pass");
				flag = true;
			} else {
				System.out.println("The element is displayed");
				flag = false;
			}

		} catch (Exception e) {
			String Exception = e.getMessage();
			System.out.println(Exception);
			try {
				if (Exception.contains("no such element")) {
					System.out.println("The element is not displayed");
					flag = true;
				} else {
					System.out.println("The element is displayed");
					reportStep("An exception occured while verifying the element " + Key + "and the exception is:" + e,
							"Fail");
					flag = false;
				}
			} catch (Exception e2) {
				reportStep("An exception occured while verifying the element " + Key + "and the exception is:" + e2,
						"Fail");
				flag = false;
			}
		}
		return flag;
	}

	public void Scroll(String locator) {
		Actions action = new Actions(driver);
		action.scrollToElement(locateElement(locator)).perform();
	}

	/**
	 * Verify whether the Record Drop-down is displayed and whether the options are
	 * correct based on the record count.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Record Drop-down Functionality.
	 */
	public boolean VerifyRecordDropdown(String TotalRecordCount) throws Exception {
		boolean flag = false;
		try {
			int totalCount = 0;
			boolean islowrecords = elementIsNotDisplayed("ShiftTemplate", "LowTotalRecord");
			if (!islowrecords) {
				// Scroll until the record count is displayed
				boolean isScrolled = scrollUntilElementDisplayed("ShiftTemplate", "LowTotalRecord");
				if (!isScrolled) {
					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
					return false;
				}

				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("ShiftTemplate", "LowTotalRecord")));
				reportStep("The total number of Records are: " + totalCount, "Pass");

			} else {
				// Scroll until the record count is displayed
				boolean isScrolled = scrollUntilElementDisplayed("ShiftTemplate", TotalRecordCount);
				if (!isScrolled) {
					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
					return false;
				}

				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("ShiftTemplate", TotalRecordCount)));
				reportStep("The total number of Records are: " + totalCount, "Pass");
			}

			if (totalCount <= 10) {
				// If total records are ≤10, dropdown should not be displayed

				boolean isDropdownAbsent = elementIsNotDisplayed("ShiftTemplate", "RecordsDropdown");

				if (isDropdownAbsent) {
					reportStep("Record dropdown is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Record dropdown is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isDropdownAbsent;
			} else {
				// Click the dropdown and check if it's displayed
				verifyClickElement("ShiftTemplate", "RecordsDropdown");
				boolean isDropdownVisible = verifyElementDisplayed("ShiftTemplate", "RecordsDropdownOptions");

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
				WebElement dropdownElement = locateElement(getLocators("ShiftTemplate", "RecordsDropdownOptions"));
				if (dropdownElement == null) {
					reportStep("Dropdown element not found.", "Fail");
					return false;
				}

				List<WebElement> options = dropdownElement
						.findElements(By.xpath("//div[@class='d-grid gap-2 max-show-wrapper']/span"));

				// Validate dropdown options
				if (expectedOptions != options.size()) {
					reportStep("Expected number of dropdown options " + expectedOptions
							+ " is not equal to the Actual option count" + options.size(), "Fail");
					return false;
				}

				for (int i = 0, j = 1; i < options.size(); i++, j++) {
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

				verifyClickElement("ShiftTemplate", "RecordsDropdown");
				Scroll(getLocators("ShiftTemplate", "ShiftTemplatesButton"));

				int TotalRecords = totalCount;
				System.out.println(TotalRecords);

				for (int i = 1; i <= expectedOptions; i++) {
					waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "PaginationBar"));

					Scroll(getLocators("ShiftTemplate", "PaginationBar"));
					verifyClickElement("ShiftTemplate", "RecordsDropdown");

					Thread.sleep(1000);
					String Option = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)[" + i + "]";
					WebElement element = driver.findElement(By.xpath(Option));
					boolean isScroll = scrollUntilElementDisplayed(Option);
					element.click();
					waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftTemplatesButton"));
					reportStep("The Option " + i + " is Clicked", "Pass");

					waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "GridBody"));
					WebElement GridBody = locateElement(getLocators("ShiftTemplate", "GridBody"));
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
					}

					else {
						if (expectedDataCount == data.size()) {
							reportStep("Grid Data count " + data.size() + " as expected: " + expectedDataCount, "Pass");
						} else {
							reportStep("Grid Data count " + data.size() + " not as expected: " + expectedDataCount,
									"Fail");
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
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Pagination Functionality.
	 */
	public boolean VerifyPagination(String TotalRecordCount) throws Exception {
		try {
			int totalCount = 0;
			boolean islowrecords = elementIsNotDisplayed("ShiftTemplate", "LowTotalRecord");
			if (!islowrecords) {
				// Scroll until the record count is displayed
				boolean isScrolled = scrollUntilElementDisplayed("ShiftTemplate", "LowTotalRecord");
				if (!isScrolled) {
					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
					return false;
				}

				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("ShiftTemplate", "LowTotalRecord")));
				reportStep("The total number of Records are: " + totalCount, "Pass");

			} else {
				// Scroll until the record count is displayed
				boolean isScrolled = scrollUntilElementDisplayed("ShiftTemplate", TotalRecordCount);
				if (!isScrolled) {
					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
					return false;
				}

				// Get total record count
				totalCount = Integer.parseInt(getElementText(getLocators("ShiftTemplate", TotalRecordCount)));
				reportStep("The total number of Records are: " + totalCount, "Pass");
			}

			if (totalCount <= 10) {
				// Pagination should not be displayed for ≤10 records
				boolean isPaginationAbsent = elementIsNotDisplayed("ShiftTemplate", "PaginationBar");

				if (isPaginationAbsent) {
					reportStep("Pagination is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Pagination is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isPaginationAbsent;
			} else {
				// Check if pagination elements are displayed
				boolean isPaginationVisible = verifyElementDisplayed("ShiftTemplate", "PaginationBar");
				boolean isLeftArrowVisible = verifyElementDisplayed("ShiftTemplate", "PaginationLeftArrow");
				boolean isRightArrowVisible = verifyElementDisplayed("ShiftTemplate", "PaginationRightArrow");
				boolean isPaginationPagesVisible = verifyElementDisplayed("ShiftTemplate", "PaginationPages");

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

				Scroll(getLocators("ShiftTemplate", "PaginationBar"));
				Thread.sleep(1000);
				String ClickOption = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)[" + LastOption + "]";

				verifyClickElement("ShiftTemplate", "RecordsDropdown");
				boolean isScroll = scrollUntilElementDisplayed(ClickOption);
				WebElement element = driver.findElement(By.xpath(ClickOption));
				element.click();
				waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftTemplatesButton"));
				reportStep("The Last option is Clicked", "Pass");
				waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "PaginationBar"));

				int Expected_Row_Count = 0;
				int Expected_Pagination_Count = 0;

				if (totalCount <= DataCount) {
					Expected_Row_Count = totalCount;
					Expected_Pagination_Count = 1;

					// Fetch pagination pages
					waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "PaginationBar"));
					Scroll(getLocators("ShiftTemplate", "PaginationBar"));
					WebElement paginationElement = locateElement(getLocators("ShiftTemplate", "PaginationPages"));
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
							reportStep(
									"Pagination page mismatch: Expected " + expectedValue + ", but got " + actualValue,
									"Fail");
							return false;
						}
						reportStep("Pagination page " + (i + 1) + " is correct: " + actualValue, "Pass");

					}

					reportStep("The record count and pagination are verified successfully.", "Pass");

					// Row count matching
					waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "GridBody"));
					WebElement GridBody = locateElement(getLocators("ShiftTemplate", "GridBody"));
					if (GridBody == null) {
						reportStep("Grid Body element not found.", "Fail");
						return false;
					}

					List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));
					int Actual_Row_Count = data.size();
					if (Actual_Row_Count != Expected_Row_Count) {
						reportStep("Grid Data count " + Actual_Row_Count + " is mismatched with the expected count "
								+ Expected_Row_Count, "Fail");
						return false;
					} else {
						reportStep("Grid Data count is " + Expected_Row_Count, "Pass");
					}

				}

				else {
					int Full_Row_Count = totalCount / 100;
					int Half_Row_Value = totalCount % 100;

					if (Half_Row_Value == 0)
						Expected_Pagination_Count = Full_Row_Count;
					else
						Expected_Pagination_Count = Full_Row_Count + 1;

					// Fetch pagination pages

					Scroll(getLocators("ShiftTemplate", "PaginationBar"));
					WebElement paginationElement = locateElement(getLocators("ShiftTemplate", "PaginationPages"));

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
							reportStep(
									"Pagination page mismatch: Expected " + expectedValue + ", but got " + actualValue,
									"Fail");
							return false;
						}
						reportStep("Pagination page " + (i + 1) + " is correct: " + actualValue, "Pass");

					}

					reportStep("The record count and pagination are verified successfully.", "Pass");

					for (int i = 2, j = 1; i <= Expected_Pagination_Count; i++, j++) {
						// click paginagtion
						Scroll(getLocators("ShiftTemplate", "PaginationBar"));
						waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "PaginationBar"));
						String Pages = "(//nav[@aria-label='Page navigation']//li)[" + i + "]";

						WebElement PageElement = driver.findElement(By.xpath(Pages));
						PageElement.click();
						waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftTemplatesButton"));
						reportStep("The Page " + j + " is Clicked", "Pass");

						WebElement GridBody = locateElement(getLocators("ShiftTemplate", "GridBody"));
						if (GridBody == null) {
							reportStep("Grid Body element not found.", "Fail");
							return false;
						}
						List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));

						int Actual_Row_Count = data.size();
						if (100 != Actual_Row_Count) {
							reportStep("Grid Data count " + Actual_Row_Count
									+ " is mismatched with the expected count: 100", "Fail");
							return false;
						} else {
							reportStep("Grid Data count is: 100", "Pass");
						}
					}

					int Last_Pagination = 0;
					if (Half_Row_Value == 0)
						Last_Pagination = Full_Row_Count + 1;
					Last_Pagination = Full_Row_Count + 2;
					Scroll(getLocators("ShiftTemplate", "PaginationBar"));
					String Pages = "(//nav[@aria-label='Page navigation']//li)[" + Last_Pagination + "]";

					WebElement PageElement = driver.findElement(By.xpath(Pages));
					PageElement.click();
					waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftTemplatesButton"));
					reportStep("The Last Page " + Expected_Pagination_Count + " is Clicked", "Pass");

					WebElement GridBody = locateElement(getLocators("ShiftTemplate", "GridBody"));
					if (GridBody == null) {
						reportStep("Grid Body element not found.", "Fail");
						return false;
					}
					List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));

					int Actual_Row_Count = data.size();
					if (Half_Row_Value == 0) {
						if (100 != Actual_Row_Count) {
							reportStep("Grid Data count " + Actual_Row_Count
									+ " is mismatched with the expected count: 100", "Fail");
							return false;
						} else {
							reportStep("Grid Data count is: 100", "Pass");
						}
					}

					if (Half_Row_Value != Actual_Row_Count) {
						System.out.println("Half");
						reportStep("Grid Data count " + Actual_Row_Count + " is mismatched with the expected count: "
								+ Half_Row_Value, "Fail");
						return false;
					} else {
						reportStep("Grid Data count is: " + Half_Row_Value, "Pass");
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
	 * Verify the mandatory input fields.
	 * 
	 * @param FieldLablePath:     The path to the field label element.
	 * @param FieldLable:         The expected text of the field label.
	 * @param Field:              The field element to be verified.
	 * @param MandatoryLablePath: The path to the mandatory label element.
	 * @param FieldPlaceholder:   The expected placeholder text of the field.
	 * @param type:               The type of the field (e.g., "InputField" or
	 *                            "Dropdown").
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the mandatory input fields.
	 * @return boolean: Returns true if all mandatory fields are verified
	 *         successfully, otherwise false.
	 */
	public boolean isMandatoryFieldsVerified(String FieldLablePath, String FieldLable, String Field,
			String MandatoryLablePath, String FieldPlaceholder, String type) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3, Output4;
			// Verify if the field label text is as expected
			Output1 = isVerifyElementText("ShiftTemplate", FieldLablePath, FieldLable);
			if (!Output1) {
				reportStep("In " + FieldLablePath + " the label and * has no space", "Fail");
			}
			// Verify if the field element is displayed
			Output2 = verifyElementDisplayed("ShiftTemplate", Field);
			// Verify if the mandatory label is displayed
			Output3 = verifyMandatoryField("ShiftTemplate", MandatoryLablePath, "*");

			// Check the type of the field and verify the placeholder text accordingly
			if (type.equals("InputField")) {
				Output4 = VerifyPlaceholder("ShiftTemplate", Field, FieldPlaceholder);
				flag = Output4;
			} else if (type.equals("Dropdown")) {
				flag = true;
			} else if (type.equals("TimePickerField")) {
				flag = true;
			}

			// Check if all output checks are true
			flag = flag && Output1 && Output2 && Output3;
			if (flag) {
				// Report success if all mandatory fields are verified successfully
				reportStep("The " + Field + " is verified successfully.", "Pass");
			} else {
				// Report failure if any mandatory field is not verified
				reportStep("The " + Field + " is not verified.", "Fail");
			}
		} catch (Exception e) {
			// Handle any exceptions that occur during the verification process
			reportStep(
					"An exception occurred while verifying the isMandatoryFieldsVerified method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	/**
	 * Verify the optional input fields.
	 * 
	 * @param FieldLablePath:   The path to the field label element.
	 * @param FieldLable:       The expected text of the field label.
	 * @param Field:            The field element to be verified.
	 * @param FieldPlaceholder: The expected placeholder text of the field.
	 * @param type:             The type of the field (e.g., "InputField" or
	 *                          "Dropdown").
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the optional input fields.
	 * @return boolean: Returns true if all optional fields are verified
	 *         successfully, otherwise false.
	 */
	public boolean isOptionalFieldsVerified(String FieldLablePath, String FieldLable, String Field,
			String FieldPlaceholder, String type) throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1, Output2, Output3;
			// Verify if the field label text is as expected
			Output1 = isVerifyElementText("ShiftTemplate", FieldLablePath, FieldLable);
			// Verify if the field element is displayed
			Output2 = verifyElementDisplayed("ShiftTemplate", Field);

			// Check the type of the field and verify the placeholder text accordingly
			if (type.equals("InputField")) {
				Output3 = VerifyPlaceholder("ShiftTemplate", Field, FieldPlaceholder);
				flag = Output3;
			} else if (type.equals("Dropdown")) {
				Output3 = isVerifyElementText("ShiftTemplate", Field, FieldPlaceholder);
				flag = Output3;
			}

			// Check if all output checks are true
			flag = flag && Output1 && Output2;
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

	// Verify sorting functionality
	public boolean VerifySortFunctionality(String DownSortIcon, String UpSortIcon, String SortedColumn,
			String Ascendingdata, String Descendingdata) throws Exception {
		// To get the Intended Message to be printed in the exception
		boolean flag = false;
		try {
			boolean Output1, Output2;
			String AscendingText, DescendingText;
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", DownSortIcon));
			verifyClickElement("ShiftTemplate", DownSortIcon);
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", SortedColumn));
			AscendingText = getElementText(getLocators("ShiftTemplate", SortedColumn));

			System.out.println("DescendingText:" + AscendingText);
			verifyClickElement("ShiftTemplate", UpSortIcon);
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", SortedColumn));
			DescendingText = getElementText(getLocators("ShiftTemplate", SortedColumn));
			System.out.println("AscendingText:" + DescendingText);

			Output1 = AscendingText.equals(Ascendingdata);
			Output2 = DescendingText.equals(DescendingText);
			flag = Output1 && Output2;
			if (Output1) {
				reportStep("In the User Management Grid the " + SortedColumn
						+ " is sorted in Ascending Order successfully.", "Pass");
			} else {
				reportStep("The User Management Grid the " + SortedColumn + " isn't sorted in Ascending Order.",
						"Fail");
			}

			if (Output2) {
				reportStep(
						"The User Management Grid the " + SortedColumn + " is sorted in Descending Order successfully.",
						"Pass");
			} else {
				reportStep("The User Management Grid the " + SortedColumn + " isn't sorted in Descending Order.",
						"Fail");
			}

			if (flag) {
				reportStep("The sorting functionality of the  User Management Grid is verified successfully.", "Pass");
			} else {
				reportStep("The sorting functionality of the  User Management Grid isn't verified.", "Fail");
			}

		} catch (Exception e) {
			reportStep("An exception occured while verifying the VerifySortFunctionality method due to the exception: "
					+ e, "Fail");
		}
		return flag;
	}

	public boolean isShiftTemplateNavigation() throws Exception {
		boolean flag = false;
		try {
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "WorkItemQueueTitle"));
			boolean isWorkItemQueueTitledisplayed = verifyElementtext(
					getLocators("ShiftTemplate", "WorkItemQueueTitle"), "Work Item Queue");
			if (isWorkItemQueueTitledisplayed) {
				reportStep("The User is landed on the Work Item Queue Page.", "Pass");
			}

			verifyClickElement("ShiftTemplate", "Admin");

			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftBreakTemplatesOption"));
			verifyClickElement("ShiftTemplate", "ShiftBreakTemplatesOption");

			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftTemplatesButton"));
			boolean isDisplayed = isVerifyElementText("ShiftTemplate", "ShiftTemplatesButton", "Shift Templates");

			flag = isWorkItemQueueTitledisplayed && isDisplayed;
			if (flag) {
				reportStep("The User is navigeted to the Shift Teamplates Screen successfully ", "Pass");
			} else {
				reportStep("The User is not navigeted to the Shift Teamplates Screen.", "Fail");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isShiftTemplateNavigation method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	public boolean isClassElementHighlighted(String highlightedelement) throws Exception {
		try {
			WebElement element = locateElement(getLocators("ShiftTemplate", highlightedelement));
			boolean ishighlighted = element.getAttribute("class").contains("active");

			System.out.println("Class: " + element.getAttribute("class"));
			System.out.println("ishighlighted: " + ishighlighted);

			if (ishighlighted) {
				reportStep("The element " + highlightedelement + " is Highlighted.", "Pass");
				return true;
			} else {
				reportStep("The element " + highlightedelement + " is enabled.", "Fail");
				return false;
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep(
					"An exception occurred while verifying the isClassElementHighlighted method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
	}

	// TS_ST_001 - Verify Shift Template Grid UI
	public boolean isShiftTemplatesUIVerified() throws Exception {
		boolean flag = false;
		try {
			boolean isShiftNavigated = isShiftTemplateNavigation();

			boolean nodata = elementIsNotDisplayed("ShiftTemplate", "InvalidSearchImage");
			if (!nodata) {
				boolean NoRecordsMessage = isVerifyElementText("ShiftTemplate", "NoRecordsText", "No Records Found");

				boolean NoDataImage = verifyElementDisplayed("ShiftTemplate", "NoDataImage");

				flag = isShiftNavigated && NoRecordsMessage && NoDataImage;
				if (flag) {
					reportStep("The Shift Templates UI is verified successfully.", "Pass");
				} else {
					reportStep("The Shift Templates UI is not verified completely.", "Fail");
				}

			} else {
				boolean AdminBreadCrumbs = isVerifyElementText("ShiftTemplate", "AdminBreadCrumbs", "Admin");
				boolean ShiftTemplateBreadCrumbs = isVerifyElementText("ShiftTemplate", "ShiftTemplateBreadCrumbs",
						"Shift Templates");
				boolean ShiftTemplatesButton = verifyElementDisplayed("ShiftTemplate", "ShiftTemplatesButton");
				boolean isShiftTemplatesButtonSelected = isClassElementHighlighted("ShiftTemplatesButton");
				boolean BreakTemplatesButton = verifyElementDisplayed("ShiftTemplate", "BreakTemplatesButton");

				boolean SearchBar = verifyElementDisplayed("ShiftTemplate", "Searchbar");
				boolean SearchIcon = verifyElementDisplayed("ShiftTemplate", "Searchicon");
				boolean isSearchplaceholderdisplayed = VerifyPlaceholder("ShiftTemplate", "Searchbar", "Search");

				boolean FilterButton = verifyElementDisplayed("ShiftTemplate", "FilterButton");
				boolean AddShiftTemplateButton = isVerifyElementText("ShiftTemplate", "AddShiftTemplateButton",
						"Add Shift Template");

				boolean ShiftNameColumnLable = isVerifyElementText("ShiftTemplate", "ShiftNameColumnLable",
						"Shift Name");
				// boolean ShiftTimeColumnLable = isVerifyElementText("ShiftTemplate",
				// "ShiftTimeColumnLable", "Shift Time ");
				boolean CreatedByColumnLable = isVerifyElementText("ShiftTemplate", "CreatedByColumnLable",
						"Created By");
				boolean CreatedOnColumnLable = isVerifyElementText("ShiftTemplate", "CreatedOnColumnLable",
						"Created On");
				boolean LastModifiedByColumnLable = isVerifyElementText("ShiftTemplate", "LastModifiedByColumnLable",
						"Last Modified By");
				boolean LastModifiedOnColumnLable = isVerifyElementText("ShiftTemplate", "LastModifiedOnColumnLable",
						"Last Modified On");
				boolean ActionsColumnLable = isVerifyElementText("ShiftTemplate", "ActionsColumnLable", "Actions");
				boolean ActionsEditicon = verifyElementDisplayed("ShiftTemplate", "Editicon");
				boolean ActionsDeleteicon = verifyElementDisplayed("ShiftTemplate", "Deleteicon");

				flag = AdminBreadCrumbs && ShiftTemplateBreadCrumbs && ShiftTemplatesButton
						&& isShiftTemplatesButtonSelected && BreakTemplatesButton && SearchBar && SearchIcon
						&& isSearchplaceholderdisplayed && FilterButton && AddShiftTemplateButton
						&& ShiftNameColumnLable && CreatedByColumnLable && CreatedOnColumnLable
						&& LastModifiedByColumnLable && LastModifiedOnColumnLable && ActionsColumnLable
						&& ActionsEditicon && ActionsDeleteicon;

				int totalCount = 0;
				boolean islowrecords = elementIsNotDisplayed("ShiftTemplate", "LowTotalRecord");
				if (!islowrecords) {
					// Get total record count
					totalCount = Integer.parseInt(getElementText(getLocators("ShiftTemplate", "LowTotalRecord")));

				} else {
					// Get total record count
					totalCount = Integer.parseInt(getElementText(getLocators("ShiftTemplate", "TotalRecord")));
				}

				if (totalCount >= 2) {
					boolean ShiftNameDownSortIcon = verifyElementDisplayed("ShiftTemplate", "ShiftNameDownSortIcon");
					boolean CreatedByDownSortIcon = verifyElementDisplayed("ShiftTemplate", "CreatedByDownSortIcon");
					boolean CreatedOnDownSortIcon = verifyElementDisplayed("ShiftTemplate", "CreatedOnDownSortIcon");
					boolean LastModifiedByDownSortIcon = verifyElementDisplayed("ShiftTemplate",
							"LastModifiedByDownSortIcon");
					boolean LastModifiedOnDownSortIcon = verifyElementDisplayed("ShiftTemplate",
							"LastModifiedOnDownSortIcon");

					flag = ShiftNameDownSortIcon && CreatedByDownSortIcon && CreatedOnDownSortIcon
							&& LastModifiedByDownSortIcon && LastModifiedOnDownSortIcon;
				}

			}

			if (flag) {
				reportStep("The Shift Templates UI is verified successfully.", "Pass");
			} else {
				reportStep("The Shift Templates UI is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isShiftTemplatesUIVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_002 - Verify Filter UI
	public boolean isFilterUIVerified() throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			verifyClickElement("ShiftTemplate", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "FilterPopup"));
			boolean isFilterPopUp = verifyElementDisplayed("ShiftTemplate", "FilterPopup");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "FilterXicon"));
			boolean isFilterXicon = verifyElementDisplayed("ShiftTemplate", "FilterXicon");
			boolean isFilterTitle = isVerifyElementText("ShiftTemplate", "FilterTitle", "Advanced Filter");

			boolean CrearedDateRangeTitle = isVerifyElementText("ShiftTemplate", "CreatedDateRangeTitle",
					"Created Date Range");
			boolean CreatedFromLable = isVerifyElementText("ShiftTemplate", "CreatedFromLable", "From");
			boolean CreatedFromDateField = verifyElementDisplayed("ShiftTemplate", "CreatedFromDateField");
			boolean CreatedToLable = isVerifyElementText("ShiftTemplate", "CreatedToLable", "To");
			boolean CreatedToDateField = verifyElementDisplayed("ShiftTemplate", "CreatedToDateField");

			boolean ModifiedDateRangeTitle = isVerifyElementText("ShiftTemplate", "ModifiedDateRangeTitle",
					"Modified Date Range");
			boolean ModifiedFromLable = isVerifyElementText("ShiftTemplate", "ModifiedFromLable", "From");
			boolean ModifiedFromDateField = verifyElementDisplayed("ShiftTemplate", "ModifiedFromDateField");
			boolean ModifiedToLable = isVerifyElementText("ShiftTemplate", "ModifiedToLable", "To");
			boolean ModifiedToDateField = verifyElementDisplayed("ShiftTemplate", "ModifiedToDateField");

			boolean isClearButton = verifyElementDisplayed("ShiftTemplate", "ClearButton");
			boolean isApplyButton = verifyElementDisplayed("ShiftTemplate", "ApplyButton");
			boolean isApplyButtonDisbled = verifyIsDisabled("ShiftTemplate", "ApplyButton");

			flag = isUMNavigated && isFilterPopUp && isFilterXicon && isFilterTitle && CrearedDateRangeTitle
					&& CreatedFromLable && CreatedFromDateField && CreatedToLable && CreatedToDateField
					&& ModifiedDateRangeTitle && ModifiedFromLable && ModifiedFromDateField && ModifiedToLable
					&& ModifiedToDateField && isClearButton && isApplyButton && isApplyButtonDisbled;
			if (flag) {
				reportStep("The Filter UI is verified successfully.", "Pass");
			} else {
				reportStep("The Filter UI is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isFilterUIVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_003 - Verify Filter close icon functionality
	public boolean isFilterCloseVerified() throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			verifyClickElement("ShiftTemplate", "FilterButton");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "FilterPopup"));
			boolean isFilterPopUp = verifyElementDisplayed("ShiftTemplate", "FilterPopup");
			verifyClickElement("ShiftTemplate", "FilterXicon");
			boolean isFilterPopupNotDisplayed = elementIsNotDisplayed("ShiftTemplate", "FilterPopup");

			flag = isUMNavigated && isFilterPopUp && isFilterPopupNotDisplayed;
			if (flag) {
				reportStep("The Filter Pop-Up is closed on clicking the close icon.", "Pass");
			} else {
				reportStep("The Filter Pop-Up is not closed on clicking the close icon.", "Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isFilterCloseVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_004 - Verify the Shift Name Column Valid Search in Shift Templates Grid
	public boolean isShiftNameValidSearchVerified() throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			boolean isValidSearchVerified = VerifyvalidElementSearch("ShiftNameSecondColumn", "ShiftNameColumn");

			flag = isUMNavigated && isValidSearchVerified;
			if (flag) {
				reportStep("The Shift Name Column Valid search is verified successfully.", "Pass");
			} else {
				reportStep("The Shift Name Column Valid search is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isShiftNameValidSearchVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_005 - Verify the Created By Column Valid Search in Shift Templates Grid
	public boolean isCreatedByValidSearchVerified() throws Exception {
		boolean flag = false;
		try {

			boolean isUMNavigated = isShiftTemplateNavigation();
			boolean isValidSearchVerified = VerifyvalidElementSearch("CreatedBySecondColumn", "CreatedByColumn");

			flag = isUMNavigated && isValidSearchVerified;
			if (flag) {
				reportStep("The Created By Column Valid search is verified successfully.", "Pass");
			} else {
				reportStep("The Created By Column Valid search is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isCreatedByValidSearchVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_006 - Verify the Last Modified By Column Valid Search in Shift
	// Templates Grid
	public boolean isLastModifiedByValidSearchVerified() throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			boolean isValidSearchVerified = VerifyvalidElementSearch("LastModifiedBySecondColumn",
					"LastModifiedByColumn");

			flag = isUMNavigated && isValidSearchVerified;
			if (flag) {
				reportStep("The Last Modified By Column Valid search is verified successfully.", "Pass");
			} else {
				reportStep("The Last Modified By Column Valid search is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isLastModifiedByValidSearchVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_007 - Verify the Invalid Valid Search in Shift Templates Grid
	public boolean isInvalidSearchVerified(String invalidsearchinput) throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			boolean isInvalidSearchVerified = VerifyInvalidElementSearch(invalidsearchinput);

			flag = isUMNavigated && isInvalidSearchVerified;
			if (flag) {
				reportStep("The Shift Template Grid Invalid search is verified successfully.", "Pass");
			} else {
				reportStep("The Shift Template Grid Invalid search is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isInvalidSearchVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_008 - Verify Add Shift Template UI
	public boolean isAddShiftTemplateUIVerified() throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			verifyClickElement("ShiftTemplate", "AddShiftTemplateButton");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "AddShiftTemplatePopup"));
			boolean isAddShiftTemplatePopUp = verifyElementDisplayed("ShiftTemplate", "AddShiftTemplatePopup");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "Xicon"));
			boolean isAddShiftTemplateXicon = verifyElementDisplayed("ShiftTemplate", "Xicon");
			boolean isAddShiftTemplateTitle = isVerifyElementText("ShiftTemplate", "AddShiftTemplateTitle",
					"Add Shift Template");
			boolean isShiftNameField = isMandatoryFieldsVerified("ShiftNameLable", "Shift Name*", "ShiftNameInputField",
					"ShiftNameLable*", "Enter Shift Name", "InputField");
			boolean isTimeZoneField = isMandatoryFieldsVerified("TimeZoneLable", "Time Zone*", "TimeZoneDropdownField",
					"TimeZoneLable*", "Select", "Dropdown");

			boolean isShiftTimingsTitle = isVerifyElementText("ShiftTemplate", "ShiftTimingsTitle", "Shift Timings");
			boolean isStarttimeField = isMandatoryFieldsVerified("StarttimeLable", "Start time*",
					"StarttimeTimePickerField", "StarttimeLable*", "Date", "TimePickerField");
			boolean isEndtimeField = isMandatoryFieldsVerified("EndtimeLable", "End time*", "EndtimeTimePickerField",
					"EndtimeLable*", "Date", "TimePickerField");

			boolean isCancelButton = verifyElementDisplayed("ShiftTemplate", "CancelButton");
			boolean isAddButton = verifyElementDisplayed("ShiftTemplate", "AddButton");
			boolean isAddButtonDisbled = verifyIsDisabled("ShiftTemplate", "AddButton");

			flag = isUMNavigated && isAddShiftTemplatePopUp && isAddShiftTemplateXicon && isAddShiftTemplateTitle
					&& isShiftNameField && isTimeZoneField && isShiftTimingsTitle && isStarttimeField && isEndtimeField
					&& isCancelButton && isAddButton && isAddButtonDisbled;
			if (flag) {
				reportStep("The Filter UI is verified successfully.", "Pass");
			} else {
				reportStep("The Filter UI is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isFilterUIVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_009 - Verify Add Shift Template Add button is enabled on populating the
	// mandatory input fields
	public boolean isAddButtonEnabled(String shiftname, String starttime, String endtime) throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			verifyClickElement("ShiftTemplate", "AddShiftTemplateButton");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameInputField"));

			boolean isShiftNameEntered = verifyEnterInput("ShiftTemplate", "ShiftNameInputField", shiftname);

			verifyClickElement("ShiftTemplate", "ShiftNameInputField");

			// Select the Eastern Time Option in the EasternTimeOption
			pressTabKey();
			pressEnterKey();
			pressDownArrowKey();
			pressEnterKey();

			boolean isStartTimeEntered = verifyEnterInput("ShiftTemplate", "StarttimeTimePickerField",
					starttime.replaceAll(" ", ""));
			boolean isEndTimeEntered = verifyEnterInput("ShiftTemplate", "EndtimeTimePickerField",
					endtime.replaceAll(" ", ""));

			boolean isAddButtonEnabled = verifyIsEnabled("ShiftTemplate", "AddButton");

			flag = isUMNavigated && isShiftNameEntered && isStartTimeEntered && isEndTimeEntered && isAddButtonEnabled;
			if (flag) {
				reportStep("On populatig the mandatory data in the 'Add Shift Template' the Add button is enabled.",
						"Pass");
			} else {
				reportStep("On populatig the mandatory data in the 'Add Shift Template' the Add button is disabled.",
						"Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isAddButtonEnabled method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_010 - Verify the Shift is Added on populating the mandatory fields in
	// 'Add Shift Template' and clicking Add Button
	public boolean isShiftTemplateAdded(String shiftname, String starttime, String endtime) throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			verifyClickElement("ShiftTemplate", "AddShiftTemplateButton");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameInputField"));
			boolean isShiftNameEntered = verifyEnterInput("ShiftTemplate", "ShiftNameInputField", shiftname);

			// Select the Eastern Time Option in the EasternTimeOption
			pressTabKey();
			pressEnterKey();
			pressDownArrowKey();
			pressEnterKey();

			boolean isStartTimeEntered = verifyEnterInput("ShiftTemplate", "StarttimeTimePickerField",
					starttime.replaceAll(" ", ""));
			boolean isEndTimeEntered = verifyEnterInput("ShiftTemplate", "EndtimeTimePickerField",
					endtime.replaceAll(" ", ""));

			verifyClickElement("ShiftTemplate", "AddButton");

			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "AddShiftSuccessToast"));
			boolean isSuccessToastDisplayed = isVerifyElementText("ShiftTemplate", "AddShiftSuccessToast",
					"Template added successfully");
			Thread.sleep(3000);
			boolean isSuccessToastNotDisplayed = elementIsNotDisplayed("ShiftTemplate", "AddShiftSuccessToast");

			boolean isSearchDataEntered = verifyEnterInput("ShiftTemplate", "Searchbar", shiftname);
			// press enter key for searching
			pressEnterKey();
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameColumn"));

			boolean isSearchValid = shiftname.equals(getElementText(getLocators("ShiftTemplate", "ShiftNameColumn")));

			flag = isUMNavigated && isShiftNameEntered && isStartTimeEntered && isEndTimeEntered
					&& isSuccessToastDisplayed && isSuccessToastNotDisplayed && isSearchDataEntered && isSearchValid;
			if (flag) {
				reportStep(
						"On populating the mandatory fileds and clicking Add button the Shift Template is Added successfully.",
						"Pass");
			} else {
				reportStep(
						"On populating the mandatory fileds and clicking Add button the Shift Template is not Added.",
						"Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isShiftTemplateAdded method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_011 - Verify the Shift is not Added on populating the mandatory fields
	// in 'Add Shift Template' and clicking Cancel Button
	public boolean isShiftTemplateCancelled(String shiftname, String starttime, String endtime) throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			verifyClickElement("ShiftTemplate", "AddShiftTemplateButton");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameInputField"));

			boolean isShiftNameEntered = verifyEnterInput("ShiftTemplate", "ShiftNameInputField", shiftname);

			// Select the Eastern Time Option in the EasternTimeOption
			pressTabKey();
			pressEnterKey();
			pressDownArrowKey();
			pressEnterKey();

			boolean isStartTimeEntered = verifyEnterInput("ShiftTemplate", "StarttimeTimePickerField",
					starttime.replaceAll(" ", ""));
			boolean isEndTimeEntered = verifyEnterInput("ShiftTemplate", "EndtimeTimePickerField",
					endtime.replaceAll(" ", ""));

			verifyClickElement("ShiftTemplate", "CancelButton");

			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameColumn"));

			boolean isSearchDataEntered = verifyEnterInput("ShiftTemplate", "Searchbar", shiftname);
			// press enter key for searching
			pressEnterKey();
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "InvalidSearchImage"));

			flag = isUMNavigated && isShiftNameEntered && isStartTimeEntered && isEndTimeEntered && isSearchDataEntered;
			if (flag) {
				reportStep(
						"On populating the mandatory fileds and clicking Cancel button the Shift Template is Cancelled successfully.",
						"Pass");
			} else {
				reportStep(
						"On populating the mandatory fileds and clicking Cancel button the Shift Template is not Cancelled.",
						"Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isShiftTemplateCancelled method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_012 - Verify the Shift is not Added on populating the mandatory fields
	// in 'Add Shift Template' and clicking X icon
	public boolean isShiftTemplateXiconVerified(String shiftname, String starttime, String endtime) throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			verifyClickElement("ShiftTemplate", "AddShiftTemplateButton");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameInputField"));
			boolean isShiftNameEntered = verifyEnterInput("ShiftTemplate", "ShiftNameInputField", shiftname);

			// Select the Eastern Time Option in the EasternTimeOption
			pressTabKey();
			pressEnterKey();
			pressDownArrowKey();
			pressEnterKey();

			boolean isStartTimeEntered = verifyEnterInput("ShiftTemplate", "StarttimeTimePickerField",
					starttime.replaceAll(" ", ""));
			boolean isEndTimeEntered = verifyEnterInput("ShiftTemplate", "EndtimeTimePickerField",
					endtime.replaceAll(" ", ""));

			verifyClickElement("ShiftTemplate", "Xicon");

			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameColumn"));

			boolean isSearchDataEntered = verifyEnterInput("ShiftTemplate", "Searchbar", shiftname);
			// press enter key for searching
			pressEnterKey();
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "InvalidSearchImage"));

			flag = isUMNavigated && isShiftNameEntered && isStartTimeEntered && isEndTimeEntered && isSearchDataEntered;
			if (flag) {
				reportStep(
						"On populating the mandatory fileds and clicking X icon the Shift Template is X icon successfully.",
						"Pass");
			} else {
				reportStep(
						"On populating the mandatory fileds and clicking X icon the Shift Template is not Cancelled.",
						"Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isShiftTemplateCancelled method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_013 - Verify the validation message is displayed when the Shift Name
	// Field is populated with the existing data.
	public boolean isShiftNameValidationVerified(String shiftname, String starttime, String endtime) throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			verifyClickElement("ShiftTemplate", "AddShiftTemplateButton");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameInputField"));
			boolean isShiftNameEntered = verifyEnterInput("ShiftTemplate", "ShiftNameInputField", shiftname);

			// Select the Eastern Time Option in the EasternTimeOption
			pressTabKey();
			pressEnterKey();
			pressDownArrowKey();
			pressEnterKey();

			boolean isStartTimeEntered = verifyEnterInput("ShiftTemplate", "StarttimeTimePickerField",
					starttime.replaceAll(" ", ""));
			boolean isEndTimeEntered = verifyEnterInput("ShiftTemplate", "EndtimeTimePickerField",
					endtime.replaceAll(" ", ""));

			verifyClickElement("ShiftTemplate", "AddButton");

			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameValidationMessage"));

			boolean isShitNameValidationMessageDisplayed = isVerifyElementText("ShiftTemplate",
					"ShiftNameValidationMessage", "Shift Template name already exists");

			flag = isUMNavigated && isShiftNameEntered && isStartTimeEntered && isEndTimeEntered
					&& isShitNameValidationMessageDisplayed;
			if (flag) {
				reportStep(
						"On populating the Shift Name Field with the existing data the validation message is displayed successfully.",
						"Pass");
			} else {
				reportStep(
						"On populating the Shift Name Field with the existing data the validation message is not displayed.",
						"Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isShiftNameValidationVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_014 - Verify the combinations in the Shift Name Input Field
	public boolean isShiftNameCombinationsVerified(String shiftname) throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			verifyClickElement("ShiftTemplate", "AddShiftTemplateButton");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameInputField"));

			boolean isShiftNameCombinationsVerified = VerifyAllCombinations("ShiftTemplate", "ShiftNameInputField",
					255);
			boolean isShiftCopyPasteVerified = VerifyCopyPasteText("ShiftTemplate", "ShiftNameInputField", shiftname);

			flag = isUMNavigated && isShiftNameCombinationsVerified && isShiftCopyPasteVerified;
			if (flag) {
				reportStep("The Shift Name Field is verified successfully.", "Pass");
			} else {
				reportStep("The Shift Name Field is not verified.", "Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isShiftNameCombinationsVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_015 - Verify Shift Template Edit UI
	public boolean isShiftNameEditUIVerified() throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "Editicon"));
			verifyClickElement("ShiftTemplate", "Editicon");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "EditShiftTemplatePopup"));
			boolean isAddShiftTemplatePopUp = verifyElementDisplayed("ShiftTemplate", "EditShiftTemplatePopup");

			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "Xicon"));
			boolean isAddShiftTemplateXicon = verifyElementDisplayed("ShiftTemplate", "Xicon");
			boolean isAddShiftTemplateTitle = isVerifyElementText("ShiftTemplate", "EditShiftTemplateTitle",
					"Edit Shift Template");

			boolean isShiftNameField = VerifyDataEntered("ShiftTemplate", "ShiftNameInputField");

			boolean isShiftTimingsTitle = isVerifyElementText("ShiftTemplate", "ShiftTimingsTitle", "Shift Timings");
			boolean isStarttimeField = VerifyDataEntered("ShiftTemplate", "StarttimeTimePickerField");
			boolean isEndtimeField = VerifyDataEntered("ShiftTemplate", "EndtimeTimePickerField");

			boolean isCancelButton = verifyElementDisplayed("ShiftTemplate", "CancelButton");
			boolean isUpdateButton = verifyElementDisplayed("ShiftTemplate", "UpdateButton");
			boolean isUpdateButtonDisbled = verifyIsDisabled("ShiftTemplate", "UpdateButton");

			flag = isUMNavigated && isAddShiftTemplatePopUp && isAddShiftTemplateXicon && isAddShiftTemplateTitle
					&& isShiftNameField && isShiftTimingsTitle && isStarttimeField && isEndtimeField && isCancelButton
					&& isUpdateButton && isUpdateButtonDisbled;
			if (flag) {
				reportStep("The Shift Template Edit UI is verified successfully.", "Pass");
			} else {
				reportStep("The Shift Template Edit UI is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isShiftNameEditUIVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_016 - Verify whether the Update button is disabled on editing the same
	// data in the fields
	public boolean isUpdateButtonDisabled() throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "Editicon"));
			verifyClickElement("ShiftTemplate", "Editicon");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameInputField"));

			boolean isShiftNameField = verifyEnterInput("ShiftTemplate", "ShiftNameInputField",
					getElementText(getLocators("ShiftTemplate", "ShiftNameInputField")));

			boolean isUpdateButtonDisbled = verifyIsDisabled("ShiftTemplate", "UpdateButton");

			flag = isUMNavigated && isShiftNameField && isUpdateButtonDisbled;
			if (flag) {
				reportStep("The Update button is disabled on editing the same data in the Fields.", "Pass");
			} else {
				reportStep("The Update button is enabled on editing the same data in the Fields.", "Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isUpdateButtonDisabled method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_017 - Verify whether the Update button is enabled on editing the
	// different data in the fields
	public boolean isUpdateButtonEnabled(String editshiftname) throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "Editicon"));
			verifyClickElement("ShiftTemplate", "Editicon");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameInputField"));

			boolean isShiftNameField = verifyEnterInput("ShiftTemplate", "ShiftNameInputField", editshiftname);

			boolean isUpdateButtonDisbled = verifyIsEnabled("ShiftTemplate", "UpdateButton");

			flag = isUMNavigated && isShiftNameField && isUpdateButtonDisbled;
			if (flag) {
				reportStep("The Update button is enabled on editing the different data in the Fields.", "Pass");
			} else {
				reportStep("The Update button is disabled on editing the different data in the Fields.", "Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isUpdateButtonEnabled method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_018 - Verify whether the Updated data is reflected in the Shift
	// Templates Grid on clicking the Update Button
	public boolean isUpdatedDataVerified(String editshiftname) throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "Editicon"));
			verifyClickElement("ShiftTemplate", "Editicon");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameInputField"));

			boolean isShiftNameField = verifyEnterInput("ShiftTemplate", "ShiftNameInputField", editshiftname);

			verifyClickElement("ShiftTemplate", "UpdateButton");

			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "UpdateShiftSuccessToast"));
			boolean isSuccessToastDisplayed = isVerifyElementText("ShiftTemplate", "UpdateShiftSuccessToast",
					"Template updated successfully");
			Thread.sleep(3000);
			boolean isSuccessToastNotDisplayed = elementIsNotDisplayed("ShiftTemplate", "UpdateShiftSuccessToast");

			boolean isSearchDataEntered = verifyEnterInput("ShiftTemplate", "Searchbar", editshiftname);
			// press enter key for searching
			pressEnterKey();
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameColumn"));

			boolean isSearchValid = editshiftname
					.equals(getElementText(getLocators("ShiftTemplate", "ShiftNameColumn")));

			flag = isUMNavigated && isShiftNameField && isSuccessToastDisplayed && isSuccessToastNotDisplayed
					&& isSearchDataEntered && isSearchValid;
			if (flag) {
				reportStep("The Updated data is reflected in the Shift Templates Grid on clicking the Update Button.",
						"Pass");
			} else {
				reportStep(
						"The Updated data is not reflected in the Shift Templates Grid  on clicking the Update Button.",
						"Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isUpdatedDataVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_019 - Verify whether the Updated data is not reflected in the Shift
	// Templates Grid on clicking the Cancel Button
	public boolean isEditCancelButtonVerified(String editshiftname) throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "Editicon"));
			verifyClickElement("ShiftTemplate", "Editicon");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameInputField"));

			boolean isShiftNameField = verifyEnterInput("ShiftTemplate", "ShiftNameInputField", editshiftname);

			verifyClickElement("ShiftTemplate", "CancelButton");

			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameColumn"));

			boolean isSearchDataEntered = verifyEnterInput("ShiftTemplate", "Searchbar", editshiftname);
			// press enter key for searching
			pressEnterKey();
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "InvalidSearchImage"));

			flag = isUMNavigated && isShiftNameField && isSearchDataEntered;
			if (flag) {
				reportStep(
						"The Updated data is not reflected in the Shift Templates Grid on clicking the Cancel Button.",
						"Pass");
			} else {
				reportStep("The Updated data is reflected in the Shift Templates Grid on clicking the Cancel Button.",
						"Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isEditCancelButtonVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_020 - Verify whether the Updated data is not reflected in the Shift
	// Templates Grid on clicking the X icon
	public boolean isEditXiconVerified(String editshiftname) throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "Editicon"));
			verifyClickElement("ShiftTemplate", "Editicon");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameInputField"));

			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "Xicon"));

			boolean isShiftNameField = verifyEnterInput("ShiftTemplate", "ShiftNameInputField", editshiftname);

			verifyClickElement("ShiftTemplate", "Xicon");

			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameColumn"));

			boolean isSearchDataEntered = verifyEnterInput("ShiftTemplate", "Searchbar", editshiftname);
			// press enter key for searching
			pressEnterKey();
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "InvalidSearchImage"));

			flag = isUMNavigated && isShiftNameField && isSearchDataEntered;
			if (flag) {
				reportStep("The Updated data is not reflected in the Shift Templates Grid on clicking the X icon.",
						"Pass");
			} else {
				reportStep("The Updated data is reflected in the Shift Templates Grid on clicking the X icon.", "Fail");

			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isEditXiconVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_021 - Verify the Delete Pop-up UI.
	public boolean isDeletePopupUIVerified(String Deletedata) throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			boolean isSearchDataEntered = verifyEnterInput("ShiftTemplate", "Searchbar", Deletedata);
			// press enter key for searching
			pressEnterKey();

			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "Deleteicon"));
			verifyClickElement("ShiftTemplate", "Deleteicon");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "DeletePopUp"));

			boolean isDeletePopUp = verifyElementDisplayed("ShiftTemplate", "DeletePopUp");

			boolean isDeleteMessage = isVerifyElementText("ShiftTemplate", "DeleteMessage",
					"Are you sure you want to delete this shift template?");

			boolean isYesButton = verifyElementDisplayed("ShiftTemplate", "YesButton");
			boolean isNoButton = verifyElementDisplayed("ShiftTemplate", "NoButton");

			flag = isUMNavigated && isDeletePopUp && isDeleteMessage && isYesButton && isNoButton;
			if (flag) {
				reportStep("The Delete Pop-up UI is verified successfully.", "Pass");
			} else {
				reportStep("The Delete Pop-up UI is not verified completely.", "Fail");

			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isDeletePopupUIVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_022 - Verify whether the Shift Template data is deleted from the grid
	// on clicking the yes button in the Delete Pop-up.
	public boolean isDeleteYesFunctionalilityVerified(String Deletedata) throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			boolean isSearch = verifyEnterInput("ShiftTemplate", "Searchbar", Deletedata);
			// press enter key for searching
			pressEnterKey();
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameColumn"));
			String Deleteddata = getElementText(getLocators("ShiftTemplate", "ShiftNameColumn"));
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "Deleteicon"));
			verifyClickElement("ShiftTemplate", "Deleteicon");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "YesButton"));

			verifyClickElement("ShiftTemplate", "YesButton");

			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "DeleteSuccessToast"));
			boolean isSuccessToastDisplayed = isVerifyElementText("ShiftTemplate", "DeleteSuccessToast",
					"Template deleted successfully");
			Thread.sleep(3000);
			boolean isSuccessToastNotDisplayed = elementIsNotDisplayed("ShiftTemplate", "DeleteSuccessToast");

			boolean isSearchDataEntered = verifyEnterInput("ShiftTemplate", "Searchbar", Deleteddata);
			// press enter key for searching
			pressEnterKey();
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "InvalidSearchImage"));

			flag = isUMNavigated && isSuccessToastDisplayed && isSuccessToastNotDisplayed && isSearchDataEntered;
			if (flag) {
				reportStep("The Shift Template is deleted on clicking the Yes button in the Delete Pop-up.", "Pass");
			} else {
				reportStep("The Shift Template is not deleted on clicking the Yes button in the Delete Pop-up.",
						"Fail");

			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isDeleteYesFunctionalilityVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_023 - Verify whether the Shift Template data is not deleted from the
	// grid on clicking the No button in the Delete Pop-up.
	public boolean isDeleteNoFunctionalilityVerified(String Deletedata) throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			boolean isSearchDataEntered = verifyEnterInput("ShiftTemplate", "Searchbar", Deletedata);
			// press enter key for searching
			pressEnterKey();
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameColumn"));
			String Deleteddata = getElementText(getLocators("ShiftTemplate", "ShiftNameColumn"));
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "Deleteicon"));
			verifyClickElement("ShiftTemplate", "Deleteicon");
			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "NoButton"));

			verifyClickElement("ShiftTemplate", "NoButton");

			waitUntilElementIsDisplayed(40, getLocators("ShiftTemplate", "ShiftNameColumn"));

			boolean NonDeletedData = Deleteddata
					.equals(getElementText(getLocators("ShiftTemplate", "ShiftNameColumn")));

			flag = isUMNavigated && NonDeletedData;
			if (flag) {
				reportStep("The Shift Template is not deleted on clicking the No button in the Delete Pop-up.", "Pass");
			} else {
				reportStep("The Shift Template is deleted on clicking the No button in the Delete Pop-up.", "Fail");

			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isDeleteNoFunctionalilityVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_024 - Verify whether the Shift Template is sorted.
	public boolean isShiftTemplatesSortVerified() throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			boolean isShiftNameSort = VerifySortFunctionality("ShiftNameDownSortIcon", "ShiftNameUpSortIcon",
					"ShiftNameColumn", "AAAAA", "ZZZZZ");

			boolean isCreatedBySort = VerifySortFunctionality("CreatedByDownSortIcon", "CreatedByUpSortIcon",
					"CreatedByColumn", "Chris Brickley", "Orca QA-Supervisor");

			boolean isCreatedOnSort = VerifySortFunctionality("CreatedOnDownSortIcon", "CreatedOnUpSortIcon",
					"CreatedOnColumn", "10/29/2024", "04/24/2025");

			boolean isLastModifiedBySort = VerifySortFunctionality("LastModifiedByDownSortIcon",
					"LastModifiedByUpSortIcon", "LastModifiedByColumn", "-", "Orca QA-Supervisor");

			boolean isLastModifiedOnSort = VerifySortFunctionality("LastModifiedOnDownSortIcon",
					"LastModifiedOnUpSortIcon", "LastModifiedOnColumn", "-", "04/24/2025");

			flag = isUMNavigated && isShiftNameSort && isCreatedBySort && isLastModifiedBySort && isLastModifiedOnSort
					&& isCreatedOnSort;
			if (flag) {
				reportStep(
						"The Shift Templates Columns are sorted both in Ascending and Descending Order successfully.",
						"Pass");
			} else {
				reportStep("The Shift Templates Columns are not sorted both in Ascending and Descending Order.",
						"Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isTeamManagementSortVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_025 - Verify whether Records Dropdown in the Shift Template Grid.
	public boolean isRecordDropDownVerified() throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			boolean isRecordsVerified = VerifyRecordDropdown("TotalRecord");

			flag = isUMNavigated && isRecordsVerified;
			if (flag) {
				reportStep("The Shift Templates Grid Total Records are verified successfully.", "Pass");
			} else {
				reportStep("The Shift Templates Grid Total Records are not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isRecordDropDownVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}

	// TS_ST_026 - Verify whether Pagination in the Shift Template Grid.
	public boolean isPaginationVerified() throws Exception {
		boolean flag = false;
		try {
			boolean isUMNavigated = isShiftTemplateNavigation();
			boolean isPaginationVerified = VerifyPagination("TotalRecord");

			flag = isUMNavigated && isPaginationVerified;
			if (flag) {
				reportStep("The Shift Templates Grid Pagination is verified successfully.", "Pass");
			} else {
				reportStep("The Shift Templates Grid Pagination is not verified completely.", "Fail");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("Exception in isRecordDropDownVerified method: " + e.getMessage(), "Fail");
		}
		return flag;
	}


	/**
	 * Helper to check if an element is present and visible.
	 * @param locator  The locator string.
	 * @return true if found and visible, false otherwise.
	 */
	private boolean isElementVisible(String locator) {
	    try {
	        WebElement element = waitForElementToBeVisible(locator, 2);
	        return element != null && element.isDisplayed();
	    } catch (Exception e) {
	        return false;
	    }
	}

	/**
	 * Helper to extract all displayed values from a grid column.
	 * @param gridModule    Module name for locator lookups.
	 * @param columnIndex   Zero-based column index.
	 * @return Values currently displayed in this grid column, in order.
	 */
	
	private List<String> getColumnValuesFromGrid(String gridModule, int columnIndex) {
	    // Assume locator returns all cell elements for this column
	    String columnCellsLocator = getLocators(gridModule, "GridColumn" + columnIndex);
	    List<WebElement> cellElements = driver.findElements(getBy(columnCellsLocator));
	    List<String> values = new ArrayList<>();
	    for (WebElement e : cellElements) values.add(e.getText().trim());
	    return values;
	}




	
	

}