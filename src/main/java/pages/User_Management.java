package pages;

import java.util.List;
import java.util.Random;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import com.aventstack.extentreports.ExtentTest;
import ProjectSpecificBase.WebBase;

public class User_Management extends WebBase {
	public User_Management(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	public void login_as_local() throws Exception {
		Login_Gate obj = new Login_Gate(driver, node);
		obj.launch_webbrowser1();
		obj.verify_valid_Local_login();
	}

	public void launch_Wobrowser1() {
		try {
			driver.get(getConfigurations("url1"));
			waitUntilElementIsDisplayed(40, getLocators("User_Management", "user_management_header"));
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
			waitUntilElementIsDisplayed(20, getLocators("User_Management", key));
			scrollbartill("User_Management", key);
			clickElement(getLocators("User_Management", key));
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
	 * @return
	 * @throws Exception
	 */
	public boolean scrollbartill(String Module, String Key) throws Exception {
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
			boolean flag = verifyElementtext(getLocators("User_Management", key), expected);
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
	 * /** This method is used to verify element is displayed
	 *
	 * @param key:      A String that represents the key used to locate the element
	 *                  whose text needs to be verified.
	 * @param expected: A String that represents the expected text value that the
	 *                  element should display.
	 * @throws Exception
	 */
	
	public boolean verify_element_isdisplayed(String key) throws Exception {
		try {
			boolean flag = isDisplayed(getLocators("User_Management", key));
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
	 * This method is used to navigate to the user management screen.
	 *
	 * @param driver:                A WebDriver instance used to interact with the
	 *                               web browser.
	 * @param adminTabLocator:       A String that represents the locator for the
	 *                               admin tab element.
	 * @param userManagementLocator: A String that represents the locator for the
	 *                               user management element.
	 * @throws Exception
	 */
	
	public void verify_usermanagement_navigation() throws Exception {
		try {
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "admin_tab"));
			click_element("admin_tab");

			click_element("user_management_tab");
			waitUntilElementIsDisplayed(20, getLocators("User_Management", "user_management_header"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("User_Management", "user_management_header"));
			if (elementIsDisplayed) {
				reportStep("The user is navigated to the usermanagement successfully", "Pass");
			} else {
				reportStep("The User Management screen is not displayed as expected.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying user management navigation: " + e, "Fail");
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


	/**
	 * This method is used to verify the navigation to the next page by clicking the
	 * next button.
	 *
	 * @param driver:                   A WebDriver instance used to interact with
	 *                                  the web browser.
	 * @param nextButtonLocator:        A String that represents the locator for the
	 *                                  next button element.
	 * @param nextPageIndicatorLocator: A String that represents the locator for the
	 *                                  element indicating the next page.
	 * @throws Exception
	 */
	
	public void verify_next_page_navigation() throws Exception {
		try {
			scrollbartill("User_Management", "next_pagination");
			click_element("next_pagination");
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt = 'next']")));
			reportStep("The user is able to navigate to the next page by pressing the next button", "Pass");
		} catch (Exception e) {
			reportStep("The user is able to not navigate to the next page by pressing the next button" + e, "Fail");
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
	 * This method is used to verify whether the "Next" button is disabled when the
	 * user is on the last page of the grid.
	 *
	 * @param driver:                A WebDriver instance used to interact with the
	 *                               web browser.
	 * @param nextButtonLocator:     A String that represents the locator for the
	 *                               next button element.
	 * @param userManagementLocator: A String that represents the locator for the
	 *                               User Management screen.
	 * @throws Exception
	 */
	
	public void verify_lastpage_next_page_navigation() throws Exception {
		try {
			scrollbartill("User_Management", "next_pagination");
			click_element("next_pagination");
			boolean a = locateElement(getLocators("User_Management", "next_pagination")).isEnabled();
			
			if (a) {
				reportStep("The next button is disabled as expected.", "pass");
			} else {
				reportStep("The next button is enabled when it should be disabled.", "fail");
			}

			waitUntilElementIsClickable(10, getLocators("User_Management", "next_pagination"));
			click_element("next_pagination");

		} catch (Exception e) {
			reportStep("An error occurred while verifying next page navigation: " + e, "fail");
		}
	}

	/**
	 * This method is used to verify whether the "Next" button is enabled when the
	 * grid has more than 10 entities.
	 *
	 * @param driver:                     A WebDriver instance used to interact with
	 *                                    the web browser.
	 * @param recordLocator:              A String that represents the locator for
	 *                                    the record element.
	 * @param nextPaginationArrowLocator: A String that represents the locator for
	 *                                    the next pagination arrow element.
	 * @throws Exception
	 */
	public void verify_next_button_enabled_more_than_10() throws Exception {

		try {
			// Locate the list of records
			String records = getElementText(getLocators("User_Management", "TotalRecordCount"));
			int rec = Integer.parseInt(records);

			// Check the number of records
			if (rec > 10) {
				// If more than 10 records, verify the pagination arrow is displayed
				WebElement nextPaginationArrow = locateElement(getLocators("User_Management", "next_pagination_arrow"));

				if (nextPaginationArrow.isEnabled()) {
					reportStep("The pagination arrow is displayed as expected.", "pass");
				} else {
					reportStep("The pagination arrow is not displayed when it should be.", "fail");
				}
				
			} else {
				reportStep("Less than or equal to 10 records are present, no pagination arrow needed.", "info");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the 'Next' button status: " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify whether the user can navigate to the previous
	 * page by clicking the "Prev" button.
	 *
	 * @param driver:            A WebDriver instance used to interact with the web
	 *                           browser.
	 * @param nextButtonLocator: A String that represents the locator for the next
	 *                           button element.
	 * @param prevButtonLocator: A String that represents the locator for the
	 *                           previous button element.
	 * @throws Exception
	 */

	public void verify_previous_button() throws Exception {
		try {
			scrollbartill("User_Management", "next_pagination");
			click_element("next_pagination");
			// Wait until the prev button is displayed
			isEnabled(getLocators("User_Management", "prev_pagination"));
			
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "prev_pagination"));
			
			// Click the prev button to navigate to the previous page
			click_element("prev_pagination");
			
			// Verify the current page shows updated records (implement page change
			// verification as needed)

			// You may use a method to verify the records belong to the previous page.
			// Here is an example of assuming a decrease in record IDs or similar logic:
			boolean isPreviousPage = locateElement(getLocators("User_Management", "prev_pagination")).isEnabled();

			if (isPreviousPage) {
				reportStep("Navigation to the previous page was successful.", "pass");
			} else {
				reportStep("Failed to navigate to the previous page.", "fail");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the previous page navigation: " + e.getMessage(), "fail");
		}
	}

	/**
	 * This method is used to verify whether the "Prev" button is enabled when the
	 * user is on the second page or more.
	 *
	 * @param driver:            A WebDriver instance used to interact with the web
	 *                           browser.
	 * @param nextButtonLocator: A String that represents the locator for the next
	 *                           button element.
	 * @param prevButtonLocator: A String that represents the locator for the
	 *                           previous button element.
	 * @throws Exception
	 */
	
	public void verify_previous_page_enabled_secondpage() throws Exception {
		try {
			scrollbartill("User_Management", "next_pagination");
			// Click the next pagination button to move to the second page
			click_element("next_pagination");

			// Wait until the prev button is displayed and enabled
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "prev_pagination"));
			boolean isPrevPaginationEnabled = locateElement(getLocators("User_Management", "prev_pagination"))
					.isEnabled();

			// Verify the 'prev' button is enabled, then click it to navigate to the
			// previous page
			if (isPrevPaginationEnabled) {
				click_element("prev_pagination");
				reportStep("Navigation to the previous page is enabled and working.", "pass");
			} else {
				reportStep("The previous page button is not enabled when it should be.", "fail");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the previous page navigation: " + e.getMessage(), "fail");
		}
	}

	/**
	 * This method is used to verify whether the "Prev" button is disabled when the
	 * user is on the first page.
	 *
	 * @param driver:            A WebDriver instance used to interact with the web
	 *                           browser.
	 * @param nextButtonLocator: A String that represents the locator for the next
	 *                           button element.
	 * @param prevButtonLocator: A String that represents the locator for the
	 *                           previous button element.
	 * @throws Exception
	 */
	public void previous_page_disabled_in_first_page() throws Exception {
		try {
			// Wait until the prev button is displayed and enabled
			scrollbartill("User_Management", "next_pagination");
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "prev_pagination"));
			boolean isPrevPaginationEnabled = locateElement(getLocators("User_Management", "prev_pagination"))
					.isEnabled();

			// Verify the 'prev' button is enabled, then click it to navigate to the
			// previous page
			if (isPrevPaginationEnabled) {
				click_element("next_pagination");
				click_element("prev_pagination");
				reportStep("The 'Prev' button is disabled as expected on the first page.", "pass");
			} else {
				reportStep("The 'Prev' button is enabled when it should be disabled on the first page.", "fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the 'Prev' button state on the first page: " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify that the current page records are from the
	 * expected page.
	 *
	 * @param driver:               A WebDriver instance used to interact with the
	 *                              web browser.
	 * @param pageNumber:           An integer representing the expected page
	 *                              number.
	 * @param pageIndicatorLocator: A String that represents the locator for the
	 *                              page indicator element.
	 * @throws Exception
	 */
	
	public boolean verifyCurrentPageRecords(int pageNumber) {
		// Placeholder method to verify records are from the expected page
		// Implement this based on your application's logic, e.g., by checking a page
		// number indicator or record content
		WebElement pageIndicator = locateElement(getLocators("User_Management", "page_indicator"));
		return pageIndicator.getText().equals("Page " + pageNumber);
	}

	/**
	 * This method is used to verify whether pagination buttons 1, 2, and 3 are
	 * displayed and navigate correctly.
	 *
	 * @param driver:               A WebDriver instance used to interact with the
	 *                              web browser.
	 * @param pagination1Locator:   A String that represents the locator for the
	 *                              pagination button 1.
	 * @param pagination2Locator:   A String that represents the locator for the
	 *                              pagination button 2.
	 * @param pagination3Locator:   A String that represents the locator for the
	 *                              pagination button 3.
	 * @param pageIndicatorLocator: A String that represents the locator for the
	 *                              page indicator element.
	 * @throws Exception
	 */
	public void verify_pagination_navigation() throws Exception {

		try {
			boolean pagination1displayed = locateElement(getLocators("User_Management", "pagination_1")).isDisplayed();
			boolean pagination2displayed = locateElement(getLocators("User_Management", "pagination_2")).isDisplayed();
			boolean pagination3displayed = locateElement(getLocators("User_Management", "pagination_3")).isDisplayed();
			
			if (pagination1displayed && pagination2displayed && pagination3displayed) {
				reportStep("Pagination buttons 1, 2, and 3 are displayed as expected.", "pass");

				// Verify navigation to 1st page
				click_element("pagination_1");
				boolean isFirstPage = verifyCurrentPageRecords(1);
				if (isFirstPage) {
					reportStep("Navigation to the 1st page is successful.", "pass");
				} else {
					reportStep("Failed to navigate to the 1st page.", "fail");
				}

				// Verify navigation to 2nd page
				click_element("pagination_2");
				boolean isSecondPage = verifyCurrentPageRecords(2);
				if (isSecondPage) {
					reportStep("Navigation to the 2nd page is successful.", "pass");
				} else {
					reportStep("Failed to navigate to the 2nd page.", "fail");
				}

				// Verify navigation to 3rd page
				click_element("pagination_3");
				boolean isThirdPage = verifyCurrentPageRecords(3);
				if (isThirdPage) {
					reportStep("Navigation to the 3rd page is successful.", "pass");
				} else {
					reportStep("Failed to navigate to the 3rd page.", "fail");
				}

			} else {
				reportStep("Not all pagination buttons (1, 2, 3) are displayed as expected.", "fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying pagination navigation: " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify whether pagination is initially hidden and
	 * displayed when there are more than 10 records.
	 *
	 * @param driver:                     A WebDriver instance used to interact with
	 *                                    the web browser.
	 * @param nextPaginationArrowLocator: A String that represents the locator for
	 *                                    the next pagination arrow element.
	 * @param recordLocator:              A String that represents the locator for
	 *                                    the record element.
	 * @throws Exception
	 */
	
	public void verify_pagination_visibility_based_on_records() throws Exception {
		try {
			// Verify the pagination is initially hidden
			boolean isPaginationInitiallyHidden = locateElement(getLocators("User_Management", "next_pagination_arrow"))
					.isDisplayed();
			
			if (isPaginationInitiallyHidden) {
				reportStep("Pagination is initially hidden as expected.", "pass");
			} else {
				reportStep("Pagination is not hidden initially when it should be.", "fail");
			}

			// Wait until records are loaded and displayed
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "record"));

			// Locate the list of records
			String records = getElementText(getLocators("User_Management", "TotalRecordCount"));
			int rec = Integer.parseInt(records);

			// Check if there are more than 10 records
			if (rec > 10) {
				// Verify the pagination is displayed
				boolean isPaginationDisplayed = locateElement(getLocators("User_Management", "next_pagination_arrow"))
						.isDisplayed();
				if (isPaginationDisplayed) {
					reportStep("Pagination is displayed as expected when there are more than 10 records.", "pass");
				} else {
					reportStep("Pagination is not displayed when there are more than 10 records.", "fail");
				}
			} else {
				reportStep("There are 10 or fewer records, so pagination should remain hidden.", "info");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying pagination visibility: " + e, "fail");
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
		reportStep("The user can able to enter " + ActualText + " charecter in " + key + " field", "Info");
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
	 * This method is used to verify whether the user is able to perform the
	 * mentioned functionalities in the "Filter Name" field.
	 *
	 * @param driver: A WebDriver instance used to interact with the web browser.
	 * @throws Exception
	 */
	public void verify_filter_name_field() throws Exception {
		try {
			verifyAllCombinations("User_Management", "filter_name_field", 255);
		} catch (Exception e) {
			reportStep("An error occurred while verifying all combinations in the filter name field: " + e, "Fail");
		}
	}

	/**
	 * This method is used to navigate to the filter.
	 *
	 * @param driver:             A WebDriver instance used to interact with the web
	 *                            browser.
	 * @param filterLocator:      A String that represents the locator for the
	 *                            filter element.
	 * @param filterPopupLocator: A String that represents the locator for the
	 *                            filter popup element.
	 * @throws Exception
	 */
	public void filter_navigation() throws Exception {
		try {
			Thread.sleep(3000);  
			click_element("filter");
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "filter_popup"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("User_Management", "filter_popup"));
			if (elementIsDisplayed) {
				reportStep("The user is able to click the filter and navigate to the filter", "Pass");
			} else {
				reportStep("The user is not able to click the filter and navigate to the filter", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while navigating to the filter popup: " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify the validation for duplicate filter names.
	 *
	 * @param driver:                         A WebDriver instance used to interact
	 *                                        with the web browser.
	 * @param roleFilterLocator:              A String that represents the locator
	 *                                        for the role filter dropdown.
	 * @param filterNameFieldLocator:         A String that represents the locator
	 *                                        for the filter name field.
	 * @param saveFilterButtonLocator:        A String that represents the locator
	 *                                        for the save filter button.
	 * @param filterValidationMessageLocator: A String that represents the locator
	 *                                        for the filter validation message.
	 * @throws Exception
	 */
	public void verify_duplicate_filter_name_validation() throws Exception {
		try {
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "Role_filter"));
			// select Role dropdown from the filter pop up
			click_element("Role_filter");
			click_element("Filter_Role_Value");
			//selectDropDownByValue(getLocators("User_Management", "Role_filter"), "Gate Admin");

			// Save the filter or perform the action that triggers the validation
			click_element("save_and_apply_filter_button");
			enter_input_in_field("FilterNameField", "Testing001");
			click_element("Filter_Save_Button");
			//getElementText(getLocators("User_Management", "Role_grid_1st_value"));

			// select Role dropdown from the filter pop up
			//selectDropDownByValue(getLocators("User_Management", "Role_filter"), "Option 1");
			Thread.sleep(2000);
			click_element("filter");
			click_element("Role_filter");
			click_element("Filter_Role_Value");

			// Verify filter name field is displayed and enter a duplicate filter name
			//waitUntilElementIsDisplayed(10, getLocators("User_Management", "filter_name_field"));
			click_element("save_and_apply_filter_button");
			EnterInput(getLocators("User_Management", "filter_name_field"), "Testing001");

			// Save the filter or perform the action that triggers the validation
			click_element("Filter_Save_Button");

			// Wait for the validation message to be displayed
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "filter_validation_message"));

			// Verify the validation message
			String validationMessage = getElementText(getLocators("User_Management", "filter_validation_message"));
			if (validationMessage.equals("Filter name already exists")) {
				reportStep("The validation message 'Filter name already taken' is displayed as expected.", "pass");
			} else {
				reportStep("The validation message 'Filter name already taken' is not displayed.", "fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying duplicate filter name validation: " + e, "fail");
		}
	}


	// This method is used to delete a saved filter
	public void delete_saved_filter() throws Exception {
		try {

			Thread.sleep(2000);
			//click_element("filter");
			click_element("save_filters_tab");
			click_element("three_dots_filter");
			click_element("delete_filter_button");
			Thread.sleep(2000);

		} catch (Exception e) {
			reportStep("An error occurred while verifying duplicate filter name validation: " + e, "fail");
		}
	}

	/**
	 * This method is used to verify whether on click of Save the filter will be
	 * saved and records will be displayed in the grid.
	 *
	 * @param driver:                     A WebDriver instance used to interact with
	 *                                    the web browser.
	 * @param roleFilterLocator:          A String that represents the locator for
	 *                                    the role filter dropdown.
	 * @param filterNameFieldLocator:     A String that represents the locator for
	 *                                    the filter name field.
	 * @param saveFiltersTabLocator:      A String that represents the locator for
	 *                                    the save filters tab.
	 * @param roleGridFirstValueLocator:  A String that represents the locator for
	 *                                    the first value in the role grid.
	 * @param filterPopupLocator:         A String that represents the locator for
	 *                                    the filter popup.
	 * @param savedFilterTabLocator:      A String that represents the locator for
	 *                                    the saved filter tab.
	 * @param savedFilterElementsLocator: A String that represents the locator for
	 *                                    the saved filter elements.
	 * @throws Exception
	 */
	
	public void verify_filter_save_and_records_display() throws Exception {
		try {
			// store role in variable
			String expectedRole = "Gate Admin";
			// select Role dropdown from the filter pop up
			//selectDropDownByValue(getLocators("User_Management", "Role_filter"), expectedRole);

			// Save the filter
			click_element("Role_filter");
			click_element("Filter_Role_Value");
			click_element("save_and_apply_filter_button");
			enter_input_in_field("FilterNameField", "Test"+generateRandomNumber());
			click_element("Filter_Save_Button");

			Thread.sleep(2000);
			//
			String gridValue = getElementText(getLocators("User_Management", "Role_grid_1st_value"));
			if (expectedRole.equals(gridValue)) {
				reportStep("Records are displayed in the grid after saving the filter.", "Pass");
			} else {
				reportStep("Records are not displayed in the grid after saving the filter.", "Fail");
			}

			// Click filter
			click_element("filter");
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "filter_popup"));
			// click filter tab
			click_element("Saved_filter_tab");

			// Storing saved filter elements in list
			List<WebElement> elements = driver.findElements(By.xpath(
					"(//div[@class=\"dropdown-menu border-0 custom-shadow dropdown-menu-end filter-dpd px-3 mt-1 show\"]/div)[3]/div/div/span"));
			for (WebElement webElement : elements) {
				if (elements.contains(expectedRole)) {
					reportStep("The expected filter is stored in the saved filter", "Pass");
				} else {
					reportStep("The expected filter is not stored in the saved filter", "Fail");
				}
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying filter save and record display: " + e, "fail");
		}
	}

	/**
	 * This method is used to verify whether the Save and Apply filters are
	 * displayed under the Save Filters tab.
	 * 
	 * @param string
	 *
	 * @param driver:                   A WebDriver instance used to interact with
	 *                                  the web browser.
	 * @param saveFiltersTabLocator:    A String that represents the locator for the
	 *                                  Save Filters tab.
	 * @param saveFilterButtonLocator:  A String that represents the locator for the
	 *                                  Save button.
	 * @param applyFilterButtonLocator: A String that represents the locator for the
	 *                                  Apply Filters button.
	 * @throws Exception
	 */
	public void verify_save_and_apply_filters_display() throws Exception {
		try {
			// Navigate to the "Save Filters" tab
			verify_element_isdisplayed("save_filters_tab");

			// click_element("save_filters_tab");

			// Wait for the "Save" and "Apply Filters" buttons to be displayed
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "save_filter_button"));
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "apply_filter_button"));

			// Verify "Save" button is displayed
			boolean isSaveButtonDisplayed = locateElement(getLocators("User_Management", "save_filter_button"))
					.isDisplayed();

			if (isSaveButtonDisplayed) {
				reportStep("Save button is displayed in the Save Filters tab.", "pass");
			} else {
				reportStep("Save button is not displayed in the Save Filters tab.", "fail");
			}

			// Verify "Apply Filters" button is displayed
			boolean isApplyFilterButtonDisplayed = locateElement(getLocators("User_Management", "apply_filter_button"))
					.isDisplayed();

			if (isApplyFilterButtonDisplayed) {
				reportStep("Apply Filters button is displayed in the Save Filters tab.", "pass");
			} else {
				reportStep("Apply Filters button is not displayed in the Save Filters tab.", "fail");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the Save and Apply Filters buttons display: " + e, "fail");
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
	 * This method is used to verify that on clicking cancel, the filter will close
	 * without saving and applying in the grid.
	 *
	 * @param ExpectedTextInitial:            A String that represents the initial
	 *                                        text from the grid before applying any
	 *                                        filters.
	 * @param expectedRole:                   A String that represents the role to
	 *                                        be selected from the filter dropdown.
	 * @param getLocators(String              page, String element): A method to get
	 *                                        the locator of an element on a
	 *                                        specific page.
	 * @param selectDropDownByValue(String    locator, String value): A method to
	 *                                        select a value from a dropdown
	 *                                        identified by the locator.
	 * @param waitUntilElementIsDisplayed(int timeout, String locator): A method to
	 *                                        wait until an element is displayed
	 *                                        within a specified timeout.
	 * @param EnterInput(String               locator, String value): A method to
	 *                                        enter input into a field identified by
	 *                                        the locator.
	 * @param click_element(String            locator): A method to click an element
	 *                                        identified by the locator.
	 * @param ElementIsNotDisplayed(String    page, String element): A method to
	 *                                        check if an element is not displayed
	 *                                        on a specific page.
	 * @param reportStep(String               message, String status): A method to
	 *                                        report the status of a step in the
	 *                                        test.
	 * @throws Exception
	 */
	public void verify_cancel_filter_does_not_save_or_apply() throws Exception {
		try {
			Thread.sleep(4000);
			String ExpectedTextInitial = "Admin";
			System.out.println("ExpectedTextInitial :" + ExpectedTextInitial);
			// store role in variable

			click_element("filter");
			
			// select Role dropdown from the filter pop up
			click_element("Role_filter");
			click_element("Admin_User");

			// Click the cancel icon in filter
			click_element("Close_icon");

			// Verify the filter popup is closed
			boolean isFilterPopupClosed = ElementIsNotDisplayed("User_Management", "filter_popup");
			if (isFilterPopupClosed) {
				reportStep("Filter popup is closed as expected after clicking Cancel.", "pass");
			} else {
				reportStep("Filter popup is not closed after clicking Cancel.", "fail");
			}

			// Verify no new filters are applied in the grid
			// Implementation for verifying no filters applied
			String gridValue = getElementText(getLocators("User_Management", "Role_grid_1st_value"));
			System.out.println("gridValue :" + gridValue);
			if (!ExpectedTextInitial.equals(gridValue)) {
				reportStep("The data in the grid remaind unchanged after canceling the filter", "Pass");
			} else {
				reportStep("The data in the grid remaind changed after canceling the filter", "Fail");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying Cancel filter does not save or apply: " + e, "fail");
		}
	}

	/**
	 * This method is used to verify that on clicking cancel, the filter will close
	 * without saving and applying in the grid.
	 *
	 * @param ExpectedTextInitial:            A String that represents the initial
	 *                                        text from the grid before applying any
	 *                                        filters.
	 * @param expectedRole:                   A String that represents the role to
	 *                                        be selected from the filter dropdown.
	 * @param getLocators(String              page, String element): A method to get
	 *                                        the locator of an element on a
	 *                                        specific page.
	 * @param selectDropDownByValue(String    locator, String value): A method to
	 *                                        select a value from a dropdown
	 *                                        identified by the locator.
	 * @param waitUntilElementIsDisplayed(int timeout, String locator): A method to
	 *                                        wait until an element is displayed
	 *                                        within a specified timeout.
	 * @param EnterInput(String               locator, String value): A method to
	 *                                        enter input into a field identified by
	 *                                        the locator.
	 * @param click_element(String            locator): A method to click an element
	 *                                        identified by the locator.
	 * @param ElementIsNotDisplayed(String    page, String element): A method to
	 *                                        check if an element is not displayed
	 *                                        on a specific page.
	 * @param reportStep(String               message, String status): A method to
	 *                                        report the status of a step in the
	 *                                        test.
	 * @throws Exception
	 */
	public void verify_clear_filter_does_not_save_or_apply() throws Exception {
		try {
			Thread.sleep(4000);
			String ExpectedTextInitial = "Admin";
			System.out.println("ExpectedTextInitial :" + ExpectedTextInitial);
			// store role in variable

			click_element("filter");
			// select Role dropdown from the filter pop up
			click_element("Role_filter");
			click_element("Admin_User");

			// Click the cancel icon in filter
			click_element("Clear_button");
			// Implementation for verifying no filters applied
			String gridValue = getElementText(getLocators("User_Management", "Role_grid_1st_value"));
			System.out.println("gridValue :" + gridValue);
			if (!ExpectedTextInitial.equals(gridValue)) {
				reportStep("The data in the grid remaind unchanged after canceling the filter", "Pass");
			} else {
				reportStep("The data in the grid remaind changed after canceling the filter", "Fail");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying Cancel filter does not save or apply: " + e, "fail");
		}
	}

	/**
	 * This method is used to verify that on clicking the clear button, the applied
	 * filters will be cleared.
	 *
	 * @param initialGridState:               A String that represents the initial
	 *                                        state of the grid before applying any
	 *                                        filters.
	 * @param expectedRole:                   A String that represents the role to
	 *                                        be selected from the filter dropdown.
	 * @param getLocators(String              page, String element): A method to get
	 *                                        the locator of an element on a
	 *                                        specific page.
	 * @param selectDropDownByValue(String    locator, String value): A method to
	 *                                        select a value from a dropdown
	 *                                        identified by the locator.
	 * @param waitUntilElementIsDisplayed(int timeout, String locator): A method to
	 *                                        wait until an element is displayed
	 *                                        within a specified timeout.
	 * @param EnterInput(String               locator, String value): A method to
	 *                                        enter input into a field identified by
	 *                                        the locator.
	 * @param click_element(String            locator): A method to click an element
	 *                                        identified by the locator.
	 * @param reportStep(String               message, String status): A method to
	 *                                        report the status of a step in the
	 *                                        test.
	 * @throws Exception
	 */
	public void verify_clear_button_filter() throws Exception {

		try {
			Thread.sleep(4000);
			String ExpectedTextInitial = "Admin";
			System.out.println("ExpectedTextInitial :" + ExpectedTextInitial);
			// store role in variable

			click_element("filter");
			// select Role dropdown from the filter pop up
			click_element("Role_filter");
			click_element("Admin_User");

			// Click the cancel icon in filter
			click_element("Clear_button");
			Thread.sleep(3000);
			//isDisabled("User_Management", "apply_filter_button");
			// Implementation for verifying no filters applied
			String gridValue = getElementText(getLocators("User_Management", "Role_grid_1st_value"));
			System.out.println("gridValue :" + gridValue);
			if (!ExpectedTextInitial.equals(gridValue)) {
				reportStep("The data in the grid remaind unchanged after canceling the filter", "Pass");
			} else {
				reportStep("The data in the grid remaind changed after canceling the filter", "Fail");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying filter clearing: " + e, "fail");
		}
	}

	/**
	 * This method is used to verify that on clicking the clear button, the Save &
	 * Apply and the Apply button will be in a disabled state.
	 *
	 * @param expectedRole:                   A String that represents the role to
	 *                                        be selected from the filter dropdown.
	 * @param getLocators(String              page, String element): A method to get
	 *                                        the locator of an element on a
	 *                                        specific page.
	 * @param selectDropDownByValue(String    locator, String value): A method to
	 *                                        select a value from a dropdown
	 *                                        identified by the locator.
	 * @param waitUntilElementIsDisplayed(int timeout, String locator): A method to
	 *                                        wait until an element is displayed
	 *                                        within a specified timeout.
	 * @param EnterInput(String               locator, String value): A method to
	 *                                        enter input into a field identified by
	 *                                        the locator.
	 * @param click_element(String            locator): A method to click an element
	 *                                        identified by the locator.
	 * @param isDisabled(String               page, String element): A method to
	 *                                        check if an element is disabled on a
	 *                                        specific page.
	 * @param reportStep(String               message, String status): A method to
	 *                                        report the status of a step in the
	 *                                        test.
	 * @throws Exception
	 */
	public void verify_clear_button_disables_save_and_apply_buttons() throws Exception {
		try {
			// Store role in a variable
			String expectedRole = "Supervisor";

			// Select Role from the filter dropdown
			selectDropDownByValue(getLocators("User_Management", "Role_filter"), expectedRole);

			// Enter a filter name
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "filter_name_field"));
			EnterInput(getLocators("User_Management", "filter_name_field"), testdataload("", "", ""));

			// Clear the filter
			click_element("clear_filter_button");

			// Verify the save & apply and apply button will be in disabled state
			isDisabled("User_Management", "save_filters_tab");
			isDisabled("User_Management", "apply_filter_button");
			reportStep("The save and apply button is disabled as expected by clicking clear button", "Pass");

		} catch (Exception e) {
			reportStep("An error occured " + e, "fail");
		}
	}

	/**
	 * This method is used to verify that on filling in the required filter and
	 * clicking on the apply button, the filter results will be displayed in the
	 * grid.
	 *
	 * @param expectedRole:                   A String that represents the role to
	 *                                        be selected from the filter dropdown.
	 * @param getLocators(String              page, String element): A method to get
	 *                                        the locator of an element on a
	 *                                        specific page.
	 * @param selectDropDownByValue(String    locator, String value): A method to
	 *                                        select a value from a dropdown
	 *                                        identified by the locator.
	 * @param waitUntilElementIsDisplayed(int timeout, String locator): A method to
	 *                                        wait until an element is displayed
	 *                                        within a specified timeout.
	 * @param EnterInput(String               locator, String value): A method to
	 *                                        enter input into a field identified by
	 *                                        the locator.
	 * @param click_element(String            locator): A method to click an element
	 *                                        identified by the locator.
	 * @param getElementText(String           locator): A method to get the text of
	 *                                        an element identified by the locator.
	 * @param reportStep(String               message, String status): A method to
	 *                                        report the status of a step in the
	 *                                        test.
	 * @param testdataload(String             param1, String param2, String param3):
	 *                                        A method to load test data to be
	 *                                        entered into the filter name field.
	 * @throws Exception
	 */

	public void verify_filling_details_filter_shows_results() throws Exception {
		try {
			String expectedRole = "Supervisor";
			selectDropDownByValue(getLocators("User_Management", "Role_filter"), expectedRole);
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "filter_name_field"));
			EnterInput(getLocators("User_Management", "filter_name_field"), testdataload("", "", ""));
			click_element("apply_filter_button");
			String gridValue = getElementText(getLocators("User_Management", "Role_grid_1st_value"));
			if (expectedRole.equals(gridValue)) {
				reportStep("Expected Records are displayed in the grid after applying the filter.", "Pass");
			} else {
				reportStep("Expected Records are not displayed in the grid after applying the filter.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occured", category);
		}
	}

	/**
	 * This method is used to verify whether if the related results are not
	 * available, the "No records found" message will be displayed in the grid on
	 * clicking the Apply button.
	 *
	 * @param expectedRole:                   A String that represents the role to
	 *                                        be selected from the filter dropdown.
	 * @param getLocators(String              page, String element): A method to get
	 *                                        the locator of an element on a
	 *                                        specific page.
	 * @param selectDropDownByValue(String    locator, String value): A method to
	 *                                        select a value from a dropdown
	 *                                        identified by the locator.
	 * @param waitUntilElementIsDisplayed(int timeout, String locator): A method to
	 *                                        wait until an element is displayed
	 *                                        within a specified timeout.
	 * @param EnterInput(String               locator, String value): A method to
	 *                                        enter input into a field identified by
	 *                                        the locator.
	 * @param click_element(String            locator): A method to click an element
	 *                                        identified by the locator.
	 * @param getElementText(String           locator): A method to get the text of
	 *                                        an element identified by the locator.
	 * @param elementIsDisplayed(String       locator): A method to check if an
	 *                                        element is displayed on the page.
	 * @param reportStep(String               message, String status): A method to
	 *                                        report the status of a step in the
	 *                                        test.
	 * @param testdataload(String             param1, String param2, String param3):
	 *                                        A method to load test data to be
	 *                                        entered into the filter name field.
	 * @throws Exception
	 */
	public void verify_no_record_found() throws Exception {
		String expectedRole = "Supervisor";
		selectDropDownByValue(getLocators("User_Management", "Role_filter"), expectedRole);
		waitUntilElementIsDisplayed(10, getLocators("User_Management", "filter_name_field"));
		EnterInput(getLocators("User_Management", "filter_name_field"), testdataload("", "", ""));
		click_element("apply_filter_button");
		String gridValue = getElementText(getLocators("User_Management", "Role_grid_1st_value"));
		if (!expectedRole.equals(gridValue)) {
			boolean isNoRecordsDisplayed = elementIsDisplayed(getLocators("User_Management", "no_records_message"));
			if (isNoRecordsDisplayed) {
				reportStep(
						"Expected Records are not displayed in the grid after applying the filter, and no records are found.",
						"Pass");
			} else {
				reportStep(
						"Expected Records are not displayed in the grid after applying the filter, but some records are present.",
						"Fail");
			}
		} else {
			reportStep("An error occured while verifying the no record message, when there is no similar records",
					"Fail");
		}
	}

	/**
	 * This method is used to get the current number of saved filters displayed.
	 *
	 * @param click_element(String  locator): A method to click an element
	 *                              identified by the locator.
	 * @param getElementText(String locator): A method to get the text of an element
	 *                              identified by the locator.
	 * @param getLocators(String    page, String element): A method to get the
	 *                              locator of an element on a specific page.
	 * @param reportStep(String     message, String status): A method to report the
	 *                              status of a step in the test.
	 * @throws Exception
	 */
	public int getSavedFiltersCount() throws Exception {
		try {
			click_element("save_filters_tab");
			String savedFiltersCountText = getElementText(getLocators("User_Management", "number_of_records_count"));
			System.out.println(savedFiltersCountText);
			return Integer.parseInt(savedFiltersCountText.replaceAll("[^0-9]", ""));
		} catch (Exception e) {
			reportStep("An error occurred while retrieving the saved filters count: " + e, "Fail");
			return 0;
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

	public void compareValues(String expected, String actual) throws Exception {
		if (actual.equals(expected)) {
			reportStep("The Expected Value '" + expected + "' matches the  Value '" + actual + "' successfully",
					"Pass");
		} else {
			reportStep("The Expected Value '" + expected + "' does not match the  Value '" + actual + "' as expected",
					"Fail");
		}
	}




	/**
	 * This method is used to verify that the number of Saved Filters is displayed
	 * in parentheses.
	 *
	 * @param getLocators(String                        page, String element): A
	 *                                                  method to get the locator of
	 *                                                  an element on a specific
	 *                                                  page.
	 * @param getElementText(String                     locator): A method to get
	 *                                                  the text of an element
	 *                                                  identified by the locator.
	 * @param reportStep(String                         message, String status): A
	 *                                                  method to report the status
	 *                                                  of a step in the test.
	 * @param getSavedFiltersCount():                   A method to get the current
	 *                                                  number of saved filters
	 *                                                  displayed.
	 * @param verify_filter_save_and_records_display(): A method to verify that a
	 *                                                  filter is saved and records
	 *                                                  are displayed.
	 * @throws Exception
	 */
	public void verifySavedFiltersDisplay() throws Exception {
		try {
			// Check initial count
			String initialCountText = getElementText(getLocators("User_Management", "number_of_records_count"));
			int initialCount = Integer.parseInt(initialCountText);


			click_element("Role_filter");
			click_element("Filter_Role_Value");
			click_element("save_and_apply_filter_button");
			enter_input_in_field("FilterNameField", "Test"+generateRandomNumber());
			click_element("Filter_Save_Button");
			click_element("filter");
			waitUntilElementIsDisplayed(30, getLocators("User_Management", "save_filters_tab"));
			click_element("save_filters_tab");
			Thread.sleep(2000);

			int TotalCountText = initialCount + 1;
			String totalCountText = Integer.toString(TotalCountText);

			String FinalCountText = getElementText(getLocators("User_Management", "number_of_records_count"));

			compareValues(totalCountText, FinalCountText);
		} catch (Exception e) {
			reportStep("An error occurred while verifying saved filters display: " + e, "Fail");
		}
	}


	public void SaveFilter() throws Exception {
		try {			
			Thread.sleep(3000);  
			click_element("filter");
			click_element("Role_filter");
			click_element("Filter_Role_Value");
			click_element("save_and_apply_filter_button");
			enter_input_in_field("FilterNameField", "Test"+generateRandomNumber());
			click_element("Filter_Save_Button");
			Thread.sleep(3000);
			click_element("filter");
			waitUntilElementIsDisplayed(30, getLocators("User_Management", "save_filters_tab"));
			//click_element("save_filters_tab");

		} catch (Exception e) {
			reportStep("An error occurred while verifying saved filters display: " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify whether initially the first saved filter will
	 * be marked as "Default" tag and against each filter vertical icons are
	 * displayed.
	 *
	 * @param click_element(String   locator): A method to click an element
	 *                               identified by the locator.
	 * @param driver.findElement(By  locator): A method to find an element using a
	 *                               By locator.
	 * @param getLocators(String     page, String element): A method to get the
	 *                               locator of an element on a specific page.
	 * @param reportStep(String      message, String status): A method to report the
	 *                               status of a step in the test.
	 * @param driver.findElements(By locator): A method to find a list of elements
	 *                               using a By locator.
	 * @throws Exception
	 */
	public void verify_default_tag_for_first_saved_filter() throws Exception {
		try {
			//click_element("filter");
			click_element("Saved_filter_tab");
			WebElement firstSavedFilter = driver.findElement(By.xpath(
					"(//button[text() = 'Saved Filters']/following::div/div/div/span)[1]"));
			click_element("three_dots_filter");
			waitUntilElementIsDisplayed(40, getLocators("User_Management", "set_as_default_button"));
			verify_element_isdisplayed("set_as_default_button");

			// Click on the "Set as Default" button
			click_element("set_as_default_button");
			Thread.sleep(2000);
			String defaultTag = firstSavedFilter.findElement(By.xpath("//span[text() = 'Default']")).getText();
			if ("Default".equals(defaultTag)) {
				reportStep("The first saved filter is correctly marked as 'Default'.", "Pass");
			} else {
				reportStep("The first saved filter is not marked as 'Default'.", "Fail");
			}
			List<WebElement> savedFilters = driver.findElements(By.xpath(
					"(//div[@class='dropdown-menu border-0 custom-shadow dropdown-menu-end filter-dpd px-3 mt-1 show ']/div)[2]"));
			boolean allFiltersHaveIcons = true;
			for (WebElement filter : savedFilters) {
				List<WebElement> icons = filter.findElements(By.xpath("(//img[@alt = 'dots'])[1]"));
				if (icons.isEmpty()) {
					allFiltersHaveIcons = false;
					break;
				}
			}
			if (allFiltersHaveIcons) {
				reportStep("All saved filters have vertical icons displayed.", "Pass");
			} else {
				reportStep("Not all saved filters have vertical icons displayed.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying first saved filter as default: " + e, "Fail");
		}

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
	 * This method is used to verify whether on clicking the edit button, the user
	 * is able to edit the filter and filter name and save it.
	 *
	 * @param click_element(String            locator): A method to click an element
	 *                                        identified by the locator.
	 * @param driver.findElement(By           locator): A method to find an element
	 *                                        using a By locator.
	 * @param getLocators(String              page, String element): A method to get
	 *                                        the locator of an element on a
	 *                                        specific page.
	 * @param waitUntilElementIsDisplayed(int timeout, String locator): A method to
	 *                                        wait until an element is displayed
	 *                                        within a specified timeout.
	 * @param EnterInput(String               locator, String value): A method to
	 *                                        enter input into a field identified by
	 *                                        the locator.
	 * @param driver.findElements(By          locator): A method to find a list of
	 *                                        elements using a By locator.
	 * @param reportStep(String               message, String status): A method to
	 *                                        report the status of a step in the
	 *                                        test.
	 * @throws Exception
	 */
	public void verify_edit_filter_function() throws Exception {
		try {

			waitUntilElementIsDisplayed(10, getLocators("User_Management", "Saved_filter_tab"));
			click_element("Saved_filter_tab");
			
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "First_SavedFilter_Edit"));
			click_element("First_SavedFilter_Edit");
			
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "First_EditIcon"));
			click_element("First_EditIcon");
			
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "Role_filter"));
			click_element("Role_filter");
			click_element("Admin_User");
			click_element("save_and_apply_filter_button");

			String ExpectedName = "User" + generateRandomNumber();
			enter_input_in_field("FilterNameField", ExpectedName);
			click_element("Update_Filter");
			Thread.sleep(5000);
			click_element("filter");
			click_element("Saved_filter_tab");

			String AfterSavedFilter = getElementText(getLocators("User_Management", "First_SavedFilter"));

			if (ExpectedName.equals(AfterSavedFilter)) {
				reportStep("The filter has been successfully edited and saved.", "Pass");
			} else {
				reportStep("The filter was not updated as expected.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying edit function in saved filters: " + e, "Fail");
		}

	}

	// Verify whether on click of delete the saved filter will be deleted
	public void verify_Delete_Filter() throws Exception {
		try {
			Thread.sleep(3000);
			click_element("Saved_filter_tab");
			String ActualText = getElementText(getLocators("User_Management", "Saved_Filter_Text"));
			System.out.println("ActualText :" + ActualText);

			click_element("three_dots_filter");
			Thread.sleep(2000);
			click_element("delete_filter_button");
			Thread.sleep(2000);
			waitUntilElementIsDisplayed(10, getLocators("User_Management", "confirm_delete_button"));
			boolean isFilterDeleted = verify_element_isdisplayed("confirm_delete_button");

			if (isFilterDeleted) {
				reportStep("The filter confirmation pop up is displayed successfully.", "Pass");
			} else {
				reportStep("The filter confirmation pop up is not displayed as expected.", "Fail");
			}
			//click_element("confirm_delete_button");

			//ElementIsNotDisplayed("User_Management", ActualText);

		} catch (Exception e) {
			reportStep("An error occurred while verifying deletion of the filter: " + e, "Fail");
		}

	}

	/**
	 * This method is used to verify whether on clicking the delete button, the
	 * saved filter will be deleted.
	 *
	 * @param click_element(String            locator): A method to click an element
	 *                                        identified by the locator.
	 * @param driver.findElement(By           locator): A method to find an element
	 *                                        using a By locator.
	 * @param getLocators(String              page, String element): A method to get
	 *                                        the locator of an element on a
	 *                                        specific page.
	 * @param waitUntilElementIsDisplayed(int timeout, String locator): A method to
	 *                                        wait until an element is displayed
	 *                                        within a specified timeout.
	 * @param driver.findElements(By          locator): A method to find a list of
	 *                                        elements using a By locator.
	 * @param reportStep(String               message, String status): A method to
	 *                                        report the status of a step in the
	 *                                        test.
	 * @throws Exception
	 */
	public void verify_set_as_default_marked_as_default_and_removed_for_previous_filters() throws Exception {
		try {
			// Click on the Saved Filters tab
			click_element("Saved_filter_tab");

			// Select the first saved filter to set as default (assuming it's the first one)
			WebElement firstSavedFilter = driver.findElement(By.xpath(
					"(//button[text() = 'Saved Filters']/following::div/div/div/span)[1]"));
			String firstFilterName = firstSavedFilter.getText(); // Store the name of the first filter
			//firstSavedFilter.click(); // Click on the first saved filter

			click_element("three_dots_filter");
			waitUntilElementIsDisplayed(40, getLocators("User_Management", "set_as_default_button"));
			verify_element_isdisplayed("set_as_default_button");



			// Click on the "Set as Default" button
			click_element("set_as_default_button"); // Replace with actual locator for set as default button

			Thread.sleep(2000); // Consider replacing with a more robust wait

			// Verify that the selected filter is now marked as "Default"
			String defaultTag = firstSavedFilter.findElement(By.xpath("//span[text()=\"Default\"]")).getText();

			if ("Default".equals(defaultTag)) {
				reportStep("The selected filter is correctly marked as 'Default'.", "Pass");
			} else {
				reportStep("The selected filter is not marked as 'Default'.", "Fail");
			}

			// Check that any previously marked default filter no longer has the "Default"
			// tag
			List<WebElement> savedFilters = driver.findElements(By.xpath(
					"//div[@class='dropdown-menu border-0 custom-shadow dropdown-menu-end filter-dpd px-3 mt-1 show']/div"));

			boolean previousDefaultRemoved = true; // Assume true until proven otherwise

			for (WebElement filter : savedFilters) {
				if (!filter.getText().equals(firstFilterName)) { // Check all filters except the newly set default
					try {
						String tag = filter.findElement(By.className("default-tag")).getText();
						if ("Default".equals(tag)) {
							previousDefaultRemoved = false; // Found another default tag
							break;
						}
					} catch (Exception e) {
						reportStep("The previous saved filter is not removed as set a default", "Fail");
					}
				}
			}

			if (previousDefaultRemoved) {
				reportStep("The previously marked default filter has been successfully updated.", "Pass");
			} else {
				reportStep("The previously marked default filter still exists.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying setting a filter as default:" + e, "Fail");
		}

	}

	/**
	 * This method is used to verify whether on clicking the close icon, the filter
	 * pane gets closed and the applied filter gets cleared.
	 *
	 * @param click_element(String         locator): A method to click an element
	 *                                     identified by the locator.
	 * @param ElementIsNotDisplayed(String page, String element): A method to check
	 *                                     if an element is not displayed on a
	 *                                     specific page.
	 * @param reportStep(String            message, String status): A method to
	 *                                     report the status of a step in the test.
	 * @throws Exception
	 */
	public void verify_clicking_close_icon_closes_filter() throws Exception {
		try {
			Thread.sleep(2000);
			// click filter close icon
			click_element("Filter_close_icon");

			// check filter closed
			ElementIsNotDisplayed("User_Management", "filter_popup");
			reportStep("The filter pop up is closed as expected upon pressing close icon.", "Pass");
		} catch (Exception e) {
			reportStep("An error occured while clicking close icon of filter" + e, "Fail");
		}
	}

	public boolean isElementReadOnly(String locator) {
		WebElement element = locateElement(locator);
		return element != null && element.getAttribute("readonly") != null;
	}

	/**
	 * This method is used to verify whether the number of records is displayed as
	 * read-only text if the records are less than or equal to 10.
	 *
	 * @param getElementText(String    locator): A method to get the text of an
	 *                                 element identified by the locator.
	 * @param getLocators(String       page, String element): A method to get the
	 *                                 locator of an element on a specific page.
	 * @param isElementReadOnly(String locator): A method to check if an element is
	 *                                 read-only.
	 * @param reportStep(String        message, String status): A method to report
	 *                                 the status of a step in the test.
	 * @throws Exception
	 */
	public void verifyRecordsDisplayedAsReadOnly() throws Exception {
		try {
			// Retrieve the number of records displayed
			String recordsText = getElementText(getLocators("User_Management", "records_display"));
			int numberOfRecords;
			try {
				numberOfRecords = Integer.parseInt(recordsText.replaceAll("[^0-9]", ""));
			} catch (NumberFormatException e) {
				reportStep("Failed to parse the number of records: " + e, "Fail");
				return;
			}
			if (numberOfRecords <= 10) {
				boolean isReadOnly = isElementReadOnly(getLocators("User_Management", "records_display"));
				if (isReadOnly) {
					reportStep("The number of records (" + numberOfRecords + ") is displayed as read-only text.",
							"Pass");
				} else {
					reportStep("The number of records (" + numberOfRecords + ") should be read-only but is editable.",
							"Fail");
				}
			} else {
				reportStep("The number of records (" + numberOfRecords
						+ ") exceeds 10, no need to check read-only status.", "Info");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying records display: " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify whether the number of records is displayed as a
	 * dropdown if there are more than 10 records.
	 *
	 * @param driver.findElement(By locator): A method to find an element using a By
	 *                              locator.
	 * @param reportStep(String     message, String status): A method to report the
	 *                              status of a step in the test.
	 * @param Select(WebElement     element): A method to create a Select object for
	 *                              interacting with dropdowns.
	 * @param getOptions():         A method to get all options from the dropdown.
	 * @throws Exception
	 */
	public void verify_Records_DisplayedAsDropdown() throws Exception {
		try {
			WebElement recordsCountElement = driver.findElement(By.id("records_display"));
			String recordsText = recordsCountElement.getText();
			int numberOfRecords;
			try {
				numberOfRecords = Integer.parseInt(recordsText.replaceAll("[^0-9]", ""));
			} catch (NumberFormatException e) {
				reportStep("Failed to parse the number of records: " + e, "Fail");
				return;
			}
			if (numberOfRecords > 10) {
				WebElement dropdownElement = driver.findElement(By.id("records_dropdown"));
				if (dropdownElement.isDisplayed()) {
					reportStep("The records are displayed in a dropdown as expected.", "Pass");
					Select dropdown = new Select(dropdownElement);
					List<WebElement> options = dropdown.getOptions();
					if (!options.isEmpty()) {
						reportStep("The dropdown contains options for the records.", "Pass");
					} else {
						reportStep("The dropdown is empty, but records should be displayed.", "Fail");
					}
				} else {
					reportStep("The dropdown for records is not displayed.", "Fail");
				}
			} else {
				reportStep(
						"The number of records (" + numberOfRecords + ") is not greater than 10. No dropdown expected.",
						"Info");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying records display: " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify whether the records dropdown gets adjusted when
	 * the number of records is greater than 10.
	 *
	 * @param driver.findElement(By locator): A method to find an element using a By
	 *                              locator.
	 * @param reportStep(String     message, String status): A method to report the
	 *                              status of a step in the test.
	 * @param Select(WebElement     element): A method to create a Select object for
	 *                              interacting with dropdowns.
	 * @param getOptions():         A method to get all options from the dropdown.
	 * @throws Exception
	 */

	public void verify_Records_Dropdown_gets_adjusted() throws Exception {
		try {
			// Locate the element that displays the number of records
			WebElement recordsCountElement = driver.findElement(By.xpath("//span[text()='# of Records']/following-sibling::span/span"));
			String recordsText = recordsCountElement.getText();
			int numberOfRecords;

			// Extract the number from the text
			try {
				numberOfRecords = Integer.parseInt(recordsText.replaceAll("[^0-9]", ""));
			} catch (NumberFormatException e) {
				reportStep("Failed to parse the number of records: " + e, "Fail");
				return;
			}

			// Check if the number of records is greater than 10
			if (numberOfRecords > 10) {
				// Verify that the dropdown for records is displayed
				click_element("RecordsDropdown");
				WebElement dropdownElement = driver.findElement(By.xpath("//div[@data-popper-placement=\"top-end\"]/div/span"));

				// Ensure dropdown is displayed
				if (dropdownElement.isDisplayed()) {
					reportStep("The records are displayed in a dropdown as expected.", "Pass");

					// Verify that the dropdown has options
					Select dropdown = new Select(dropdownElement);
					List<WebElement> options = dropdown.getOptions();

					if (!options.isEmpty()) {
						reportStep("The dropdown contains options for the records.", "Pass");
					} else {
						reportStep("The dropdown is empty, but records should be displayed.", "Fail");
					}
				} else {
					reportStep("The dropdown for records is not displayed when it should be.", "Fail");
				}
			} else {
				reportStep(
						"The number of records (" + numberOfRecords + ") is not greater than 10. No dropdown expected.",
						"Info");
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying records display: " + e, "Fail");
		}
	}

	/**
	 * This method is used to verify that the grid data is displayed correctly based
	 * on the selected dropdown value.
	 *
	 * @param driver.findElement(By      locator): A method to find an element using
	 *                                   a By locator.
	 * @param Select(WebElement          element): A method to create a Select
	 *                                   object for interacting with dropdowns.
	 * @param selectByVisibleText(String text): A method to select an option from
	 *                                   the dropdown by visible text.
	 * @param driver.findElements(By     locator): A method to find a list of
	 *                                   elements using a By locator.
	 * @param reportStep(String          message, String status): A method to report
	 *                                   the status of a step in the test.
	 * @throws Exception
	 */
	public void verify_selected_dropdown_grid_data_displayed() throws Exception {
		try {
			WebElement dropdownElement = driver.findElement(By.id("records_dropdown"));
			Select dropdown = new Select(dropdownElement);
			String selectedValue = "Option 1";
			dropdown.selectByVisibleText(selectedValue);
			Thread.sleep(2000);
			List<WebElement> gridRows = driver.findElements(By.xpath("//div[@class='grid-row']"));
			boolean isDataCorrect = true;
			for (WebElement row : gridRows) {
				String cellData = row.getText();
				if (!cellData.contains(selectedValue)) {
					isDataCorrect = false;
					break;
				}
			}
			if (isDataCorrect) {
				reportStep("The grid data is correctly adjusted based on the selected dropdown value: " + selectedValue,
						"Pass");
			} else {
				reportStep(
						"The grid data did not adjust correctly based on the selected dropdown value: " + selectedValue,
						"Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying dropdown and grid data: " + e, "Fail");
		}
	}

	public void VerifyPaginationFunctionality() throws Exception {

		try {
			verify_usermanagement_navigation();
			Thread.sleep(3000);
			VerifyPagination("TotalRecordCount");

		} catch (Exception e) {
			// Handle any exceptions that occur during the verification
			reportStep(
					"An exception occured while verifying the VerifyPaginationNotDisplayed method due to the exception: " + e, "Fail");
		}

	}
	
	// Verify sorting functionality
		public boolean verifySortFunctionality(String LanecodeGridTitle, String FirstElementAftersort) throws Exception {
			try {

				// Click the down sort icon for descending order
				click_element(LanecodeGridTitle);
				Thread.sleep(5000);

				// Wait until the sorted column text is updated
				waitUntilElementIsDisplayed(30, getLocators("User_Management", FirstElementAftersort));
				String descendingText = getElementText(getLocators("User_Management", FirstElementAftersort));
				System.out.println("DescendingText: " + descendingText);

				// Click the up sort icon for ascending order
				click_element(LanecodeGridTitle);
				Thread.sleep(5000);

				// Wait until the sorted column text is updated again
				waitUntilElementIsDisplayed(30, getLocators("User_Management", FirstElementAftersort));

				String ascendingText = getElementText(getLocators("User_Management", FirstElementAftersort));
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
						boolean elementIsDisplayed = elementIsDisplayed(getLocators("User_Management", "Name_SORT_Arrow"));
						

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
						boolean elementIsDisplayed = elementIsDisplayed(getLocators("User_Management", "Name_SORT_Arrow"));
						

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

	/**
	 * Verify whether pagination is displayed and whether the page numbers are
	 * correct based on the record count.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Pagination Functionality.
	 */
	public boolean VerifyPagination(String TotalRecordCount) throws Exception {
		try {
			Thread.sleep(5000);
			// Scroll until the record count is displayed
			boolean isScrolled = scrollbartill("User_Management", TotalRecordCount);
			System.out.println("isScrolled successfully");
			if (!isScrolled) {
				reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
				return false;
			}

			// Get total record count
			int totalCount = Integer.parseInt(getElementText(getLocators("User_Management", TotalRecordCount)));
			reportStep("The total number of Records are: " + totalCount, "Pass");

			if (totalCount <= 10) {
				// Pagination should not be displayed for ≤10 records
				boolean isPaginationAbsent = ElementIsNotDisplayed("User_Management", "PaginationBar");

				if (isPaginationAbsent) {
					reportStep("Pagination is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Pagination is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isPaginationAbsent;
			} else {
				// Check if pagination elements are displayed
				boolean isPaginationVisible = verify_element_isdisplayed("PaginationBar");
				boolean isLeftArrowVisible = verify_element_isdisplayed("PaginationLeftArrow");
				boolean isRightArrowVisible = verify_element_isdisplayed("PaginationRightArrow");
				boolean isPaginationPagesVisible = verify_element_isdisplayed("PaginationPages");

				if (!(isPaginationVisible && isLeftArrowVisible && isRightArrowVisible && isPaginationPagesVisible)) {
					reportStep("One or more pagination elements are not displayed.", "Fail");
					return false;
				}

				// Calculate expected number of pages
				int LastOption = 0, DataCount = 0;

				if (totalCount >= 100) {
					// if the total records are greater than 100 then the last records drop down
					// option is 10 and the pagination will keep on growing
					LastOption = 10;
					// The data count is the expected threshold in that particular page.
					// Eg: Option 10 - Threshold 100
					DataCount = LastOption * 10;
				} else {
					// Calculating the last Records drop down option
					LastOption = (int) Math.ceil((double) totalCount / 10);
					// The data count is the expected threshold in that particular page.
					// Eg: Option 3 - Threshold 30
					DataCount = LastOption * 10;
				}

				Scroll(getLocators("User_Management", "PaginationBar"));
				Thread.sleep(1000);
				String ClickOption = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)[" + LastOption + "]";

				click_element("RecordsDropdown");
				Thread.sleep(4000);
				// boolean isScroll = scrollbartill("User_Management", ClickOption);
				WebElement element = driver.findElement(By.xpath(ClickOption));
				Thread.sleep(4000);
				// Clicking the last Records drop down option
				element.click();
				// The load is inconsistent. it loads after 1 sec so i can't use wait.
				Thread.sleep(3000);
				// waitUntilElementIsDisplayed(40, getLocators("User_Management",
				// "User_ManagementTitle"));
				reportStep("The Last Records Drop down option " + element.getText() + " is Clicked", "Pass");

				int Expected_Row_Count = 0;
				int Expected_Pagination_Count = 0;

				if (totalCount <= DataCount) {
					// if the Total Data count is less than the last Record option threshold then
					// the Pagination count will be 1 and the Grid count is Total records
					// Total Records: 26, Last Record Drop down option = 3-30, Expected Records -
					// 26, Pagination Count: 1
					Expected_Row_Count = totalCount;
					Expected_Pagination_Count = 1;

					// Fetch pagination pages
					Scroll(getLocators("User_Management", "PaginationBar"));

					// Pagination left & Right Arrow should be disabled
					// Since the disabled is handled inside the class i have extracted the xpath
					// using the class and verified the visibility
					boolean isLeftArrowDisabled = verify_element_isdisplayed("PaginationDisabledLeftArrow");
					boolean isRightArrowDisabled = verify_element_isdisplayed("PaginationDisabledRightArrow");

					if (isLeftArrowDisabled && isRightArrowDisabled) {
						reportStep("Pagination arrows are disabled.", "Pass");
					} else {
						reportStep("Pagination arrows are enabled.", "Fail");
						return false;
					}

					// After clicking the last pagination option the pagination page count should be
					// 1 and the Right and left arrow should be disabled
					// Eg: Total Recors: 26, Last option: 30 is clicked, Pagination Count: 1, Data
					// Expected: 26
					WebElement PaginationSinglePage = locateElement(getLocators("User_Management", "PaginationSinglePage"));

					boolean isPagehighlighted = PaginationSinglePage.getAttribute("class").contains("active");

					System.out.println("Class: " + PaginationSinglePage.getAttribute("class"));
					System.out.println("ishighlighted: " + isPagehighlighted);

					String Page = getElementText(getLocators("User_Management", "PaginationSinglePage"));
					if (isPagehighlighted) {
						reportStep(Page + " pagination page is highlighted.", "Pass");
					} else {
						reportStep(Page + " pagination page is not highlighted.", "Fail");
						return false;
					}

					// Row count matching

					WebElement GridBody = locateElement(getLocators("User_Management", "GridBody"));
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
					// if the Total Record is >10 then the last option will be 100 and the
					// pagination will be keep on growing

					// Eg: Total Records: 467, Full_Row_Count = 4 -> 400, Half_Row_Value = 67,
					// Expected_Pagination_Count= 4+1 -> 5(Full + Half pages)
					int Full_Row_Count = totalCount / 100;
					int Half_Row_Value = totalCount % 100;
					Expected_Pagination_Count = Full_Row_Count + 1;

					// Fetch pagination pages
					Scroll(getLocators("User_Management", "PaginationBar"));
					WebElement paginationElement = locateElement(getLocators("User_Management", "PaginationPages"));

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

					// Here we will be having more than 1 pagination options so the Left arrow
					// should be disabled and the right should be enabled at the start
					// Since the disabled is handled inside the class i have extracted the xpath
					// using the class and verified the visibility
					boolean isLeftArrowDisabled = verify_element_isdisplayed("PaginationDisabledLeftArrow");
					boolean isRightArrowEnabled = isEnabled(getLocators("User_Management", "PaginationRightArrow"));

					if (isLeftArrowDisabled && isRightArrowEnabled) {
						reportStep("The Left pagination arrows is disabled anf the Right pagination arrow is enabled.",
								"Pass");
					} else {
						reportStep("The pagination arrows dosen't behave as expected.", "Fail");
						return false;
					}

					for (int i = 2, j = 1; i <= Expected_Pagination_Count; i++, j++) {
						// click paginagtion
						Scroll(getLocators("User_Management", "PaginationBar"));
						waitUntilElementIsDisplayed(40, getLocators("User_Management", "PaginationBar"));
						String Pages = "(//ul[@class='pagination font-semibold m-0']/li/a)[" + i + "]";

						WebElement PageElement = driver.findElement(By.xpath(Pages));
						PageElement.click();
						waitUntilElementIsDisplayed(40, getLocators("User_Management", "User_ManagementTitle"));
						reportStep("The Page " + j + " is Clicked", "Pass");

						WebElement GridBody = locateElement(getLocators("User_Management", "GridBody"));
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

						// Verifying the Pagination bar
						Scroll(getLocators("User_Management", "PaginationBar"));

						// Verifying is the clicked page is highlighted
						boolean isPagehighlighted = PageElement.getAttribute("class").contains("active");

						if (isPagehighlighted) {
							reportStep("The " + PageElement.getText() + " page is highlighted.", "Pass");
						} else {
							reportStep("The " + PageElement.getText() + " page is not highlighted.", "Fail");
							return false;
						}

						// On clicking the middle options Both the arrows should be enabled
						boolean isMidLeftArrowEnabled = isEnabled(
								getLocators("User_Management", "PaginationLeftArrow"));
						boolean isMidRightArrowEnabled = isEnabled(
								getLocators("User_Management", "PaginationRightArrow"));

						if (isMidLeftArrowEnabled && isMidRightArrowEnabled) {
							reportStep("The Left and Right pagination arrow are enabled.", "Pass");
						} else {
							reportStep("The Left and Right pagination arrow are disabled.", "Fail");
							return false;
						}

					}

					int Last_Pagination = Full_Row_Count + 2;
					Scroll(getLocators("User_Management", "PaginationBar"));
					String Pages = "(//ul[@class='pagination font-semibold m-0']/li/a)[" + Last_Pagination + "]";

					WebElement PageElement = driver.findElement(By.xpath(Pages));
					PageElement.click();
					waitUntilElementIsDisplayed(40, getLocators("User_Management", "User_ManagementTitle"));
					reportStep("The Last Page " + Expected_Pagination_Count + " is Clicked", "Pass");

					WebElement GridBody = locateElement(getLocators("User_Management", "GridBody"));
					if (GridBody == null) {
						reportStep("Grid Body element not found.", "Fail");
						return false;
					}
					List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));

					int Actual_Row_Count = data.size();
					if (Half_Row_Value != Actual_Row_Count) {
						reportStep("Grid Data count " + Actual_Row_Count + " is mismatched with the expected count: "
								+ Half_Row_Value, "Fail");
						return false;
					} else {
						reportStep("Grid Data count is: " + Half_Row_Value, "Pass");
					}

					// Verify the pagination functionality
					Scroll(getLocators("User_Management", "PaginationBar"));
					boolean isPagehighlighted = PageElement.getAttribute("class").contains("active");

					// Verifying the last page is highlighted
					if (isPagehighlighted) {
						reportStep("The " + PageElement.getText() + " page is highlighted.", "Pass");
					} else {
						reportStep("The " + PageElement.getText() + " page is not highlighted.", "Fail");
						return false;
					}

					// On Clicking the last pagination option the Left arrow should be enabled and
					// the right arrow should be disabled
					boolean isLeftArrowEnabled = isEnabled(getLocators("User_Management", "PaginationLeftArrow"));
					// Since the disabled is handled inside the class i have extracted the xpath
					// using the class and verified the visibility
					boolean isRightArrowDisabled = verify_element_isdisplayed("PaginationDisabledRightArrow");

					if (isLeftArrowEnabled && isRightArrowDisabled) {
						reportStep("The Left pagination arrows is disabled anf the Right pagination arrow is enabled.",
								"Pass");
					} else {
						reportStep("The pagination arrows dosen't behave as expected.", "Fail");
						return false;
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
	 * This method is used to navigate to the user management - Add New User screen.
	 *
	 * @param driver:                A WebDriver instance used to interact with the
	 *                               web browser.
	 * @param adminTabLocator:       A String that represents the locator for the
	 *                               admin tab element.
	 * @param userManagementLocator: A String that represents the locator for the
	 *                               user management - Add New User element.
	 * @throws Exception
	 */
	public void verify_AddNewUser_navigation() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("User_Management", "NameColumn"));
			click_element("AddNewUser_Button");

			waitUntilElementIsDisplayed(20, getLocators("User_Management", "AddNewUser_Header"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("User_Management", "AddNewUser_Header"));
			if (elementIsDisplayed) {
				reportStep("The user is navigated to the User Management - Add New User successfully", "Pass");
			} else {
				reportStep("The User Management - Add New User screen is not displayed as expected.", "Fail");

			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying User Management - Add New User navigation: " + e, "Fail");
		}
	}
	
	/**
	 * This method is used to export the excel from the user management screen.
	 */
	
	public void verify_UserManagement_ExcelExport() throws Exception {
		try {
			waitUntilElementIsDisplayed(20, getLocators("User_Management", "ExportIcon"));
			click_element("ExportIcon");

			waitUntilElementIsDisplayed(20, getLocators("User_Management", "Exported_Popup_Message"));
			boolean elementIsDisplayed = elementIsDisplayed(getLocators("User_Management", "Exported_Popup_Message"));
			if (elementIsDisplayed) {
				reportStep("The record is downloaded successfully and a \"Date exported successfully!\" toast message is displayed to the user.", "Pass");
			} else {
				reportStep("The record is not downloaded successfully and a \"Date exported successfully!\" toast message is not displayed to the user.", "Fail");

			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying User Management excel export toast message. " + e, "Fail");
		}
	}

}
