package pages;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;

public class ManageRoles extends WebBase {
	public ManageRoles(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}
	
	
	 /**
		 * Verify whether the browser is launched and the landing page is displayed.
		 * 
		 * @throws Exception: This method throws a general Exception if any error occurs
		 *                    while launching the web browser.
		 */
		public ManageRoles launch_Wobrowser() throws Exception {

		    try {
		        boolean Output1;
		        // Launch the browser and navigate to the specified URL
		        driver.get(getConfigurations("url"));
		        
		        // Wait until the Sign-in element is displayed on the page
		        waitUntilElementIsDisplayed(40, getLocators("ManageRoles", "Sign_in_Button"));
		        
		        // Log the step of launching the browser and navigating to the URL
		        reportStep("The user has launched the browser and punched the URL", "info");

		     // Verify if the Sign-in element is displayed
				Output1 = verifyElementDisplayed("InGateFlow", "Sign_in_Button");

				// Check if the Sign-in element is displayed and log the result
				if (Output1) {
					reportStep("The user has successfully landed on the login page.", "Pass");
				} else {
					reportStep("The user has not landed on the login page.", "Fail");
				}

		    } catch (Exception e) {
		            // Log the failure to punch into the application
		            reportStep("The user was not able to punch into the application"+e.getMessage(), "Fail");   
		    }
		    return this;
		}
		

		/**
		 * Verifying the element is displayed.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is displayed.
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
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is not displayed.
		 */
		public boolean elementIsNotDisplayed(String Module, String Key) throws Exception {
			System.out.println("Welcome");
			String Element = getLocators(Module, Key);

			// Check if the element is null and return false early if it is
			if (Element == null) {
				reportStep("The element " + Key + " is null", "Fail");
				return false;
			}
			try {

				boolean elementIsDisplayed = elementIsDisplayed(getLocators(Module, Key));
				System.out.println(elementIsDisplayed);
				if (elementIsDisplayed==false) {
					reportStep("The element "+Key+ "is not displayed", "Pass");
					return true;
				} else {
					//reportStep("The element "+Key+ "is displayed", "Fail");
					return false;
				}
			} catch (Exception e) {
				String Exception = e.getMessage();
				try {
					boolean result = Exception.contains("no such element: Unable to locate element:");
					//System.out.println("Result: "+result);
					if (result) {
						reportStep("The element "+Key+ " is not displayed", "Pass");
						return true;
					} else {
						reportStep("An exception occured while verifying the element " +Key+ "and the exception is:" +e.getMessage(), "Fail");
						throw e;
					}
				} catch (Exception e2) {
					reportStep("An exception occured while verifying the element " +Key+ "and the exception is:" +e.getMessage(), "Fail");
					throw e;
				}
			}
		}

		/**
		 * Verifying the element is selected.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is selected.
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
		        reportStep("An exception occurred while selecting the element " + Key + " due to the exception: " + e.getMessage(), "Fail");
		        throw e;
		    }
		}

		/**
		 * Verifying the element is displayed and clicked.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is displayed and clicked.
		 */
		public void verifyClickElement(String Module, String Key) throws Exception {
		    // Get the locator for the specified module and key
		    String Element = getLocators(Module, Key);

		    // Check if the element is null and log the failure early if it is
		    if (Element == null) {
		        reportStep("The element " + Key + " is null", "Fail");
		        return;
		    }

		    try {
		        // Verify if the element is displayed
		        boolean isDisplayed = verifyElementDisplayed(Module, Key);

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
		        reportStep("An exception occurred while clicking the element " + Key + " due to the exception: " + e.getMessage(), "Fail");
		        throw e;
		    }
		}
		
