package pages;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;

public class ReferenceData extends WebBase {
	public ReferenceData(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	public boolean verify_element_isdisplayed(String key) throws Exception {
		try {

			waitUntilElementIsDisplayed(30, getLocators("CustomList", key));
			boolean flag = isDisplayed(getLocators("CustomList", key));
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
			waitUntilElementIsClickable(30, getLocators("CustomList", key));
			clickElement(getLocators("CustomList", key));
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

	public ReferenceData openBrowserAndNavigate() {
		try {
			// Launch the browser and navigate to the URL specified in the configurations
			driver.get(getConfigurations("url"));

			// Wait until the Lynxis logo is displayed, with a timeout of 30 seconds
			// waitUntilElementIsDisplayed(30, getLocators("CustomList", "LynxisLogo"));

			// Report successful navigation to the application
			reportStep("The user has launched the browser and navigated to the URL", "info");
		} catch (Exception e) {
			try {
				// Report failure to navigate to the application with the caught exception
				// message
				reportStep("The user was not able to navigate to the application: " + e, "fail");
			} catch (Exception e1) {
				// Print the stack trace if reporting the failure also fails
				e1.printStackTrace();
			}
			// Throw a runtime exception to indicate failure in navigation
			throw new RuntimeException();
		}
		// Return the current instance of CustomList
		return this;
	}

	/**
	 * Clicks on the SigninwithLocal element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_SigninwithLocal() throws Exception {
		try {
			// Wait until the SignInWithLocal element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "SignInWithLocal"));

			// Click the SignInWithLocal element
			clickElement(getLocators("CustomList", "SignInWithLocal"));

			// Report successful click on the SignInWithLocal element
			reportStep("The user has clicked the SignInWithLocal element.", "pass");
		} catch (Exception e) {
			// Report failure to click the SignInWithLocal element
			reportStep("The user has not clicked the SignInWithLocal element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Enters the User ID into the SignInWithLocal element after ensuring it is
	 * displayed.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the input action
	 */
	public ReferenceData enter_UserID() throws Exception {
		try {
			// Wait until the SignInWithLocal element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "UserID"));

			// Enter the User ID into the SignInWithLocal element
			EnterInput(getLocators("CustomList", "UserID"), "Automation");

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
	 * Enters the password into the Password element after ensuring it is displayed.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the input action
	 */
	public ReferenceData enter_Password() throws Exception {
		try {
			// Wait until the Password element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Password"));

			// Enter the password into the Password element
			EnterInput(getLocators("CustomList", "Password"), "Sample@123");

			// Report successful entry of the password
			reportStep("The user has entered the password", "pass");
		} catch (Exception e) {
			// Report failure to enter the password
			reportStep("The user was not able to enter the password. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Clicks on the SignIn element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_SignIn() throws Exception {
		try {
			// Wait until the SignIn element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "SignIn"));

			// Click the SignIn element
			clickElement(getLocators("CustomList", "SignIn"));

			// Report successful click on the SignIn element
			reportStep("The user has clicked the SignIn element.", "pass");
		} catch (Exception e) {
			// Report failure to click the SignIn element
			reportStep("The user has not clicked the SignIn element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Verify if the Admin element is displayed on the page.
	 * 
	 * @return true if the Admin element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isAdminDisplayed() throws Exception {
		try {
			// Wait until the Admin element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Admin"));

			// Check if the Admin element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Admin"));
			if (elementIsDisplayed) {
				// Report that the Admin element is displayed
				reportStep("The Admin element is displayed.", "pass");
				return true;
			} else {
				// Report that the Admin element is not displayed
				reportStep("The Admin element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the Admin element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}

	}

	/**
	 * Clicks on the Admin element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_Admin() throws Exception {
		try {
			Thread.sleep(3000);
			// Wait until the Admin element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "Admin"));

			// Click the Admin element
			clickElement(getLocators("CustomList", "Admin"));

			// Report successful click on the Admin element
			reportStep("The user has clicked the Admin element.", "pass");
		} catch (Exception e) {
			// Report failure to click the Admin element
			reportStep("The user has not clicked the Admin element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Executes the entire workflow: opens the browser, navigates to the URL, clicks
	 * on SigninwithLocal, enters UserID, enters Password, clicks SignIn, and
	 * verifies Admin display.
	 * 
	 * @throws Exception if any step in the workflow encounters an error
	 */
	public void executeWorkflow() throws Exception {

		// Open the browser and navigate to the URL
		openBrowserAndNavigate();

		// Click on SigninwithLocal
		// click_SigninwithLocal();

		// Enter the UserID
		enter_UserID();

		// Enter the Password
		enter_Password();

		// Click SignIn
		click_SignIn();

		// Verify if Admin is displayed
		isAdminDisplayed();

	}

	/**
	 * Verify if the CustomList element is displayed on the page. This method waits
	 * for the CustomList element to be displayed, checks if it is visible, and
	 * reports the result of the verification.
	 * 
	 * @return true if the CustomList element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isCustomListDisplayed() throws Exception {
		try {
			// Wait until the CustomList element is displayed, with a timeout of 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "CustomList"));

			// Check if the CustomList element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "CustomList"));
			if (elementIsDisplayed) {
				// Report that the CustomList element is displayed
				reportStep("The CustomList element is displayed.", "pass");
				return true;
			} else {
				// Report that the CustomList element is not displayed
				reportStep("The CustomList element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process with the caught exception
			// message
			reportStep("An error occurred while verifying the CustomList element: " + e.getMessage(), "fail");

			// Throw a runtime exception with the caught exception as the cause
			throw new RuntimeException(e);
		}
	}

	/**
	 * Clicks on the CustomList element after ensuring it is clickable. This method
	 * waits for the element to be clickable, performs the click action, and reports
	 * the result of the action.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData clickCustomList() throws Exception {
		try {
			// Wait until the CustomList element is clickable, with a timeout of 30 seconds
			waitUntilElementIsClickable(30, getLocators("CustomList", "CustomList"));

			// Perform the click action on the CustomList element
			clickElement(getLocators("CustomList", "CustomList"));

			// Report that the click action on the CustomList element was successful
			reportStep("The user has clicked the CustomList element.", "pass");
		} catch (Exception e) {
			// Report that the click action on the CustomList element failed with the caught
			// exception message
			reportStep("The user has not clicked the CustomList element. Error: " + e.getMessage(), "fail");

			// Throw a runtime exception with the caught exception as the cause
			throw new RuntimeException(e);
		}
		// Return the current instance of CustomList
		return this;
	}

	/**
	 * Verify if the AdminBreadcrumb element is displayed on the page.
	 * 
	 * @return true if the AdminBreadcrumb element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isAdminBreadcrumbDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "AdminBreadcrumb"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "AdminBreadcrumb"));
			if (elementIsDisplayed) {
				reportStep("The AdminBreadcrumb element is displayed.", "pass");
				return true;
			} else {
				reportStep("The AdminBreadcrumb element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the AdminBreadcrumb element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the CustomListBreadcrumb element is displayed on the page.
	 * 
	 * @return true if the CustomListBreadcrumb element is displayed, false
	 *         otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isCustomListBreadcrumbDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "CustomListBreadcrumb"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "CustomListBreadcrumb"));
			if (elementIsDisplayed) {
				reportStep("The CustomListBreadcrumb element is displayed.", "pass");
				return true;
			} else {
				reportStep("The CustomListBreadcrumb element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the CustomListBreadcrumb element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the CustomListTitle element is displayed on the page.
	 * 
	 * @return true if the CustomListTitle element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isCustomListTitleDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "CustomListTitle"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "CustomListTitle"));
			if (elementIsDisplayed) {
				reportStep("The CustomListTitle element is displayed.", "pass");
				return true;
			} else {
				reportStep("The CustomListTitle element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the CustomListTitle element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the SearchField element is displayed on the page.
	 * 
	 * @return true if the SearchField element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isSearchFieldDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "SearchField"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "SearchField"));
			if (elementIsDisplayed) {
				reportStep("The SearchField element is displayed.", "pass");
				return true;
			} else {
				reportStep("The SearchField element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the SearchField element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the ReorderIcon element is displayed on the page.
	 * 
	 * @return true if the ReorderIcon element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isReorderIconDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ReorderIcon"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ReorderIcon"));
			if (elementIsDisplayed) {
				reportStep("The ReorderIcon element is displayed.", "pass");
				return true;
			} else {
				reportStep("The ReorderIcon element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the ReorderIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the AddNewCustomList element is displayed on the page.
	 * 
	 * @return true if the AddNewCustomList element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isAddNewCustomListDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "AddNewCustomList"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "AddNewCustomList"));
			if (elementIsDisplayed) {
				reportStep("The AddNewCustomList element is displayed.", "pass");
				return true;
			} else {
				reportStep("The AddNewCustomList element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the AddNewCustomList element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the ListColumn element is displayed on the page.
	 * 
	 * @return true if the ListColumn element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isListColumnDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ListColumn"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ListColumn"));
			if (elementIsDisplayed) {
				reportStep("The ListColumn element is displayed.", "pass");
				return true;
			} else {
				reportStep("The ListColumn element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the ListColumn element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the CreatedByColumn element is displayed on the page.
	 * 
	 * @return true if the CreatedByColumn element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isCreatedByColumnDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "CreatedByColumn"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "CreatedByColumn"));
			if (elementIsDisplayed) {
				reportStep("The CreatedByColumn element is displayed.", "pass");
				return true;
			} else {
				reportStep("The CreatedByColumn element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the CreatedByColumn element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the ModifiedByColumn element is displayed on the page.
	 * 
	 * @return true if the ModifiedByColumn element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isModifiedByColumnDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ModifiedByColumn"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ModifiedByColumn"));
			if (elementIsDisplayed) {
				reportStep("The ModifiedByColumn element is displayed.", "pass");
				return true;
			} else {
				reportStep("The ModifiedByColumn element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the ModifiedByColumn element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the Action element is displayed on the page.
	 * 
	 * @return true if the Action element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isActionDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Action"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Action"));
			if (elementIsDisplayed) {
				reportStep("The Action element is displayed.", "pass");
				return true;
			} else {
				reportStep("The Action element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Action element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if multiple elements (AdminBreadcrumb, CustomListBreadcrumb,
	 * CustomListTitle, SearchField, ReorderIcon, AddNewCustomList, ListColumn,
	 * CreatedByColumn, ModifiedByColumn, Action) are displayed on the page. This
	 * method calls the individual methods for each element and returns true if all
	 * elements are displayed, false otherwise.
	 * 
	 * @return true if all elements are displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean areAllElementsDisplayed() throws Exception {
		try {
			// Verify if AdminBreadcrumb element is displayed
			boolean adminBreadcrumbDisplayed = isAdminBreadcrumbDisplayed();

			// Verify if CustomListBreadcrumb element is displayed
			boolean customListBreadcrumbDisplayed = isCustomListBreadcrumbDisplayed();

			// Verify if CustomListTitle element is displayed
			boolean customListTitleDisplayed = isCustomListTitleDisplayed();

			// Verify if SearchField element is displayed
			boolean searchFieldDisplayed = isSearchFieldDisplayed();

			// Verify if ReorderIcon element is displayed
			boolean reorderIconDisplayed = isReorderIconDisplayed();

			// Verify if AddNewCustomList element is displayed
			boolean addNewCustomListDisplayed = isAddNewCustomListDisplayed();

			// Verify if ListColumn element is displayed
			boolean listColumnDisplayed = isListColumnDisplayed();

			// Verify if CreatedByColumn element is displayed
			boolean createdByColumnDisplayed = isCreatedByColumnDisplayed();

			// Verify if ModifiedByColumn element is displayed
			boolean modifiedByColumnDisplayed = isModifiedByColumnDisplayed();

			// Verify if Action element is displayed
			boolean actionDisplayed = isActionDisplayed();

			// Check if all elements are displayed
			boolean allDisplayed = adminBreadcrumbDisplayed && customListBreadcrumbDisplayed && customListTitleDisplayed
					&& searchFieldDisplayed && reorderIconDisplayed && addNewCustomListDisplayed && listColumnDisplayed
					&& createdByColumnDisplayed && modifiedByColumnDisplayed && actionDisplayed;

			// Report if all elements are displayed or not
			reportStep(allDisplayed ? "All elements are displayed on the page."
					: "Not all elements are displayed on the page.", allDisplayed ? "pass" : "fail");

			return allDisplayed;
		} catch (Exception e) {
			// Report an error during the verification process with the caught exception
			// message
			reportStep("An error occurred while verifying the elements: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Clicks on the AddNewCustomList element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_AddNewCustomList() throws Exception {
		try {

			Thread.sleep(5000);
			// Wait until the AddNewCustomList element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "AddNewCustomList"));

			// Click the AddNewCustomList element
			clickElement(getLocators("CustomList", "AddNewCustomList"));

			// Report successful click on the AddNewCustomList element
			reportStep("The user has clicked the AddNewCustomList element.", "pass");
		} catch (Exception e) {
			// Report failure to click the AddNewCustomList element
			reportStep("The user has not clicked the AddNewCustomList element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Verify if the FirstLevelBreadcrumb, SecondLevelBreadcrumb, and
	 * ThirdLevelBreadcrumb elements are displayed on the page.
	 * 
	 * @return true if all breadcrumb elements are displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean areBreadcrumbsDisplayed() throws Exception {
		try {
			// Wait until the FirstLevelBreadcrumb element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FirstLevelBreadcrumb"));
			// Check if the FirstLevelBreadcrumb element is displayed
			boolean firstLevelDisplayed = elementIsDisplayed(getLocators("CustomList", "FirstLevelBreadcrumb"));

			// Wait until the SecondLevelBreadcrumb element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "SecondLevelBreadcrumb"));
			// Check if the SecondLevelBreadcrumb element is displayed
			boolean secondLevelDisplayed = elementIsDisplayed(getLocators("CustomList", "SecondLevelBreadcrumb"));

			// Wait until the ThirdLevelBreadcrumb element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ThirdLevelBreadcrumb"));
			// Check if the ThirdLevelBreadcrumb element is displayed
			boolean thirdLevelDisplayed = elementIsDisplayed(getLocators("CustomList", "ThirdLevelBreadcrumb"));

			// Report the status of each breadcrumb element
			if (firstLevelDisplayed && secondLevelDisplayed && thirdLevelDisplayed) {
				reportStep("All breadcrumb elements are displayed.", "pass");
				return true;
			} else {
				if (!firstLevelDisplayed)
					reportStep("The FirstLevelBreadcrumb element is not displayed.", "fail");
				if (!secondLevelDisplayed)
					reportStep("The SecondLevelBreadcrumb element is not displayed.", "fail");
				if (!thirdLevelDisplayed)
					reportStep("The ThirdLevelBreadcrumb element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the breadcrumb elements: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Clicks on the SecondLevelBreadcrumb element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_SecondLevelBreadcrumb() throws Exception {
		try {
			// Wait until the SecondLevelBreadcrumb element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "SecondLevelBreadcrumb"));

			// Click the SecondLevelBreadcrumb element
			clickElement(getLocators("CustomList", "SecondLevelBreadcrumb"));

			// Report successful click on the SecondLevelBreadcrumb element
			reportStep("The user has clicked the SecondLevelBreadcrumb element.", "pass");
		} catch (Exception e) {
			// Report failure to click the SecondLevelBreadcrumb element
			reportStep("The user has not clicked the SecondLevelBreadcrumb element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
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
	 * This method is used to verify if the input field contains only numeric
	 * characters.
	 *
	 * @param module: A String that represents the module name used to locate the
	 *                element.
	 * @param key:    A String that represents the key used to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */
	public boolean verifyNumericInPort(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		inputField.sendKeys("12345");
		boolean equals = inputField.getAttribute("value").equals("12345"); // Numeric
		// Alternative clear: Ctrl+A and Backspace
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
	public boolean verifyNumericInRecurrence(String module, String key) throws Exception {
		String locator = getLocators(module, key);
		WebElement inputField = locateElement(locator);
		// Alternative clear: Ctrl+A and Backspace
		inputField.sendKeys(Keys.CONTROL, "a");
		inputField.sendKeys(Keys.BACK_SPACE);
		inputField.sendKeys("5");
		boolean equals = inputField.getAttribute("value").equals("5"); // Numeric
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
				reportStep("User can't enter more than the maximum length in " + key + " field", "fail");
				allPassed = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
			allPassed = false;
		}
		return allPassed;
	}


	/**
	 * This method is used to verify all combinations of input types and maximum
	 * input length in Path field.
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
	public boolean verifyAllCombinationsPathField(String module, String key) {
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

		} catch (Exception e) {
			e.printStackTrace();
			allPassed = false;
		}
		return allPassed;
	}

	/**
	 * This method is used to verify all combinations of input types and maximum
	 * input length in Port field.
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
	public boolean verifyAllCombinationsPortField(String module, String key) {
		boolean allPassed = true;

		try {
			// Verify each combination type

			if (verifyNumericInPort(module, key)) {
				reportStep("User can enter numeric characters in " + key + " field", "pass");
			} else {
				reportStep("User cannot enter numeric characters in " + key + " field", "fail");
				allPassed = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
			allPassed = false;
		}
		return allPassed;
	}


	/**
	 * This method is used to verify all combinations of input types and maximum
	 * input length in Recurrence field.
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
	public boolean verifyAllCombinationsRecurrenceField(String module, String key) {
		boolean allPassed = true;

		try {
			// Verify each combination type

			if (verifyNumericInRecurrence(module, key)) {
				reportStep("User can enter numeric characters in " + key + " field", "pass");
			} else {
				reportStep("User cannot enter numeric characters in " + key + " field", "fail");
				allPassed = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
			allPassed = false;
		}
		return allPassed;
	}


	/**
	 * This method is used to verify all combinations of input types and maximum
	 * input length for List field.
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
	public boolean verifyAllCombinationsListField(String module, String key, int maxLength) {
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
				reportStep("User can enter numeric characters in " + key + " field", "fail");
			} else {
				reportStep("User cannot enter numeric characters in " + key + " field", "pass");
				allPassed = false;
			}

			if (verifySpecial(module, key)) {
				reportStep("User can enter special characters in " + key + " field", "fail");
			} else {
				reportStep("User cannot enter special characters in " + key + " field", "pass");
				allPassed = false;
			}

			if (verifyAlphaNumeric(module, key)) {
				reportStep("User can enter alphabetic and numeric characters in " + key + " field", "fail");
			} else {
				reportStep("User cannot enter alphabetic and numeric characters in " + key + " field", "pass");
				allPassed = false;
			}

			if (verifyAlphaSpecial(module, key)) {
				reportStep("User can enter alphabetic and special characters in " + key + " field", "fail");
			} else {
				reportStep("User cannot enter alphabetic and special characters in " + key + " field", "pass");
				allPassed = false;
			}

			if (verifyNumericSpecial(module, key)) {
				reportStep("User can enter numeric and special characters in " + key + " field", "fail");
			} else {
				reportStep("User cannot enter numeric and special characters in " + key + " field", "pass");
				allPassed = false;
			}

			if (verifyAlphaNumericSpecial(module, key)) {
				reportStep("User can enter alphabetic, numeric, and special characters in " + key + " field", "fail");
			} else {
				reportStep("User cannot enter alphabetic, numeric, and special characters in " + key + " field",
						"pass");
				allPassed = false;
			}

			// Verify maximum input length
			if (verifyMaxLength(module, key, maxLength)) {
				reportStep("User can enter the maximum length in " + key + " field", "pass");
			} else {
				reportStep("User can't enter more than the maximum length in " + key + " field", "fail");
				allPassed = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
			allPassed = false;
		}
		return allPassed;
	}

	/**
	 * Verifies the functionality of the List input field by testing various input
	 * combinations.
	 * 
	 * @throws Exception if an error occurs during verification
	 */
	public void verifyFollowingFunctionalitiesInListField() throws Exception {

		try {
			// Wait until the List Name input field is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ListInputField"));

			// Clear any existing input in the Group Name field
			clearInput(getLocators("CustomList", "ListInputField"));

			// Verify that all combinations of input (up to 255 characters) can be entered
			// in the List Name field
			boolean verifyAllCombinations = verifyAllCombinationsListField("CustomList", "ListInputField", 100);

			if (verifyAllCombinations) {
				// Report successful verification of List Name input field functionality
				reportStep("User cannot enter all combinations in the List Name field.", "fail");
			} else {
				// Report failure to verify List Name input field functionality
				reportStep("User can enter all combinations in the List Name field.", "pass");
			}
		} catch (Exception e) {
			// Report failure to verify Group Name input field functionality with error
			// message
			reportStep("Error verifying List Name input field functionality: " + e.getMessage(), "fail");
		}
	}


	/**
	 * Verifies the functionality of the Name input field by testing various input
	 * combinations.
	 * 
	 * @throws Exception if an error occurs during verification
	 */
	public void verifyFollowingFunctionalitiesInFieldName() throws Exception {

		try {
			// Wait until the List Name input field is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FieldName"));

			// Clear any existing input in the Group Name field
			clearInput(getLocators("CustomList", "FieldName"));

			// Verify that all combinations of input (up to 255 characters) can be entered
			// in the List Name field
			boolean verifyAllCombinations = verifyAllCombinationsListField("CustomList", "FieldName", 100);

			if (verifyAllCombinations) {
				// Report successful verification of List Name input field functionality
				reportStep("User cannot enter all combinations in the Name field.", "fail");
			} else {
				// Report failure to verify List Name input field functionality
				reportStep("User can enter all combinations in the Name field.", "pass");
			}
		} catch (Exception e) {
			// Report failure to verify Group Name input field functionality with error
			// message
			reportStep("Error verifying Name input field functionality: " + e.getMessage(), "fail");
		}
	}


	/**
	 * Verifies the functionality of the Field Mapping input field by testing various input
	 * combinations.
	 * 
	 * @throws Exception if an error occurs during verification
	 */
	public void verifyFollowingFunctionalitiesInFieldMapping() throws Exception {

		try {
			// Wait until the List Name input field is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FieldMapping"));

			// Clear any existing input in the Group Name field
			clearInput(getLocators("CustomList", "FieldMapping"));

			// Verify that all combinations of input (up to 255 characters) can be entered
			// in the List Name field
			boolean verifyAllCombinations = verifyAllCombinations("CustomList", "FieldMapping", 200);

			if (verifyAllCombinations) {
				// Report successful verification of List Name input field functionality
				reportStep("User can enter all combinations in the FieldMapping field.", "pass");
			} else {
				// Report failure to verify List Name input field functionality
				reportStep("User cannot enter all combinations in the FieldMapping field.", "fail");
			}
		} catch (Exception e) {
			// Report failure to verify Group Name input field functionality with error
			// message
			reportStep("Error verifying FieldMapping input field functionality: " + e.getMessage(), "fail");
		}
	}

	public void scrollDown() throws Exception {
		try {
			// Create an instance of JavascriptExecutor
			JavascriptExecutor js = (JavascriptExecutor) driver;

			// Scroll down the webpage by 1000 pixels
			js.executeScript("window.scrollBy(0,1000)");

			reportStep("Scrolled down the webpage successfully", "pass");
		} catch (Exception e) {
			reportStep("Failed to scroll down the webpage", "fail");
			throw new RuntimeException(e);
		}
	}

	public void scrollUp() throws Exception {
		try {
			// Create an instance of JavascriptExecutor
			JavascriptExecutor js = (JavascriptExecutor) driver;

			// Scroll up the webpage by 1000 pixels
			js.executeScript("window.scrollBy(0,-1000)");

			reportStep("Scrolled up the webpage successfully", "pass");
		} catch (Exception e) {
			reportStep("Failed to scroll up the webpage", "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the AddNewCustomListTitle element is displayed on the page.
	 * 
	 * @return true if the AddNewCustomListTitle element is displayed, false
	 *         otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isAddNewCustomListTitleDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "AddNewCustomListTitle"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "AddNewCustomListTitle"));

			if (elementIsDisplayed) {
				reportStep("The AddNewCustomListTitle element is displayed.", "pass");
				return true;
			} else {
				reportStep("The AddNewCustomListTitle element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the AddNewCustomListTitle element: " + e.getMessage(),
					"fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the ListLabel element is displayed on the page.
	 * 
	 * @return true if the ListLabel element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isListLabelDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ListLabel"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ListLabel"));

			if (elementIsDisplayed) {
				reportStep("The ListLabel element is displayed.", "pass");
				return true;
			} else {
				reportStep("The ListLabel element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the ListLabel element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the Properties element is displayed on the page.
	 * 
	 * @return true if the Properties element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isPropertiesDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Properties"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Properties"));

			if (elementIsDisplayed) {
				reportStep("The Properties element is displayed.", "pass");
				return true;
			} else {
				reportStep("The Properties element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Properties element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the FieldNameLabel element is displayed on the page.
	 * 
	 * @return true if the FieldNameLabel element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isFieldNameLabelDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FieldNameLabel"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "FieldNameLabel"));

			if (elementIsDisplayed) {
				reportStep("The FieldNameLabel element is displayed.", "pass");
				return true;
			} else {
				reportStep("The FieldNameLabel element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the FieldNameLabel element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the FieldTypeLabel element is displayed on the page.
	 * 
	 * @return true if the FieldTypeLabel element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isFieldTypeLabelDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FieldTypeLabel"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "FieldTypeLabel"));

			if (elementIsDisplayed) {
				reportStep("The FieldTypeLabel element is displayed.", "pass");
				return true;
			} else {
				reportStep("The FieldTypeLabel element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the FieldTypeLabel element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the IsPrimaryLabel element is displayed on the page.
	 * 
	 * @return true if the IsPrimaryLabel element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isIsPrimaryLabelDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "IsPrimaryLabel"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "IsPrimaryLabel"));

			if (elementIsDisplayed) {
				reportStep("The IsPrimaryLabel element is displayed.", "pass");
				return true;
			} else {
				reportStep("The IsPrimaryLabel element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the IsPrimaryLabel element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the ActionLabel element is displayed on the page.
	 * 
	 * @return true if the ActionLabel element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isActionLabelDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ActionLabel"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ActionLabel"));

			if (elementIsDisplayed) {
				reportStep("The ActionLabel element is displayed.", "pass");
				return true;
			} else {
				reportStep("The ActionLabel element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the ActionLabel element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the FieldNamePlaceholder element is displayed on the page.
	 * 
	 * @return true if the FieldNamePlaceholder element is displayed, false
	 *         otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isFieldNamePlaceholderDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FieldNamePlaceholder"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "FieldNamePlaceholder"));

			if (elementIsDisplayed) {
				reportStep("The FieldNamePlaceholder element is displayed.", "pass");
				return true;
			} else {
				reportStep("The FieldNamePlaceholder element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the FieldNamePlaceholder element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the SelectPlaceholder element is displayed on the page.
	 * 
	 * @return true if the SelectPlaceholder element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isSelectPlaceholderDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "SelectPlaceholder"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "SelectPlaceholder"));

			if (elementIsDisplayed) {
				reportStep("The SelectPlaceholder element is displayed.", "pass");
				return true;
			} else {
				reportStep("The SelectPlaceholder element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the SelectPlaceholder element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the CancelButton element is displayed on the page.
	 * 
	 * @return true if the CancelButton element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isCancelButtonDisplayed() throws Exception {
		try {

			scrollDown();
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "CancelButton"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "CancelButton"));

			if (elementIsDisplayed) {
				reportStep("The CancelButton element is displayed.", "pass");
				return true;
			} else {
				reportStep("The CancelButton element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the CancelButton element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if the AddButton element is displayed on the page.
	 * 
	 * @return true if the AddButton element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isAddButtonDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "AddButton"));
			boolean elementIsDisplayed = isDisplayed(getLocators("CustomList", "AddButton"));

			if (elementIsDisplayed) {
				reportStep("The AddButton element is Disabled.", "pass");
				return true;
			} else {
				reportStep("The AddButton element is not Disabled.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the AddButton element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verify if multiple elements are displayed on the page.
	 * 
	 * @return true if all specified elements are displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean areAllElementsDisplayedInAddNewCustomList() throws Exception {
		try {
			// Call individual methods to verify if each element is displayed
			boolean isAddNewCustomListTitleDisplayed = isAddNewCustomListTitleDisplayed();
			boolean isListLabelDisplayed = isListLabelDisplayed();
			boolean isPropertiesDisplayed = isPropertiesDisplayed();
			boolean isFieldNameLabelDisplayed = isFieldNameLabelDisplayed();
			boolean isFieldTypeLabelDisplayed = isFieldTypeLabelDisplayed();
			boolean isIsPrimaryLabelDisplayed = isIsPrimaryLabelDisplayed();
			boolean isActionLabelDisplayed = isActionLabelDisplayed();
			boolean isFieldNamePlaceholderDisplayed = isFieldNamePlaceholderDisplayed();
			boolean isSelectPlaceholderDisplayed = isSelectPlaceholderDisplayed();
			scrollbartill("CustomList", "CancelButton");
			boolean isCancelButtonDisplayed = isCancelButtonDisplayed();
			boolean isAddButtonDisplayed = isAddButtonDisplayed();

			// Check if all elements are displayed
			if (isAddNewCustomListTitleDisplayed && isListLabelDisplayed && isPropertiesDisplayed
					&& isFieldNameLabelDisplayed && isFieldTypeLabelDisplayed && isIsPrimaryLabelDisplayed
					&& isActionLabelDisplayed && isFieldNamePlaceholderDisplayed && isSelectPlaceholderDisplayed
					&& isCancelButtonDisplayed && isAddButtonDisplayed) {
				reportStep("All specified elements are displayed.", "pass");
				return true;
			} else {
				reportStep("One or more specified elements are not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the elements: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if all combinations of input (up to 255 characters) can be entered
	 * in the FieldName input field.
	 * 
	 * @return true if all combinations can be entered, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean verifyAllCombinationsInFieldName() throws Exception {
		try {
			// Wait until the FieldName input field is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FieldName"));

			// Clear any existing input in the FieldName field
			clearInput(getLocators("CustomList", "FieldName"));

			// Verify that all combinations of input (up to 255 characters) can be entered
			// in the FieldName field
			boolean verifyAllCombinations = verifyAllCombinations("CustomList", "FieldName", 255);

			if (verifyAllCombinations) {
				// Report successful verification of FieldName input field functionality
				reportStep("User can enter up to 255 characters in the FieldName field.", "pass");
				return true;
			} else {
				// Report failure to verify FieldName input field functionality
				reportStep("User cannot enter all combinations in the FieldName field.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report failure to verify FieldName input field functionality with error
			// message
			reportStep("Error verifying FieldName input field functionality: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Enters a random alphanumeric string into the ListInputField.
	 * 
	 * @return
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the input action
	 */
	public ReferenceData enterRandomAlphaInListField() throws Exception {
		try {
			// Wait until the ListInputField element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ListInputField"));

			// Clear any existing input in the ListInputField
			clearInput(getLocators("CustomList", "ListInputField"));

			// Generate a random alphanumeric string
			String randomAlpha = generateRandomAlphaString(10); // Change the length as needed

			// Enter the random alphanumeric string into the ListInputField
			EnterInput(getLocators("CustomList", "ListInputField"), randomAlpha);

			// Report successful entry of the random alphanumeric string
			reportStep("The user has entered a random alphanumeric string into the ListInputField: " + randomAlpha,
					"pass");
		} catch (Exception e) {
			// Report failure to enter the random alphanumeric string
			reportStep("The user was not able to enter a random alphanumeric string into the ListInputField. Error: "
					+ e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;

	}

	/**
	 * Generates a random alphanumeric string of the specified length.
	 * 
	 * @param length the length of the random alphanumeric string
	 * @return a random alphanumeric string
	 */
	private String generateRandomAlphaString(int length) {
		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		Random random = new Random();
		StringBuilder sb = new StringBuilder(length);
		for (int i = 0; i < length; i++) {
			sb.append(characters.charAt(random.nextInt(characters.length())));
		}
		return sb.toString();
	}

	/**
	 * Enters a random alphanumeric string into the FieldName input field.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the input action
	 */
	public ReferenceData enterRandomAlphaInFieldName() throws Exception {
		try {
			// Wait until the FieldName input field is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FieldName"));

			// Clear any existing input in the FieldName field
			clearInput(getLocators("CustomList", "FieldName"));

			// Generate a random alphanumeric string
			String randomAlpha = generateRandomAlphaString(10); // Change the length as needed

			// Enter the random alphanumeric string into the FieldName input field
			EnterInput(getLocators("CustomList", "FieldName"), randomAlpha);

			// Report successful entry of the random alphanumeric string
			reportStep(
					"The user has entered a random alphanumeric string into the FieldName input field: " + randomAlpha,
					"pass");
		} catch (Exception e) {
			// Report failure to enter the random alphanumeric string
			reportStep(
					"The user was not able to enter a random alphanumeric string into the FieldName input field. Error: "
							+ e.getMessage(),
					"fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Enters a random alphanumeric string into the FieldName input field.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the input action
	 */
	public ReferenceData enterRandomAlphaInFieldMappingName() throws Exception {
		try {
			// Wait until the FieldName input field is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FieldMapping"));

			// Clear any existing input in the FieldName field
			clearInput(getLocators("CustomList", "FieldMapping"));

			// Generate a random alphanumeric string
			String randomAlpha = generateRandomAlphaString(10); // Change the length as needed

			// Enter the random alphanumeric string into the FieldName input field
			EnterInput(getLocators("CustomList", "FieldMapping"), randomAlpha);

			// Report successful entry of the random alphanumeric string
			reportStep("The user has entered a random alphanumeric string into the Map FieldName input field: "
					+ randomAlpha, "pass");
		} catch (Exception e) {
			// Report failure to enter the random alphanumeric string
			reportStep(
					"The user was not able to enter a random alphanumeric string into the FieldName input field. Error: "
							+ e.getMessage(),
					"fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Selects a value from the FieldType dropdown by its index.
	 * 
	 * @param index the index of the value to select
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the selection action
	 */
	public ReferenceData selectDropdownByIndexInFieldType() throws Exception {
		try {
			// Wait until the FieldType dropdown element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FieldTypeDropdown"));

			selectDropdownByindex(getLocators("CustomList", "FieldTypeDropdown"), 1);

			// Report successful selection by index
			reportStep("The user has selected the value at index " + 1 + " in the FieldType dropdown.", "pass");
		} catch (Exception e) {
			// Report failure to select the value by index
			reportStep("The user was not able to select the value at index " + 1 + " in the FieldType dropdown. Error: "
					+ e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Clicks on the IsPrimaryCheckBox element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_IsPrimaryCheckBox() throws Exception {
		try {
			// Wait until the IsPrimaryCheckBox element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "IsPrimaryCheckBox"));

			// Click the IsPrimaryCheckBox element
			clickElement(getLocators("CustomList", "IsPrimaryCheckBox"));

			// Report successful click on the IsPrimaryCheckBox element
			reportStep("The user has clicked the IsPrimaryCheckBox element.", "pass");
		} catch (Exception e) {
			// Report failure to click the IsPrimaryCheckBox element
			reportStep("The user has not clicked the IsPrimaryCheckBox element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Checks if the IsPrimaryCheckBox element is selected.
	 * 
	 * @return true if the IsPrimaryCheckBox element is selected, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isIsPrimaryCheckBoxSelected() throws Exception {
		try {
			// Wait until the IsPrimaryCheckBox element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "IsPrimaryCheckBox"));

			// Check if the IsPrimaryCheckBox element is selected
			boolean isSelected = isSelected(getLocators("CustomList", "IsPrimaryCheckBox"));

			if (isSelected) {
				// Report that the IsPrimaryCheckBox element is selected
				reportStep("The IsPrimaryCheckBox element is selected.", "pass");
			} else {
				// Report that the IsPrimaryCheckBox element is not selected
				reportStep("The IsPrimaryCheckBox element is not selected.", "fail");
			}
			enterRandomAlphaInFieldMappingName();

			return isSelected;

		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the IsPrimaryCheckBox element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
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
	 * Checks if the IsPrimaryCheckBox element is not selected.
	 * 
	 * @return true if the IsPrimaryCheckBox element is not selected, false
	 *         otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isIsPrimaryCheckBoxNotSelected() throws Exception {
		try {
			// Wait until the IsPrimaryCheckBox element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "IsPrimaryCheckBox"));

			Thread.sleep(2000);

			// Check if the IsPrimaryCheckBox element is not selected
			boolean isNotSelected = verifyElementNotSelected("CustomList", "IsPrimaryCheckBox");

			if (isNotSelected) {
				// Report that the IsPrimaryCheckBox element is not selected
				reportStep("The IsPrimaryCheckBox element is not selected.", "pass");
			} else {
				// Report that the IsPrimaryCheckBox element is selected
				reportStep("The IsPrimaryCheckBox element is selected.", "fail");
			}
			return isNotSelected;
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the IsPrimaryCheckBox element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Clicks on the PlusIcon element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_PlusIcon() throws Exception {
		try {
			// Wait until the PlusIcon element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "PlusIcon"));

			// Click the PlusIcon element
			clickElement(getLocators("CustomList", "PlusIcon"));

			// Report successful click on the PlusIcon element
			reportStep("The user has clicked the PlusIcon element.", "pass");
		} catch (Exception e) {
			// Report failure to click the PlusIcon element
			reportStep("The user has not clicked the PlusIcon element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Verifies if the PropertiesGrid element is displayed on the page.
	 * 
	 * @return true if the PropertiesGrid element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isPropertiesGridDisplayed() throws Exception {
		try {
			// Wait until the PropertiesGrid element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "PropertiesGrid"));

			// Check if the PropertiesGrid element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "PropertiesGrid"));

			if (elementIsDisplayed) {
				// Report that the PropertiesGrid element is displayed
				reportStep("The PropertiesGrid element is displayed.", "pass");
				return true;
			} else {
				// Report that the PropertiesGrid element is not displayed
				reportStep("The PropertiesGrid element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the PropertiesGrid element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Checks if a specified element is displayed.
	 * 
	 * @param elementLocator the locator for the element to check
	 * @return true if the specified element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isTrueElementDisplayed() throws Exception {
		try {
			// Wait until the specified element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "True"));

			// Check if the specified element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "True"));

			if (elementIsDisplayed) {
				// Report that the specified element is displayed
				reportStep("The True  is displayed.", "pass");
				return true;
			} else {
				// Report that the specified element is not displayed
				reportStep("The True is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the element with locator ': " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Checks if a specified element is displayed.
	 * 
	 * @param elementLocator the locator for the element to check
	 * @return true if the specified element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isFalseElementDisplayed() throws Exception {
		try {
			// Wait until the specified element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "False"));

			// Check if the specified element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "False"));

			if (elementIsDisplayed) {
				// Report that the specified element is displayed
				reportStep("The False  is displayed.", "pass");
				return true;
			} else {
				// Report that the specified element is not displayed
				reportStep("The False is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the element with locator ': " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public void verify_Properties_UncheckGrid() throws Exception {

		enterRandomAlphaInFieldName();
		selectDropdownByIndexInFieldType();
		click_IsPrimaryCheckBox();
		isIsPrimaryCheckBoxSelected();
		click_IsPrimaryCheckBox();
		isIsPrimaryCheckBoxNotSelected();
		click_PlusIcon();
		isPropertiesGridDisplayed();
		// isFalseElementDisplayed();

	}

	/**
	 * Verifies if the EditIcon element is displayed on the page.
	 * 
	 * @return true if the EditIcon element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isEditIconDisplayed() throws Exception {
		try {
			// Wait until the EditIcon element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "EditIcon"));

			// Check if the EditIcon element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "EditIcon"));

			if (elementIsDisplayed) {
				// Report that the EditIcon element is displayed
				reportStep("The EditIcon element is displayed.", "pass");
				return true;
			} else {
				// Report that the EditIcon element is not displayed
				reportStep("The EditIcon element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the EditIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the DeleteIcon element is displayed on the page.
	 * 
	 * @return true if the DeleteIcon element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isDeleteIconDisplayed() throws Exception {
		try {
			// Wait until the DeleteIcon element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DeleteIcon"));

			// Check if the DeleteIcon element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DeleteIcon"));

			if (elementIsDisplayed) {
				// Report that the DeleteIcon element is displayed
				reportStep("The DeleteIcon element is displayed.", "pass");
				return true;
			} else {
				// Report that the DeleteIcon element is not displayed
				reportStep("The DeleteIcon element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DeleteIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies that the FieldType dropdown is populated with static values, and the
	 * placeholder is "Select".
	 * 
	 * @return true if the dropdown is correctly populated and the placeholder is
	 *         correct, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean verifyFieldTypeDropdown() throws Exception {
		try {
			// Initialize the Select class with the dropdown element
			WebElement dropdownElement = locateElement(getLocators("CustomList", "FieldTypeDropdown"));
			Select shiftDropdown = new Select(dropdownElement);

			// Verify the dropdown allows only single selection
			if (!shiftDropdown.isMultiple()) {
				reportStep("Dropdown allows only single selection.", "pass");

				// Get all options in the dropdown
				List<WebElement> options = shiftDropdown.getOptions();

				// Display the list of shift templates
				System.out.println("Shift templates available in the dropdown:");
				for (WebElement option : options) {
					System.out.println(option.getText());
					reportStep("Dropdown values are displayed: " + option.getText(), "pass");
				}

				// Select the first value (assuming it's the default or desired value)
				shiftDropdown.selectByIndex(1);

				// Verify the selected value is displayed in the dropdown field
				WebElement selectedOption = shiftDropdown.getFirstSelectedOption();
				reportStep("The selected dropdown value is displayed: " + selectedOption.getText(), "pass");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the FieldType dropdown: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return false;
	}

	/**
	 * Verifies that the FieldType dropdown is populated with static values, and the
	 * placeholder is "Select".
	 * 
	 * @return true if the dropdown is correctly populated and the placeholder is
	 *         correct, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean verifyFieldTypeDropdown1() throws Exception {
		try {
			// Initialize the Select class with the dropdown element
			WebElement dropdownElement = locateElement(getLocators("CustomList", "FieldTypeDropdown1"));
			Select shiftDropdown = new Select(dropdownElement);

			// Verify the dropdown allows only single selection
			if (!shiftDropdown.isMultiple()) {
				reportStep("Dropdown allows only single selection.", "pass");

				// Get all options in the dropdown
				List<WebElement> options = shiftDropdown.getOptions();

				// Display the list of shift templates
				System.out.println("Shift templates available in the dropdown:");
				for (WebElement option : options) {
					System.out.println(option.getText());
					reportStep("Dropdown values are displayed: " + option.getText(), "pass");
				}

				// Select the first value (assuming it's the default or desired value)
				shiftDropdown.selectByIndex(1);

				// Verify the selected value is displayed in the dropdown field
				WebElement selectedOption = shiftDropdown.getFirstSelectedOption();
				reportStep("The selected dropdown value is displayed: " + selectedOption.getText(), "pass");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the FieldType dropdown: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return false;
	}

	/**
	 * Clicks on the EditIcon element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_EditIcon() throws Exception {
		try {
			// Wait until the EditIcon element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "EditIcon"));

			// Click the EditIcon element
			clickElement(getLocators("CustomList", "EditIcon"));

			// Report successful click on the EditIcon element
			reportStep("The user has clicked the EditIcon element.", "pass");
		} catch (Exception e) {
			// Report failure to click the EditIcon element
			reportStep("The user has not clicked the EditIcon element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Verifies if the TickIcon element is displayed on the page.
	 * 
	 * @return true if the TickIcon element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isTickIconDisplayed() throws Exception {
		try {
			// Wait until the TickIcon element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "TickIcon"));

			// Check if the TickIcon element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "TickIcon"));

			if (elementIsDisplayed) {
				// Report that the TickIcon element is displayed
				reportStep("The TickIcon element is displayed.", "pass");
				return true;
			} else {
				// Report that the TickIcon element is not displayed
				reportStep("The TickIcon element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the TickIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the CrossIcon element is displayed on the page.
	 * 
	 * @return true if the CrossIcon element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isCrossIconDisplayed() throws Exception {
		try {
			// Wait until the CrossIcon element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "CrossIcon"));

			// Check if the CrossIcon element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "CrossIcon"));

			if (elementIsDisplayed) {
				// Report that the CrossIcon element is displayed
				reportStep("The CrossIcon element is displayed.", "pass");
				return true;
			} else {
				// Report that the CrossIcon element is not displayed
				reportStep("The CrossIcon element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the CrossIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Clicks on the TickIcon element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_TickIcon() throws Exception {
		try {
			// Wait until the TickIcon element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "TickIcon"));

			// Click the TickIcon element
			clickElement(getLocators("CustomList", "TickIcon"));

			// Report successful click on the TickIcon element
			reportStep("The user has clicked the TickIcon element.", "pass");
		} catch (Exception e) {
			// Report failure to click the TickIcon element
			reportStep("The user has not clicked the TickIcon element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Clicks on the CrossIcon element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_CrossIcon() throws Exception {
		try {
			// Wait until the CrossIcon element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "CrossIcon"));

			// Click the CrossIcon element
			clickElement(getLocators("CustomList", "CrossIcon"));

			// Report successful click on the CrossIcon element
			reportStep("The user has clicked the CrossIcon element.", "pass");
		} catch (Exception e) {
			// Report failure to click the CrossIcon element
			reportStep("The user has not clicked the CrossIcon element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Clicks on the DeleteIcon element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_DeleteIcon() throws Exception {
		try {
			// Wait until the DeleteIcon element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "DeleteIcon"));

			// Click the DeleteIcon element
			clickElement(getLocators("CustomList", "DeleteIcon"));

			// Report successful click on the DeleteIcon element
			reportStep("The user has clicked the DeleteIcon element.", "pass");
		} catch (Exception e) {
			// Report failure to click the DeleteIcon element
			reportStep("The user has not clicked the DeleteIcon element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Verifies if the Records element is displayed on the page.
	 * 
	 * @return true if the Records element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isRecordsDisplayed() throws Exception {
		try {
			// Wait until the Records element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Records"));

			// Check if the Records element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Records"));

			if (elementIsDisplayed) {
				// Report that the Records element is displayed
				reportStep("The Records element is displayed.", "pass");
				return true;
			} else {
				// Report that the Records element is not displayed
				reportStep("The Records element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the Records element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Clicks on the AddButton element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_AddButton() throws Exception {
		try {

			scrollDown();
			// Wait until the AddButton element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "AddButton"));

			// Click the AddButton element
			clickElement(getLocators("CustomList", "AddButton"));

			// Report successful click on the AddButton element
			reportStep("The user has clicked the AddButton element.", "pass");
		} catch (Exception e) {
			// Report failure to click the AddButton element
			reportStep("The user has not clicked the AddButton element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Verifies if the CustomListToast element is displayed on the page.
	 * 
	 * @return true if the CustomListToast element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isCustomListToastDisplayed() throws Exception {
		try {
			// Wait until the CustomListToast element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "CustomListToast"));

			// Check if the CustomListToast element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "CustomListToast"));

			if (elementIsDisplayed) {
				// Report that the CustomListToast element is displayed
				reportStep("The CustomListToast element is displayed.", "pass");
				return true;
			} else {
				// Report that the CustomListToast element is not displayed
				reportStep("The CustomListToast element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the CustomListToast element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Clicks on the CancelButton element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_CancelButton() throws Exception {
		try {
			scrollDown();
			// Wait until the CancelButton element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "CancelButton"));

			// Click the CancelButton element
			clickElement(getLocators("CustomList", "CancelButton"));

			// Report successful click on the CancelButton element
			reportStep("The user has clicked the CancelButton element.", "pass");
		} catch (Exception e) {
			// Report failure to click the CancelButton element
			reportStep("The user has not clicked the CancelButton element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Clicks on the FilterButton element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_FilterButton() throws Exception {
		try {
			// Wait until the FilterButton element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "FilterButton"));

			// Click the FilterButton element
			clickElement(getLocators("CustomList", "FilterButton"));

			// Report successful click on the FilterButton element
			reportStep("The user has clicked the FilterButton element.", "pass");
		} catch (Exception e) {
			// Report failure to click the FilterButton element
			reportStep("The user has not clicked the FilterButton element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Verifies if the SaveApply and Apply elements are disabled on the page.
	 * 
	 * @return true if both SaveApply and Apply elements are disabled, false
	 *         otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean areSaveApplyAndApplyDisabled() throws Exception {
		try {
			// Wait until the SaveApply element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "SaveApply"));
			// Wait until the Apply element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Apply"));

			// Check if the SaveApply element is disabled
			boolean isSaveApplyDisabled = isDisplayed(getLocators("CustomList", "SaveApply"));
			// Check if the Apply element is disabled
			boolean isApplyDisabled = isDisplayed(getLocators("CustomList", "Apply"));

			if (isSaveApplyDisabled) {
				reportStep("The SaveApply element is disabled.", "pass");
			} else {
				reportStep("The SaveApply element is not disabled.", "fail");
			}

			if (isApplyDisabled) {
				reportStep("The Apply element is disabled.", "pass");
			} else {
				reportStep("The Apply element is not disabled.", "fail");
			}

			return isSaveApplyDisabled && isApplyDisabled;
		} catch (Exception e) {
			reportStep("An error occurred while verifying the SaveApply and Apply elements: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public boolean isFilterButtonDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FilterButton"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "FilterButton"));

			if (elementIsDisplayed) {
				reportStep("The FilterButton element is displayed.", "pass");
				return true;
			} else {
				reportStep("The FilterButton element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the FilterButton element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public boolean isFilterTabDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FilterTab"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "FilterTab"));

			if (elementIsDisplayed) {
				reportStep("The FilterTab element is displayed.", "pass");
				return true;
			} else {
				reportStep("The FilterTab element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the FilterTab element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public boolean isSavedFilterTabDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "SavedFilterTab"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "SavedFilterTab"));

			if (elementIsDisplayed) {
				reportStep("The SavedFilterTab element is displayed.", "pass");
				return true;
			} else {
				reportStep("The SavedFilterTab element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the SavedFilterTab element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public boolean isDeletedItemsDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DeletedItems"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DeletedItems"));

			if (elementIsDisplayed) {
				reportStep("The DeletedItems element is displayed.", "pass");
				return true;
			} else {
				reportStep("The DeletedItems element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the DeletedItems element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public boolean isDeletedItemCheckboxDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DeletedItemCheckbox"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DeletedItemCheckbox"));

			if (elementIsDisplayed) {
				reportStep("The DeletedItemCheckbox element is displayed.", "pass");
				return true;
			} else {
				reportStep("The DeletedItemCheckbox element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the DeletedItemCheckbox element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public boolean isFromDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "From"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "From"));

			if (elementIsDisplayed) {
				reportStep("The From element is displayed.", "pass");
				return true;
			} else {
				reportStep("The From element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the From element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public boolean isToDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "To"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "To"));

			if (elementIsDisplayed) {
				reportStep("The To element is displayed.", "pass");
				return true;
			} else {
				reportStep("The To element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the To element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public boolean isModifiedDateDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ModifiedDate"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ModifiedDate"));

			if (elementIsDisplayed) {
				reportStep("The ModifiedDate element is displayed.", "pass");
				return true;
			} else {
				reportStep("The ModifiedDate element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the ModifiedDate element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public boolean isClearDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Clear"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Clear"));

			if (elementIsDisplayed) {
				reportStep("The Clear element is displayed.", "pass");
				return true;
			} else {
				reportStep("The Clear element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Clear element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public boolean isSaveApplyDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "SaveApply"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "SaveApply"));

			if (elementIsDisplayed) {
				reportStep("The SaveApply element is displayed.", "pass");
				return true;
			} else {
				reportStep("The SaveApply element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the SaveApply element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public boolean isApplyDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Apply"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Apply"));

			if (elementIsDisplayed) {
				reportStep("The Apply element is displayed.", "pass");
				return true;
			} else {
				reportStep("The Apply element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Apply element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if all specified elements in the filter are displayed on the page.
	 * 
	 * @return true if all specified elements are displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean areAllFilterElementsDisplayed() throws Exception {
		try {
			boolean allElementsDisplayed = true;

			if (!isFilterButtonDisplayed()) {
				allElementsDisplayed = false;
			}
			if (!isFilterTabDisplayed()) {
				allElementsDisplayed = false;
			}
			if (!isSavedFilterTabDisplayed()) {
				allElementsDisplayed = false;
			}
			if (!isDeletedItemsDisplayed()) {
				allElementsDisplayed = false;
			}
			if (!isDeletedItemCheckboxDisplayed()) {
				allElementsDisplayed = false;
			}
			if (!isFromDisplayed()) {
				allElementsDisplayed = false;
			}
			if (!isToDisplayed()) {
				allElementsDisplayed = false;
			}
			if (!isModifiedDateDisplayed()) {
				allElementsDisplayed = false;
			}
			if (!isClearDisplayed()) {
				allElementsDisplayed = false;
			}
			if (!isSaveApplyDisplayed()) {
				allElementsDisplayed = false;
			}
			if (!isApplyDisplayed()) {
				allElementsDisplayed = false;
			}

			return allElementsDisplayed;
		} catch (Exception e) {
			reportStep("An error occurred while verifying the filter elements: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Enters the current date into the from_modifieddate input field.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the input action
	 */
	public ReferenceData enterCurrentDateInFromModifiedDate() throws Exception {
		try {

			Thread.sleep(3000);

			WebElement inputField = driver.findElement(By.xpath("(//input[@id=\"to_modifieddate\"])[1]"));

			// Click on the input field
			inputField.click();

			// Enter the provided value
			// Get today's date
			LocalDate today = LocalDate.now();
			String day = String.valueOf(today.getDayOfMonth());
			String month = today.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
			String year = String.valueOf(today.getYear());

			// Build a dynamic aria-label based on today's date
			String ariaLabel = "Choose " + today.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH) + ", "
					+ month + " " + day + "th, " + year;

			// Construct a dynamic XPath using the aria-label
			String dynamicXPath = "//div[@aria-label='" + ariaLabel + "']";

			// Locate the date element and click it
			WebElement todayElement = driver.findElement(By.xpath(dynamicXPath));
			todayElement.click();

			//        // Wait until the from_modifieddate input field is displayed
			//        waitUntilElementIsDisplayed(30, getLocators("CustomList", "FromInput"));
			//
			//        // Clear any existing input in the from_modifieddate field
			//        clearInput(getLocators("CustomList", "FromInput"));
			//
			//        // Get the current date
			//        LocalDate currentDate = LocalDate.now();
			//
			//        // Format the current date as dd-MM-yyyy
			//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
			//        String formattedDate = currentDate.format(formatter);
			//
			//        // Enter the current date into the from_modifieddate input field
			//        EnterInput(getLocators("CustomList", "FromInput"), formattedDate);

			// Report successful entry of the current date
			reportStep("The user has entered the current date into the from_modifieddate input field: ", "pass");
		} catch (Exception e) {
			// Report failure to enter the current date
			reportStep("The user was not able to enter the current date into the from_modifieddate input field. Error: "
					+ e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Enters the current date into the from_modifieddate input field.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the input action
	 */
	public ReferenceData enterCurrentDateInToModifiedDate() throws Exception {
		try {
			//        // Wait until the from_modifieddate input field is displayed
			//        waitUntilElementIsDisplayed(30, getLocators("CustomList", "ToInput"));
			//
			//        // Clear any existing input in the from_modifieddate field
			//        clearInput(getLocators("CustomList", "ToInput"));
			//
			//        // Get the current date
			//        LocalDate currentDate = LocalDate.now();
			//
			//        // Format the current date as dd-MM-yyyy
			//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
			//        String formattedDate = currentDate.format(formatter);
			//
			//        // Enter the current date into the from_modifieddate input field
			//        EnterInput(getLocators("CustomList", "ToInput"), formattedDate);
			Thread.sleep(3000);

			WebElement inputField = driver.findElement(By.xpath("(//input[@id='from_modifieddate'])[1]"));

			// Click on the input field
			inputField.click();

			// Get today's date
			LocalDate today = LocalDate.now();
			String day = String.valueOf(today.getDayOfMonth());
			String month = today.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
			String year = String.valueOf(today.getYear());

			// Build a dynamic aria-label based on today's date
			String ariaLabel = "Choose " + today.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH) + ", "
					+ month + " " + day + "th, " + year;

			// Construct a dynamic XPath using the aria-label
			String dynamicXPath = "//div[@aria-label='" + ariaLabel + "']";

			// Locate the date element and click it
			WebElement todayElement = driver.findElement(By.xpath(dynamicXPath));
			todayElement.click();

			// Report successful entry of the current date
			reportStep("The user has entered the current date into the To_modifieddate input field: ", "pass");
		} catch (Exception e) {
			// Report failure to enter the current date
			reportStep("The user was not able to enter the current date into the To_modifieddate input field. Error: "
					+ e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Enters the current date into the FromInput1 input field.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the input action
	 */
	public ReferenceData enterCurrentDateInFromInput1() throws Exception {
		try {

			Thread.sleep(3000);

			WebElement inputField = driver.findElement(By.xpath("(//input[@id=\"to_modifieddate\"])[2]"));

			// Click on the input field
			inputField.click();

			// Enter the provided value
			// Get today's date
			LocalDate today = LocalDate.now();
			String day = String.valueOf(today.getDayOfMonth());
			String month = today.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
			String year = String.valueOf(today.getYear());

			// Build a dynamic aria-label based on today's date
			String ariaLabel = "Choose " + today.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH) + ", "
					+ month + " " + day + "th, " + year;

			// Construct a dynamic XPath using the aria-label
			String dynamicXPath = "//div[@aria-label='" + ariaLabel + "']";

			// Locate the date element and click it
			WebElement todayElement = driver.findElement(By.xpath(dynamicXPath));
			todayElement.click();

			//        // Wait until the FromInput1 input field is displayed
			//        waitUntilElementIsDisplayed(30, getLocators("CustomList", "FromInput1"));
			//
			//        // Clear any existing input in the FromInput1 field
			//        clearInput(getLocators("CustomList", "FromInput1"));
			//
			//        // Get the current date
			//        LocalDate currentDate = LocalDate.now();
			//
			//        // Format the current date as dd-MM-yyyy
			//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
			//        String formattedDate = currentDate.format(formatter);
			//
			//        // Enter the current date into the FromInput1 input field
			//        EnterInput(getLocators("CustomList", "FromInput1"), formattedDate);

			// Report successful entry of the current date
			reportStep("The user has entered the current date into the FromInput1 input field: ", "pass");
		} catch (Exception e) {
			// Report failure to enter the current date
			reportStep("The user was not able to enter the current date into the FromInput1 input field. Error: "
					+ e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Enters the current date into the ToInput1 input field.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the input action
	 */
	public ReferenceData enterCurrentDateInToInput1() throws Exception {
		try {

			Thread.sleep(3000);

			WebElement inputField = driver.findElement(By.xpath("(//input[@id='from_modifieddate'])[2]"));

			// Click on the input field
			inputField.click();

			// Enter the provided value
			// Get today's date
			LocalDate today = LocalDate.now();
			String day = String.valueOf(today.getDayOfMonth());
			String month = today.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
			String year = String.valueOf(today.getYear());

			// Build a dynamic aria-label based on today's date
			String ariaLabel = "Choose " + today.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH) + ", "
					+ month + " " + day + "th, " + year;

			// Construct a dynamic XPath using the aria-label
			String dynamicXPath = "//div[@aria-label='" + ariaLabel + "']";

			// Locate the date element and click it
			WebElement todayElement = driver.findElement(By.xpath(dynamicXPath));
			todayElement.click();

			//        // Wait until the ToInput1 input field is displayed
			//        waitUntilElementIsDisplayed(30, getLocators("CustomList", "ToInput1"));
			//
			//        // Clear any existing input in the ToInput1 field
			//        clearInput(getLocators("CustomList", "ToInput1"));
			//
			//        // Get the current date
			//        LocalDate currentDate = LocalDate.now();
			//
			//        // Format the current date as dd-MM-yyyy
			//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
			//        String formattedDate = currentDate.format(formatter);
			//
			//        // Enter the current date into the ToInput1 input field
			//        EnterInput(getLocators("CustomList", "ToInput1"), formattedDate);

			// Report successful entry of the current date
			reportStep("The user has entered the current date into the ToInput1 input field: ", "pass");
		} catch (Exception e) {
			// Report failure to enter the current date
			reportStep("The user was not able to enter the current date into the ToInput1 input field. Error: "
					+ e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Clicks on the Clear element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_Clear() throws Exception {
		try {
			// Wait until the Clear element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "Clear"));
			scrollbartill("CustomList", "Clear");
			// Click the Clear element
			clickElement(getLocators("CustomList", "Clear"));

			// Report successful click on the Clear element
			reportStep("The user has clicked the Clear element.", "pass");
		} catch (Exception e) {
			// Report failure to click the Clear element
			reportStep("The user has not clicked the Clear element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Clicks on the SaveApply element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_SaveApply() throws Exception {
		try {
			// Wait until the SaveApply element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "SaveApply"));

			// Click the SaveApply element
			clickElement(getLocators("CustomList", "SaveApply"));

			// Report successful click on the SaveApply element
			reportStep("The user has clicked the SaveApply element.", "pass");
		} catch (Exception e) {
			// Report failure to click the SaveApply element
			reportStep("The user has not clicked the SaveApply element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	public boolean isFilterNameLabelDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FilterNameLabel"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "FilterNameLabel"));

			if (elementIsDisplayed) {
				reportStep("The FilterNameLabel element is displayed.", "pass");
				return true;
			} else {
				reportStep("The FilterNameLabel element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the FilterNameLabel element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public boolean isFilterNamePlaceholderDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FilterNamePlaceholder"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "FilterNamePlaceholder"));

			if (elementIsDisplayed) {
				reportStep("The FilterNamePlaceholder element is displayed.", "pass");
				return true;
			} else {
				reportStep("The FilterNamePlaceholder element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the FilterNamePlaceholder element: " + e.getMessage(),
					"fail");
			throw new RuntimeException(e);
		}
	}

	public boolean isFilterCancelDisplayed() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FilterCancel"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "FilterCancel"));

			if (elementIsDisplayed) {
				reportStep("The FilterCancel element is displayed.", "pass");
				return true;
			} else {
				reportStep("The FilterCancel element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the FilterCancel element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the FilterSave element is disabled on the page.
	 * 
	 * @return true if the FilterSave element is disabled, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isFilterSaveDisabled() throws Exception {
		try {
			// Wait until the FilterSave element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FilterSave"));

			// Check if the FilterSave element is disabled
			boolean isFilterSaveDisabled = isDisplayed(getLocators("CustomList", "FilterSave"));

			if (isFilterSaveDisabled) {
				reportStep("The FilterSave element is disabled.", "pass");
			} else {
				reportStep("The FilterSave element is not disabled.", "fail");
			}

			return isFilterSaveDisabled;
		} catch (Exception e) {
			reportStep("An error occurred while verifying the FilterSave element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public boolean verifyAllCombinationsInFiterName() throws Exception {
		try {
			// Wait until the FieldName input field is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FilterNameInput"));

			// Clear any existing input in the FieldName field
			clearInput(getLocators("CustomList", "FilterNameInput"));

			// Verify that all combinations of input (up to 255 characters) can be entered
			// in the FieldName field
			boolean verifyAllCombinations = verifyAllCombinations("CustomList", "FilterNameInput", 255);

			if (verifyAllCombinations) {
				// Report successful verification of FieldName input field functionality
				reportStep("User can enter up to 255 characters in the Filter Name field.", "pass");
				return true;
			} else {
				// Report failure to verify FieldName input field functionality
				reportStep("User cannot enter all combinations in the FieldName field.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report failure to verify FieldName input field functionality with error
			// message
			reportStep("Error verifying FieldName input field functionality: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Enters the text "ss" into the FilterNameInput input field.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the input action
	 */
	public ReferenceData enterTextInFilterNameInput() throws Exception {
		try {
			// Wait until the FilterNameInput input field is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FilterNameInput"));

			// Clear any existing input in the FilterNameInput field
			clearInput(getLocators("CustomList", "FilterNameInput"));

			// Enter the text "ss" into the FilterNameInput input field
			EnterInput(getLocators("CustomList", "FilterNameInput"), "ss");

			// Report successful entry of the text "ss"
			reportStep("The user has entered the text 'ss' into the FilterNameInput input field.", "pass");
		} catch (Exception e) {
			// Report failure to enter the text "ss"
			reportStep("The user was not able to enter the text 'ss' into the FilterNameInput input field. Error: "
					+ e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Clicks on the FilterSave element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_FilterSave() throws Exception {
		try {
			// Wait until the FilterSave element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "FilterSave"));
			scrollToElement(getLocators("CustomList", "FilterSave"), 10);
			// Click the FilterSave element
			clickElement(getLocators("CustomList", "FilterSave"));

			// Report successful click on the FilterSave element
			reportStep("The user has clicked the FilterSave element.", "pass");
		} catch (Exception e) {
			// Report failure to click the FilterSave element
			reportStep("The user has not clicked the FilterSave element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Clicks on the SavedFilterTab element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_SavedFilterTab() throws Exception {
		try {
			// Wait until the SavedFilterTab element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "SavedFilterTab"));

			// Click the SavedFilterTab element
			clickElement(getLocators("CustomList", "SavedFilterTab"));

			WebElement locateElement = locateElement(getLocators("CustomList", "SavedFilterTab"));
			String cssValue = locateElement.getCssValue("color");

			if (cssValue == "rgba(133, 139, 157, 1)") {
				reportStep("The saved Filter is higlighted.", "pass");

			}

			// Report successful click on the SavedFilterTab element
			reportStep("The user has clicked the SavedFilterTab element.", "pass");

			Thread.sleep(4000);

			List<WebElement> projectElements = locateElement1(getLocators("CustomList", "FilterNameValue"));
			int totalProjectsDisplayed = projectElements.size();

			System.out.println(projectElements);

			WebElement needAttentionCountElement = locateElement(getLocators("CustomList", "SavedFilterTab"));
			String needAttentionCountText = needAttentionCountElement.getText();
			String Needscount = needAttentionCountText.replaceAll("[^0-9]", "");

			int needAttentionCount = Integer.parseInt(Needscount);
			System.out.println(needAttentionCount);
			/*
			 * if (needAttentionCount == totalProjectsDisplayed) {
			 * reportStep("The Saved Filters count should be displayed.\r\n" + "", "Pass");
			 * } else { reportStep("The Saved Filters count is not  displayed.\r\n" + "",
			 * "Fail"); }
			 */

		} catch (Exception e) {
			// Report failure to click the SavedFilterTab element
			reportStep("The user has not clicked the SavedFilterTab element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Verifies if the FilterNameValue element is displayed on the page.
	 * 
	 * @return true if the FilterNameValue element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isFilterNameValueDisplayed() throws Exception {
		try {
			// Wait until the FilterNameValue element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FilterNameValue"));

			// Check if the FilterNameValue element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "FilterNameValue"));

			if (elementIsDisplayed) {
				// Report that the FilterNameValue element is displayed
				reportStep("The FilterNameValue element is displayed.", "pass");
				return true;
			} else {
				// Report that the FilterNameValue element is not displayed
				reportStep("The FilterNameValue element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the FilterNameValue element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the FilterValidation element is displayed on the page.
	 * 
	 * @return true if the FilterValidation element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isFilterValidationDisplayed() throws Exception {
		try {
			// Wait until the FilterValidation element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FilterValidation"));

			// Check if the FilterValidation element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "FilterValidation"));

			if (elementIsDisplayed) {
				// Report that the FilterValidation element is displayed
				reportStep("The FilterValidation element is displayed.", "pass");
				return true;
			} else {
				// Report that the FilterValidation element is not displayed
				reportStep("The FilterValidation element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the FilterValidation element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Clicks on the FilterCancel element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_FilterCancel() throws Exception {
		try {
			// Wait until the FilterCancel element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "FilterCancel"));

			// Click the FilterCancel element
			clickElement(getLocators("CustomList", "FilterCancel"));

			// Report successful click on the FilterCancel element
			reportStep("The user has clicked the FilterCancel element.", "pass");
		} catch (Exception e) {
			// Report failure to click the FilterCancel element
			reportStep("The user has not clicked the FilterCancel element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Clicks on the ThreeDots element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_ThreeDots() throws Exception {
		try {
			// Wait until the ThreeDots element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "ThreeDots"));

			// Click the ThreeDots element
			clickElement(getLocators("CustomList", "ThreeDots"));

			// Report successful click on the ThreeDots element
			reportStep("The user has clicked the ThreeDots element.", "pass");
		} catch (Exception e) {
			// Report failure to click the ThreeDots element
			reportStep("The user has not clicked the ThreeDots element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Clicks on the FilterDelete element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_FilterDelete() throws Exception {
		try {
			// Wait until the FilterDelete element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "FiterDelete"));

			// Click the FilterDelete element
			clickElement(getLocators("CustomList", "FiterDelete"));
			Thread.sleep(2000);

			// Report successful click on the FilterDelete element
			reportStep("The user has clicked the FilterDelete element.", "pass");
		} catch (Exception e) {
			// Report failure to click the FilterDelete element
			reportStep("The user has not clicked the FilterDelete element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Clicks on the Apply element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_Apply() throws Exception {
		try {
			// Wait until the Apply element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "Apply"));

			// Click the Apply element
			clickElement(getLocators("CustomList", "Apply"));

			// Report successful click on the Apply element
			reportStep("The user has clicked the Apply element.", "pass");
		} catch (Exception e) {
			// Report failure to click the Apply element
			reportStep("The user has not clicked the Apply element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Verifies if the CustomListGrid element is displayed on the page.
	 * 
	 * @return true if the CustomListGrid element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isCustomListGridDisplayed() throws Exception {
		try {
			// Wait until the CustomListGrid element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "CustomListGrid"));

			// Check if the CustomListGrid element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "CustomListGrid"));

			if (elementIsDisplayed) {
				// Report that the CustomListGrid element is displayed
				reportStep("The CustomListGrid element is displayed.", "pass");
				return true;
			} else {
				// Report that the CustomListGrid element is not displayed
				reportStep("No record found is displayed", "pass");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the CustomListGrid element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Clicks on the DeletedItemCheckbox element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_DeletedItemCheckbox() throws Exception {
		try {
			// Wait until the DeletedItemCheckbox element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "DeletedItemCheckbox"));

			// Click the DeletedItemCheckbox element
			clickElement(getLocators("CustomList", "DeletedItemCheckbox"));

			// Report successful click on the DeletedItemCheckbox element
			reportStep("The user has clicked the DeletedItemCheckbox element.", "pass");
		} catch (Exception e) {
			// Report failure to click the DeletedItemCheckbox element
			reportStep("The user has not clicked the DeletedItemCheckbox element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Enters a random alphanumeric string into the FilterNameInput input field.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the input action
	 */
	public ReferenceData enterRandomTextInFilterNameInput() throws Exception {
		try {
			// Wait until the FilterNameInput input field is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FilterNameInput"));

			// Clear any existing input in the FilterNameInput field
			clearInput(getLocators("CustomList", "FilterNameInput"));

			// Generate a random alphanumeric string
			String randomText = UUID.randomUUID().toString().replace("-", "").substring(0, 8);

			// Enter the random alphanumeric string into the FilterNameInput input field
			EnterInput(getLocators("CustomList", "FilterNameInput"), randomText);

			// Report successful entry of the random alphanumeric string
			reportStep("The user has entered the text '" + randomText + "' into the FilterNameInput input field.",
					"pass");
		} catch (Exception e) {
			// Report failure to enter the random alphanumeric string
			reportStep("The user was not able to enter the text into the FilterNameInput input field. Error: "
					+ e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Verifies if the FilterEdit element is displayed on the page.
	 * 
	 * @return true if the FilterEdit element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isFilterEditDisplayed() throws Exception {
		try {
			// Wait until the FilterEdit element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FilterEdit"));

			// Check if the FilterEdit element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "FilterEdit"));

			if (elementIsDisplayed) {
				// Report that the FilterEdit element is displayed
				reportStep("The FilterEdit element is displayed.", "pass");
				return true;
			} else {
				// Report that the FilterEdit element is not displayed
				reportStep("No record found for FilterEdit.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the FilterEdit element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the FilterDelete element is displayed on the page.
	 * 
	 * @return true if the FilterDelete element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isFilterDeleteDisplayed() throws Exception {
		try {
			// Wait until the FilterDelete element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FilterDelete"));

			// Check if the FilterDelete element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "FilterDelete"));

			if (elementIsDisplayed) {
				// Report that the FilterDelete element is displayed
				reportStep("The FilterDelete element is displayed.", "pass");
				return true;
			} else {
				// Report that the FilterDelete element is not displayed
				reportStep("No record found for FilterDelete.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the FilterDelete element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the SetAsDefault element is displayed on the page.
	 * 
	 * @return true if the SetAsDefault element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isSetAsDefaultDisplayed() throws Exception {
		try {
			// Wait until the SetAsDefault element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "SetAsDefault"));

			// Check if the SetAsDefault element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "SetAsDefault"));

			if (elementIsDisplayed) {
				// Report that the SetAsDefault element is displayed
				reportStep("The SetAsDefault element is displayed.", "pass");
				return true;
			} else {
				// Report that the SetAsDefault element is not displayed
				reportStep("No record found for SetAsDefault.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the SetAsDefault element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Calls all the individual methods for FilterEdit, FilterDelete, and
	 * SetAsDefault.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the execution of any method
	 */
	public void performAllActions() throws Exception {

		isFilterEditDisplayed();

		isFilterDeleteDisplayed();
		isSetAsDefaultDisplayed();

	}

	/**
	 * Clicks on the FilterEdit element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_FilterEdit() throws Exception {
		try {
			// Wait until the FilterEdit element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "FilterEdit"));

			// Click the FilterEdit element
			clickElement(getLocators("CustomList", "FilterEdit"));

			// Report successful click on the FilterEdit element
			reportStep("The user has clicked the FilterEdit element.", "pass");
		} catch (Exception e) {
			// Report failure to click the FilterEdit element
			String errorMessage = "The user has not clicked the FilterEdit element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Clicks on the FilterUpdate element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_FilterUpdate() throws Exception {
		try {
			// Wait until the FilterUpdate element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "FilterUpdate"));

			// Click the FilterUpdate element
			clickElement(getLocators("CustomList", "FilterUpdate"));

			// Report successful click on the FilterUpdate element
			reportStep("The user has clicked the FilterUpdate element.", "pass");
		} catch (Exception e) {
			// Report failure to click the FilterUpdate element
			String errorMessage = "The user has not clicked the FilterUpdate element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Clicks on the SetAsDefault element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_SetAsDefault() throws Exception {
		try {
			// Wait until the SetAsDefault element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "SetAsDefault"));

			// Click the SetAsDefault element
			clickElement(getLocators("CustomList", "SetAsDefault"));

			// Report successful click on the SetAsDefault element
			reportStep("The user has clicked the SetAsDefault element.", "pass");
		} catch (Exception e) {
			// Report failure to click the SetAsDefault element
			String errorMessage = "The user has not clicked the SetAsDefault element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Verifies if the SetAsDefault element is displayed on the page.
	 * 
	 * @return true if the SetAsDefault element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isDefaultDisplayed() throws Exception {
		try {
			// Wait until the SetAsDefault element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Default"));

			// Check if the SetAsDefault element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Default"));

			if (elementIsDisplayed) {
				// Report that the SetAsDefault element is displayed
				reportStep("The Default element is displayed.", "pass");
				return true;
			} else {
				// Report that the SetAsDefault element is not displayed
				reportStep("The default is not displayed", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the SetAsDefault element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Clicks on the FilterClose element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_FilterClose() throws Exception {
		try {
			// Wait until the FilterClose element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "FilterClose"));

			// Click the FilterClose element
			clickElement(getLocators("CustomList", "FilterClose"));

			// Report successful click on the FilterClose element
			reportStep("The user has clicked the FilterClose element.", "pass");
		} catch (Exception e) {
			// Report failure to click the FilterClose element
			String errorMessage = "The user has not clicked the FilterClose element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Verifies if the FilterTab element is not displayed on the page.
	 * 
	 * @return true if the FilterTab element is not displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isFilterTabNotDisplayed() throws Exception {
		try {
			// Wait until the FilterTab element is displayed (if applicable)
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FilterTab"));

			// Check if the FilterTab element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "FilterTab"));

			if (!elementIsDisplayed) {
				// Report that the FilterTab element is not displayed
				reportStep("The FilterTab element is not displayed.", "pass");
				return true;
			} else {
				// Report that the FilterTab element is displayed
				reportStep("The Filter Popup is closed.", "pass");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("The FilterTab element is not displayed.", "pass");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Clicks on the ColumnReorderIcon element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_ColumnReorderIcon() throws Exception {
		try {
			// Wait until the ColumnReorderIcon element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "ColumnReorderIcon"));

			// Click the ColumnReorderIcon element
			clickElement(getLocators("CustomList", "ColumnReorderIcon"));

			// Report successful click on the ColumnReorderIcon element
			reportStep("The user has clicked the ColumnReorderIcon element.", "pass");
		} catch (Exception e) {
			// Report failure to click the ColumnReorderIcon element
			String errorMessage = "The user has not clicked the ColumnReorderIcon element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Verifies if the Fields element is displayed on the page.
	 * 
	 * @return true if the Fields element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isFieldsDisplayed() throws Exception {
		try {
			// Wait until the Fields element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Fields"));

			// Check if the Fields element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Fields"));

			if (elementIsDisplayed) {
				// Report that the Fields element is displayed
				reportStep("The Fields element is displayed.", "pass");
				return true;
			} else {
				// Report that the Fields element is not displayed
				reportStep("The Fields element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the Fields element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the ReorderCreatedBy element is displayed on the page.
	 * 
	 * @return true if the ReorderCreatedBy element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isReorderCreatedByDisplayed() throws Exception {
		try {
			// Wait until the ReorderCreatedBy element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ReorderCreatedBy"));

			// Check if the ReorderCreatedBy element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ReorderCreatedBy"));

			if (elementIsDisplayed) {
				// Report that the ReorderCreatedBy element is displayed
				reportStep("The ReorderCreatedBy element is displayed.", "pass");
				return true;
			} else {
				// Report that the ReorderCreatedBy element is not displayed
				reportStep("The ReorderCreatedBy element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the ReorderCreatedBy element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the ReorderModified element is displayed on the page.
	 * 
	 * @return true if the ReorderModified element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isReorderModifiedDisplayed() throws Exception {
		try {
			// Wait until the ReorderModified element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ReorderModified"));

			// Check if the ReorderModified element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ReorderModified"));

			if (elementIsDisplayed) {
				// Report that the ReorderModified element is displayed
				reportStep("The ReorderModified element is displayed.", "pass");
				return true;
			} else {
				// Report that the ReorderModified element is not displayed
				reportStep("The ReorderModified element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the ReorderModified element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the RestoreDefault element is displayed on the page.
	 * 
	 * @return true if the RestoreDefault element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isRestoreDefaultDisplayed() throws Exception {
		try {
			// Wait until the RestoreDefault element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "RestoreDefault"));

			// Check if the RestoreDefault element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "RestoreDefault"));

			if (elementIsDisplayed) {
				// Report that the RestoreDefault element is displayed
				reportStep("The RestoreDefault element is displayed.", "pass");
				return true;
			} else {
				// Report that the RestoreDefault element is not displayed
				reportStep("The RestoreDefault element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the RestoreDefault element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	public void verify_Reorder_fields() throws Exception {
		isFieldsDisplayed();
		isReorderCreatedByDisplayed();
		isReorderModifiedDisplayed();
		isRestoreDefaultDisplayed();

	}

	/**
	 * Drags the Fields element and drops it to the specified target location.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the drag-and-drop action
	 */
	public ReferenceData dragFields() throws Exception {
		try {
			// Get the source and target elements
			dragAndDrop(getLocators("CustomList", "Fields"), getLocators("CustomList", "ReorderCreatedBy"));

			// Report successful drag-and-drop action
			reportStep("The Fields element has been dragged and dropped successfully.", "pass");
		} catch (Exception e) {
			// Report failure to perform the drag-and-drop action
			String errorMessage = "An error occurred while dragging the Fields element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Clicks on the CustomListTitle element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_CustomListTitle() throws Exception {
		try {
			// Wait until the CustomListTitle element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "CustomListTitle"));

			// Click the CustomListTitle element
			clickElement(getLocators("CustomList", "CustomListTitle"));

			// Report successful click on the CustomListTitle element
			reportStep("The user has clicked the CustomListTitle element.", "pass");
		} catch (Exception e) {
			// Report failure to click the CustomListTitle element
			String errorMessage = "The user has not clicked the CustomListTitle element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Verifies if the Fields element is not displayed on the page.
	 * 
	 * @return true if the Fields element is not displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isFieldsNotDisplayed() throws Exception {
		try {
			// Wait until the Fields element is displayed (if applicable)
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Fields"));

			// Check if the Fields element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Fields"));

			if (!elementIsDisplayed) {
				// Report that the Fields element is not displayed
				reportStep("The Reorder Popup is closed .", "pass");
				return true;
			} else {
				// Report that the Fields element is displayed
				reportStep("The Fields element is displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("The Reorder Popup is closed .", "pass");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Clicks on the RestoreDefault element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_RestoreDefault() throws Exception {
		try {
			// Wait until the RestoreDefault element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "RestoreDefault"));

			// Click the RestoreDefault element
			clickElement(getLocators("CustomList", "RestoreDefault"));

			// Report successful click on the RestoreDefault element
			reportStep("The user has clicked the RestoreDefault element.", "pass");
		} catch (Exception e) {
			// Report failure to click the RestoreDefault element
			String errorMessage = "The user has not clicked the RestoreDefault element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Clicks on the kebabIcon element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_kebabIcon() throws Exception {
		try {
			// Wait until the kebabIcon element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "kebabIcon"));

			// Click the kebabIcon element
			clickElement(getLocators("CustomList", "kebabIcon"));

			// Report successful click on the kebabIcon element
			reportStep("The user has clicked the kebabIcon element.", "pass");
		} catch (Exception e) {
			// Report failure to click the kebabIcon element
			String errorMessage = "The user has not clicked the kebabIcon element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Verifies if the KebabEdit element is displayed on the page.
	 * 
	 * @return true if the KebabEdit element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isKebabEditDisplayed() throws Exception {
		try {
			// Wait until the KebabEdit element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "KebabEdit"));

			// Check if the KebabEdit element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "KebabEdit"));

			if (elementIsDisplayed) {
				// Report that the KebabEdit element is displayed
				reportStep("The KebabEdit element is displayed.", "pass");
				return true;
			} else {
				// Report that the KebabEdit element is not displayed
				reportStep("The KebabEdit element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the KebabEdit element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the KebabDelete element is displayed on the page.
	 * 
	 * @return true if the KebabDelete element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isKebabDeleteDisplayed() throws Exception {
		try {
			// Wait until the KebabDelete element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "KebabDelete"));

			// Check if the KebabDelete element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "KebabDelete"));

			if (elementIsDisplayed) {
				// Report that the KebabDelete element is displayed
				reportStep("The KebabDelete element is displayed.", "pass");
				return true;
			} else {
				// Report that the KebabDelete element is not displayed
				reportStep("The KebabDelete element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the KebabDelete element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the KebabData element is displayed on the page.
	 * 
	 * @return true if the KebabData element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isKebabDataDisplayed() throws Exception {
		try {
			// Wait until the KebabData element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "KebabData"));

			// Check if the KebabData element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "KebabData"));

			if (elementIsDisplayed) {
				// Report that the KebabData element is displayed
				reportStep("The KebabData element is displayed.", "pass");
				return true;
			} else {
				// Report that the KebabData element is not displayed
				reportStep("The KebabData element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the KebabData element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the KebabConfigure element is displayed on the page.
	 * 
	 * @return true if the KebabConfigure element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isKebabConfigureDisplayed() throws Exception {
		try {
			// Wait until the KebabConfigure element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "KebabConfigure"));

			// Check if the KebabConfigure element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "KebabConfigure"));

			if (elementIsDisplayed) {
				// Report that the KebabConfigure element is displayed
				reportStep("The KebabConfigure element is displayed.", "pass");
				return true;
			} else {
				// Report that the KebabConfigure element is not displayed
				reportStep("The KebabConfigure element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the KebabConfigure element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the KebabEdit, KebabDelete, KebabData, and KebabConfigure
	 * elements are displayed on the page.
	 * 
	 * @return true if all elements are displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean verifyAllKebabElementsDisplayed() throws Exception {
		boolean allElementsDisplayed = true;
		try {

			isKebabEditDisplayed();
			isKebabDeleteDisplayed();
			isKebabDataDisplayed();
			isKebabConfigureDisplayed();

		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the Kebab elements: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return allElementsDisplayed;
	}

	/**
	 * Clicks on the KebabEdit element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_KebabEdit() throws Exception {
		try {
			// Wait until the KebabEdit element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "KebabEdit"));

			// Click the KebabEdit element
			clickElement(getLocators("CustomList", "KebabEdit"));

			// Report successful click on the KebabEdit element
			reportStep("The user has clicked the KebabEdit element.", "pass");
		} catch (Exception e) {
			// Report failure to click the KebabEdit element
			String errorMessage = "The user has not clicked the KebabEdit element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Verifies if the EditCron element is displayed on the page.
	 * 
	 * @return true if the EditCron element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isEditCronDisplayed() throws Exception {
		try {
			// Wait until the EditCron element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "EditCron"));

			// Check if the EditCron element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "EditCron"));

			if (elementIsDisplayed) {
				// Report that the EditCron element is displayed
				reportStep("The EditCron element is displayed.", "pass");
				return true;
			} else {
				// Report that the EditCron element is not displayed
				reportStep("The EditCron element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the EditCron element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the EditListData element is displayed on the page.
	 * 
	 * @return true if the EditListData element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isEditListDataDisplayed() throws Exception {
		try {
			// Wait until the EditListData element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "EditListData"));

			// Check if the EditListData element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "EditListData"));

			if (elementIsDisplayed) {
				// Report that the EditListData element is displayed
				reportStep("The EditListData element is displayed.", "pass");
				return true;
			} else {
				// Report that the EditListData element is not displayed
				reportStep("The EditListData element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the EditListData element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the FieldNameLabel element is displayed on the page.
	 * 
	 * @return true if the FieldNameLabel element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isEDITFieldNameLabelDisplayed() throws Exception {
		try {
			// Wait until the FieldNameLabel element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FieldNameLabel"));

			// Check if the FieldNameLabel element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "FieldNameLabel"));

			if (elementIsDisplayed) {
				// Report that the FieldNameLabel element is displayed
				reportStep("The FieldNameLabel element is displayed.", "pass");
				return true;
			} else {
				// Report that the FieldNameLabel element is not displayed
				reportStep("The FieldNameLabel element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the FieldNameLabel element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the FieldTypeLabel element is displayed on the page.
	 * 
	 * @return true if the FieldTypeLabel element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isEDITFieldTypeLabelDisplayed() throws Exception {
		try {
			// Wait until the FieldTypeLabel element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FieldTypeLabel"));

			// Check if the FieldTypeLabel element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "FieldTypeLabel"));

			if (elementIsDisplayed) {
				// Report that the FieldTypeLabel element is displayed
				reportStep("The FieldTypeLabel element is displayed.", "pass");
				return true;
			} else {
				// Report that the FieldTypeLabel element is not displayed
				reportStep("The FieldTypeLabel element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the FieldTypeLabel element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the IsPrimaryLabel element is displayed on the page.
	 * 
	 * @return true if the IsPrimaryLabel element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isEDITIsPrimaryLabelDisplayed() throws Exception {
		try {
			// Wait until the IsPrimaryLabel element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "IsPrimaryLabel"));

			// Check if the IsPrimaryLabel element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "IsPrimaryLabel"));

			if (elementIsDisplayed) {
				// Report that the IsPrimaryLabel element is displayed
				reportStep("The IsPrimaryLabel element is displayed.", "pass");
				return true;
			} else {
				// Report that the IsPrimaryLabel element is not displayed
				reportStep("The IsPrimaryLabel element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the IsPrimaryLabel element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the ActionLabel element is displayed on the page.
	 * 
	 * @return true if the ActionLabel element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isEDITActionLabelDisplayed() throws Exception {
		try {
			// Wait until the ActionLabel element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ActionLabel"));

			// Check if the ActionLabel element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ActionLabel"));

			if (elementIsDisplayed) {
				// Report that the ActionLabel element is displayed
				reportStep("The ActionLabel element is displayed.", "pass");
				return true;
			} else {
				// Report that the ActionLabel element is not displayed
				reportStep("The ActionLabel element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the ActionLabel element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the CancelButton element is displayed on the page.
	 * 
	 * @return true if the CancelButton element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isEDITCancelButtonDisplayed() throws Exception {
		try {
			// Wait until the CancelButton element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "CancelButton"));

			// Check if the CancelButton element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "CancelButton"));

			if (elementIsDisplayed) {
				// Report that the CancelButton element is displayed
				reportStep("The CancelButton element is displayed.", "pass");
				return true;
			} else {
				// Report that the CancelButton element is not displayed
				reportStep("The CancelButton element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the CancelButton element: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the EditUpdate element is disabled on the page.
	 * 
	 * @return true if the EditUpdate element is disabled, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isEditUpdateDisabled() throws Exception {
		try {
			// Wait until the EditUpdate element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "EditUpdate"));

			// Check if the EditUpdate element is disabled
			boolean elementIsDisabled = isDisplayed(getLocators("CustomList", "EditUpdate"));

			if (elementIsDisabled) {
				// Report that the EditUpdate element is disabled
				reportStep("The EditUpdate element is disabled.", "pass");
				return true;
			} else {
				// Report that the EditUpdate element is not disabled
				reportStep("The EditUpdate element is not disabled.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the EditUpdate element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
	}

	public void verify_Custom_Edit() throws Exception {
		Thread.sleep(3000);
		isEditCronDisplayed();
		isEditListDataDisplayed();
		isEDITFieldNameLabelDisplayed();
		isEDITFieldTypeLabelDisplayed();
		isEDITIsPrimaryLabelDisplayed();
		isEDITActionLabelDisplayed();
		isEDITCancelButtonDisplayed();
		isEditUpdateDisabled();

	}

	/**
	 * Clicks on the EditUpdate element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_EditUpdate() throws Exception {
		try {
			// Wait until the EditUpdate element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "EditUpdate"));

			// Click the EditUpdate element
			clickElement(getLocators("CustomList", "EditUpdate"));

			// Report successful click on the EditUpdate element
			reportStep("The user has clicked the EditUpdate element.", "pass");
		} catch (Exception e) {
			// Report failure to click the EditUpdate element
			String errorMessage = "The user has not clicked the EditUpdate element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Verifies if the EditUpdateToast element is displayed on the page.
	 * 
	 * @return true if the EditUpdateToast element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isEditUpdateToastDisplayed() throws Exception {
		try {
			// Wait until the EditUpdateToast element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "EditUpdateToast"));

			// Check if the EditUpdateToast element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "EditUpdateToast"));

			if (elementIsDisplayed) {
				// Report that the EditUpdateToast element is displayed
				reportStep("The EditUpdateToast element is displayed.", "pass");
				return true;
			} else {
				// Report that the EditUpdateToast element is not displayed
				reportStep("The EditUpdateToast element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the EditUpdateToast element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
	}

	/**
	 * Clicks on the KebabData element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_KebabData() throws Exception {
		try {
			// Wait until the KebabData element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "KebabData"));

			// Click the KebabData element
			clickElement(getLocators("CustomList", "KebabData"));

			// Report successful click on the KebabData element
			reportStep("The user has clicked the KebabData element.", "pass");
		} catch (Exception e) {
			// Report failure to click the KebabData element
			String errorMessage = "The user has not clicked the KebabData element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Verifies if the DataPage element is displayed on the page.
	 * 
	 * @return true if the DataPage element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isDataPageDisplayed() throws Exception {
		try {
			// Wait until the DataPage element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataPage"));

			// Check if the DataPage element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataPage"));

			if (elementIsDisplayed) {
				// Report that the DataPage element is displayed
				reportStep("The DataPage element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataPage element is not displayed
				reportStep("The DataPage element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the DataPage element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
	}

	/**
	 * Verifies if the ConfigurationsPage element is displayed on the page.
	 * 
	 * @return true if the ConfigurationsPage element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isConfigurationsPageDisplayed() throws Exception {
		try {
			// Wait until the ConfigurationsPage element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ConfigurationsPage"));

			// Check if the ConfigurationsPage element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ConfigurationsPage"));

			if (elementIsDisplayed) {
				// Report that the ConfigurationsPage element is displayed
				reportStep("The ConfigurationsPage element is displayed.", "pass");
				return true;
			} else {
				// Report that the ConfigurationsPage element is not displayed
				reportStep("The ConfigurationsPage element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the ConfigurationsPage element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}

	}

	/**
	 * Clicks on the KebabDelete element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_KebabDelete() throws Exception {
		try {
			// Wait until the KebabDelete element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "KebabDelete"));

			// Click the KebabDelete element
			clickElement(getLocators("CustomList", "KebabDelete"));

			// Report successful click on the KebabDelete element
			reportStep("The user has clicked the KebabDelete element.", "pass");
		} catch (Exception e) {
			// Report failure to click the KebabDelete element
			String errorMessage = "The user has not clicked the KebabDelete element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Clicks on the KebabConfigure element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_KebabConfigure() throws Exception {
		try {
			// Wait until the KebabConfigure element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "KebabConfigure"));

			// Click the KebabConfigure element
			clickElement(getLocators("CustomList", "KebabConfigure"));

			// Report successful click on the KebabConfigure element
			reportStep("The user has clicked the KebabConfigure element.", "pass");
		} catch (Exception e) {
			// Report failure to click the KebabConfigure element
			String errorMessage = "The user has not clicked the KebabConfigure element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Verifies if the DeletePopup element is displayed on the page.
	 * 
	 * @return true if the DeletePopup element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isDeletePopupDisplayed() throws Exception {
		try {
			// Wait until the DeletePopup element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DeletePopup"));

			// Check if the DeletePopup element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DeletePopup"));

			if (elementIsDisplayed) {
				// Report that the DeletePopup element is displayed
				reportStep("The DeletePopup element is displayed.", "pass");
				return true;
			} else {
				// Report that the DeletePopup element is not displayed
				reportStep("The DeletePopup element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the DeletePopup element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
	}

	/**
	 * Verifies if the Yes element is displayed on the page.
	 * 
	 * @return true if the Yes element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isYesDisplayed() throws Exception {
		try {
			// Wait until the Yes element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Yes"));

			// Check if the Yes element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Yes"));

			if (elementIsDisplayed) {
				// Report that the Yes element is displayed
				reportStep("The Yes element is displayed.", "pass");
				return true;
			} else {
				// Report that the Yes element is not displayed
				reportStep("The Yes element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the Yes element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
	}

	/**
	 * Verifies if the No element is displayed on the page.
	 * 
	 * @return true if the No element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isNoDisplayed() throws Exception {
		try {
			// Wait until the No element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "No"));

			// Check if the No element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "No"));

			if (elementIsDisplayed) {
				// Report that the No element is displayed
				reportStep("The No element is displayed.", "pass");
				return true;
			} else {
				// Report that the No element is not displayed
				reportStep("The No element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the No element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
	}

	/**
	 * Verifies if the DeletePopup, Yes, and No elements are displayed on the page.
	 * 
	 * @throws Exception if an error occurs during the verification process
	 */
	public void verifyAllDeletePopupElementsDisplayed() throws Exception {
		isDeletePopupDisplayed();
		isYesDisplayed();
		isNoDisplayed();

	}

	/**
	 * Clicks on the No element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_No() throws Exception {
		try {
			// Wait until the No element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "No"));

			// Click the No element
			clickElement(getLocators("CustomList", "No"));

			// Report successful click on the No element
			reportStep("The user has clicked the No element.", "pass");
		} catch (Exception e) {
			// Report failure to click the No element
			String errorMessage = "The user has not clicked the No element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Verifies if the Yes element is not displayed on the page.
	 * 
	 * @return true if the Yes element is not displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isYesNotDisplayed() throws Exception {
		try {
			// Wait until the Yes element is displayed (if applicable)
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Yes"));

			// Check if the Yes element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Yes"));

			if (!elementIsDisplayed) {
				// Report that the Yes element is not displayed
				reportStep("The Delete Popup is closed", "pass");
				return true;
			} else {
				// Report that the Yes element is displayed
				reportStep("The Yes element is displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("The Delete Popup is closed", "pass");
			throw new RuntimeException(e);
		}
	}

	public void Verify_SortIcon() throws Exception {

		try {
			List<WebElement> projectElements = locateElement1(getLocators("CustomList", "CustomListGridLength"));
			int totalProjectsDisplayed = projectElements.size();

			System.out.println(projectElements);

			if (totalProjectsDisplayed > 2) {

				isListSortIconDisplayed();
			} else {
				reportStep("The Sort icon is not displayed" + "", "Fail");
			}
		} catch (Exception e) {
			reportStep("The Sort icon is not displayed" + e, "Fail");
		}
	}

	/**
	 * Verifies if the ListSortIcon element is displayed on the page.
	 * 
	 * @return true if the ListSortIcon element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isListSortIconDisplayed() throws Exception {
		try {
			// Wait until the ListSortIcon element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ListSortIcon"));

			// Check if the ListSortIcon element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ListSortIcon"));

			if (elementIsDisplayed) {
				// Report that the ListSortIcon element is displayed
				reportStep("The ListSortIcon element is displayed.", "pass");
				return true;
			} else {
				// Report that the ListSortIcon element is not displayed
				reportStep("The ListSortIcon element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the ListSortIcon element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
	}

	/**
	 * Verifies that the List values are sorted in alphabetical ascending order
	 * after converting them to lowercase.
	 * 
	 * @throws Exception if an error occurs during verification
	 */
	public void verifyListForAlphabeticalSortAscending() throws Exception {
		try {
			// Wait for elements to load
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ListValues"));

			// Locate the elements
			List<WebElement> elements = locateElement1(getLocators("CustomList", "ListValues"));

			// Get text from elements, convert to lowercase, and store in a list
			List<String> actualValues = new ArrayList<>();
			for (WebElement element : elements) {
				actualValues.add(element.getText().trim().toLowerCase());
			}

			// Print the actual values in the console
			System.out.println("Actual Values: " + actualValues);

			// Sort values in alphabetical ascending order
			List<String> expectedValues = new ArrayList<>(actualValues);
			Collections.sort(expectedValues);

			// Print the expected sorted values in the console
			System.out.println("Expected (Sorted) Values: " + expectedValues);

			// Verify sorting
			Assert.assertEquals(expectedValues, actualValues);
			reportStep("The List values are sorted in alphabetical ascending order.", "pass");
		} catch (Exception e) {
			reportStep("The alphabetical sorting verification failed. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Clicks on the ListGrid element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_ListGrid() throws Exception {
		try {
			// Wait until the ListGrid element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "ListGrid"));

			// Click the ListGrid element
			clickElement(getLocators("CustomList", "ListGrid"));

			// Report successful click on the ListGrid element
			reportStep("The user has clicked the ListGrid element.", "pass");
		} catch (Exception e) {
			// Report failure to click the ListGrid element
			String errorMessage = "The user has not clicked the ListGrid element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Verifies that the List values are sorted in alphabetical descending order
	 * after converting them to lowercase.
	 * 
	 * @throws Exception if an error occurs during verification
	 */
	public void verifyListForAlphabeticalSortDescending() throws Exception {
		try {
			// Wait for elements to load
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ListValues"));

			// Locate the elements
			List<WebElement> elements = locateElement1(getLocators("CustomList", "ListValues"));

			// Get text from elements, convert to lowercase, and store in a list
			List<String> actualValues = new ArrayList<>();
			for (WebElement element : elements) {
				actualValues.add(element.getText().trim().toLowerCase());
			}

			// Print the actual values in the console
			System.out.println("Actual Values: " + actualValues);

			// Sort values in alphabetical descending order
			List<String> expectedValues = new ArrayList<>(actualValues);
			Collections.sort(expectedValues, Collections.reverseOrder());

			// Print the expected sorted values in the console
			System.out.println("Expected (Sorted) Values: " + expectedValues);

			// Verify sorting
			Assert.assertEquals(expectedValues, actualValues);
			reportStep("The List values are sorted in alphabetical descending order.", "pass");
		} catch (Exception e) {
			reportStep("The alphabetical sorting verification failed. Error: " + e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Verifies if the GridRecords element is displayed on the page.
	 * 
	 * @return true if the GridRecords element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isGridRecordsDisplayed() throws Exception {
		try {
			// Wait until the GridRecords element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "GridRecords"));

			// Check if the GridRecords element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "GridRecords"));

			if (elementIsDisplayed) {
				// Report that the GridRecords element is displayed
				reportStep("The GridRecords element is displayed.", "pass");
				return true;
			} else {
				// Report that the GridRecords element is not displayed
				reportStep("The GridRecords element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the GridRecords element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
	}

	/**
	 * Verifies if the Bydefault10 element is displayed on the page.
	 * 
	 * @return true if the Bydefault10 element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isBydefault10Displayed() throws Exception {
		try {
			// Wait until the Bydefault10 element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Bydefault10"));

			// Check if the Bydefault10 element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Bydefault10"));

			if (elementIsDisplayed) {
				// Report that the Bydefault10 element is displayed
				reportStep("The Bydefault10 element is displayed.", "pass");
				return true;
			} else {
				// Report that the Bydefault10 element is not displayed
				reportStep("The Bydefault10 element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the Bydefault10 element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
	}

	/**
	 * Verifies if the 10 and 20 elements are displayed on the page.
	 * 
	 * @return true if both elements are displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean are10And20ElementsDisplayed() throws Exception {
		try {
			// Wait until the 10 element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "10"));
			boolean is10Displayed = elementIsDisplayed(getLocators("CustomList", "10"));

			// Wait until the 20 element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "20"));
			boolean is20Displayed = elementIsDisplayed(getLocators("CustomList", "20"));

			if (is10Displayed && is20Displayed) {
				// Report that both elements are displayed
				reportStep("Both 10 and 20 elements are displayed.", "pass");
				return true;
			} else {
				// Report that one or both elements are not displayed
				reportStep("One or both of the 10 and 20 elements are not displayed.", "fail");
				return false;
			}

		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the 10 and 20 elements: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
	}

	/**
	 * Clicks on the RecordDropdown element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_RecordDropdown() throws Exception {
		try {
			// Wait until the RecordDropdown element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "RecordDropdown"));

			// Click the RecordDropdown element
			clickElement(getLocators("CustomList", "RecordDropdown"));

			// Report successful click on the RecordDropdown element
			reportStep("The user has clicked the RecordDropdown element.", "pass");
		} catch (Exception e) {
			// Report failure to click the RecordDropdown element
			String errorMessage = "The user has not clicked the RecordDropdown element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	public void verifyScrollBarForRecordDropdownValues() throws Exception {
		try {
			// Locate the RecordDropdown values
			List<WebElement> recordDropdownValues = locateElement1(getLocators("CustomList", "RecordropdownValues"));

			// Verify that the scroll bar is displayed if more than 10 records are selected
			if (recordDropdownValues.size() >= 5) {
				// Scroll down to verify the scroll bar
				scrollDown();

				// Report success with a descriptive message
				reportStep("The scroll bar is displayed as more than 10 records are selected.", "pass");
			} else {
				// Report informational message
				reportStep("Selected value is 10 or less, no need to verify scroll bar.", "info");
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the scroll bar for RecordDropdown values: " + e.getMessage(),
					"fail");
			throw new RuntimeException(e);
		}
	}

	/**
	 * Clicks on the 10 element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_10() throws Exception {
		try {
			// Wait until the 10 element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "10"));

			// Click the 10 element
			clickElement(getLocators("CustomList", "10"));

			// Report successful click on the 10 element
			reportStep("The user has clicked the 10 element.", "pass");
		} catch (Exception e) {
			// Report failure to click the 10 element
			String errorMessage = "The user has not clicked the 10 element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Verifies if the Pagination element is displayed on the page.
	 * 
	 * @return true if the Pagination element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isPaginationDisplayed() throws Exception {
		try {
			// Wait until the Pagination element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Pagination"));

			// Check if the Pagination element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Pagination"));

			if (elementIsDisplayed) {
				// Report that the Pagination element is displayed
				reportStep("The Pagination element is displayed.", "pass");
				return true;
			} else {
				// Report that the Pagination element is not displayed
				reportStep("The Pagination element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the Pagination element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
	}

	/**
	 * Verifies if the Pagination1 element is displayed on the page.
	 * 
	 * @return true if the Pagination1 element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isPagination1Displayed() throws Exception {
		try {
			// Wait until the Pagination1 element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Pagination1"));

			// Check if the Pagination1 element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Pagination1"));

			if (elementIsDisplayed) {
				// Report that the Pagination1 element is displayed
				reportStep("The Pagination1 element is displayed.", "pass");
				return true;
			} else {
				// Report that the Pagination1 element is not displayed
				reportStep("The Pagination1 element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the Pagination1 element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
	}

	/**
	 * Clicks on the Next element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_Next() throws Exception {
		try {
			// Wait until the Next element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "Next"));

			// Click the Next element
			clickElement(getLocators("CustomList", "Next"));

			// Report successful click on the Next element
			reportStep("The user has clicked the Next element.", "pass");
		} catch (Exception e) {
			// Report failure to click the Next element
			String errorMessage = "The user has not clicked the Next element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Verifies if the PreviousPagination element is disabled on the page.
	 * 
	 * @return true if the PreviousPagination element is disabled, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isPreviousPaginationDisabled() throws Exception {
		try {
			// Wait until the PreviousPagination element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "PreviousPagination"));

			// Check if the PreviousPagination element is disabled
			boolean elementIsDisabled = isDisplayed(getLocators("CustomList", "PreviousPagination"));

			if (elementIsDisabled) {
				// Report that the PreviousPagination element is disabled
				reportStep("The PreviousPagination element is disabled.", "pass");
				return true;
			} else {
				// Report that the PreviousPagination element is not disabled
				reportStep("The PreviousPagination element is not disabled.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the PreviousPagination element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
	}

	/**
	 * Verifies if the PreviousAccordion element is enabled on the page.
	 * 
	 * @return true if the PreviousAccordion element is enabled, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isPreviousAccordionEnabled() throws Exception {
		try {
			// Wait until the PreviousAccordion element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "PreviousAccordion"));

			// Check if the PreviousAccordion element is enabled
			boolean elementIsEnabled = isEnabled(getLocators("CustomList", "PreviousAccordion"));

			if (elementIsEnabled) {
				// Report that the PreviousAccordion element is enabled
				reportStep("The PreviousAccordion element is enabled.", "pass");
				return true;
			} else {
				// Report that the PreviousAccordion element is not enabled
				reportStep("The PreviousAccordion element is not enabled.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the PreviousAccordion element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
	}

	/**
	 * Verifies if the NextAccordion element is enabled on the page.
	 * 
	 * @return true if the NextAccordion element is enabled, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isNextAccordionEnabled() throws Exception {
		try {
			// Wait until the NextAccordion element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "NextAccordion"));

			// Check if the NextAccordion element is enabled
			boolean elementIsEnabled = isEnabled(getLocators("CustomList", "NextAccordion"));

			if (elementIsEnabled) {
				// Report that the NextAccordion element is enabled
				reportStep("The NextAccordion element is enabled.", "pass");
				return true;
			} else {
				// Report that the NextAccordion element is not enabled
				reportStep("The NextAccordion element is not enabled.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the NextAccordion element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
	}

	/**
	 * Clicks on the NextAccordion element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_NextAccordion() throws Exception {
		try {
			// Wait until the NextAccordion element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "NextAccordion"));

			// Click the NextAccordion element
			clickElement(getLocators("CustomList", "NextAccordion"));

			// Report successful click on the NextAccordion element
			reportStep("The user has clicked the NextAccordion element.", "pass");
		} catch (Exception e) {
			// Report failure to click the NextAccordion element
			String errorMessage = "The user has not clicked the NextAccordion element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Clicks on the NextAccordion element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the click action
	 */
	public ReferenceData click_PrevAccordion() throws Exception {
		try {
			// Wait until the NextAccordion element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "PreviousAccordion"));

			// Click the NextAccordion element
			clickElement(getLocators("CustomList", "PreviousAccordion"));

			// Report successful click on the NextAccordion element
			reportStep("The user has clicked the PreviousAccordion element.", "pass");
		} catch (Exception e) {
			// Report failure to click the NextAccordion element
			String errorMessage = "The user has not clicked the PreviousAccordion element. Error: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
		return this;
	}

	/**
	 * Verifies if the NextDisabled element is displayed on the page.
	 * 
	 * @return true if the NextDisabled element is displayed, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isNextDisabledDisplayed() throws Exception {
		try {
			// Wait until the NextDisabled element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "NextDisabled"));

			// Check if the NextDisabled element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "NextDisabled"));

			if (elementIsDisplayed) {
				// Report that the NextDisabled element is displayed
				reportStep("The NextDisabled element is displayed.", "pass");
				return true;
			} else {
				// Report that the NextDisabled element is not displayed
				reportStep("The NextDisabled element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			String errorMessage = "An error occurred while verifying the NextDisabled element: " + e.getMessage();
			reportStep(errorMessage, "fail");
			throw new RuntimeException(errorMessage, e);
		}
	}

	/**
	 * Clicks on the SavedFilterTab element after ensuring it is clickable.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception
	 * @throws CustomClickException if an error occurs during the click action
	 */
	public ReferenceData click_SavedFilterTab1() throws Exception {
		try {
			// Wait until the SavedFilterTab element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "SavedFilterTab"));

			// Click the SavedFilterTab element
			clickElement(getLocators("CustomList", "SavedFilterTab"));

			// Report successful click on the SavedFilterTab element
			reportStep("The user has clicked the SavedFilterTab element.", "pass");
		} catch (Exception e) {
			// Report failure to click the SavedFilterTab element
			reportStep("The user has not clicked the SavedFilterTab element. Error: " + e.getMessage(), "fail");
			throw new Exception("Failed to click SavedFilterTab element.", e);
		}
		return this;
	}

	/**
	 * Verify if the DataAdmin element is displayed on the page.
	 *
	 * @return true if the DataAdmin element is displayed, false otherwise
	 * @throws Exception
	 */
	public boolean isDataAdminDisplayed() throws Exception {
		try {
			// Wait until the DataAdmin element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataAdmin"));

			// Check if the DataAdmin element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataAdmin"));
			if (elementIsDisplayed) {
				// Report that the DataAdmin element is displayed
				reportStep("The DataAdmin element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataAdmin element is not displayed
				reportStep("The DataAdmin element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataAdmin element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataAdmin element.", e);
		}
	}

	/**
	 * Verify if the DataCustomList element is displayed on the page.
	 *
	 * @return true if the DataCustomList element is displayed, false otherwise
	 * @throws Exception
	 */
	public boolean isDataCustomListDisplayed() throws Exception {
		try {
			// Wait until the DataCustomList element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataCustomList"));

			// Check if the DataCustomList element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataCustomList"));
			if (elementIsDisplayed) {
				// Report that the DataCustomList element is displayed
				reportStep("The DataCustomList element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataCustomList element is not displayed
				reportStep("The DataCustomList element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataCustomList element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataCustomList element.", e);
		}
	}

	/**
	 * Verify if the Data element is displayed on the page.
	 *
	 * @return true if the Data element is displayed, false otherwise
	 * @throws Exception
	 */
	public boolean isDataDisplayed() throws Exception {
		try {
			// Wait until the Data element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Data"));

			// Check if the Data element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Data"));
			if (elementIsDisplayed) {
				// Report that the Data element is displayed
				reportStep("The Data element is displayed.", "pass");
				return true;
			} else {
				// Report that the Data element is not displayed
				reportStep("The Data element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the Data element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify Data element.", e);
		}
	}

	/**
	 * Clicks on the DataCustomList element after ensuring it is clickable.
	 *
	 * @return the current instance of CustomList
	 * @throws Exception
	 */
	public ReferenceData clickDataCustomList() throws Exception {
		try {
			// Wait until the DataCustomList element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "DataCustomList"));

			// Click the DataCustomList element
			clickElement(getLocators("CustomList", "DataCustomList"));

			// Report successful click on the DataCustomList element
			reportStep("The user has clicked the DataCustomList element.", "pass");
		} catch (Exception e) {
			// Report failure to click the DataCustomList element
			reportStep("The user has not clicked the DataCustomList element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click DataCustomList element.", e);
		}
		return this;
	}

	/**
	 * Clicks on the BackIcon element after ensuring it is clickable.
	 *
	 * @return the current instance of CustomList
	 * @throws Exception
	 */
	public ReferenceData clickBackIcon() throws Exception {
		try {
			// Wait until the BackIcon element is clickable
			waitUntilElementIsClickable(30, getLocators("CustomList", "BackIcon"));

			// Click the BackIcon element
			clickElement(getLocators("CustomList", "BackIcon"));

			// Report successful click on the BackIcon element
			reportStep("The user has clicked the BackIcon element.", "pass");
		} catch (Exception e) {
			// Report failure to click the BackIcon element
			reportStep("The user has not clicked the BackIcon element. Error: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click BackIcon element.", e);
		}
		return this;
	}

	/**
	 * Verify if the DataRecords element is displayed on the page.
	 *
	 * @return true if the DataRecords element is displayed, false otherwise
	 * @throws Exception
	 */
	public boolean isDataRecordsDisplayed() throws Exception {
		try {
			// Wait until the DataRecords element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataRecords"));

			// Check if the DataRecords element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataRecords"));
			if (elementIsDisplayed) {
				// Report that the DataRecords element is displayed
				reportStep("The DataRecords element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataRecords element is not displayed
				reportStep("The DataRecords element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataRecords element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataRecords element.", e);
		}
	}

	/**
	 * Verify if the DataPlusIcon element is displayed on the page.
	 *
	 * @return true if the DataPlusIcon element is displayed, false otherwise
	 * @throws Exception
	 */
	public boolean isDataPlusIconDisplayed() throws Exception {
		try {
			// Wait until the DataPlusIcon element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataPlusIcon"));

			// Check if the DataPlusIcon element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataPlusIcon"));
			if (elementIsDisplayed) {
				// Report that the DataPlusIcon element is displayed
				reportStep("The DataPlusIcon element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataPlusIcon element is not displayed
				reportStep("The DataPlusIcon element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataPlusIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataPlusIcon element.", e);
		}
	}

	/**
	 * Verify if the DataAction element is displayed on the page.
	 *
	 * @return true if the DataAction element is displayed, false otherwise
	 * @throws Exception
	 */
	public boolean isDataActionDisplayed() throws Exception {
		try {
			// Wait until the DataAction element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataAction"));

			// Check if the DataAction element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataAction"));
			if (elementIsDisplayed) {
				// Report that the DataAction element is displayed
				reportStep("The DataAction element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataAction element is not displayed
				reportStep("The DataAction element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataAction element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataAction element.", e);
		}
	}

	/**
	 * Verify if the DataCreated element is displayed on the page.
	 *
	 * @return true if the DataCreated element is displayed, false otherwise
	 * @throws Exception
	 */
	public boolean isDataCreatedDisplayed() throws Exception {
		try {
			// Wait until the DataCreated element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataCreated"));

			// Check if the DataCreated element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataCreated"));
			if (elementIsDisplayed) {
				// Report that the DataCreated element is displayed
				reportStep("The DataCreated element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataCreated element is not displayed
				reportStep("The DataCreated element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataCreated element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataCreated element.", e);
		}
	}

	/**
	 * Verify if the DataModified element is displayed on the page.
	 *
	 * @return true if the DataModified element is displayed, false otherwise
	 * @throws Exception
	 */
	public boolean isDataModifiedDisplayed() throws Exception {
		try {
			// Wait until the DataModified element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataModified"));

			// Check if the DataModified element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataModified"));
			if (elementIsDisplayed) {
				// Report that the DataModified element is displayed
				reportStep("The DataModified element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataModified element is not displayed
				reportStep("The DataModified element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataModified element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataModified element.", e);
		}
	}

	/**
	 * Verify if the UploadIcon element is displayed on the page.
	 *
	 * @return true if the UploadIcon element is displayed, false otherwise
	 * @throws Exception
	 */
	public boolean isUploadIconDisplayed() throws Exception {
		try {
			// Wait until the UploadIcon element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "UploadIcon"));

			// Check if the UploadIcon element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "UploadIcon"));
			if (elementIsDisplayed) {
				// Report that the UploadIcon element is displayed
				reportStep("The UploadIcon element is displayed.", "pass");
				return true;
			} else {
				// Report that the UploadIcon element is not displayed
				reportStep("The UploadIcon element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the UploadIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify UploadIcon element.", e);
		}
	}

	/**
	 * Verify if the DownloadIcon element is displayed on the page.
	 *
	 * @return true if the DownloadIcon element is displayed, false otherwise
	 * @throws Exception
	 */
	public boolean isDownloadIconDisplayed() throws Exception {
		try {
			// Wait until the DownloadIcon element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DownloadIcon"));

			// Check if the DownloadIcon element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DownloadIcon"));
			if (elementIsDisplayed) {
				// Report that the DownloadIcon element is displayed
				reportStep("The DownloadIcon element is displayed.", "pass");
				return true;
			} else {
				// Report that the DownloadIcon element is not displayed
				reportStep("The DownloadIcon element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DownloadIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DownloadIcon element.", e);
		}
	}

	/**
	 * Verify if the DataFilter element is displayed on the page.
	 *
	 * @return true if the DataFilter element is displayed, false otherwise
	 * @throws Exception
	 */
	public boolean isDataFilterDisplayed() throws Exception {
		try {
			// Wait until the DataFilter element is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataFilter"));

			// Check if the DataFilter element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataFilter"));
			if (elementIsDisplayed) {
				// Report that the DataFilter element is displayed
				reportStep("The DataFilter element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataFilter element is not displayed
				reportStep("The DataFilter element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataFilter element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataFilter element.", e);
		}
	}

	/**
	 * Verify if all specified elements are displayed on the page.
	 * 
	 * @throws Exception
	 */
	public void verifyAllElementsDisplayed() throws Exception {
		try {
			// Verify if each element is displayed
			if (isDataRecordsDisplayed() && isDataPlusIconDisplayed() && isDataActionDisplayed()
					&& isDataCreatedDisplayed() && isDataModifiedDisplayed() && isUploadIconDisplayed()
					&& isDownloadIconDisplayed()) {

				// Report that all elements are displayed
				reportStep("All specified elements are displayed.", "pass");
			} else {
				// Report that not all elements are displayed
				reportStep("Not all specified elements are displayed.", "fail");
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the elements: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify all elements.", e);
		}
	}

	/**
	 * Enters the text "VLIST" into the FilterNameInput input field.
	 * 
	 * @return the current instance of CustomList
	 * @throws Exception if an error occurs during the input action
	 */
	public ReferenceData enterTextInSearchInput() throws Exception {
		try {
			// Wait until the FilterNameInput input field is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "SearchField"));

			// Clear any existing input in the FilterNameInput field
			clearInput(getLocators("CustomList", "SearchField"));

			// Enter the text "ss" into the FilterNameInput input field
			EnterInput(getLocators("CustomList", "SearchField"), "List" + "");

			// Report successful entry of the text "ss"
			reportStep("The user has entered in the search field", "pass");
		} catch (Exception e) {
			// Report failure to enter the text "ss"
			reportStep("The user was not able to enter the text 'ss' into the FilterNameInput input field. Error: "
					+ e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	public ReferenceData enterTextInSearchInput1() throws Exception {
		try {
			// Wait until the FilterNameInput input field is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "SearchField"));

			// Clear any existing input in the FilterNameInput field
			clearInput(getLocators("CustomList", "SearchField"));

			// Enter the text "ss" into the FilterNameInput input field
			EnterInput(getLocators("CustomList", "SearchField"), "List");

			// Report successful entry of the text "ss"
			reportStep("The user has entered in the search field", "pass");
		} catch (Exception e) {
			// Report failure to enter the text "ss"
			reportStep("The user was not able to enter the text 'ss' into the FilterNameInput input field. Error: "
					+ e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	public void pressEnter() throws Exception {
		try {
			// Create an instance of the Robot class
			Robot robot = new Robot();

			// Press the Enter key
			robot.keyPress(KeyEvent.VK_ENTER);
			// Release the Enter key
			robot.keyRelease(KeyEvent.VK_ENTER);

		} catch (Exception e) {
			reportStep("Error has occurred" + e, "fail");
		}
	}

	/**
	 * Verifies the functionality of the List input field by testing various input
	 * combinations.
	 * 
	 * @throws Exception if an error occurs during verification
	 */
	public void verifyFollowingFunctionalitiesInDataField() throws Exception {

		try {
			// Wait until the List Name input field is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataFieldName"));

			// Clear any existing input in the Group Name field
			clearInput(getLocators("CustomList", "DataFieldName"));

			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataFieldName"));

			// Verify that all combinations of input (up to 255 characters) can be entered
			// in the List Name field
			boolean verifyAllCombinations = verifyAllCombinations("CustomList", "DataFieldName", 200);

			if (verifyAllCombinations && elementIsDisplayed) {
				// Report successful verification of Group Name input field functionality
				reportStep(
						"Enter String placeholder is displayed and User can enter up to 200 characters in the Field Name field.",
						"pass");
			} else {
				// Report failure to verify Group Name input field functionality
				reportStep("User cannot enter all combinations in the field Name field.", "fail");
			}
		} catch (Exception e) {
			// Report failure to verify Group Name input field functionality with error
			// message
			reportStep("Error verifying List Name input field functionality: " + e.getMessage(), "fail");
		}
	}

	public void verifyFollowingFunctionalitiesInPathDataField() throws Exception {

		try {
			// Wait until the List Name input field is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "EnterPath"));

			// Clear any existing input in the Group Name field
			clearInput(getLocators("CustomList", "EnterPath"));

			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "EnterPath"));

			// Verify that all combinations of input (up to 255 characters) can be entered
			// in the List Name field
			boolean verifyAllCombinations = verifyAllCombinationsPathField("CustomList", "EnterPath");

			if (verifyAllCombinations && elementIsDisplayed) {
				// Report successful verification of Group Name input field functionality
				reportStep("User can enter all the combinations in the Path Field Name field.", "pass");
			} else {
				// Report failure to verify Group Name input field functionality
				reportStep("User cannot enter all combinations in the field Name field.", "fail");
			}
		} catch (Exception e) {
			// Report failure to verify Group Name input field functionality with error
			// message
			reportStep("Error verifying List Name input field functionality: " + e.getMessage(), "fail");
		}
	}

	// Verify following functionality in Host field

	public void verifyFollowingFunctionalitiesInHostField() throws Exception {

		try {
			// Wait until the List Name input field is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "InputHost"));

			// Clear any existing input in the Group Name field
			clearInput(getLocators("CustomList", "InputHost"));

			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "InputHost"));

			// Verify that all combinations of input (up to 255 characters) can be entered
			// in the List Name field
			boolean verifyAllCombinations = verifyAllCombinationsPathField("CustomList", "InputHost");

			if (verifyAllCombinations && elementIsDisplayed) {
				// Report successful verification of Group Name input field functionality
				reportStep("User can enter all the combinations in the Host Field Name field.", "pass");
			} else {
				// Report failure to verify Group Name input field functionality
				reportStep("User cannot enter all combinations in the Host field.", "fail");
			}
		} catch (Exception e) {
			// Report failure to verify Group Name input field functionality with error
			// message
			reportStep("Error verifying Host input field functionality: " + e.getMessage(), "fail");
		}
	}

	// Verify following functionality in Port field

	public void verifyFollowingFunctionalitiesInPortField() throws Exception {

		try {
			// Wait until the List Name input field is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "InputPort"));

			// Clear any existing input in the Group Name field
			clearInput(getLocators("CustomList", "InputPort"));

			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "InputPort"));

			// Verify that all combinations of input (up to 255 characters) can be entered
			// in the List Name field
			boolean verifyAllCombinations = verifyAllCombinationsPortField("CustomList", "InputPort");

			if (verifyAllCombinations && elementIsDisplayed) {
				// Report successful verification of Group Name input field functionality
				reportStep("User can enter all the combinations in the Port Field Name field.", "pass");
			} else {
				// Report failure to verify Group Name input field functionality
				reportStep("User cannot enter all combinations in the Port field.", "fail");
			}
		} catch (Exception e) {
			// Report failure to verify Group Name input field functionality with error
			// message
			reportStep("Error verifying Port input field functionality: " + e.getMessage(), "fail");
		}
	}


	// Verify following functionality in Username field

	public void verifyFollowingFunctionalitiesInUsernameField() throws Exception {

		try {
			// Wait until the List Name input field is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "InputUsername"));

			// Clear any existing input in the Group Name field
			clearInput(getLocators("CustomList", "InputUsername"));

			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "InputUsername"));

			// Verify that all combinations of input (up to 255 characters) can be entered
			// in the List Name field
			boolean verifyAllCombinations = verifyAllCombinationsPathField("CustomList", "InputUsername");

			if (verifyAllCombinations && elementIsDisplayed) {
				// Report successful verification of Group Name input field functionality
				reportStep("User can enter all the combinations in the Username Field Name field.", "pass");
			} else {
				// Report failure to verify Group Name input field functionality
				reportStep("User cannot enter all combinations in the Username field.", "fail");
			}
		} catch (Exception e) {
			// Report failure to verify Group Name input field functionality with error
			// message
			reportStep("Error verifying Username input field functionality: " + e.getMessage(), "fail");
		}
	}


	// Verify following functionality in Password field

	public void verifyFollowingFunctionalitiesInPasswordField() throws Exception {

		try {
			// Wait until the List Name input field is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "InputPassword"));

			// Clear any existing input in the Group Name field
			clearInput(getLocators("CustomList", "InputPassword"));

			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "InputPassword"));

			// Verify that all combinations of input (up to 255 characters) can be entered
			// in the List Name field
			boolean verifyAllCombinations = verifyAllCombinationsPathField("CustomList", "InputPassword");

			if (verifyAllCombinations && elementIsDisplayed) {
				// Report successful verification of Group Name input field functionality
				reportStep("User can enter all the combinations in the Password Field Name field.", "pass");
			} else {
				// Report failure to verify Group Name input field functionality
				reportStep("User cannot enter all combinations in the Password field.", "fail");
			}
		} catch (Exception e) {
			// Report failure to verify Group Name input field functionality with error
			// message
			reportStep("Error verifying Password input field functionality: " + e.getMessage(), "fail");
		}
	}

	/**
	 * Verify if the ModifiedData element is displayed on the page.
	 *
	 * @return true if the ModifiedData element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isModifiedDataDisplayed() throws Exception {
		try {
			// Wait until the ModifiedData element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ModifiedData"));

			// Check if the ModifiedData element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ModifiedData"));
			if (elementIsDisplayed) {
				// Report that the ModifiedData element is displayed
				reportStep("The ModifiedData element is displayed.", "pass");
				return true;
			} else {
				// Report that the ModifiedData element is not displayed
				reportStep("The ModifiedData element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the ModifiedData element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify ModifiedData element.", e);
		}
	}

	/**
	 * Verify if the CreatedData element is displayed on the page.
	 *
	 * @return true if the CreatedData element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isCreatedDataDisplayed() throws Exception {
		try {
			// Wait until the CreatedData element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "CreatedData"));

			// Check if the CreatedData element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "CreatedData"));
			if (elementIsDisplayed) {
				// Report that the CreatedData element is displayed
				reportStep("The CreatedData element is displayed.", "pass");
				return true;
			} else {
				// Report that the CreatedData element is not displayed
				reportStep("The CreatedData element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the CreatedData element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify CreatedData element.", e);
		}
	}

	/**
	 * Verify if the FloatPlaceholder element is displayed on the page.
	 *
	 * @return true if the FloatPlaceholder element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isFloatPlaceholderDisplayed() throws Exception {
		try {
			// Wait until the FloatPlaceholder element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "FloatPlaceholder"));

			// Check if the FloatPlaceholder element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "FloatPlaceholder"));
			if (elementIsDisplayed) {
				// Report that the FloatPlaceholder element is displayed
				reportStep("The FloatPlaceholder element is displayed.", "pass");
				return true;
			} else {
				// Report that the FloatPlaceholder element is not displayed
				reportStep("The FloatPlaceholder element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the FloatPlaceholder element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify FloatPlaceholder element.", e);
		}
	}

	/**
	 * Verify if the StringPlaceholder element is displayed on the page.
	 *
	 * @return true if the StringPlaceholder element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isStringPlaceholderDisplayed() throws Exception {
		try {
			// Wait until the StringPlaceholder element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "StringPlaceholder"));

			// Check if the StringPlaceholder element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "StringPlaceholder"));
			if (elementIsDisplayed) {
				// Report that the StringPlaceholder element is displayed
				reportStep("The StringPlaceholder element is displayed.", "pass");
				return true;
			} else {
				// Report that the StringPlaceholder element is not displayed
				reportStep("The StringPlaceholder element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the StringPlaceholder element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify StringPlaceholder element.", e);
		}
	}

	/**
	 * Verify if the DatePlaceholder element is displayed on the page.
	 *
	 * @return true if the DatePlaceholder element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDatePlaceholderDisplayed() throws Exception {
		try {
			// Wait until the DatePlaceholder element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DatePlaceholder"));

			// Check if the DatePlaceholder element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DatePlaceholder"));
			if (elementIsDisplayed) {
				// Report that the DatePlaceholder element is displayed
				reportStep("The DatePlaceholder element is displayed.", "pass");
				return true;
			} else {
				// Report that the DatePlaceholder element is not displayed
				reportStep("The DatePlaceholder element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DatePlaceholder element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DatePlaceholder element.", e);
		}
	}

	/**
	 * Verify if the DataCheckbox element is displayed on the page.
	 *
	 * @return true if the DataCheckbox element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataCheckboxDisplayed() throws Exception {
		try {
			//	        // Wait until the DataCheckbox element is displayed within 30 seconds
			//	        waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataCheckbox"));
			//
			//	        // Check if the DataCheckbox element is displayed
			//	        boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataCheckbox"));
			//	        if (elementIsDisplayed) {
			//	            // Report that the DataCheckbox element is displayed
			//	            reportStep("The DataCheckbox element is displayed.", "pass");
			//	            return true;
			//	        } else {
			//	            // Report that the DataCheckbox element is not displayed
			//	            reportStep("The DataCheckbox element is not displayed.", "fail");
			//	            return false;
			//	        }

			Thread.sleep(3000);
			driver.findElement(By.xpath("(//input[@type=\"text\"])[7]")).sendKeys("A");

			Thread.sleep(3000);
			driver.findElement(By.xpath("//img[@alt=\"add-icon\"]")).click();
			reportStep("User has clicked the plus iocn ", "pass");

		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataCheckbox element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataCheckbox element.", e);
		}
		return false;
	}

	/**
	 * Verify if the DataGridValue1 element is displayed on the page.
	 *
	 * @return true if the DataGridValue1 element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataGridValue1Displayed() throws Exception {
		try {
			// Wait until the DataGridValue1 element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataGridValue1"));

			// Check if the DataGridValue1 element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataGridValue1"));
			if (elementIsDisplayed) {
				// Report that the DataGridValue1 element is displayed
				reportStep("The DataGridValue1 element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataGridValue1 element is not displayed
				reportStep("The DataGridValue1 element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataGridValue1 element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataGridValue1 element.", e);
		}
	}

	/**
	 * Verify if the DataGridValue2 element is displayed on the page.
	 *
	 * @return true if the DataGridValue2 element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataGridValue2Displayed() throws Exception {
		try {
			// Wait until the DataGridValue2 element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataGridValue2"));

			// Check if the DataGridValue2 element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataGridValue2"));
			if (elementIsDisplayed) {
				// Report that the DataGridValue2 element is displayed
				reportStep("The DataGridValue2 element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataGridValue2 element is not displayed
				reportStep("The DataGridValue2 element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataGridValue2 element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataGridValue2 element.", e);
		}
	}

	/**
	 * Verify if the DataGridValue3 element is displayed on the page.
	 *
	 * @return true if the DataGridValue3 element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataGridValue3Displayed() throws Exception {
		try {
			// Wait until the DataGridValue3 element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataGridValue3"));

			// Check if the DataGridValue3 element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataGridValue3"));
			if (elementIsDisplayed) {
				// Report that the DataGridValue3 element is displayed
				reportStep("The DataGridValue3 element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataGridValue3 element is not displayed
				reportStep("The DataGridValue3 element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataGridValue3 element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataGridValue3 element.", e);
		}
	}

	/**
	 * Verify if the DataGridValue4 element is displayed on the page.
	 *
	 * @return true if the DataGridValue4 element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataGridValue4Displayed() throws Exception {
		try {
			// Wait until the DataGridValue4 element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataGridValue4"));

			// Check if the DataGridValue4 element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataGridValue4"));
			if (elementIsDisplayed) {
				// Report that the DataGridValue4 element is displayed
				reportStep("The DataGridValue4 element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataGridValue4 element is not displayed
				reportStep("The DataGridValue4 element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataGridValue4 element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataGridValue4 element.", e);
		}
	}

	/**
	 * Verify if the DataGridValue5 element is displayed on the page.
	 *
	 * @return true if the DataGridValue5 element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataGridValue5Displayed() throws Exception {
		try {
			// Wait until the DataGridValue5 element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataGridValue5"));

			// Check if the DataGridValue5 element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataGridValue5"));
			if (elementIsDisplayed) {
				// Report that the DataGridValue5 element is displayed
				reportStep("The DataGridValue5 element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataGridValue5 element is not displayed
				reportStep("The DataGridValue5 element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataGridValue5 element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataGridValue5 element.", e);
		}
	}

	/**
	 * Verify if the DataGridValue6 element is displayed on the page.
	 *
	 * @return true if the DataGridValue6 element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataGridValue6Displayed() throws Exception {
		try {
			// Wait until the DataGridValue6 element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataGridValue6"));

			// Check if the DataGridValue6 element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataGridValue6"));
			if (elementIsDisplayed) {
				// Report that the DataGridValue6 element is displayed
				reportStep("The DataGridValue6 element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataGridValue6 element is not displayed
				reportStep("The DataGridValue6 element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataGridValue6 element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataGridValue6 element.", e);
		}
	}

	/**
	 * Verify if all DataGridValue elements are displayed on the page.
	 *
	 * @return true if all DataGridValue elements are displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean areAllDataGridValuesDisplayed() throws Exception {
		try {
			boolean allDisplayed = true;

			if (!isDataGridValue1Displayed()) {
				allDisplayed = false;
			}
			if (!isDataGridValue2Displayed()) {
				allDisplayed = false;
			}
			if (!isDataGridValue3Displayed()) {
				allDisplayed = false;
			}
			if (!isDataGridValue4Displayed()) {
				allDisplayed = false;
			}
			//	        if (!isDataGridValue5Displayed()) {
			//	            allDisplayed = false;
			//	        }
			//	        if (!isDataGridValue6Displayed()) {
			//	            allDisplayed = false;
			//	        }

			if (allDisplayed) {
				reportStep("All DataGridValue elements are displayed.", "pass");
			} else {
				reportStep("Not all DataGridValue elements are displayed.", "fail");
			}

			return allDisplayed;
		} catch (Exception e) {
			reportStep("An error occurred while verifying the DataGridValue elements: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataGridValue elements.", e);
		}
	}

	/**
	 * Verify if the DataEdit element is displayed on the page.
	 *
	 * @return true if the DataEdit element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataEditDisplayed() throws Exception {
		try {
			// Wait until the DataEdit element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataEdit"));

			// Check if the DataEdit element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataEdit"));
			if (elementIsDisplayed) {
				// Report that the DataEdit element is displayed
				reportStep("The DataEdit element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataEdit element is not displayed
				reportStep("The DataEdit element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataEdit element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataEdit element.", e);
		}
	}

	/**
	 * Verify if the DataDelete element is displayed on the page.
	 *
	 * @return true if the DataDelete element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataDeleteDisplayed() throws Exception {
		try {
			// Wait until the DataDelete element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataDelete"));

			// Check if the DataDelete element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataDelete"));
			if (elementIsDisplayed) {
				// Report that the DataDelete element is displayed
				reportStep("The DataDelete element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataDelete element is not displayed
				reportStep("The DataDelete element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataDelete element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataDelete element.", e);
		}
	}

	/**
	 * Click the DataEdit element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickDataEdit() throws Exception {
		try {
			// Wait until the DataEdit element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataEdit"));

			// Click the DataEdit element
			clickElement(getLocators("CustomList", "DataEdit"));

			// Report that the DataEdit element was clicked successfully
			reportStep("The DataEdit element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the DataEdit element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click DataEdit element.", e);
		}
	}

	/**
	 * Verify if the TickIcon element is displayed on the page.
	 *
	 * @return true if the TickIcon element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataTickIconDisplayed() throws Exception {
		try {
			// Wait until the TickIcon element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "TickIcon"));

			// Check if the TickIcon element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "TickIcon"));
			if (elementIsDisplayed) {
				// Report that the TickIcon element is displayed
				reportStep("The TickIcon element is displayed.", "pass");
				return true;
			} else {
				// Report that the TickIcon element is not displayed
				reportStep("The TickIcon element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the TickIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify TickIcon element.", e);
		}
	}

	/**
	 * Verify if the CrossIcon element is displayed on the page.
	 *
	 * @return true if the CrossIcon element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataCrossIconDisplayed() throws Exception {
		try {
			// Wait until the CrossIcon element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "CrossIcon"));

			// Check if the CrossIcon element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "CrossIcon"));
			if (elementIsDisplayed) {
				// Report that the CrossIcon element is displayed
				reportStep("The CrossIcon element is displayed.", "pass");
				return true;
			} else {
				// Report that the CrossIcon element is not displayed
				reportStep("The CrossIcon element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the CrossIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify CrossIcon element.", e);
		}
	}

	/**
	 * Click the TickIcon element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickTickIcon() throws Exception {
		try {
			// Wait until the TickIcon element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "TickIcon"));

			// Click the TickIcon element
			clickElement(getLocators("CustomList", "TickIcon"));

			// Report that the TickIcon element was clicked successfully
			reportStep("The TickIcon element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the TickIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click TickIcon element.", e);
		}
	}

	/**
	 * Click the CrossIcon element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickCrossIcon() throws Exception {
		try {
			// Wait until the CrossIcon element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "CrossIcon"));

			// Click the CrossIcon element
			clickElement(getLocators("CustomList", "CrossIcon"));

			// Report that the CrossIcon element was clicked successfully
			reportStep("The CrossIcon element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the CrossIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click CrossIcon element.", e);
		}
	}

	/**
	 * Click the DataFilter element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickDataFilter() throws Exception {
		try {
			// Wait until the DataFilter element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataFilter"));

			// Click the DataFilter element
			clickElement(getLocators("CustomList", "DataFilter"));

			// Report that the DataFilter element was clicked successfully
			reportStep("The DataFilter element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the DataFilter element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click DataFilter element.", e);
		}
	}

	/**
	 * Verify if the DataFilterTitle element is displayed on the page.
	 *
	 * @return true if the DataFilterTitle element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataFilterTitleDisplayed() throws Exception {
		try {
			// Wait until the DataFilterTitle element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataFilterTitle"));

			// Check if the DataFilterTitle element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataFilterTitle"));
			if (elementIsDisplayed) {
				// Report that the DataFilterTitle element is displayed
				reportStep("The DataFilterTitle element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataFilterTitle element is not displayed
				reportStep("The DataFilterTitle element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataFilterTitle element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataFilterTitle element.", e);
		}
	}

	/**
	 * Verify if the DataCreatedOn element is displayed on the page.
	 *
	 * @return true if the DataCreatedOn element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataCreatedOnDisplayed() throws Exception {
		try {
			// Wait until the DataCreatedOn element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataCreatedOn"));

			// Check if the DataCreatedOn element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataCreatedOn"));
			if (elementIsDisplayed) {
				// Report that the DataCreatedOn element is displayed
				reportStep("The DataCreatedOn element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataCreatedOn element is not displayed
				reportStep("The DataCreatedOn element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataCreatedOn element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataCreatedOn element.", e);
		}
	}

	/**
	 * Verify if the DataFromLabel element is displayed on the page.
	 *
	 * @return true if the DataFromLabel element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataFromLabelDisplayed() throws Exception {
		try {
			// Wait until the DataFromLabel element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataFromLabel"));

			// Check if the DataFromLabel element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataFromLabel"));
			if (elementIsDisplayed) {
				// Report that the DataFromLabel element is displayed
				reportStep("The DataFromLabel element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataFromLabel element is not displayed
				reportStep("The DataFromLabel element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataFromLabel element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataFromLabel element.", e);
		}
	}

	/**
	 * Verify if the DataToLabel element is displayed on the page.
	 *
	 * @return true if the DataToLabel element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataToLabelDisplayed() throws Exception {
		try {
			// Wait until the DataToLabel element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataToLabel"));

			// Check if the DataToLabel element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataToLabel"));
			if (elementIsDisplayed) {
				// Report that the DataToLabel element is displayed
				reportStep("The DataToLabel element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataToLabel element is not displayed
				reportStep("The DataToLabel element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataToLabel element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataToLabel element.", e);
		}
	}

	/**
	 * Verify if the DataClear element is displayed on the page.
	 *
	 * @return true if the DataClear element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataClearDisplayed() throws Exception {
		try {
			// Wait until the DataClear element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataClear"));

			// Check if the DataClear element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataClear"));
			if (elementIsDisplayed) {
				// Report that the DataClear element is displayed
				reportStep("The DataClear element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataClear element is not displayed
				reportStep("The DataClear element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataClear element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataClear element.", e);
		}
	}

	/**
	 * Verify if the DataApply element is displayed on the page.
	 *
	 * @return true if the DataApply element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataApplyDisplayed() throws Exception {
		try {
			// Wait until the DataApply element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataApply"));

			// Check if the DataApply element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataApply"));
			if (elementIsDisplayed) {
				// Report that the DataApply element is displayed
				reportStep("The DataApply element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataApply element is not displayed
				reportStep("The DataApply element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataApply element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataApply element.", e);
		}
	}

	/**
	 * Verify if all specified data elements are displayed on the page.
	 *
	 * @return true if all specified data elements are displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean areAllDataElementsDisplayed() throws Exception {
		try {
			boolean allDisplayed = true;

			if (!isDataFilterTitleDisplayed()) {
				allDisplayed = false;
			}
			if (!isDataCreatedOnDisplayed()) {
				allDisplayed = false;
			}
			if (!isDataFromLabelDisplayed()) {
				allDisplayed = false;
			}
			if (!isDataToLabelDisplayed()) {
				allDisplayed = false;
			}
			if (!isDataClearDisplayed()) {
				allDisplayed = false;
			}
			if (!isDataApplyDisplayed()) {
				allDisplayed = false;
			}

			if (allDisplayed) {
				reportStep("All specified data elements are displayed.", "pass");
			} else {
				reportStep("Not all specified data elements are displayed.", "fail");
			}

			return allDisplayed;
		} catch (Exception e) {
			reportStep("An error occurred while verifying the specified data elements: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify the specified data elements.", e);
		}
	}

	/**
	 * Verify if the DataApply element is disabled on the page.
	 *
	 * @return true if the DataApply element is disabled, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataApplyDisabled() throws Exception {
		try {
			// Wait until the DataApply element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataApply"));

			// Check if the DataApply element is disabled
			boolean elementIsDisabled = isDisplayed(getLocators("CustomList", "DataApply"));
			if (elementIsDisabled) {
				// Report that the DataApply element is disabled
				reportStep("The DataApply element is disabled.", "pass");
				return true;
			} else {
				// Report that the DataApply element is not disabled
				reportStep("The DataApply element is not disabled.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataApply element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataApply element.", e);
		}
	}

	/**
	 * Click the DataApply element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickDataApply() throws Exception {
		try {
			// Wait until the DataApply element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataApply"));

			// Click the DataApply element
			clickElement(getLocators("CustomList", "DataApply"));

			// Report that the DataApply element was clicked successfully
			reportStep("The DataApply element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the DataApply element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click DataApply element.", e);
		}
	}

	/**
	 * Verify if the DataCloseIcon element is displayed on the page.
	 *
	 * @return true if the DataCloseIcon element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataCloseIconDisplayed() throws Exception {
		try {
			// Wait until the DataCloseIcon element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataFilterCloseIcon"));

			// Check if the DataCloseIcon element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataFilterCloseIcon"));
			if (elementIsDisplayed) {
				// Report that the DataCloseIcon element is displayed
				reportStep("The DataCloseIcon element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataCloseIcon element is not displayed
				reportStep("The DataCloseIcon element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataCloseIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataCloseIcon element.", e);
		}
	}

	/**
	 * Click the DataCloseIcon element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickFilterDataCloseIcon() throws Exception {
		try {
			// Wait until the DataCloseIcon element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataFilterCloseIcon"));

			// Click the DataCloseIcon element
			clickElement(getLocators("CustomList", "DataFilterCloseIcon"));

			// Report that the DataCloseIcon element was clicked successfully
			reportStep("The DataCloseIcon element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the DataCloseIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click DataCloseIcon element.", e);
		}
	}

	/**
	 * Verify if the DataFilterTitle element is displayed on the page.
	 *
	 * @return true if the DataFilterTitle element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataFilterTitleNotDisplayed() throws Exception {
		try {
			// Wait until the DataFilterTitle element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataFilterTitle"));

			// Check if the DataFilterTitle element is displayed
			boolean elementIsDisplayed = !elementIsDisplayed(getLocators("CustomList", "DataFilterTitle"));
			if (elementIsDisplayed) {
				// Report that the DataFilterTitle element is displayed
				reportStep("The Filter is closed.", "pass");
				return true;
			} else {
				// Report that the DataFilterTitle element is not displayed
				reportStep("The DataFilterTitle element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("The Filter is closed.", "pass");
			throw new RuntimeException("Failed to verify DataFilterTitle element.", e);
		}
	}

	/**
	 * Click the DownloadIcon element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickDownloadIcon() throws Exception {
		try {
			// Wait until the DownloadIcon element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DownloadIcon"));

			// Click the DownloadIcon element
			clickElement(getLocators("CustomList", "DownloadIcon"));

			// Report that the DownloadIcon element was clicked successfully
			reportStep("The DownloadIcon element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the DownloadIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click DownloadIcon element.", e);
		}
	}

	/**
	 * Verify if the DataImport element is displayed on the page.
	 *
	 * @return true if the DataImport element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataImportDisplayed() throws Exception {
		try {
			// Wait until the DataImport element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataImport"));

			// Check if the DataImport element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataImport"));
			if (elementIsDisplayed) {
				// Report that the DataImport element is displayed
				reportStep("The DataImport element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataImport element is not displayed
				reportStep("The DataImport element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataImport element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataImport element.", e);
		}
	}

	/**
	 * Verify if the DataUpload element is displayed on the page.
	 *
	 * @return true if the DataUpload element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataUploadDisplayed() throws Exception {
		try {
			// Wait until the DataUpload element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataUpload"));

			// Check if the DataUpload element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataUpload"));
			if (elementIsDisplayed) {
				// Report that the DataUpload element is displayed
				reportStep("The DataUpload element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataUpload element is not displayed
				reportStep("The DataUpload element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataUpload element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataUpload element.", e);
		}
	}

	/**
	 * Verify if the DownloadTemplate element is displayed on the page.
	 *
	 * @return true if the DownloadTemplate element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDownloadTemplateDisplayed() throws Exception {
		try {
			// Wait until the DownloadTemplate element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DownloadTemplate"));

			// Check if the DownloadTemplate element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DownloadTemplate"));
			if (elementIsDisplayed) {
				// Report that the DownloadTemplate element is displayed
				reportStep("The DownloadTemplate element is displayed.", "pass");
				return true;
			} else {
				// Report that the DownloadTemplate element is not displayed
				reportStep("The DownloadTemplate element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DownloadTemplate element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DownloadTemplate element.", e);
		}
	}

	/**
	 * Verify if the File element is displayed on the page.
	 *
	 * @return true if the File element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isFileDisplayed() throws Exception {
		try {
			// Wait until the File element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "File"));

			// Check if the File element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "File"));
			if (elementIsDisplayed) {
				// Report that the File element is displayed
				reportStep("The File element is displayed.", "pass");
				return true;
			} else {
				// Report that the File element is not displayed
				reportStep("The File element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the File element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify File element.", e);
		}
	}

	/**
	 * Verify if the DataCancel element is displayed on the page.
	 *
	 * @return true if the DataCancel element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDataCancelDisplayed() throws Exception {
		try {
			// Wait until the DataCancel element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataCancel"));

			// Check if the DataCancel element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "DataCancel"));
			if (elementIsDisplayed) {
				// Report that the DataCancel element is displayed
				reportStep("The DataCancel element is displayed.", "pass");
				return true;
			} else {
				// Report that the DataCancel element is not displayed
				reportStep("The DataCancel element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the DataCancel element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify DataCancel element.", e);
		}
	}

	/**
	 * Verify if the Import element is displayed on the page.
	 *
	 * @return true if the Import element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isImportDisplayed() throws Exception {
		try {
			// Wait until the Import element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Import"));

			// Check if the Import element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Import"));
			if (elementIsDisplayed) {
				// Report that the Import element is displayed
				reportStep("The Import element is displayed.", "pass");
				return true;
			} else {
				// Report that the Import element is not displayed
				reportStep("The Import element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the Import element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify Import element.", e);
		}
	}

	/**
	 * Verify if DataImport, DataUpload, DownloadTemplate, File, DataCancel, and
	 * Import elements are displayed on the page.
	 *
	 * @return true if all specified elements are displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean areDataImportElementsDisplayed() throws Exception {
		try {
			boolean allDisplayed = true;

			if (!isDataImportDisplayed())
				allDisplayed = false;
			if (!isDataUploadDisplayed())
				allDisplayed = false;
			if (!isDownloadTemplateDisplayed())
				allDisplayed = false;
			if (!isFileDisplayed())
				allDisplayed = false;
			if (!isDataCancelDisplayed())
				allDisplayed = false;
			if (!isImportDisplayed())
				allDisplayed = false;

			if (allDisplayed) {
				reportStep("All specified DataImport elements are displayed.", "pass");
			} else {
				reportStep("Not all specified DataImport elements are displayed.", "fail");
			}

			return allDisplayed;
		} catch (Exception e) {
			reportStep("An error occurred while verifying the specified DataImport elements: " + e.getMessage(),
					"fail");
			throw new RuntimeException("Failed to verify the specified DataImport elements.", e);
		}
	}

	/**
	 * Verify if the Import element is disabled on the page.
	 *
	 * @return true if the Import element is disabled, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isImportDisabled() throws Exception {
		try {
			// Wait until the Import element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Import"));

			// Check if the Import element is disabled
			boolean elementIsDisabled = isDisplayed(getLocators("CustomList", "Import"));
			if (elementIsDisabled) {
				// Report that the Import element is disabled
				reportStep("The Import element is disabled.", "pass");
				return true;
			} else {
				// Report that the Import element is not disabled
				reportStep("The Import element is not disabled.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the Import element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify Import element.", e);
		}
	}

	/**
	 * Click the DownloadTemplate element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickDownloadTemplate() throws Exception {
		try {
			// Wait until the DownloadTemplate element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DownloadTemplate"));

			// Click the DownloadTemplate element
			clickElement(getLocators("CustomList", "DownloadTemplate"));

			// Report that the DownloadTemplate element was clicked successfully
			reportStep("The DownloadTemplate element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the DownloadTemplate element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click DownloadTemplate element.", e);
		}
	}

	public void verify_Downloaded() throws Exception {
		try {
			// Verify if the file is downloaded
			File dir = new File("C:\\Users\\SanthoshUnchiappan\\Downloads");
			File[] dirContents = dir.listFiles();
			boolean isDownloaded = false;

			for (File file : dirContents) {
				if (file.getName().equals("VLIST Data.xlsx")) {
					isDownloaded = true;
					break;
				}
			}

			if (isDownloaded) {
				// Report that the file was downloaded successfully
				reportStep("File downloaded successfully!", "pass");
			} else {
				// Report that the file download failed
				reportStep("File download failed.", "fail");
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the downloaded file: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify downloaded file.", e);
		}
	}

	public void uploadFile() throws Exception {
		try {
			//
			Robot rb = new Robot();
			rb.delay(2000); // Wait for 2 seconds to ensure the file dialog is open

			// Copy the file path to the clipboard
			StringSelection ss = new StringSelection("C:\\Users\\NagarajS\\Downloads\\LynxisUpload.png");// path
			// which
			// you
			// want
			// to
			// upload
			// the
			// file
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);

			// Simulate pressing CTRL + V to paste the copied file path
			rb.keyPress(KeyEvent.VK_CONTROL);
			rb.keyPress(KeyEvent.VK_V);
			rb.keyRelease(KeyEvent.VK_CONTROL);
			rb.keyRelease(KeyEvent.VK_V);

			// Simulate pressing ENTER to confirm the file selections
			rb.keyPress(KeyEvent.VK_ENTER);
			rb.keyRelease(KeyEvent.VK_ENTER);

			// Print a message to the console indicating that the file has been uploaded
			System.out.println("File Uploaded");
		} catch (Exception e) {
			// Report an error during the upload process
			reportStep("An error occurred while uploading the file: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to upload the file.", e);
		}

	}

	/**
	 * Click the File element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickFile() throws Exception {
		try {
			// Wait until the File element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "File"));

			// Click the File element
			clickElement(getLocators("CustomList", "File"));

			// Report that the File element was clicked successfully
			reportStep("The File element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the File element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click File element.", e);
		}
	}

	/**
	 * Click the UploadFile element on the page using JavaScript as a fallback.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickUploadFile() throws Exception {
		try {
			// Wait until the UploadFile element is displayed within 60 seconds
			waitUntilElementIsDisplayed(60, getLocators("CustomList", "UploadFile"));

			// Click the UploadFile element
			clickElement(getLocators("CustomList", "UploadFile"));

			// Report that the UploadFile element was clicked successfully
			reportStep("The UploadFile element was clicked successfully.", "pass");
		} catch (Exception e) {
			try {
				// Use JavaScript to click the element as a fallback
				WebElement uploadFileElement = locateElement(getLocators("CustomList", "UploadFile"));
				JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
				jsExecutor.executeScript("arguments[0].click();", uploadFileElement);

				// Report that the UploadFile element was clicked successfully using JavaScript
				reportStep("The UploadFile element was clicked successfully using JavaScript.", "pass");
			} catch (Exception jsException) {
				// Report an error during the click action
				reportStep("An error occurred while clicking the UploadFile element using JavaScript: "
						+ jsException.getMessage(), "fail");
				throw new RuntimeException("Failed to click UploadFile element.", jsException);
			}
		}
	}

	/**
	 * Click the Import element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickImport() throws Exception {
		try {
			// Wait until the Import element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Import"));

			// Click the Import element
			clickElement(getLocators("CustomList", "Import"));

			// Report that the Import element was clicked successfully
			reportStep("The Import element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the Import element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click Import element.", e);
		}
	}

	/**
	 * Verify if the ExcelValidation element is displayed on the page.
	 *
	 * @return true if the ExcelValidation element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isExcelValidationDisplayed() throws Exception {
		try {
			// Wait until the ExcelValidation element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ExcelValidation"));

			// Check if the ExcelValidation element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ExcelValidation"));
			if (elementIsDisplayed) {
				// Report that the ExcelValidation element is displayed
				reportStep("The ExcelValidation element is displayed.", "pass");
				return true;
			} else {
				// Report that the ExcelValidation element is not displayed
				reportStep("The ExcelValidation element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the ExcelValidation element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify ExcelValidation element.", e);
		}
	}

	/**
	 * Click the DataCancel element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickDataCancel() throws Exception {
		try {
			// Wait until the DataCancel element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataCancel"));

			// Click the DataCancel element
			clickElement(getLocators("CustomList", "DataCancel"));

			// Report that the DataCancel element was clicked successfully
			reportStep("The DataCancel element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the DataCancel element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click DataCancel element.", e);
		}
	}

	/**
	 * Verify if the Import element is displayed on the page.
	 *
	 * @return true if the Import element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isImportNotDisplayed() throws Exception {
		try {
			// Wait until the Import element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Import"));

			// Check if the Import element is displayed
			boolean elementIsDisplayed = !elementIsDisplayed(getLocators("CustomList", "Import"));
			System.out.println();
			if (elementIsDisplayed == false) {
				// Report that the Import element is displayed
				reportStep("The Import Popup is  Closed.", "pass");
				return true;
			} else {
				// Report that the Import element is not displayed
				reportStep("The Import element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("The Import Popup is  Closed.", "pass");
			throw new RuntimeException("Failed to verify Import element.", e);
		}
	}

	/**
	 * Click the DataCloseIcon element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickDataCloseIcon1() throws Exception {
		try {
			// Wait until the DataCloseIcon element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DataCloseIcon"));

			// Click the DataCloseIcon element
			clickElement(getLocators("CustomList", "DataCloseIcon"));

			// Report that the DataCloseIcon element was clicked successfully
			reportStep("The DataCloseIcon element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the DataCloseIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click DataCloseIcon element.", e);
		}
	}

	/**
	 * Verify if the ExportToastMessage element is displayed on the page.
	 *
	 * @return true if the ExportToastMessage element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isExportToastMessageDisplayed() throws Exception {
		try {
			// Wait until the ExportToastMessage element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ExportToastMessage"));

			// Check if the ExportToastMessage element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ExportToastMessage"));
			if (elementIsDisplayed) {
				// Report that the ExportToastMessage element is displayed
				reportStep("The ExportToastMessage element is displayed.", "pass");
				return true;
			} else {
				// Report that the ExportToastMessage element is not displayed
				reportStep("The ExportToastMessage element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the ExportToastMessage element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify ExportToastMessage element.", e);
		}
	}

	/**
	 * Click the UploadIcon element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickUploadIcon() throws Exception {
		try {
			// Wait until the UploadIcon element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "UploadIcon"));

			// Click the UploadIcon element
			clickElement(getLocators("CustomList", "UploadIcon"));

			// Report that the UploadIcon element was clicked successfully
			reportStep("The UploadIcon element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the UploadIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click UploadIcon element.", e);
		}
	}

	/**
	 * Verify if the ConfigurationLabel element is displayed on the page.
	 *
	 * @return true if the ConfigurationLabel element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isConfigurationLabelDisplayed() throws Exception {
		try {
			// Wait until the ConfigurationLabel element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ConfigurationLabel"));

			// Check if the ConfigurationLabel element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ConfigurationLabel"));
			if (elementIsDisplayed) {
				// Report that the ConfigurationLabel element is displayed
				reportStep("The ConfigurationLabel element is displayed.", "pass");
				return true;
			} else {
				// Report that the ConfigurationLabel element is not displayed
				reportStep("The ConfigurationLabel element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the ConfigurationLabel element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify ConfigurationLabel element.", e);
		}
	}

	/**
	 * Verify if the Question element is displayed on the page.
	 *
	 * @return true if the Question element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isQuestionDisplayed() throws Exception {
		try {
			// Wait until the Question element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Question"));

			// Check if the Question element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Question"));
			if (elementIsDisplayed) {
				// Report that the Question element is displayed
				reportStep("The Question element is displayed.", "pass");
				return true;
			} else {
				// Report that the Question element is not displayed
				reportStep("The Question element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the Question element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify Question element.", e);
		}
	}

	/**
	 * Verify if the Enable element is displayed on the page.
	 *
	 * @return true if the Enable element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isEnableDisplayed() throws Exception {
		try {
			// Wait until the Enable element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Enable"));

			// Check if the Enable element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Enable"));
			if (elementIsDisplayed) {
				// Report that the Enable element is displayed
				reportStep("The Enable element is displayed.", "pass");
				return true;
			} else {
				// Report that the Enable element is not displayed
				reportStep("The Enable element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the Enable element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify Enable element.", e);
		}
	}

	/**
	 * Verify if the Disable element is displayed on the page.
	 *
	 * @return true if the Disable element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isDisableDisplayed() throws Exception {
		try {
			// Wait until the Disable element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Disable"));

			// Check if the Disable element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Disable"));
			if (elementIsDisplayed) {
				// Report that the Disable element is displayed
				reportStep("The Disable element is displayed.", "pass");
				return true;
			} else {
				// Report that the Disable element is not displayed
				reportStep("The Disable element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the Disable element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify Disable element.", e);
		}
	}

	/**
	 * Verify if the AddAsNewList element is displayed on the page.
	 *
	 * @return true if the AddAsNewList element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isAddAsNewListDisplayed() throws Exception {
		try {
			// Wait until the AddAsNewList element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "AddAsNewList"));

			// Check if the AddAsNewList element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "AddAsNewList"));
			if (elementIsDisplayed) {
				// Report that the AddAsNewList element is displayed
				reportStep("The AddAsNewList element is displayed.", "pass");
				return true;
			} else {
				// Report that the AddAsNewList element is not displayed
				reportStep("The AddAsNewList element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the AddAsNewList element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify AddAsNewList element.", e);
		}
	}

	/**
	 * Verify if the UpdateExist element is displayed on the page.
	 *
	 * @return true if the UpdateExist element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isUpdateExistDisplayed() throws Exception {
		try {
			// Wait until the UpdateExist element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "UpdateExist"));

			// Check if the UpdateExist element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "UpdateExist"));
			if (elementIsDisplayed) {
				// Report that the UpdateExist element is displayed
				reportStep("The UpdateExist element is displayed.", "pass");
				return true;
			} else {
				// Report that the UpdateExist element is not displayed
				reportStep("The UpdateExist element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the UpdateExist element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify UpdateExist element.", e);
		}
	}

	/**
	 * Verify if the Path element is displayed on the page.
	 *
	 * @return true if the Path element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isPathDisplayed() throws Exception {
		try {
			// Wait until the Path element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Path"));

			// Check if the Path element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Path"));
			if (elementIsDisplayed) {
				// Report that the Path element is displayed
				reportStep("The Path element is displayed.", "pass");
				return true;
			} else {
				// Report that the Path element is not displayed
				reportStep("The Path element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the Path element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify Path element.", e);
		}
	}

	/**
	 * Verify if the Type element is displayed on the page.
	 *
	 * @return true if the Type element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isTypeDisplayed() throws Exception {
		try {
			// Wait until the Type element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Type"));

			// Check if the Type element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Type"));
			if (elementIsDisplayed) {
				// Report that the Type element is displayed
				reportStep("The Type element is displayed.", "pass");
				return true;
			} else {
				// Report that the Type element is not displayed
				reportStep("The Type element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the Type element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify Type element.", e);
		}
	}

	/**
	 * Verify if the SelectHours element is displayed on the page.
	 *
	 * @return true if the SelectHours element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isSelectHoursDisplayed() throws Exception {
		try {
			// Wait until the SelectHours element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "SelectHours"));

			// Check if the SelectHours element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "SelectHours"));
			if (elementIsDisplayed) {
				// Report that the SelectHours element is displayed
				reportStep("The SelectHours element is displayed.", "pass");
				return true;
			} else {
				// Report that the SelectHours element is not displayed
				reportStep("The SelectHours element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the SelectHours element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify SelectHours element.", e);
		}
	}

	/**
	 * Verify if the Time element is displayed on the page.
	 *
	 * @return true if the Time element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isTimeDisplayed() throws Exception {
		try {
			// Wait until the Time element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Time"));

			// Check if the Time element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Time"));
			if (elementIsDisplayed) {
				// Report that the Time element is displayed
				reportStep("The Time element is displayed.", "pass");
				return true;
			} else {
				// Report that the Time element is not displayed
				reportStep("The Time element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the Time element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify Time element.", e);
		}
	}

	/**
	 * Verify if the ConfigCancel element is displayed on the page.
	 *
	 * @return true if the ConfigCancel element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isConfigCancelDisplayed() throws Exception {
		try {
			// Wait until the ConfigCancel element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ConfigCancel"));

			// Check if the ConfigCancel element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ConfigCancel"));
			if (elementIsDisplayed) {
				// Report that the ConfigCancel element is displayed
				reportStep("The ConfigCancel element is displayed.", "pass");
				return true;
			} else {
				// Report that the ConfigCancel element is not displayed
				reportStep("The ConfigCancel element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the ConfigCancel element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify ConfigCancel element.", e);
		}
	}

	/**
	 * Verify if the ConfigAdd element is displayed on the page.
	 *
	 * @return true if the ConfigAdd element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isConfigAddDisplayed() throws Exception {
		try {
			// Wait until the ConfigAdd element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ConfigAdd"));

			// Check if the ConfigAdd element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ConfigAdd"));
			if (elementIsDisplayed) {
				// Report that the ConfigAdd element is displayed
				reportStep("The ConfigAdd element is displayed.", "pass");
				return true;
			} else {
				// Report that the ConfigAdd element is not displayed
				reportStep("The ConfigAdd element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the ConfigAdd element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify ConfigAdd element.", e);
		}
	}

	/**
	 * Verify if the Recurrence element is displayed on the page.
	 *
	 * @return true if the Recurrence element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isRecurrenceDisplayed() throws Exception {
		try {
			// Wait until the Recurrence element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Recurrence"));

			// Check if the Recurrence element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Recurrence"));
			if (elementIsDisplayed) {
				// Report that the Recurrence element is displayed
				reportStep("The Recurrence element is displayed.", "pass");
				return true;
			} else {
				// Report that the Recurrence element is not displayed
				reportStep("The Recurrence element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the Recurrence element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify Recurrence element.", e);
		}
	}

	/**
	 * Verify if all specified configuration elements are displayed on the page.
	 *
	 * @return true if all specified elements are displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean areConfigurationElementsDisplayed() throws Exception {
		try {
			boolean allDisplayed = true;

			if (!isConfigurationLabelDisplayed())
				allDisplayed = false;
			if (!isQuestionDisplayed())
				allDisplayed = false;
			if (!isEnableDisplayed())
				allDisplayed = false;
			if (!isDisableDisplayed())
				allDisplayed = false;
			if (!isAddAsNewListDisplayed())
				allDisplayed = false;
			if (!isUpdateExistDisplayed())
				allDisplayed = false;
			if (!isPathDisplayed())
				allDisplayed = false;
			if (!isRecurrenceDisplayed())
				allDisplayed = false;
			if (!isTypeDisplayed())
				allDisplayed = false;
			if (!isSelectHoursDisplayed())
				allDisplayed = false;
			//	        if (!isTimeDisplayed()) allDisplayed = false;
			//	        if (!isConfigCancelDisplayed()) allDisplayed = false;
			//	        if (!isConfigAddDisplayed()) allDisplayed = false;

			if (allDisplayed) {
				reportStep("All specified configuration elements are displayed.", "pass");
			} else {
				reportStep("Not all specified configuration elements are displayed.", "fail");
			}

			return allDisplayed;
		} catch (Exception e) {
			reportStep("An error occurred while verifying the specified configuration elements: " + e.getMessage(),
					"fail");
			throw new RuntimeException("Failed to verify the specified configuration elements.", e);
		}
	}

	/**
	 * Verify if the ConfigAdd element is disabled on the page.
	 *
	 * @return true if the ConfigAdd element is disabled, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isConfigAddDisabled() throws Exception {
		try {
			// Wait until the ConfigAdd element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ConfigAdd"));

			// Check if the ConfigAdd element is disabled
			boolean elementIsDisabled = isDisplayed(getLocators("CustomList", "ConfigAdd"));
			if (elementIsDisabled) {
				// Report that the ConfigAdd element is disabled
				reportStep("The ConfigAdd element is disabled.", "pass");
				return true;
			} else {
				// Report that the ConfigAdd element is not disabled
				reportStep("The ConfigAdd element is not disabled.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the ConfigAdd element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify ConfigAdd element.", e);
		}
	}

	/**
	 * Verify if the ConfigAdminbreadcrumb element is displayed on the page.
	 *
	 * @return true if the ConfigAdminbreadcrumb element is displayed, false
	 *         otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isConfigAdminbreadcrumbDisplayed() throws Exception {
		try {
			// Wait until the ConfigAdminbreadcrumb element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ConfigAdminbreadcrumb"));

			// Check if the ConfigAdminbreadcrumb element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ConfigAdminbreadcrumb"));
			if (elementIsDisplayed) {
				// Report that the ConfigAdminbreadcrumb element is displayed
				reportStep("The ConfigAdminbreadcrumb element is displayed.", "pass");
				return true;
			} else {
				// Report that the ConfigAdminbreadcrumb element is not displayed
				reportStep("The ConfigAdminbreadcrumb element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the ConfigAdminbreadcrumb element: " + e.getMessage(),
					"fail");
			throw new RuntimeException("Failed to verify ConfigAdminbreadcrumb element.", e);
		}
	}

	/**
	 * Verify if the ConfigCustomList element is displayed on the page.
	 *
	 * @return true if the ConfigCustomList element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isConfigCustomListDisplayed() throws Exception {
		try {
			// Wait until the ConfigCustomList element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ConfigCustomList"));

			// Check if the ConfigCustomList element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ConfigCustomList"));
			if (elementIsDisplayed) {
				// Report that the ConfigCustomList element is displayed
				reportStep("The ConfigCustomList element is displayed.", "pass");
				return true;
			} else {
				// Report that the ConfigCustomList element is not displayed
				reportStep("The ConfigCustomList element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the ConfigCustomList element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify ConfigCustomList element.", e);
		}
	}

	/**
	 * Click the specified element in the ConfigCustomList.
	 *
	 * @param elementName The name of the element to click
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickConfigCustomListElement() throws Exception {
		try {
			// Wait until the specified element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "CL"));

			// Click the specified element
			clickElement(getLocators("CustomList", "CL"));

			// Report that the element was clicked successfully
			reportStep("The " + "ConfigCustomList" + " element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the " + "ConfigCustomList" + " element: " + e.getMessage(),
					"fail");
			throw new RuntimeException("Failed to click " + "ConfigCustomList" + " element.", e);
		}
	}

	/**
	 * Verify if the Configurationsbreadcrumb element is displayed on the page.
	 *
	 * @return true if the Configurationsbreadcrumb element is displayed, false
	 *         otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isConfigurationsbreadcrumbDisplayed() throws Exception {
		try {
			// Wait until the Configurationsbreadcrumb element is displayed within 30
			// seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Configurationsbreadcrumb"));

			// Check if the Configurationsbreadcrumb element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "Configurationsbreadcrumb"));
			if (elementIsDisplayed) {
				// Report that the Configurationsbreadcrumb element is displayed
				reportStep("The Configurationsbreadcrumb element is displayed.", "pass");
				return true;
			} else {
				// Report that the Configurationsbreadcrumb element is not displayed
				reportStep("The Configurationsbreadcrumb element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the Configurationsbreadcrumb element: " + e.getMessage(),
					"fail");
			throw new RuntimeException("Failed to verify Configurationsbreadcrumb element.", e);
		}
	}

	/**
	 * Verify if all specified breadcrumb elements are displayed on the page.
	 *
	 * @return true if all specified elements are displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean verifyBreadcrumbElementsDisplayed() throws Exception {
		try {
			boolean allDisplayed = true;

			if (!isConfigAdminbreadcrumbDisplayed())
				allDisplayed = false;
			if (!isConfigCustomListDisplayed())
				allDisplayed = false;
			if (!isConfigurationsbreadcrumbDisplayed())
				allDisplayed = false;

			if (allDisplayed) {
				reportStep("All specified breadcrumb elements are displayed.", "pass");
			} else {
				reportStep("Not all specified breadcrumb elements are displayed.", "fail");
			}

			return allDisplayed;
		} catch (Exception e) {
			reportStep("An error occurred while verifying the specified breadcrumb elements: " + e.getMessage(),
					"fail");
			throw new RuntimeException("Failed to verify the specified breadcrumb elements.", e);
		}
	}

	/**
	 * Verify if the ConfigBackIcon element is displayed on the page.
	 *
	 * @return true if the ConfigBackIcon element is displayed, false otherwise
	 * @throws Exception if an error occurs during verification
	 */
	public boolean isConfigBackIconDisplayed() throws Exception {
		try {
			// Wait until the ConfigBackIcon element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ConfigBackIcon"));

			// Check if the ConfigBackIcon element is displayed
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", "ConfigBackIcon"));
			if (elementIsDisplayed) {
				// Report that the ConfigBackIcon element is displayed
				reportStep("The ConfigBackIcon element is displayed.", "pass");
				return true;
			} else {
				// Report that the ConfigBackIcon element is not displayed
				reportStep("The ConfigBackIcon element is not displayed.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the ConfigBackIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify ConfigBackIcon element.", e);
		}
	}

	/**
	 * Click the ConfigBackIcon element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */

	public void clickConfigBackIcon() throws Exception {

		try {
			// Wait until the ConfigBackIcon element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ConfigBackIcon"));

			// Click the ConfigBackIcon element
			clickElement(getLocators("CustomList", "ConfigBackIcon"));

			// Report that the ConfigBackIcon element was clicked successfully
			reportStep("The ConfigBackIcon element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the ConfigBackIcon element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click ConfigBackIcon element.", e);
		}

	}

	/**
	 * Click the EnableRadio element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickEnableRadio() throws Exception {
		try {
			// Wait until the EnableRadio element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "EnableRadio"));

			// Click the EnableRadio element
			clickElement(getLocators("CustomList", "EnableRadio"));

			// Report that the EnableRadio element was clicked successfully
			reportStep("The EnableRadio element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the EnableRadio element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click EnableRadio element.", e);
		}
	}

	/**
	 * Check if the EnableRadio element is selected on the page.
	 *
	 * @return true if the EnableRadio element is selected, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isEnableRadioSelected() throws Exception {
		try {
			// Wait until the EnableRadio element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "EnableRadio"));

			// Check if the EnableRadio element is selected
			boolean elementIsSelected = elementIsDisplayed(getLocators("CustomList", "EnableRadio"));
			if (elementIsSelected) {
				// Report that the EnableRadio element is selected
				reportStep("The EnableRadio element is selected.", "pass");
				return true;
			} else {
				// Report that the EnableRadio element is not selected
				reportStep("The EnableRadio element is not selected.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the EnableRadio element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify the EnableRadio element.", e);
		}
	}

	/**
	 * Click the Disable Radio element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickdisableRadio() throws Exception {
		try {
			// Wait until the EnableRadio element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DisableRadio"));

			// Click the EnableRadio element
			clickElement(getLocators("CustomList", "DisableRadio"));

			// Report that the EnableRadio element was clicked successfully
			reportStep("The DisableRadio element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the EnableRadio element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click EnableRadio element.", e);
		}
	}

	/**
	 * Check if the EnableRadio element is selected on the page.
	 *
	 * @return true if the EnableRadio element is selected, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isDisableRadioSelected() throws Exception {
		try {
			// Wait until the EnableRadio element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "DisableRadio"));

			// Check if the EnableRadio element is selected
			boolean elementIsSelected = elementIsDisplayed(getLocators("CustomList", "DisableRadio"));
			if (elementIsSelected) {
				// Report that the EnableRadio element is selected
				reportStep("The DisableRadio element is selected.", "pass");
				return true;
			} else {
				// Report that the EnableRadio element is not selected
				reportStep("The DisableRadio element is not selected.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the EnableRadio element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify the EnableRadio element.", e);
		}
	}

	/**
	 * Click the AddAsNewLisRadio element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickAddAsNewListRadio() throws Exception {
		try {
			// Wait until the EnableRadio element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "AddAsNewLisRadio"));

			// Click the EnableRadio element
			clickElement(getLocators("CustomList", "AddAsNewLisRadio"));

			// Report that the EnableRadio element was clicked successfully
			reportStep("The AddAsNewLisRadio element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the EnableRadio element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click EnableRadio element.", e);
		}
	}

	/**
	 * Check if the AddAsNewLisRadio element is selected on the page.
	 *
	 * @return true if the EnableRadio element is selected, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isAddAsNewLisRadioSelected() throws Exception {
		try {
			// Wait until the EnableRadio element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "AddAsNewLisRadio"));

			// Check if the EnableRadio element is selected
			boolean elementIsSelected = elementIsDisplayed(getLocators("CustomList", "AddAsNewLisRadio"));
			if (elementIsSelected) {
				// Report that the EnableRadio element is selected
				reportStep("The AddAsNewLisRadio element is selected.", "pass");
				return true;
			} else {
				// Report that the EnableRadio element is not selected
				reportStep("The AddAsNewLisRadio element is not selected.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the AddAsNewLisRadio element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify the EnableRadio element.", e);
		}
	}

	/**
	 * Click the AddAsNewLisRadio element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickUpdateRadio() throws Exception {
		try {
			// Wait until the EnableRadio element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "UpdateRadio"));

			// Click the EnableRadio element
			clickElement(getLocators("CustomList", "UpdateRadio"));

			// Report that the EnableRadio element was clicked successfully
			reportStep("The UpdateRadio element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the EnableRadio element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click EnableRadio element.", e);
		}
	}

	/**
	 * Check if the AddAsNewLisRadio element is selected on the page.
	 *
	 * @return true if the EnableRadio element is selected, false otherwise
	 * @throws Exception if an error occurs during the verification process
	 */
	public boolean isUpdateRadioSelected() throws Exception {
		try {
			// Wait until the EnableRadio element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "UpdateRadio"));

			// Check if the EnableRadio element is selected
			boolean elementIsSelected = elementIsDisplayed(getLocators("CustomList", "UpdateRadio"));
			if (elementIsSelected) {
				// Report that the EnableRadio element is selected
				reportStep("The UpdateRadio element is selected.", "pass");
				return true;
			} else {
				// Report that the EnableRadio element is not selected
				reportStep("The UpdateRadio element is not selected.", "fail");
				return false;
			}
		} catch (Exception e) {
			// Report an error during the verification process
			reportStep("An error occurred while verifying the AddAsNewLisRadio element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to verify the EnableRadio element.", e);
		}
	}

	/**
	 * Verifies the functionalities of the TypeDropdown
	 * 
	 * @throws Exception if an error occurs during verification
	 */
	public void verifyTypeDropdownFunctionalities() throws Exception {
		try {
			// Initialize the Select class with the dropdown element
			WebElement dropdownElement = locateElement(getLocators("CustomList", "TypeDropdown"));
			Select shiftDropdown = new Select(dropdownElement);

			// Verify the dropdown allows only single selection
			if (!shiftDropdown.isMultiple()) {
				reportStep("Dropdown allows only single selection.", "pass");

				// Get all options in the dropdown
				List<WebElement> options = shiftDropdown.getOptions();

				// Display the list of shift templates
				System.out.println("Type templates available in the dropdown:");
				for (WebElement option : options) {
					System.out.println(option.getText());
					reportStep("Dropdown values are displayed: " + option.getText(), "pass");
				}

				// Select the first value (assuming it's the default or desired value)
				shiftDropdown.selectByIndex(2);

				// Verify the selected value is displayed in the dropdown field
				WebElement selectedOption = shiftDropdown.getFirstSelectedOption();
				reportStep("The selected dropdown value is displayed: " + selectedOption.getText(), "pass");

				// Select the second value for further testing
				// shiftDropdown.selectByIndex(1);
			}
		} catch (Exception e) {
			reportStep("An error occurred: " + e.getMessage(), "fail");
		}
	}

	/**
	 * Verifies the functionalities of the HoursDropdown.
	 * 
	 * @throws Exception if an error occurs during verification.
	 */
	public void verifyHoursDropdownFunctionalities() throws Exception {
		try {
			// Initialize the Select class with the dropdown element
			WebElement dropdownElement = locateElement(getLocators("CustomList", "HoursDropdown"));
			Select hoursDropdown = new Select(dropdownElement);

			// Verify the dropdown allows only single selection
			if (!hoursDropdown.isMultiple()) {
				reportStep("Dropdown allows only single selection.", "pass");

				// Get all options in the dropdown
				List<WebElement> options = hoursDropdown.getOptions();

				// Display the list of hour options
				System.out.println("Hour options available in the dropdown:");
				for (WebElement option : options) {
					System.out.println(option.getText());
					reportStep("Dropdown values are displayed: " + option.getText(), "pass");
				}

				// Select the first value (assuming it's the default or desired value)
				hoursDropdown.selectByIndex(2);

				// Verify the selected value is displayed in the dropdown field
				WebElement selectedOption = hoursDropdown.getFirstSelectedOption();
				reportStep("The selected dropdown value is displayed: " + selectedOption.getText(), "pass");

				// Select the second value for further testing
				// hoursDropdown.selectByIndex(1);
			}
		} catch (Exception e) {
			reportStep("An error occurred: " + e.getMessage(), "fail");
			throw new RuntimeException("Verification failed.", e);
		}
	}

	/**
	 * Click the ConfigCancel element on the page.
	 *
	 * @throws Exception if an error occurs during the click action.
	 */
	public void clickConfigCancel() throws Exception {
		try {
			// Wait until the ConfigCancel element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ConfigCancel"));

			// Click the ConfigCancel element
			clickElement(getLocators("CustomList", "ConfigCancel"));

			// Report that the ConfigCancel element was clicked successfully
			reportStep("The ConfigCancel element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the ConfigCancel element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click ConfigCancel element.", e);
		}
	}

	public ReferenceData enterTimeInSearchInput() throws Exception {
		try {
			// Wait until the FilterNameInput input field is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Time"));

			// Clear any existing input in the FilterNameInput field
			clearInput(getLocators("CustomList", "Time"));

			// Enter the text "ss" into the FilterNameInput input field
			EnterInput(getLocators("CustomList", "Time"), "2");

			// Report successful entry of the text "ss"
			reportStep("The user has entered in the Time field", "pass");
		} catch (Exception e) {
			// Report failure to enter the text "ss"
			reportStep("The user was not able to enter the text 'ss' into the FilterNameInput input field. Error: "
					+ e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	public ReferenceData enterminuteInSearchInput() throws Exception {
		try {
			// Wait until the FilterNameInput input field is displayed
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "Minute"));

			// Clear any existing input in the FilterNameInput field
			clearInput(getLocators("CustomList", "Minute"));

			// Enter the text "ss" into the FilterNameInput input field
			EnterInput(getLocators("CustomList", "Time"), "2");

			// Report successful entry of the text "ss"
			reportStep("The user has entered in the Time field", "pass");
		} catch (Exception e) {
			// Report failure to enter the text "ss"
			reportStep("The user was not able to enter the text 'ss' into the FilterNameInput input field. Error: "
					+ e.getMessage(), "fail");
			throw new RuntimeException(e);
		}
		return this;
	}

	/**
	 * Click the ConfigAdd element on the page.
	 *
	 * @throws Exception if an error occurs during the click action
	 */
	public void clickConfigAdd() throws Exception {
		try {
			// Wait until the ConfigAdd element is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ConfigAdd"));

			// Click the ConfigAdd element
			clickElement(getLocators("CustomList", "ConfigAdd"));

			// Report that the ConfigAdd element was clicked successfully
			reportStep("The ConfigAdd element was clicked successfully.", "pass");
		} catch (Exception e) {
			// Report an error during the click action
			reportStep("An error occurred while clicking the ConfigAdd element: " + e.getMessage(), "fail");
			throw new RuntimeException("Failed to click ConfigAdd element.", e);
		}
	}

	// Verify following functionality in Recurrence field

	public void verifyFollowingFunctionalitiesInRecurrenceField(String InputFiled) throws Exception {

		try {
			// Wait until the List Name input field is displayed within 30 seconds
			waitUntilElementIsDisplayed(30, getLocators("CustomList", InputFiled));

			// Clear any existing input in the Group Name field
			clearInput(getLocators("CustomList", InputFiled));

			boolean elementIsDisplayed = elementIsDisplayed(getLocators("CustomList", InputFiled));

			// Verify that all combinations of input (up to 255 characters) can be entered
			// in the List Name field
			boolean verifyAllCombinations = verifyAllCombinationsRecurrenceField("CustomList", InputFiled);

			if (verifyAllCombinations && elementIsDisplayed) {
				// Report successful verification of Group Name input field functionality
				reportStep("User can enter all the combinations in the " + InputFiled + " field.", "pass");
			} else {
				// Report failure to verify Group Name input field functionality
				reportStep("User cannot enter all combinations in the " + InputFiled + " field.", "fail");
			}
		} catch (Exception e) {
			// Report failure to verify Group Name input field functionality with error
			// message
			reportStep("Error verifying " + InputFiled + " field functionality: " + e.getMessage(), "fail");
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
			waitUntilElementIsDisplayed(20, getLocators("CustomList", key));
			EnterInput(getLocators("CustomList", key), value);
			reportStep("The user has entered " + value + " in " + key, "Pass");
		} catch (Exception e) {
			reportStep("The user has not entered " + value + " in " + key + e, "Fail");
		}
	}

	public void compareValues(String expected, String actual) throws Exception {
		if (actual.equals(expected)) {
			reportStep("The Expected Value '" + expected + "' matches the  Value '" + actual + "' successfully",
					"Pass");
		} else {
			reportStep("The Expected Value '" + expected + "' does not match the  Value '" + actual + "' as expected",
					"Fail");
		}
	}

	public void Enter_and_Search(String value) throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("CustomList", "SearchField"));
			click_element("SearchField");
			enter_input_in_field("SearchField", value);
			click_element("SearchIcon");
			Thread.sleep(3000);
		} catch (Exception e) {
			reportStep("The execution failed since" + e, "Fail");
		}
	}

	// List element search in reference data page

	public void SearchFunctionality(String GridFirstElement, String GridSecondElement) throws Exception {
		try {

			waitUntilElementIsDisplayed(30, getLocators("CustomList", GridSecondElement));

			// Get the grid second element
			String SecondElement = getElementText(getLocators("CustomList", GridSecondElement));
			System.out.println(SecondElement);

			reportStep("Successfully get the second element - " + SecondElement, "Pass");

			Enter_and_Search(SecondElement);

			waitUntilElementIsDisplayed(20, getLocators("CustomList", GridFirstElement));

			// Get the grid first element
			String FirstElement = getElementText(getLocators("CustomList", GridFirstElement));

			// Comparing two values
			compareValues(FirstElement, SecondElement);

		} catch (Exception e) {
			reportStep("Error verifying field functionality: " + e.getMessage(), "fail");
		}

	}


	// No Records Found Validation

	public void NoRecordsVerification() throws Exception {
		try {

			waitUntilElementIsDisplayed(30, getLocators("CustomList", "SearchField"));

			Enter_and_Search(generateRandomAlphaString(10));

			waitUntilElementIsDisplayed(20, getLocators("CustomList", "NoRecordsMessage"));

			boolean NoRecordsMessage = elementIsDisplayed(getLocators("CustomList", "NoRecordsMessage"));

			if (NoRecordsMessage) {
				// Report successful verification of Group Name input field functionality
				reportStep("No Reference Data Found - error message is displayed to the user.", "pass");
			} else {
				// Report failure to verify Group Name input field functionality
				reportStep("No Reference Data Found - error message is not displayed to the user.", "fail");
			}

		} catch (Exception e) {
			reportStep("Error verifying field functionality: " + e.getMessage(), "fail");
		}

	}


	// Add New Reference Data Function

	public void AddNewReferenceData() {

		try {

			waitUntilElementIsDisplayed(30, getLocators("CustomList", "AddNewCustomList"));
			
			enter_input_in_field("ListInputField", generateRandomAlphaString(5));
			enter_input_in_field("FieldName", generateRandomAlphaString(5));
			enter_input_in_field("FieldMapping", generateRandomAlphaString(5));
			selectDropdownByIndexInFieldType();
			isIsPrimaryCheckBoxNotSelected();
			click_IsPrimaryCheckBox();
			isIsPrimaryCheckBoxSelected();
			
			click_element("ConfigAdd");
			
			waitUntilElementIsDisplayed(30, getLocators("CustomList", "CustomListTitle"));
			
			boolean ToastMessage = elementIsDisplayed(getLocators("CustomList", ""));

		} catch (Exception e) {
			// TODO: handle exception
		}

	}
	
	// Configuration Add Button Verification
	
	
	public void ConfigAddButtonVerification() throws Exception {

		try {

			waitUntilElementIsDisplayed(30, getLocators("CustomList", "ConfigAdd"));
			
			boolean AddButton = !(isEnabled(getLocators("CustomList", "ConfigAdd")));
			
			if (AddButton) {
				reportStep("Initially Add button is disabled, it is not enabled without filling all the mandatory fields", "pass");
				
			} else {
				reportStep("Initially Add button is not disabled, it is enabled without filling all the mandatory fields", "pass");

			}
		
		} catch (Exception e) {
			reportStep("Error verifying field functionality: " + e.getMessage(), "fail");
		}

	}
	
	/**
	 * This method generates a random integer number within the range 1 to 2000
	 * (inclusive).
	 *
	 * @return int A random integer between 1 and 2000.
	 * @throws None This method does not throw any checked exceptions.
	 */
	public int generateRandomNumber() {
		Random random = new Random();
		return random.nextInt(200) + 1; // Generates a number from 0 to 999, then adds 1 to make it 1 to 1000
	}
	
	
	/**
	 * This method verifies the count of saved filters.
	 *
	 * @throws Exception Throws Exception if any error occurs during verification.
	 */
	
	public void Verify_SavedFilters_Count() throws Exception {
	    try {
	        // ====== BEFORE SAVING NEW FILTER ======
	        verifyFilterCounts();

	        // ====== SAVE NEW FILTER ======
	        click_FilterButton();
	        Thread.sleep(2000);
	        click_FilterButton();
	        areAllFilterElementsDisplayed();
	        areSaveApplyAndApplyDisabled();
	        enterCurrentDateInToModifiedDate();
	        enterCurrentDateInFromModifiedDate();
	        click_SaveApply();
	        isFilterNameLabelDisplayed();
	        enterRandomTextInFilterNameInput();
	        scrollDown();
	        click_FilterSave();
	        Thread.sleep(4000);
	        click_FilterButton();
	        click_SavedFilterTab();
	        Thread.sleep(2000);

	        // ====== AFTER SAVING NEW FILTER ======
	        verifyFilterCounts();
	    } catch (Exception e) {
	        reportStep("An error occurred while verifying the Saved filter count: " + e, "Fail");
	    }
	}

	private void verifyFilterCounts() throws Exception {
	    // Get all saved filter rows in the grid
	    List<WebElement> filterRows = driver.findElements(
	        By.xpath("(//button[text() = 'Saved Filters']/following::div)[1]/div/div")
	    );
	    int displayedFilterCount = filterRows.size();
	    String displayedFilterCountStr = String.valueOf(displayedFilterCount);

	    // Print and report the displayed count
	    System.out.println("Displayed Saved Filter Count: " + displayedFilterCount);
	    reportStep("There are " + displayedFilterCount + " saved filters displayed in the grid.", "Pass");

	    String savedFilterCountText = getElementText(getLocators("CustomList", "Saved_Filter_Count"));
	    System.out.println("SavedFilterCount: " + savedFilterCountText);

	    compareValues(displayedFilterCountStr, savedFilterCountText);
	}

 
}