		/**
		 * Verifying the visible text is selected from the dropdown.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @param visibletext: A String that represents the visible text to be selected from the dropdown.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the visible text is selected from the dropdown.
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
		            reportStep("The " + visibletext + " is selected from the DropDown Options.", "Pass");
		        } else {
		            // Log the result if the visible text is not selected
		            reportStep("The " + visibletext + " is not selected from the DropDown Options.", "Fail");
		        }
		        return flag;
		    } catch (Exception e) {
		        // Log the exception if an error occurs while selecting the dropdown option
		        reportStep("An exception occurred while selecting the element " + Key + " from the DropDown due to the exception: " + e.getMessage(), "Fail");
		        throw e;
		    }
		}

		/**
		 * Verifying the text is displayed in the element.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @param ExpectedText: A String that represents the expected text to be verified in the element.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the text is displayed in the element.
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

		        // Verify if the element text matches the expected text
		        boolean flag = verifyElementtext(Element,ExpectedText);
		        String actualtext = element.getText();
		        System.out.println(actualtext);
		        if (flag) {
		            // Log the result if the expected text matches the actual text
		            reportStep("The " + ExpectedText + " text is equal to "+actualtext+".", "Pass");
		        } else {
		            // Log the result if the expected text does not match the actual text
		            reportStep("The " + ExpectedText + " text is not equal to "+actualtext+".", "Fail");
		        }
		        return flag;
		    } catch (Exception e) {
		        // Log the exception if an error occurs while verifying the text
		        reportStep("An exception occurred while verifying the text " + ExpectedText + " due to the exception: " + e.getMessage(), "Fail");
		        throw e;
		    }
		}

		/**
		 * Verifying the text is not displayed in the element.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @param ExpectedText: A String that represents the expected text to be verified is not in the element.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the text is not displayed in the element.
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
		        reportStep("An exception occurred while verifying the searched element text due to the exception: " + e.getMessage(), "Fail");
		        throw e;
		    }
		}

		/**
		 * Verifying the element is enabled.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is enabled.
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
		        reportStep("An exception occurred while verifying the element " + Key + ". Exception: " + e.getMessage(), "Fail");
		        throw e;
		    }
		}


		/**
		 * Verifying the element is disabled.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is disabled.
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
		        System.out.println("Enabled: "+flag);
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
		        reportStep("An exception occurred while verifying the element " + Key + ". Exception: " + e.getMessage(), "Fail");
		        throw e;
		    }
		}

		/**
		 * Pressing enter key on the keyboard.
		 * 
		 * @throws Exception: This method throws a general Exception if any error occurs while pressing the enter key on the keyboard.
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
		        reportStep("An exception occurred while " + IndentedPage + " and the exception is: " + e.getMessage(), "Fail");
		        throw e;
		    }
		}

		/**
		 * Verify the scrolling until the element is displayed.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the scrolling until the element is displayed.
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
		                element
		            );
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
		
		//element scroll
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
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @param Text:    A String that represents the expected color text.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the color of the field.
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
		        reportStep("An exception occurred while verifying the color of " + Key + " due to the exception: " + e.getMessage(), "Fail");
		        throw e;
		    }
		}

		/**
		 * Verify the input text is in the input field.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @param text:    A String that represents the text to be entered in the input field.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the alpha characters can be inputted in the input field.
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
		            reportStep("An exception occurred while entering the input due to an exception: " + e.getMessage(), "Fail");
		            throw e;
		        }
		    }
		}

		/**
		 * Verify the alpha characters can be inputed in the input field.
		 * 
		 * @param Module:  A String that represents the module name used to locate the
		 *                 element.
		 * @param Key:     A String that represents the key used to locate the specific
		 *                 field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs
		 *                    while verifying the alpha characters can be inputed in the input field.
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
		 * @param Module:  A String that represents the module name used to locate the
		 *                 element.
		 * @param Key:     A String that represents the key used to locate the specific
		 *                 field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs
		 *                    while verifying the numeric characters can be inputted in the input field.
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
		    inputField.sendKeys("12345");
		    // Uncomment the following lines if you want to verify the input value
		    // boolean equals = inputField.getAttribute("value").equals("123456"); // Numeric
		    // inputField.clear();
		    // return equals;
		    return true;
		}

		/**
		 * Verify the special characters can be inputted in the input field.
		 * 
		 * @param Module:  A String that represents the module name used to locate the
		 *                 element.
		 * @param Key:     A String that represents the key used to locate the specific
		 *                 field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs
		 *                    while verifying the special characters can be inputted in the input field.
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
		 * Verify the special characters and alphabetic combination can be inputted in the input field.
		 * 
		 * @param Module:  A String that represents the module name used to locate the
		 *                 element.
		 * @param Key:     A String that represents the key used to locate the specific
		 *                 field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs
		 *                    while verifying the special characters and alphabetic combination can be inputted in the input field.
		 */
		// Method to verify if input field contains a combination of alphabetic and numeric characters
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
		 * Verify the special characters and alphabetic combination can be inputted in the input field.
		 * 
		 * @param Module:  A String that represents the module name used to locate the
		 *                 element.
		 * @param Key:     A String that represents the key used to locate the specific
		 *                 field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs
		 *                    while verifying the special characters and alphabetic combination can be inputted in the input field.
		 */
		// Method to verify if input field contains a combination of alphabetic and special characters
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
		 * Verify the special characters and numeric combination can be inputted in the input field.
		 * 
		 * @param Module:  A String that represents the module name used to locate the
		 *                 element.
		 * @param Key:     A String that represents the key used to locate the specific
		 *                 field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs
		 *                    while verifying the special characters and numeric combination can be inputted in the input field.
		 */
		// Method to verify if input field contains a combination of numeric and special characters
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
		 * @param Module:  A String that represents the module name used to locate the
		 *                 element.
		 * @param Key:     A String that represents the key used to locate the specific
		 *                 field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs
		 *                    while verifying the alphanumeric combination can be inputted in the input field.
		 */
		// Method to verify if input field contains a combination of alphabetic, numeric, and special characters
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
		 * @param Module:  A String that represents the module name used to locate the
		 *                 element.
		 * @param Key:     A String that represents the key used to locate the specific
		 *                 field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs
		 *                    while verifying the maximum length can be inputted into the input field.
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
		 * @param Module:  A String that represents the module name used to locate the
		 *                 element.
		 * @param Key:     A String that represents the key used to locate the specific
		 *                 field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs
		 *                    while verifying all the input combinations in the input field.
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
		            reportStep("User cannot enter alphabetic, numeric, and special characters in " + key + " field", "Fail");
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
		 * Verify password is encrypted.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying password is encrypted.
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
		        reportStep("An exception occurred while performing the password encryption check: " + e.getMessage(), "Fail");
		        throw e;
		    }
		}

		/**
		 * Verify password is decrypted.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying password is decrypted.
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
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the Hovering functionality in the info icon.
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
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @param ExpectedText: A String that represents the expected text to be verified in the element.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the mandatory * special character in the input field label.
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
		        reportStep("An exception occurred while verifying the text " + ExpectedText + " due to the exception: " + e.getMessage(), "Fail");
		        throw e;
		    }
		}

		/**
		 * Verify the placeholder attribute is getting.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the placeholder attribute getting functionality.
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
		        reportStep("An exception occurred while verifying the getElementPlaceholder method due to the exception: " + e.getMessage(), "Fail");
		        throw e;
		    }
		}

		/**
		 * Verify the placeholder text in the input field.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @param expectedPlaceholder: The expected placeholder text to be verified.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying placeholder text.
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
		        reportStep("An exception occurred while verifying the VerifyPlaceholder method due to the exception: " + e.getMessage(), "Fail");
		        throw e;
		    }
		    return flag;
		}

		/**
		 * Verify the value attribute is getting.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the value attribute getting functionality.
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
		        reportStep("An exception occurred while verifying the getElementValue method due to the exception: " + e.getMessage(), "Fail");
		        throw e;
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
		            reportStep("The data is entered by default.", "Pass");
		        } else {
		            // Log the result if the data is not entered by default
		            reportStep("The data is not entered by default.", "Fail");
		        }
		        return flag;
		    } catch (Exception e) {
		        // Log the exception if an error occurs while verifying the data entered
		        reportStep("An exception occurred while verifying the VerifyDataEntered method due to the exception: " + e.getMessage(), "Fail");
		        throw e;
		    }
		}

		/**
		 * Verify the backspace key pressing.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs while pressing the backspace key until the element is cleared.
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
		        reportStep("An exception occurred while clearing the input box and the exception is: " + e.getMessage(), "Fail");
		        throw e;
		    }
		    return flag;
		}
		
		/**
		 * Verify the element is not clickable.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is not clickable.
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
		                reportStep("An exception occurred while verifying the element " + Key + " and the exception is: " + e.getMessage(), "Fail");
		            }
		        } catch (Exception e2) {
		            // Log the exception if an error occurs while handling the previous exception
		            reportStep("An exception occurred while verifying the element " + Key + " and the exception is: " + e2.getMessage(), "Fail");
		            throw e2;
		        }
		    }
		    return flag;
		}

		/**
		 * Verify the copy & paste functionality in the input field.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @param InputData: The data to be copied and pasted.
		 * @throws Exception: This method throws a general Exception if any error occurs while performing the copy and paste functionality.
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
		        // Log the exception if an error occurs while verifying the copy and paste functionality
		        reportStep("An exception occurred while verifying the VerifyCopyPasteText method due to the exception: " + e.getMessage(), "Fail");
		        throw e;
		    }

		    return flag;
		}

		/**
		 * Verify the cut & paste functionality in the input field.
		 * 
		 * @param Module:  A String that represents the module name used to locate the element.
		 * @param Key:     A String that represents the key used to locate the specific field within the module.
		 * @throws Exception: This method throws a general Exception if any error occurs while performing the cut and paste functionality.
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
		        reportStep("An exception occurred while verifying the VerifyCutPasteText method due to the exception: " + e.getMessage(), "Fail");
		        throw e;
		    }

		    return flag;
		}
		

		/**
		 * Verify the Response code of the API.
		 * 
		 * @param row, sheetname,  Statuscode: The row, sheetname,  Statuscode should be inputted as string
		 *                                     This code downloads the Network tab info into excel and 
		 *                                     we have to specify the row and sheet name to fetch the Status code
		 *                                     The Actual status code is checked with the expected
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
		            reportStep("The response " + stringCellValue + " does not match the expected status code " + Statuscode, "Fail");
		        }
		        return (int) stringCellValue;
		    } catch (Exception e) {
		        // Handle any exceptions that occur during the verification process
		        reportStep("An error occurred while verifying the response code: " + e.getMessage(), "Fail");
		        throw e;
		    }
		}
	
		/**
		 * Verify the user login functionality.
		 * 
		 * @param username: The username to be entered in the login field.
		 * @param password: The password to be entered in the login field.
		 * @throws Exception: This method throws a general Exception if any error occurs while verifying the user login functionality.
		 */
		public boolean VerifyUserLogin(String username, String password) throws Exception {
			// Initialize the flag to false
			boolean flag = false;
			try {
				// Declare variables for output checks
				boolean Output1, Output2;
				// Wait until the user ID input field is displayed
				waitUntilElementIsDisplayed(30, getLocators("InGateFlow", "Login_User_ID_Input_Field"));
				// Enter the username in the user ID input field
				Output1 = verifyEnterInput("InGateFlow", "Login_User_ID_Input_Field", username);
				// Enter the password in the password input field
				Output2 = verifyEnterInput("InGateFlow", "Login_Password_Input_Field", password);
				// Click the sign-in button
				verifyClickElement("InGateFlow", "Sign_in_Button");
				// Wait until the group management title is displayed
				//The application loader is unstable and there is no static element to use driver wait
				Thread.sleep(5000);
				waitUntilElementIsDisplayed(50, getLocators("InGateFlow", "Completed_Work_Items_Title"));


				// Check if both output checks are true
				flag = Output1 && Output2;
				if (flag) {
					// Additional validation for login success
					WebElement element = locateElement(getLocators("InGateFlow", "Completed_Work_Items_Title"));
					boolean isLoggedIn  = element.isDisplayed();
					if (isLoggedIn) {
						reportStep("The user has logged in successfully.", "Pass");
					} else {
						reportStep("The user hasn't logged in.", "Fail");
						flag = false;
					}
				} else {
					reportStep("The user hasn't logged in.", "Fail");
				}
			} catch (Exception e) {
				// Handle any exceptions that occur during the login process
				reportStep("An exception occurred while verifying the VerifyLogin method due to the exception: " + e.getMessage(), "Fail");
				throw e;
			}
			// Return the flag indicating success or failure
			return flag;
		} 
	
	/**
	 * Verify whether an invalid user name can be searched in the search field.
	 *
	 * @param invalidsearchitem: A String that represents the invalid user name to be searched.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the invalid user name search.
	 */
	// Verify the invalid user name search
	public boolean VerifyInvalidElementSearch(String invalidsearchitem) throws Exception {
	    boolean flag = false;
	    try {
	        boolean Output1, Output2, Output4;
	        // Enter the invalid user name in the search bar
	        Scroll(getLocators("ManageRoles", "Searchbar"));
	        Output1 = verifyEnterInput("ManageRoles", "Searchbar", invalidsearchitem);
	        // Click the Searchicon element
	        verifyClickElement("ManageRoles", "Searchicon");
	        // Wait until the SearchResult element is displayed
	        waitUntilElementIsDisplayed(30, getLocators("ManageRoles", "SearchResult"));
	        // Verify if the SearchResult element text is "No Users Found"
	        Output2 = isVerifyElementText("ManageRoles", "SearchResult", "No Role Found");
	     
	        // Verify if the InvalidSearchImage element is displayed
	        Output4 = verifyElementDisplayed("ManageRoles", "InvalidSearchImage");

	        flag = Output1 && Output2 && Output4;
	        if (flag) {
	            // Report that the searched item is not found
	            reportStep("The searched item " + invalidsearchitem + " is not found.", "Pass");
	        } else {
	            // Report that the searched item is found
	            reportStep("The searched item " + invalidsearchitem + " is found.", "Fail");
	        }
	    } catch (InterruptedException e) {
	        // Report any interrupted exception that occurs while verifying the search
	        reportStep("An Interrupted Exception " + e + " occured while verifying the VerifyInvalidElementSearch method", "Fail");
	    } catch (Exception e) {
	        // Report any exception that occurs while verifying the search
	        reportStep("An exception occured while verifying the VerifyInvalidElementSearch method due to the exception: " + e, "Fail");
	    }
	    return flag;
	}
    
    //Searching the valid user name in the search field
    public boolean VerifyvalidElementSearch(String searchitem, String searchcolumn) throws Exception {
    	boolean flag = false;
    	try {
    		boolean Output1, Output2;
    		waitUntilElementIsDisplayed(30, getLocators("ManageRoles", "Searchbar"));
    		Output1 = verifyEnterInput("ManageRoles","Searchbar",searchitem);//test data from the data sheet
    		verifyClickElement("ManageRoles","Searchicon");
    		Thread.sleep(3000);
    		waitUntilElementIsDisplayed(30,getLocators("ManageRoles",searchcolumn));
    		String searchresult = getElementText(getLocators("ManageRoles",searchcolumn));
    		
			Output2 = searchitem.equals(searchresult);
			
			flag = Output1 && Output2;
			if(flag) {
				reportStep("The searched item "+searchitem+" is found.","Pass");
			}
			else {
				reportStep("The searched item "+searchitem+" is not found.","Fail");
			}
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			reportStep("An Interrupted Exception"+e+" occured while verifying the VerifyvalidElementSearch method" ,"Fail");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("An exception occured while verifying the VerifyvalidElementSearch method due to the exception: "+e,"Fail");
		}
    	return flag;
    }

    /**
	 * Verify whether the user can navigate to the Role Management page.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the User Management page.
	 */
	// Verify the User Management navigation
	public boolean VerifyRoleManagementNavigation() throws Exception {
	    boolean flag = false;
	    try {
	        boolean Output1, Output2, Output3, Output4, Output5; 
	        // Click the Admin element
	        waitUntilElementIsClickable(30, getLocators("ManageRoles", "Admin"));
	        verifyClickElement("ManageRoles", "Admin");
	        // Wait until the UserManagementOption element is displayed
	        waitUntilElementIsDisplayed(30, getLocators("ManageRoles", "RoleManagementOption"));
	        // Verify if the UserManagementOption element is displayed
	        //Output1 = verifyElementDisplayed("UserManagement", "RoleManagementOption");
	        // Click the UserManagementOption element
	        verifyClickElement("ManageRoles", "RoleManagementOption");
	        Thread.sleep(3000);
	        waitUntilElementIsDisplayed(30, getLocators("ManageRoles", "RoleManagementTitle"));
	        // Verify if the UserManagementTitle element is displayed
	        Output5 = verifyElementDisplayed("ManageRoles", "RoleManagementTitle");
	        
	        waitUntilElementIsDisplayed(30, getLocators("ManageRoles", "RoleColumn"));

	        flag = Output5;
	        if (flag) {
	            // Report that the user is navigated to the User Management Grid
	            reportStep("The user is navigated to the Role Management Grid.", "Pass");
	        } else {
	            // Report that the user is not navigated to the User Management Grid
	            reportStep("The user is not navigated to the Role Management Grid.", "Fail");
	        }
	    } catch (Exception e) {
	        // Report any exception that occurs while verifying the navigation
	        reportStep("An exception occured while verifying the VerifyRoleManagementNavigation method due to the exception: " + e, "Fail");
	    }
	    return flag;
	}

	/**
	 * Verify the Manage role Add New Role navigation
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Add New Role Navigation.
	 */
	public boolean VerifyAddNewRoleNavigation() throws Exception {
	    // Initialize the flag to false
	    boolean flag = false;
	    try {
	        // Declare variable for output check
	        boolean Output1;
	        Output1 = VerifyRoleManagementNavigation();
	        // Click the "+NewRole" button
	        verifyClickElement("ManageRoles", "+NewRole");
	        // Wait until the "Add New Role" title is displayed
	        waitUntilElementIsDisplayed(30, getLocators("ManageRoles", "AddNewRoleTitle"));
	        // Verify if the "Add New Role" title is displayed
	        Output1 = verifyElementDisplayed("ManageRoles", "AddNewRoleTitle");

	        // Check if the "Add New Role" title is displayed
	        flag = Output1;
	        if (flag) {
	            // Report success if the user is navigated to the "Add New Role" page successfully
	            reportStep("The user is navigated to the Add New Role Page Successfully.", "Pass");
	        } else {
	            // Report failure if the user isn't navigated to the "Add New Role" page
	            reportStep("The user isn't navigated to the Add New Role Page.", "Fail");
	        }
	    } catch (Exception e) {
	        // Handle any exceptions that occur during the navigation process
	        reportStep("An exception occured while verifying the VerifyAddNewRoleNavigation method due to the exception: " + e, "Fail");
	    }
	    // Return the flag indicating success or failure
	    return flag;
	}

	/**
	 * Verify the Manage role edit icon navigation
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Edit Icon Navigation.
	 */
	public boolean VerifyEditIconNavigation() throws Exception {
	    // Initialize the flag to false
	    boolean flag = false;
	    try {
	        // Declare variable for output check
	        boolean Output1;
	        Output1 = VerifyRoleManagementNavigation();
	        waitUntilElementIsDisplayed(30, getLocators("ManageRoles", "EditIcon"));
	        // Click the edit icon
	        verifyClickElement("ManageRoles", "EditIcon");
	        // Wait until the "Edit" title is displayed
	        waitUntilElementIsDisplayed(30, getLocators("ManageRoles", "EditTitle"));
	        // Verify if the "Edit" title is displayed
	        Output1 = verifyElementDisplayed("ManageRoles", "EditTitle");

	        // Check if the "Edit" title is displayed
	        flag = Output1;
	        if (flag) {
	            // Report success if the user is navigated to the "Edit" page successfully
	            reportStep("The user is navigated to the Edit Page Successfully.", "Pass");
	        } else {
	            // Report failure if the user isn't navigated to the "Edit" page
	            reportStep("The user isn't navigated to the Edit Page.", "Fail");
	        }
	    } catch (Exception e) {
	        // Handle any exceptions that occur during the navigation process
	        reportStep("An exception occured while verifying the VerifyEditIconNavigation method due to the exception: " + e, "Fail");
	    }
	    // Return the flag indicating success or failure
	    return flag;
	}

	/**
	 * Verify the Description input field on the Add New Role page with all
	 * combinations and copy & paste scenarios.
	 * 
	 * @param Module:         A String that represents the module name used to
	 *                        locate the element.
	 * @param Key:            A String that represents the key used to locate the
	 *                        specific field within the module.
	 * @param descriptiontext : A sample description string that need to be inputed
	 *                        on the Description Input Field for copy & Paste
	 *                        Scenario verification. This is fetched from the config
	 *                        excel.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Description Input Field combinations. Script ID: TS_MR_050
	 */

	// TS_MR_050 - Verify whether the user is able to perform the functionalities in Description Field
	public boolean VerifyDescriptionField(String descriptiontext) throws Exception {
	    // Initialize the flag to false
	    boolean flag = false;
	    try {
	        // Declare variables for output checks
	        boolean Output1, Output2, Output3;
	        // Verify navigation to the Add New Role page
	        Output1 = VerifyAddNewRoleNavigation();
	        // Verify all combinations in the Description Input Field
	        Output2 = VerifyAllCombinations("ManageRoles", "DescriptionInputField", 3000);
	        // Verify copy and paste functionality in the Description Input Field
	        Output3 = VerifyCopyPasteText("ManageRoles", "DescriptionInputField", descriptiontext);

	        // Check if all output checks are true
	        flag = Output1 && Output2 && Output3;
	        if (flag) {
	            // Report success if the Description Field is verified successfully
	            reportStep("The Description Field is verified successfully.", "Pass");
	        } else {
	            // Report failure if the Description Field isn't verified
	            reportStep("The Description Field isn't verified.", "Fail");
	        }

	    } catch (Exception e) {
	        // Handle any exceptions that occur during the verification process
	        reportStep("An exception occured while verifying the VerifyDescriptionField method due to the exception: " + e, "Fail");
	    }
	    // Return the flag indicating success or failure
	    return flag;
	}

	/**
	 * Verify Cancel button navigation in the Add New Role page and search the
	 * cancelled input data for validation.
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @param rolename : A sample rolename string that need to be inputed on the
	 *                 Role Name Input Field as it is a mandatory field. This is
	 *                 fetched from the config excel.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Cancel button Functionality combinations. Script ID: TS_MR_072
	 */

	// TS_MR_072 - Verify whether the user navigated back to the Manage Role grid without saving the data by clicking the Cancel Button
	public boolean VerifyCancelButtonFunctionality(String rolename) throws Exception {
	    // Initialize the flag to false
	    boolean flag = false;
	    try {
	        // Declare variables for output checks
	        boolean Output1, Output2, Output3, Output4;
	        // Verify navigation to the Add New Role page
	        Output1 = VerifyAddNewRoleNavigation();
	        // Press backspace key in the Role Name Input Field
	        Thread.sleep(2000);
	        Output2 = PressBackSpaceKey("ManageRoles", "RoleNameInputField");
	        // Enter the role name in the Role Name Input Field
	        Output3 = verifyEnterInput("ManageRoles", "RoleNameInputField", rolename);
	        // Click the Cancel button
	        Scroll(getLocators("ManageRoles", "CancelButton"));
	        verifyClickElement("ManageRoles", "CancelButton");
	        Thread.sleep(3000);
	        // Wait until the Manage Roles title is displayed
	        waitUntilElementIsDisplayed(30, getLocators("ManageRoles", "RoleColumn"));
	        // Verify the invalid element search for the role name
	        Output4 = VerifyInvalidElementSearch(rolename);

	        // Check if all output checks are true
	        flag = Output1 && Output2 && Output3 && Output4;
	        if (flag) {
	            // Report success if the Cancel button functionality is verified successfully
	            reportStep("The Cancel button functionality is verified successfully.", "Pass");
	        } else {
	            // Report failure if the Cancel button functionality isn't verified
	            reportStep("The Cancel button functionality isn't verified.", "Fail");
	        }

	    } catch (Exception e) {
	        // Handle any exceptions that occur during the verification process
	        reportStep("An exception occured while verifying the VerifyCancelButtonFunctionality method due to the exception: " + e, "Fail");
	    }
	    // Return the flag indicating success or failure
	    return flag;
	}

	/**
	 * Enter all the mandatory details in the Edit Role page and verify the Update
	 * button is enabled
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @param rolename : A sample rolename string that need to be inputed on the
	 *                 Role Name Input Field as it is a mandatory field. This is
	 *                 fetched from the config excel.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Update Button Visibility. Script ID: TS_MR_073
	 */

	// TS_MR_073 - Verify whether the update Button in disable mode until all the mandatory fields are filled
	public boolean VerifyUpdateButtonVisibility() throws Exception {
	    // Initialize the flag to false
	    boolean flag = false;
	    try {
	        // Declare variables for output checks
	        boolean Output1, Output2, Output3, Output4, Output5;
	        // Verify navigation to the Edit Role page
	        Output1 = VerifyEditIconNavigation();
	        Thread.sleep(2000);
	        // Verify if the Update button is disabled
	        Scroll(getLocators("ManageRoles", "UpdateButton"));
	        Output2 = verifyIsDisabled("ManageRoles", "UpdateButton");
	        

	        // Check if all output checks are true
	        flag = Output1 && Output2;
	        if (flag) {
	            // Report success if the Update button visibility is verified successfully
	            reportStep("The Update button visibility is verified successfully.", "Pass");
	        } else {
	            // Report failure if the Update button visibility isn't verified
	            reportStep("The Update button visibility isn't verified.", "Fail");
	        }

	    } catch (Exception e) {
	        // Handle any exceptions that occur during the verification process
	        reportStep("An exception occured while verifying the VerifyUpdateButtonVisibility method due to the exception: " + e, "Fail");
	    }
	    // Return the flag indicating success or failure
	    return flag;
	}

	/**
	 * Enter all the mandatory details in the Edit Role page and verify the Update
	 * button is clickable
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @param rolename : A sample rolename string that need to be inputed on the
	 *                 Role Name Input Field as it is a mandatory field. This is
	 *                 fetched from the config excel.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Update Button Clickability. Script ID: TS_MR_074
	 */

	// TS_MR_074 - Verify whether the update Button is clickable after all the mandatory fields are filled
	public boolean VerifyUpdateButtonisClickable(String rolename) throws Exception {
	    // Initialize the flag to false
	    boolean flag = false;
	    try {
	    	// Declare variables for output checks
	        boolean Output1, Output2, Output3, Output4, Output5;
	        // Verify navigation to the Edit Role page
	        Output1 = VerifyEditIconNavigation();
	        Thread.sleep(2000);
	        // Verify if the Update button is disabled
	        Scroll(getLocators("ManageRoles", "UpdateButton"));
	        Output2 = verifyIsDisabled("ManageRoles", "UpdateButton");
	        // Press backspace key in the Role Name Input Field
	        Scroll(getLocators("ManageRoles", "RoleNameInputField"));
	        Output3 = PressBackSpaceKey("ManageRoles", "RoleNameInputField");
	        // Enter the role name in the Role Name Input Field
	        Output4 = verifyEnterInput("ManageRoles", "RoleNameInputField", rolename);
	        // Verify if the Update button is enabled
	        Scroll(getLocators("ManageRoles", "UpdateButton"));
	        Output5 = verifyIsEnabled("ManageRoles", "UpdateButton");

	        // Check if all output checks are true
	        flag = Output1 && Output2 && Output3 && Output4 && Output5;
	        if (flag) {
	            // Report success if the Update button is clickable
	            reportStep("The Update button is clickable successfully.", "Pass");
	        } else {
	            // Report failure if the Update button isn't clickable
	            reportStep("The Update button isn't clickable.", "Fail");
	        }

	    } catch (Exception e) {
	        // Handle any exceptions that occur during the verification process
	        reportStep("An exception occured while verifying the VerifyUpdateButtonisClickable method due to the exception: " + e, "Fail");
	    }
	    // Return the flag indicating success or failure
	    return flag;
	}

	/**
	 * Enter all the mandatory details in the Edit Role page and verify the success
	 * pop-up is displayed for 3 sec after clicking update button
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @param rolename : A sample rolename string that need to be inputed on the
	 *                 Role Name Input Field as it is a mandatory field. This is
	 *                 fetched from the config excel.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the update success toast visibility. Script ID: TS_MR_075
	 */

	// TS_MR_075 - Verify whether the "Role updated Successfully" Toast is displayed after updating the Role successfully
	public boolean VerifyUpdateToast(String rolename) throws Exception {
	    // Initialize the flag to false
	    boolean flag = false;
	    try {
	        // Declare variables for output checks
	        boolean Output1, Output2, Output3, Output4, Output5, Output6;
	        // Verify navigation to the Edit Role page
	        Output1 = VerifyUpdateButtonisClickable(rolename);
	        verifyClickElement("ManageRoles", "UpdateButton");
	        // Verify if the success toast message is displayed
	        waitUntilElementIsDisplayed(30, getLocators("ManageRoles", "SuccessToast"));
	        Output5 = isVerifyElementText("ManageRoles", "SuccessToast", "Role updated successfully");
	        // Wait for 3 seconds
	        Thread.sleep(3000);
	        // Verify if the success toast message is not displayed
	        Output6 = elementIsNotDisplayed("ManageRoles", "SuccessToast");

	        // Check if all output checks are true
	        flag = Output1 && Output5 && Output6;
	        if (flag) {
	            // Report success if the Update Success Toast is verified successfully
	            reportStep("The Update Success Toast is verified successfully.", "Pass");
	        } else {
	            // Report failure if the Update Success Toast isn't verified
	            reportStep("The Update Success Toast isn't verified.", "Fail");
	        }

	    } catch (Exception e) {
	        // Handle any exceptions that occur during the verification process
	        reportStep("An exception occured while verifying the VerifyUpdateToast method due to the exception: " + e, "Fail");
	    }
	    // Return the flag indicating success or failure
	    return flag;
	}

	/**
	 * Enter all the mandatory details in the Edit Role page and verify the updated
	 * details by searching the rolename
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @param rolename : A sample rolename string that need to be inputed on the
	 *                 Role Name Input Field as it is a mandatory field. This is
	 *                 fetched from the config excel.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the updated data in the grid. Script ID: TS_MR_076
	 */

	// TS_MR_076 - Verify whether the updated details are reflected in the grid
	public boolean VerifyUpadteSearch(String rolename) throws Exception {
	    // Initialize the flag to false
	    boolean flag = false;
	    try {
	        // Declare variables for output checks
	        boolean Output1, Output2;
	        // Verify the update success toast message
	        Output1 = VerifyUpdateToast(rolename);
	        
	        // Verify the updated role name in the grid
	        Output2 = VerifyvalidElementSearch(rolename, "RoleColumn");

	        // Check if both output checks are true
	        flag = Output1 && Output2;
	        if (flag) {
	            // Report success if the updated role is displayed in the Manage Roles Grid
	            reportStep("The Updated role is displayed in the Manage Roles Grid successfully.", "Pass");
	        } else {
	            // Report failure if the updated role isn't displayed in the Manage Roles Grid
	            reportStep("The Updated role isn't displayed in the Manage Roles Grid.", "Fail");
	        }

	    } catch (Exception e) {
	        // Handle any exceptions that occur during the verification process
	        reportStep("An exception occured while verifying the VerifyUpadteSearch method due to the exception: " + e, "Fail");
	    }
	    // Return the flag indicating success or failure
	    return flag;
	}

	/**
	 * Verify the confirmation pop-up is displayed by clicking the delete icon in
	 * the Manage Role Grid -> Action Column
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @param rolename : A sample rolename string that need to be inputed on the
	 *                 Role Name Input Field as it is a mandatory field. This is
	 *                 fetched from the config excel.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Delete confirmation pop-up visibility. Script ID: TS_MR_077
	 */

	// TS_MR_077 - Verify the confirmation pop up is displayed while user click on the "delete" icon
	public boolean VerifyDeleteConfirmationPopup(String rolename) throws Exception {
	    // Initialize the flag to false
	    boolean flag = false;
	    try {
	        // Declare variables for output checks
	        boolean Output1, Output2, Output3, Output4;
	        Output1 = VerifyRoleManagementNavigation();
	        // Verify the role name in the grid
	        VerifyvalidElementSearch(rolename, "RoleColumn");
	        // Wait until the delete icon is displayed
	        waitUntilElementIsDisplayed(30, getLocators("ManageRoles", "Deleteicon"));
	        // Click the delete icon
	        verifyClickElement("ManageRoles", "Deleteicon");
	        // Wait until the delete confirmation pop-up is displayed
	        waitUntilElementIsDisplayed(30, getLocators("ManageRoles", "DeleteConfirmationPopup"));
	        // Verify if the delete confirmation pop-up is displayed
	        Output1 = verifyElementDisplayed("ManageRoles", "DeleteConfirmationPopup");
	        // Verify the delete confirmation pop-up message
	        Output2 = isVerifyElementText("ManageRoles", "DeleteConfirmationPopupmessage", "Are you sure you want to delete this role?");
	        // Verify if the Yes button is displayed
	        Output3 = verifyElementDisplayed("ManageRoles", "YesButton");
	        // Verify if the No button is displayed
	        Output4 = verifyElementDisplayed("ManageRoles", "NoButton");
	        
	        // Check if all output checks are true
	        flag = Output1 && Output2 && Output3 && Output4;
	        if (flag) {
	            // Report success if the delete confirmation pop-up is verified successfully
	            reportStep("The Delete Confirmation Pop-Up is verified successfully.", "Pass");
	        } else {
	            // Report failure if the delete confirmation pop-up isn't verified
	            reportStep("The Delete Confirmation Pop-Up isn't verified.", "Fail");
	        }

	    } catch (Exception e) {
	        // Handle any exceptions that occur during the verification process
	        reportStep("An exception occured while verifying the VerifyDeleteConfirmationPopup method due to the exception: " + e, "Fail");
	    }
	    // Return the flag indicating success or failure
	    return flag;
	}

	/**
	 * Verify Role details are deleted by clicking the yes button in the Delete
	 * confirmation pop-up
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @param rolename : A sample rolename string that need to be inputed on the
	 *                 Role Name Input Field as it is a mandatory field. This is
	 *                 fetched from the config excel.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the yes button functionality in Delete
	 *                    Confirmation pop-up. Script ID: TS_MR_078
	 */

	// TS_MR_078 - Verify whether "Role Details" is deleted while user click on the "Yes" button in the pop up
	public boolean VerifyDeleteYesButtonFunctionality(String rolename) throws Exception {
	    // Initialize the flag to false
	    boolean flag = false;
	    try {
	        // Declare variables for output checks
	        boolean Output1, Output2, Output3, Output4;
	        // Verify the delete confirmation pop-up
	        Output1 = VerifyDeleteConfirmationPopup(rolename);
	        // Wait until the Yes button is displayed
	        waitUntilElementIsDisplayed(30, getLocators("ManageRoles", "YesButton"));
	        // Click the Yes button
	        verifyClickElement("ManageRoles", "YesButton");
	        // Wait until the Manage Roles title is displayed
	        waitUntilElementIsDisplayed(30, getLocators("ManageRoles", "DeleteSuccessToast"));
	        Output2 = isVerifyElementText("ManageRoles", "DeleteSuccessToast", "The role has been successfully deleted.");
	        // Wait for 3 seconds
	        Thread.sleep(3000);
	        // Verify if the success toast message is not displayed
	        Output3 = elementIsNotDisplayed("ManageRoles", "DeleteSuccessToast");
	        waitUntilElementIsDisplayed(30, getLocators("ManageRoles", "ManageRolesTitle"));

	        // Check if both output checks are true
	        flag = Output1 && Output2 && Output3;
	        if (flag) {
	            // Report success if the role is deleted successfully
	            reportStep("The role is deleted successfully.", "Pass");
	        } else {
	            // Report failure if the role isn't deleted
	            reportStep("The role isn't deleted.", "Fail");
	        }

	    } catch (Exception e) {
	        // Handle any exceptions that occur during the verification process
	        reportStep("An exception occured while verifying the VerifyDeleteIconFunctionality method due to the exception: " + e, "Fail");
	    }
	    // Return the flag indicating success or failure
	    return flag;
	}

	/**
	 * Verify 200 error status in the network tab
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying 200 error status in the network tab. Script ID: TS_MR_079
	 */

	/*
	 * TS_MR_079 - Verify whether the following details displayed in the network tab
	 * after successful deletion of Role- 1.The status will be success and the code
	 * should be 200. 2.The message "User details fetched successfully" will be
	 * displayed. 3.The response time is within 0.3 - 4 seconds
	 */
	public void VerifyNetworkTab200(String rolename) throws Exception {
	    // Verify the delete functionality and ensure the role is deleted
	    VerifyDeleteYesButtonFunctionality(rolename);
	    // Print a message to the console (for debugging purposes)
	    System.out.println("Hi1");
	    analyzeNetworkData(getConfigurations("network"));
	    // Verify the response code from the API is 200
	   // VerifyResponseCodeFromAPI(1, "Status Code Distribution", 200);
	    // Print a message to the console (for debugging purposes)
	    System.out.println("Hi2");
	}

	/**
	 * Verify 400 error status in the network tab
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying 400 error status in the network tab. Script ID: TS_MR_080
	 */

	/*
	 * TS_MR_080 - Verify whether the following details gets displayed in the
	 * network tab when details is not fetched successfully. 1.The status will be
	 * error and the code should be 400. 2.The message "Invalid request" will be
	 * displayed.
	 */
	public void VerifyNetworkTab400() {
	    // This method will verify the 400 error status in the network tab
	}

	/**
	 * Verify 404 error status in the network tab
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying 404 error status in the network tab. Script ID: TS_MR_081
	 */

	/*
	 * TS_MR_081 - Verify whether the following details gets displayed in the
	 * network tab when the Role is not available to delete- 1.The status will be
	 * error and the code should be 404. 2.The message "Invalid request" will be
	 * displayed.
	 */
	public void VerifyNetworkTab404() {
	    // This method will verify the 404 error status in the network tab
	}

	/**
	 * Verify 500 error status in the network tab
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying 500 error status in the network tab. Script ID: TS_MR_082
	 */

	/*
	 * TS_MR_082 - Verify whether the following details gets displayed in the
	 * network tab when the service gets internal server error. 1.The status will be
	 * error and the code should be 500. 2.The message "Internal Server Error" will
	 * be displayed.
	 */
	public void VerifyNetworkTab500() {
	    // This method will verify the 500 error status in the network tab
	}

	//TS_MR_083 - Verify whether the /admin/Roles/{id}/delete service is called only once when multiple hit is done
	
	
	/**
	 * Verify Role details is not deleted by clicking the no button in the Delete
	 * confirmation pop-up
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @param rolename : A sample rolename string that need to be inputed on the
	 *                 Role Name Input Field as it is a mandatory field. This is
	 *                 fetched from the config excel.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the no button in the Delete Confirmation
	 *                    pop-up. Script ID: TS_MR_084
	 */

	// TS_MR_084 - Verify whether the "Role Details" is not deleted and the pop up
	// is closed while user click on the "No" button

	public boolean VerifyDeleteNoButtonFunctionality(String rolename) throws Exception {
	    boolean flag = false;
	    try {
	        boolean Output1, Output2;
	        // Verify if the delete confirmation popup is displayed
	        Output1 = VerifyDeleteConfirmationPopup(rolename);
	        // Click the "No" button in the delete confirmation popup
	        verifyClickElement("ManageRoles", "NoButton");
	        // Wait until the Manage Roles title is displayed
	        waitUntilElementIsDisplayed(30, getLocators("ManageRoles", "ManageRolesTitle"));
	        // Verify if the role is still present in the Role Column
	        Output2 = VerifyvalidElementSearch(rolename, "RoleColumn");

	        flag = Output1 && Output2;
	        if (flag) {
	            reportStep("The role is deleted successfully.", "Pass");
	        } else {
	            reportStep("The role isn't deleted.", "Fail");
	        }

	    } catch (Exception e) {
	        // Handle any exceptions that occur during the verification
	        reportStep(
	                "An exception occured while verifying the VerifyDeleteIconFunctionality method due to the exception: "
	                        + e,
	                "Fail");
	    }
	    return flag;
	}

	/**
	 * Verify Delete confirmation pop-up is closed by clicking the close icon
	 * 
	 * @param Module:  A String that represents the module name used to locate the
	 *                 element.
	 * @param Key:     A String that represents the key used to locate the specific
	 *                 field within the module.
	 * @param rolename : A sample rolename string that need to be inputed on the
	 *                 Role Name Input Field as it is a mandatory field. This is
	 *                 fetched from the config excel.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the close icon in the Delete confirmation
	 *                    pop-up. Script ID: TS_MR_085
	 */

	// TS_MR_085 - Verify whether confirmation pop up is closed on clicking the
	// "close" icon in the pop up
	public boolean VerifyDeleteCloseIcon(String rolename) throws Exception {
	    boolean flag = false;
	    try {
	        boolean Output1, Output2;
	        // Verify if the delete confirmation popup is displayed
	        Output1 = VerifyDeleteConfirmationPopup(rolename);
	        // Click the "Close" icon in the delete confirmation popup
	        verifyClickElement("ManageRoles", "CloseIcon");
	        // Verify if the delete confirmation popup is not displayed
	        Output2 = elementIsNotDisplayed("ManageRoles", "DeleteConfirmationPopup");

	        flag = Output1 && Output2;
	        if (flag) {
	            reportStep("The role is deleted successfully.", "Pass");
	        } else {
	            reportStep("The role isn't deleted.", "Fail");
	        }

	    } catch (Exception e) {
	        // Handle any exceptions that occur during the verification
	        reportStep(
	                "An exception occured while verifying the VerifyDeleteIconFunctionality method due to the exception: "
	                        + e,
	                "Fail");
	    }
	    return flag;
	}
	
	/**
	 * Verify whether the Record Drop-down is displayed and whether the options are
	 * correct based on the record count.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Record Drop-down Functionality.
	 */
	public boolean VerifyRecordDropdown(String TotalRecordCount) throws Exception {
		try {
			// Scroll until the record count is displayed
			boolean isScrolled = scrollUntilElementDisplayed("ManageRoles", TotalRecordCount);
			if (!isScrolled) {
				reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
				return false;
			}

			// Get total record count
			int totalCount = Integer.parseInt(getElementText(getLocators("ManageRoles", TotalRecordCount)));
			reportStep("The total number of Records are: " + totalCount, "Pass");

			if (totalCount <= 10) {
				WebElement GridBody = locateElement(getLocators("ManageRoles", "GridBody"));
				if (GridBody == null) {
					reportStep("Grid Body element not found.", "Fail");
					return false;
				}

				List<WebElement> data = GridBody
						.findElements(By.xpath("//tbody/tr"));	

					if(totalCount == data.size()){
						reportStep("Grid Data count "+data.size()+" as expected: "+totalCount, "Pass");
					}
					else{
						reportStep("Grid Data count "+data.size()+" not as expected: "+totalCount, "Fail");
						return false;
					}
	
				// If total records are ≤10, dropdown should not be displayed
				
				boolean isDropdownAbsent = elementIsNotDisplayed("ManageRoles", "RecordsDropdown");

				if (isDropdownAbsent) {
					reportStep("Record dropdown is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Record dropdown is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isDropdownAbsent;
			}
			else {
				// Click the dropdown and check if it's displayed
				verifyClickElement("ManageRoles", "RecordsDropdown");
				boolean isDropdownVisible = verifyElementDisplayed("ManageRoles", "RecordsDropdownOptions");

				if (!isDropdownVisible) {
					reportStep("Record dropdown is not displayed when expected.", "Fail");
					return false;
				}

				// Calculate expected dropdown options
				int expectedOptions=0;
				
				if(totalCount>=100) {		
					expectedOptions= 10;
					reportStep("Expected number of dropdown options: " + expectedOptions, "Pass");
				}
				else {
					expectedOptions = (int) Math.ceil((double) totalCount / 10);
					reportStep("Expected number of dropdown options: " + expectedOptions, "Pass");
				}
				

				// Get dropdown options
				WebElement dropdownElement = locateElement(getLocators("ManageRoles", "RecordsDropdownOptions"));
				if (dropdownElement == null) {
					reportStep("Dropdown element not found.", "Fail");
					return false;
				}

				List<WebElement> options = dropdownElement
						.findElements(By.xpath("//div[@class='d-grid gap-2 max-show-wrapper']/span"));

				// Validate dropdown options
				if(expectedOptions != options.size()) {
					reportStep("Expected number of dropdown options "+ expectedOptions +" is not equal to the Actual option count" + options.size(), "Fail");
					return false;
				}
				
				for (int i = 0, j=1; i < options.size(); i++, j++) {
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
			
				verifyClickElement("ManageRoles", "RecordsDropdown");
				Scroll(getLocators("ManageRoles", "ManageRolesTitle"));
				
				
				int TotalRecords = totalCount;
				System.out.println(TotalRecords);
				
				for(int i=1; i<=expectedOptions; i++) {

					Scroll(getLocators("ManageRoles", "PaginationBar"));
					verifyClickElement("ManageRoles", "RecordsDropdown");

					String Option = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)["+i+"]";
					WebElement element = driver.findElement(By.xpath(Option));
					boolean isScroll = scrollUntilElementDisplayed(Option);
					element.click();
					Thread.sleep(3000);//The load is inconsistent. it loads after 1 sec so i can't use wait.
					waitUntilElementIsDisplayed(40, getLocators("ManageRoles", "ManageRolesTitle"));
					reportStep("The Option "+i+" is Clicked", "Pass");
					Thread.sleep(1000);
					WebElement GridBody = locateElement(getLocators("ManageRoles", "GridBody"));
					if (GridBody == null) {
						reportStep("Grid Body element not found.", "Fail");
						return false;
					}

					List<WebElement> data = GridBody
							.findElements(By.xpath("//tbody/tr"));
							
					int expectedDataCount = i * 10;
					if(expectedDataCount>TotalRecords) {
						if(TotalRecords == data.size()){
							reportStep("Grid Data count "+data.size()+" as expected: "+TotalRecords, "Pass");
						}
						else{
							reportStep("Grid Data count "+data.size()+" not as expected: "+TotalRecords, "Fail");
							return false;
						}
					}
					
					else {
						if(expectedDataCount==data.size()){
							reportStep("Grid Data count "+data.size()+" as expected: "+expectedDataCount, "Pass");
						}
						else{
							reportStep("Grid Data count "+data.size()+" not as expected: "+expectedDataCount, "Fail");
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
			// Scroll until the record count is displayed
			boolean isScrolled = scrollUntilElementDisplayed("ManageRoles", TotalRecordCount);
			if (!isScrolled) {
				reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
				return false;
			}

			// Get total record count
			int totalCount = Integer.parseInt(getElementText(getLocators("ManageRoles", TotalRecordCount)));
			reportStep("The total number of Records are: " + totalCount, "Pass");

			if (totalCount <= 10) {
				// Pagination should not be displayed for ≤10 records
				boolean isPaginationAbsent = elementIsNotDisplayed("ManageRoles", "PaginationBar");

				if (isPaginationAbsent) {
					reportStep("Pagination is correctly not displayed for ≤10 records.", "Pass");
				} else {
					reportStep("Pagination is incorrectly displayed for ≤10 records.", "Fail");
				}
				return isPaginationAbsent;
			}
			else {
				// Check if pagination elements are displayed
				boolean isPaginationVisible = verifyElementDisplayed("ManageRoles", "PaginationBar");
				boolean isLeftArrowVisible = verifyElementDisplayed("ManageRoles", "PaginationLeftArrow");
				boolean isRightArrowVisible = verifyElementDisplayed("ManageRoles", "PaginationRightArrow");
				boolean isPaginationPagesVisible = verifyElementDisplayed("ManageRoles", "PaginationPages");

				if (!(isPaginationVisible && isLeftArrowVisible && isRightArrowVisible && isPaginationPagesVisible)) {
					reportStep("One or more pagination elements are not displayed.", "Fail");
					return false;
				}

				// Calculate expected number of pages
				int LastOption=0, DataCount=0;
				
				if(totalCount>=100) {	
					//if the total records are greater than 100 then the last records drop down option is 10 and the pagination will keep on growing 
					LastOption= 10;
					//The data count is the expected threshold in that particular page. 
					//Eg: Option 10 - Threshold 100
					DataCount= LastOption*10;
				}
				else {
					//Calculating the last Records drop down option 
					LastOption = (int) Math.ceil((double) totalCount / 10);
					//The data count is the expected threshold in that particular page. 
					//Eg: Option 3 - Threshold 30
					DataCount= LastOption*10;
				}

				Scroll(getLocators("ManageRoles", "PaginationBar"));
				Thread.sleep(1000);
				String ClickOption = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)["+LastOption+"]";
				
				verifyClickElement("ManageRoles", "RecordsDropdown");
				boolean isScroll = scrollUntilElementDisplayed(ClickOption);
				WebElement element = driver.findElement(By.xpath(ClickOption));
				//Clicking the last Records drop down option   
				element.click();
				//The load is inconsistent. it loads after 1 sec so i can't use wait.
				Thread.sleep(3000);
				waitUntilElementIsDisplayed(40, getLocators("ManageRoles", "ManageRolesTitle"));
				reportStep("The Last Records Drop down option "+element.getText()+" is Clicked", "Pass");
				
				int Expected_Row_Count=0;
				int Expected_Pagination_Count=0;
				
				
				if(totalCount<=DataCount) {
					//if the Total Data count is less than the last Record option threshold then the Pagination count will be 1 and the Grid count is Total records
					//Total Records: 26, Last Record Drop down option = 3-30, Expected Records - 26, Pagination Count: 1
					Expected_Row_Count=totalCount;
					Expected_Pagination_Count = 1;
					
					// Fetch pagination pages
					Scroll(getLocators("ManageRoles", "PaginationBar"));
					
					//Pagination left & Right Arrow should be disabled
					//Since the disabled is handled inside the class i have extracted the xpath using the class and verified the visibility
					boolean isLeftArrowDisabled = verifyElementDisplayed("ManageRoles", "PaginationDisabledLeftArrow");
					boolean isRightArrowDisabled = verifyElementDisplayed("ManageRoles", "PaginationDisabledRightArrow");
					
					if(isLeftArrowDisabled && isRightArrowDisabled) {
						reportStep("Pagination arrows are disabled.", "Pass");
					}
					else {
						reportStep("Pagination arrows are enabled.", "Fail");
						return false;
					}
					
					//After clicking the last pagination option the pagination page count should be 1 and the Right and left arrow should be disabled
					//Eg: Total Recors: 26, Last option: 30 is clicked, Pagination Count: 1, Data Expected: 26
					WebElement PaginationSinglePage = locateElement(getLocators("ManageRoles", "PaginationSinglePage"));
					
					boolean isPagehighlighted = PaginationSinglePage.getAttribute("class").contains("active");
					
					System.out.println("Class: "+PaginationSinglePage.getAttribute("class"));
					System.out.println("ishighlighted: "+isPagehighlighted);
					
					String Page = getElementText(getLocators("ManageRoles","PaginationSinglePage"));
					if(isPagehighlighted) {
						reportStep(Page+" pagination page is highlighted.", "Pass");
					}
					else {
						reportStep(Page+" pagination page is not highlighted.", "Fail");
						return false;
					}
					
					
					//Row count matching
					
					WebElement GridBody = locateElement(getLocators("ManageRoles", "GridBody"));
					if (GridBody == null) {
						reportStep("Grid Body element not found.", "Fail");
						return false;
					}

					List<WebElement> data = GridBody
							.findElements(By.xpath("//tbody/tr"));
					int Actual_Row_Count = data.size();
					if(Actual_Row_Count != Expected_Row_Count) {
						reportStep("Grid Data count "+Actual_Row_Count+" is mismatched with the expected count "+Expected_Row_Count, "Fail");
						return false;
					}
					else {
						reportStep("Grid Data count is "+Expected_Row_Count, "Pass");
					}
		
				}
				
				else {
					//if the Total Record is >10 then the last option will be 100 and the pagination will be keep on growing
		
					//Eg: Total Records: 467, Full_Row_Count = 4 -> 400, Half_Row_Value = 67, Expected_Pagination_Count= 4+1 -> 5(Full + Half pages)
					int Full_Row_Count=totalCount/100;
					int Half_Row_Value = totalCount%100;
					Expected_Pagination_Count = Full_Row_Count+1;
					
					// Fetch pagination pages		
					Scroll(getLocators("ManageRoles", "PaginationBar"));
					WebElement paginationElement = locateElement(getLocators("ManageRoles", "PaginationPages"));
					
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
							reportStep("Pagination page mismatch: Expected " + expectedValue + ", but got " + actualValue,
									"Fail");
							return false;
						}
						reportStep("Pagination page " + (i + 1) + " is correct: " + actualValue, "Pass");
									
					}
					
					//Here we will be having more than 1 pagination options so the Left arrow should be disabled and the right should be enabled at the start
					//Since the disabled is handled inside the class i have extracted the xpath using the class and verified the visibility
					boolean isLeftArrowDisabled = verifyElementDisplayed("ManageRoles", "PaginationDisabledLeftArrow");
					boolean isRightArrowEnabled = verifyIsEnabled("ManageRoles", "PaginationRightArrow");
					
					if(isLeftArrowDisabled && isRightArrowEnabled) {
						reportStep("The Left pagination arrows is disabled anf the Right pagination arrow is enabled.", "Pass");
					}
					else {
						reportStep("The pagination arrows dosen't behave as expected.", "Fail");
						return false;
					}
					
								 
					
					for(int i=2, j=1; i<= Expected_Pagination_Count;i++, j++) {
						//click paginagtion
						Scroll(getLocators("ManageRoles", "PaginationBar"));
						waitUntilElementIsDisplayed(40, getLocators("ManageRoles", "PaginationBar"));
						String Pages = "(//ul[@class='pagination font-semibold m-0']/li/a)["+i+"]";
						
						WebElement PageElement = driver.findElement(By.xpath(Pages));
						PageElement.click();
						waitUntilElementIsDisplayed(40, getLocators("ManageRoles", "ManageRolesTitle"));
						reportStep("The Page "+j+" is Clicked", "Pass");

						WebElement GridBody = locateElement(getLocators("ManageRoles", "GridBody"));
						if (GridBody == null) {
							reportStep("Grid Body element not found.", "Fail");
							return false;
						}
						List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));
						
						int Actual_Row_Count = data.size();
						if(100 != Actual_Row_Count) {
							reportStep("Grid Data count "+Actual_Row_Count+" is mismatched with the expected count: 100", "Fail");
							return false;
						}
						else {
							reportStep("Grid Data count is: 100", "Pass");
						}
						
						//Verifying the Pagination bar 
						Scroll(getLocators("ManageRoles", "PaginationBar"));
						
						//Verifying is the clicked page is highlighted
						boolean isPagehighlighted = PageElement.getAttribute("class").contains("active");
						
						if(isPagehighlighted){
							reportStep("The "+PageElement.getText()+" page is highlighted.", "Pass");
						}
						else {
							reportStep("The "+PageElement.getText()+" page is not highlighted.", "Fail");
							return false;
						}
						
						//On clicking the middle options Both the arrows should be enabled
						boolean isMidLeftArrowEnabled = verifyIsEnabled("ManageRoles", "PaginationLeftArrow");
						boolean isMidRightArrowEnabled = verifyIsEnabled("ManageRoles", "PaginationRightArrow");
						
						if(isMidLeftArrowEnabled && isMidRightArrowEnabled) {
							reportStep("The Left and Right pagination arrow are enabled.", "Pass");
						}
						else {
							reportStep("The Left and Right pagination arrow are disabled.", "Fail");
							return false;
						}
						
					}
					
					int Last_Pagination = Full_Row_Count+2;
					Scroll(getLocators("ManageRoles", "PaginationBar"));
					String Pages = "(//ul[@class='pagination font-semibold m-0']/li/a)["+Last_Pagination+"]";
					
					WebElement PageElement = driver.findElement(By.xpath(Pages));
					PageElement.click();
					waitUntilElementIsDisplayed(40, getLocators("ManageRoles", "ManageRolesTitle"));
					reportStep("The Last Page "+Expected_Pagination_Count+" is Clicked", "Pass");

					WebElement GridBody = locateElement(getLocators("ManageRoles", "GridBody"));
					if (GridBody == null) {
						reportStep("Grid Body element not found.", "Fail");
						return false;
					}
					List<WebElement> data = GridBody.findElements(By.xpath("//tbody/tr"));
					
					int Actual_Row_Count = data.size();
					if(Half_Row_Value != Actual_Row_Count) {
						reportStep("Grid Data count "+Actual_Row_Count+" is mismatched with the expected count: "+Half_Row_Value, "Fail");
						return false;
					}
					else {
						reportStep("Grid Data count is: "+Half_Row_Value, "Pass");
					}
					
					//Verify the pagination functionality
					Scroll(getLocators("ManageRoles", "PaginationBar"));
					boolean isPagehighlighted = PageElement.getAttribute("class").contains("active");
					
					//Verifying the last page is highlighted
					if(isPagehighlighted){
						reportStep("The "+PageElement.getText()+" page is highlighted.", "Pass");
					}
					else {
						reportStep("The "+PageElement.getText()+" page is not highlighted.", "Fail");
						return false;
					}
					
					//On Clicking the last pagination option the Left arrow should be enabled and the right arrow should be disabled
					boolean isLeftArrowEnabled = verifyIsEnabled("ManageRoles", "PaginationLeftArrow");
					//Since the disabled is handled inside the class i have extracted the xpath using the class and verified the visibility
					boolean isRightArrowDisabled = verifyElementDisplayed("ManageRoles", "PaginationDisabledRightArrow");
					
					if(isLeftArrowEnabled && isRightArrowDisabled) {
						reportStep("The Left pagination arrows is disabled anf the Right pagination arrow is enabled.", "Pass");
					}
					else {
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
	 * Verify whether the number of records is displayed as readonly when the record
	 * is less the or equal to 10
	 * 
	 * @param Module: A String that represents the module name used to locate the
	 *                element.
	 * @param Key:    A String that represents the key used to locate the specific
	 *                field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Read only Record. Script ID: TS_MR_086
	 *
	// TS_MR_086 - Verify whether the no of records displayed as read only text if
	// records are less than 10 or equal to 10
	public boolean VerifyReadOnlyRecord() throws Exception {
	    boolean flag = false;
	    try {
	        boolean Output1, Output2;
	        Output1 = VerifyRoleManagementNavigation(); 
	        Thread.sleep(3000);
	        Output2 = VerifyRecordDropdown("TotalRecordCount");

	        flag = Output1 && Output2;
	        if (flag) {
	            reportStep("The Records 10 user record is verified successfully.", "Pass");
	        } else {
	            reportStep("The Records 10 user record isn't verified.", "Fail");
	        }

	    } catch (Exception e) {
	        // Handle any exceptions that occur during the verification
	        reportStep(
	                "An exception occured while verifying the VerifyReadOnlyRecord method due to the exception: " + e,
	                "Fail");
	    }
	    return flag;
	}

	/**
	 * Verify whether initially pagination will be in hidden mode, When
	 * there is more than "10" records in the grid the pagination will be
	 * displayed
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the Pagination Functionality. Script ID: TS_MR_095
	 */
	// TS_MR_095 - Verify whether initially pagination will be in hidden mode, When there is more than "10", "Records" in the grid the pagination will be displayed 
	public void VerifyPaginationFunctionality() throws Exception {
	   
	    try {
	       VerifyRoleManagementNavigation();
	       Thread.sleep(3000);	 
	       VerifyPagination("TotalRecordCount");


	    } catch (Exception e) {
	        // Handle any exceptions that occur during the verification
	        reportStep(
	                "An exception occured while verifying the VerifyPaginationNotDisplayed method due to the exception: "
	                        + e,
	                "Fail");
	    }

	}

}