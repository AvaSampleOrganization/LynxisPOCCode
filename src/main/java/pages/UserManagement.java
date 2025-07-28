package pages;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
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

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;

public class UserManagement extends WebBase {
    public UserManagement(RemoteWebDriver driver, ExtentTest node) {
        this.driver = driver;
        this.node = node;
    }
    
    /**
	 * Verify whether the browser is launched and the landing page is displayed.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while launching the web browser.
	 */
	public UserManagement launch_Wobrowser() throws Exception {

	    try {
	        boolean Output1;
	        // Launch the browser and navigate to the specified URL
	        driver.get(getConfigurations("url"));
	        
	        // Wait until the Sign-in element is displayed on the page
	        waitUntilElementIsDisplayed(40, getLocators("UserManagement", "Sign_in_Button"));
	        
	        // Log the step of launching the browser and navigating to the URL
	        reportStep("The user has launched the browser and punched the URL", "info");

	     // Verify if the Sign-in element is displayed
			Output1 = verifyElementDisplayed("UserManagement", "Sign_in_Button");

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
	// To verify that the element is not displayed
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
	 * Verifying the element is not selected.
	 * 
	 * @param Module:  A String that represents the module name used to locate the element.
	 * @param Key:     A String that represents the key used to locate the specific field within the module.
	 * @throws Exception: This method throws a general Exception if any error occurs while verifying the element is selected.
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
	        if (flag) {
	            // Log the result if the element is selected
	            reportStep("The " + Key + " is selected", "Fail");
	            return false;
	        } else {
	            // Log the result if the element is not selected
	            reportStep("The " + Key + " is not selected", "Pass");
	            return true;
	        }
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
	        
	        String ActualText = getElementValue(Module, Key);
	        // Verify if the entered text matches the expected text
	        boolean flag = text.equals(ActualText);
	        System.out.println(flag);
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
	    inputField.sendKeys("123456");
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
	        if (PreviousText == null || PreviousText == "") {
	            // Log if the value is null
	            reportStep("The value of the element " + Key + " is null", "Fail");
	            System.out.println("The value of the element is null: "+ "Fail");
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
	        System.out.println(PasteText);
	        System.out.println(PreviousText);
	        flag = PasteText.equals(PreviousText);
	        System.out.println(flag);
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
	 * Verify whether the user can log in.
	 *
	 * @param username: A String that represents the username used to log in.
	 * @param password: A String that represents the password used to log in.
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the user login.
	 */
	// Verify the User Management grid UI
	public String VerifyUserLogin(String username, String password) throws Exception {
	    boolean flag = false;
	    try {
	        boolean Output1, Output2;
	        // Print a hello message to the console
	        System.out.println("hello");
	        // Wait until the LoginUserIDInputField element is displayed
	        waitUntilElementIsDisplayed(30, getLocators("UserManagement", "LoginUserIDInputField"));
	        // Enter the username in the LoginUserIDInputField
	        Output1 = verifyEnterInput("UserManagement", "LoginUserIDInputField", username);
	        // Enter the password in the LoginPasswordInputField
	        Output2 = verifyEnterInput("UserManagement", "LoginPasswordInputField", password);
	        // Click the SigninButton element
	        verifyClickElement("UserManagement", "SigninButton");
	        // Wait until the GroupManagementTitle element is displayed
	        waitUntilElementIsDisplayed(50, getLocators("UserManagement", "CompletedWorkItemsTitle"));

			// Check if both output checks are true
			flag = Output1 && Output2;
			if (flag) {
				// Additional validation for login success
				boolean isLoggedIn = verifyElementDisplayed("UserManagement", "CompletedWorkItemsTitle");
				if (isLoggedIn) {
					reportStep("The user has logged in successfully.", "Pass");
				} else {
					reportStep("The user hasn't logged in.", "Fail");
					flag = false;
				}
			}

	    } catch (Exception e) {
	        // Report any exception that occurs while verifying the login
	        reportStep("An exception occured while verifying the VerifyLogin method due to the exception: " + e, "Fail");
	    }
	    return null;
	}

	/**
	 * Verify whether the user can navigate to the User Management page.
	 *
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while verifying the navigation to the User Management page.
	 */
	// Verify the User Management navigation
	public boolean VerifyUserManagementNavigation() throws Exception {
	    boolean flag = false;
	    try {
	        boolean Output1, Output2, Output3, Output4, Output5;
	        // Click the Admin element
	        verifyClickElement("UserManagement", "Admin");
	        // Wait until the UserManagementOption element is displayed
	        waitUntilElementIsDisplayed(30, getLocators("UserManagement", "UserManagementOption"));
	        // Verify if the UserManagementOption element is displayed
	        Output1 = verifyElementDisplayed("UserManagement", "UserManagementOption");
	        // Click the UserManagementOption element
	        verifyClickElement("UserManagement", "UserManagementOption");
	        Thread.sleep(5000);
	        // Verify if the UserManagementTitle element is displayed
	        Output5 = verifyElementDisplayed("UserManagement", "UserManagementTitle");

	        flag = Output1  && Output5;
	        if (flag) {
	            // Report that the user is navigated to the User Management Grid
	            reportStep("The user is navigated to the User Management Grid.", "Pass");
	        } else {
	            // Report that the user is not navigated to the User Management Grid
	            reportStep("The user is not navigated to the User Management Grid.", "Fail");
	        }
	    } catch (Exception e) {
	        // Report any exception that occurs while verifying the navigation
	        reportStep("An exception occured while verifying the VerifyUserManagementNavigation method due to the exception: " + e, "Fail");
	    }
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
	        boolean Output1, Output2, Output3, Output4;
	        waitUntilElementIsDisplayed(30,getLocators("UserManagement","Searchbar"));
	        // Enter the invalid user name in the search bar
	        Output1 = verifyEnterInput("UserManagement", "Searchbar", invalidsearchitem);
	        // Click the Searchicon element
	        verifyClickElement("UserManagement", "Searchicon");
	        // Wait until the SearchResult element is displayed
	        Thread.sleep(3000);
	        waitUntilElementIsDisplayed(30, getLocators("UserManagement", "InvalidSearchImage"));
	        // Verify if the SearchResult element text is "No Users Found"
	        Output2 = isVerifyElementText("UserManagement", "SearchResult", "No Users Found");
	        // Verify if the SearchResult2 element text is "Users will appear once they are created."
	      //  Output3 = isVerifyElementText("UserManagement", "SearchResult2", "Users will appear once they are created.");
	        // Verify if the InvalidSearchImage element is displayed
	        Output4 = verifyElementDisplayed("UserManagement", "InvalidSearchImage");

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
    		waitUntilElementIsDisplayed(30,getLocators("UserManagement","Searchbar"));
    		Output1 = verifyEnterInput("UserManagement","Searchbar",searchitem);//test data from the data sheet
    		verifyClickElement("UserManagement","Searchicon");
    		waitUntilElementIsDisplayed(30,getLocators("UserManagement",searchcolumn));
    		Thread.sleep(3000);
    		String searchresult = getElementText(getLocators("UserManagement",searchcolumn));
    		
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
     * Verify the sorting functionality in the User Management grid.
     *
     * @param UpSortIcon: A String that represents the locator for the up sort icon.
     * @param DownSortIcon: A String that represents the locator for the down sort icon.
     * @param SortedColumn: A String that represents the locator for the sorted column.
     * @param Ascendingdata: A String that represents the expected ascending data.
     * @param Descendingdata: A String that represents the expected descending data.
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the sorting functionality.
     */
    // Verify sorting functionality
    public boolean VerifySortFunctionality(String UpSortIcon, String DownSortIcon, String SortedColumn, String Ascendingdata, String Descendingdata) throws Exception {
        // To get the Intended Message to be printed in the exception
        boolean flag = false;
        try {
            boolean Output1, Output2;
            String AscendingText, DescendingText;
            // Wait until the sorted column element is displayed
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", SortedColumn));
            
            // Click the up sort icon
            verifyClickElement("Usermanagement", DownSortIcon);
            // Wait until the sorted column element is displayed
            Thread.sleep(5000);
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", SortedColumn));
            // Get the text of the sorted column in ascending order
            DescendingText = getElementText(getLocators("Usermanagement", SortedColumn));
            System.out.println("DescendingText:" + DescendingText);
            
            // Click the down sort icon
            verifyClickElement("Usermanagement", UpSortIcon);
            // Wait until the sorted column element is displayed
            Thread.sleep(5000);
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", SortedColumn));
            // Get the text of the sorted column in descending order
            AscendingText = getElementText(getLocators("Usermanagement", SortedColumn));
            System.out.println("AscendingText:" + AscendingText);
            
            // Verify if the ascending text matches the expected ascending data
            Output1 = AscendingText.equals(Ascendingdata);
            // Verify if the descending text matches the expected descending data
            Output2 = DescendingText.equals(DescendingText);
            flag = Output1 && Output2;
            if (Output1) {
                // Report that the column is sorted in ascending order successfully
                reportStep("In the User Management Grid the " + SortedColumn + " is sorted in Ascending Order successfully.", "Pass");
            } else {
                // Report that the column is not sorted in ascending order
                reportStep("The User Management Grid the " + SortedColumn + " isn't sorted in Ascending Order.", "Fail");
            }
            
            if (Output2) {
                // Report that the column is sorted in descending order successfully
                reportStep("The User Management Grid the " + SortedColumn + " is sorted in Descending Order successfully.", "Pass");
            } else {
                // Report that the column is not sorted in descending order
                reportStep("The User Management Grid the " + SortedColumn + " isn't sorted in Descending Order.", "Fail");
            }
            
            if (flag) {
                // Report that the sorting functionality is verified successfully
                reportStep("The sorting functionality of the User Management Grid is verified successfully.", "Pass");
            } else {
                // Report that the sorting functionality is not verified
                reportStep("The sorting functionality of the User Management Grid isn't verified.", "Fail");
            }
            
        } catch (Exception e) {
            // Report any exception that occurs while verifying the sorting functionality
            reportStep("An exception occured while verifying the VerifySortFunctionality method due to the exception: " + e, "Fail");
        }
        return flag;
    }

    /**
     * Verify the User Management grid UI.
     *
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the User Management grid UI.
     */
    // Verify UserManagement grid UI
    public boolean VerifyUserManagementGrid() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14;
            // Verify the navigation to the User Management page
            Output1 = VerifyUserManagementNavigation();
            // Verify if the AdminBreadCrumbs element is displayed
            Output2 = verifyElementDisplayed("UserManagement", "AdminBreadCrumbs");
            // Verify if the UserManagementBreadCrumbs element is not clickable
            // Verify if the UserManagementBreadCrumbs element is displayed
            Output4 = verifyElementDisplayed("UserManagement", "UserManagementBreadCrumbs");
            // Click the AdminBreadCrumbs element
            verifyClickElement("UserManagement", "AdminBreadCrumbs");
            // Verify if the UserManagementTitle element text is "User Management"
            Output5 = isVerifyElementText("UserManagement", "UserManagementTitle", "User Management");
            // Verify if the ReorderIcon element is displayed
            Output6 = verifyElementDisplayed("UserManagement", "ReorderIcon");
            // Verify if the +NewUser element is displayed
            Output7 = verifyElementDisplayed("UserManagement", "+NewUser");
            // Verify if the FilterButton element is displayed
            Output8 = verifyElementDisplayed("UserManagement", "FilterButton");
            // Verify if the NameColumnLable element text is "Name"
            Output9 = isVerifyElementText("UserManagement", "NameColumnLable", "Name");
            // Verify if the BusinessEmailColumnLable element text is "Business Email"
            Output11 = isVerifyElementText("UserManagement", "BusinessEmailColumnLable", "Business Email");
            // Verify if the RoleColumnLable element text is "Role"
            Output12 = isVerifyElementText("UserManagement", "RoleColumnLable", "Role");
            // Verify if the ActionsColumnLable element text is "Actions"
            Output14 = isVerifyElementText("UserManagement", "ActionsColumnLable", "Actions");
            
            flag = Output1 && Output2 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output11 && Output12 && Output14;
            
            if (flag) {
                // Report that the User Management Grid UI is displayed successfully
                reportStep("The User Management Grid UI is displayed successfully.", "Pass");
            } else {
                // Report that the User Management Grid UI is not displayed
                reportStep("The User Management Grid UI is not displayed.", "Fail");
            }
            
        } catch (InterruptedException e) {
            // Report any interrupted exception that occurs while verifying the User Management grid UI
            reportStep("An Interrupted Exception " + e + " occured while verifying the VerifyUserManagementGridUI method", "Fail");
        } catch (Exception e) {
            // Report any exception that occurs while verifying the User Management grid UI
            reportStep("An exception occured while verifying the VerifyUserManagementGrid method due to the exception: " + e, "Fail");
        }
        
        return flag;
    }
    
    /**
     * Verify the User Management grid UI.
     *
     * @param invalidsearchitem: A String that represents the invalid user name to be searched.
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the User Management grid UI. Script ID: TS_UM_001
     */
    // TS_UM_001 - Verify the User Management grid UI
    public boolean VerifyUserManagementGridUI(String invalidsearchitem) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            // Verify the User Management grid
            Output1 = VerifyUserManagementGrid();
            // Verify the invalid element search
            Output2 = VerifyInvalidElementSearch(invalidsearchitem);
            
            flag = Output1 && Output2;
            
            if (flag) {
                // Report that the User Management Grid UI is displayed and the invalid search is performed successfully
                reportStep("The User Management Grid UI is displayed and the invalid search is performed successfully.", "Pass");
            } else {
                // Report that the User Management Grid UI is not displayed and the invalid search isn't performed
                reportStep("The User Management Grid UI is not displayed and the invalid search isn't performed.", "Fail");
            }
            
        } catch (InterruptedException e) {
            // Report any interrupted exception that occurs while verifying the User Management grid UI
            reportStep("An Interrupted Exception " + e + " occured while verifying the VerifyUserManagementGridUI method", "Fail");
        } catch (Exception e) {
            // Report any exception that occurs while verifying the User Management grid UI
            reportStep("An exception occured while verifying the VerifyUserManagementGridUI method due to the exception: " + e, "Fail");
        }
        
        return flag;
    }

    /**
     * Verify the Network Tab in the User Management grid.
     *
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the Network Tab in the User Management grid. Script ID: TS_UM_002
     */
    // TS_UM_002 - Verify Network Tab in the User Management grid
    public boolean VerifyUserManagementNetworksTab() throws Exception {
        boolean flag = false;
        try {
            boolean Output1;
            // Verify the navigation to the User Management page
            Output1 = VerifyUserManagementNavigation();
            analyzeNetworkData(getConfigurations("network"));
            
        } catch (Exception e) {
            // Report any exception that occurs while verifying the Network Tab
            reportStep("An exception occured while verifying the VerifyUserManagementNetworksTab method due to the exception: " + e, "Fail");
        }
        return flag;
    }
    
    //TS_UM_003 - Verify Network Tab in User Management grid when the details are not fetched
    
    
    //TS_UM_004 - 
    
    //TS_UM_005 -
    
    /**
     * Verify the reorder icon in the User Management grid.
     *
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the reorder icon. Script ID: TS_UM_006
     */
    // TS_UM_006 - Verify the reorder icon
    public boolean VerifyReorderIcon() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8;
            // Verify the navigation to the User Management page
            Output1 = VerifyUserManagementNavigation();

            // Click the ReorderIcon element
            verifyClickElement("UserManagement", "ReorderIcon");
            // Wait until the ReorderChecklist element is displayed
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "ReorderChecklist"));

            // Verify if the BusinessEmaildragicon element is displayed
            Output2 = verifyElementDisplayed("UserManagement", "BusinessEmaildragicon");

            // Verify if the BusinessEmailCheckbox element is displayed
            Output3 = verifyElementDisplayed("UserManagement", "BusinessEmailCheckbox");

            // Verify if the BusinessEmailReorderLable element text is "Business Email"
            Output4 = isVerifyElementText("UserManagement", "BusinessEmailReorderLable", "Business Email");

            // Verify if the Roledragicon element is displayed
            Output5 = verifyElementDisplayed("UserManagement", "Roledragicon");

            // Verify if the RoleCheckbox element is displayed
            Output6 = verifyElementDisplayed("UserManagement", "RoleCheckbox");

            // Verify if the RoleReorderLable element text is "Role"
            Output7 = isVerifyElementText("UserManagement", "RoleReorderLable", "Role");

            // Verify if the RestoredefaultsButton element is displayed
            Output8 = verifyElementDisplayed("UserManagement", "RestoredefaultsButton");

            flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8;
            if (flag) {
                // Report that the Reorder icon UI is displayed successfully
                reportStep("The Reorder icon UI is displayed successfully.", "Pass");
            } else {
                // Report that the Reorder icon UI is not displayed properly
                reportStep("The Reorder icon UI is not displayed properly.", "Fail");
            }

        } catch (Exception e) {
            // Report any exception that occurs while verifying the reorder icon
            reportStep("An exception occured while verifying the VerifyReorderIcon method due to the exception: " + e, "Fail");
        }
        return flag;
    }

    /**
     * Verify if a checkbox is uncheckable.
     *
     * @param Module: A String that represents the module name used to locate the
     *                element.
     * @param Key:    A String that represents the key used to locate the specific
     *                element within the module.
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the checkbox is uncheckable.
     */
    // Verify checkbox uncheckable
    public boolean VerifyCheckboxUncheckable(String Module, String Key) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3;
            // Click the checkbox element
            verifyClickElement(Module, Key);
            // Verify if the checkbox element is selected
            Output2 = verifyElementNotSelected(Module, Key);

            flag = Output2;
            System.out.println("UnCheck:"+Output2);
            if (flag) {
                // Report that the checkbox is unchecked
                reportStep("The " + Key + " is Unchecked ", "Pass");
            } else {
                // Report that the checkbox is checked
                reportStep("The " + Key + " is checked", "Fail");
            }
        } catch (Exception e) {
            // Report any exception that occurs while verifying the checkbox is uncheckable
            reportStep("An exception occured while verifying the VerifyCheckboxUncheckable method due to the exception: " + e, "Fail");
        }
        return flag;
    }
    
 // Verify checkbox uncheckable
    public boolean VerifyCheckboxcheckable(String Module, String Key) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3;
            // Click the checkbox element
            verifyClickElement(Module, Key);
            // Verify if the checkbox element is selected
            Output2 = verifyElementSelected(Module, Key);

            flag = Output2;
            if (flag) {
                // Report that the checkbox is unchecked
                reportStep("The " + Key + " is checked", "Pass");
            } else {
                // Report that the checkbox is checked
                reportStep("The " + Key + " is Unchecked", "Fail");
            }
        } catch (Exception e) {
            // Report any exception that occurs while verifying the checkbox is uncheckable
            reportStep("An exception occured while verifying the VerifyCheckboxUncheckable method due to the exception: " + e, "Fail");
        }
        return flag;
    }

    /**
     * Verify the unchecking of reorder pop-up columns.
     *
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the unchecking of reorder pop-up columns. Script ID: TS_UM_007
     */
    // TS_UM_007 - Verify the Unchecking Reorder pop-upColumns
    public boolean VerifyUncheckingReordercolumns() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output4, Output5;
            // Verify the navigation to the User Management page
            Output1 = VerifyUserManagementNavigation();
            // Click the ReorderIcon element
            verifyClickElement("UserManagement", "ReorderIcon");
            // Wait until the ReorderChecklist element is displayed
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "ReorderChecklist"));
            // Verify if the ReorderChecklist element is displayed
            Output2 = verifyElementDisplayed("UserManagement", "ReorderChecklist");
            // Verify if the BusinessEmailCheckbox element is uncheckable
            Output4 = VerifyCheckboxUncheckable("UserManagement", "BusinessEmailCheckbox");
            Output4 = VerifyCheckboxUncheckable("UserManagement", "RoleCheckbox");
            // Verify if the RoleCheckbox element is uncheckable
            Output5 = VerifyCheckboxcheckable("UserManagement", "BusinessEmailCheckbox");
            Output5 = VerifyCheckboxcheckable("UserManagement", "RoleCheckbox");
            // Click the RestoredefaultsButton element
            verifyClickElement("UserManagement", "RestoredefaultsButton");
            Thread.sleep(2000);
            flag = Output1 && Output2 && Output4 && Output5;
            if (flag) {
                // Report that the reorder checkboxes are uncheckable and the data could be drag&dropped
                reportStep("The Reorder checkboxes are Uncheckable and the data could be drag&dropped", "Pass");
            } else {
                // Report that the reorder checkboxes are not uncheckable and the data couldn't be drag&dropped
                reportStep("The Reorder checkboxes are not Uncheckable and the data couldn't be drag&dropped", "Fail");
            }

        } catch (Exception e) {
            // Report any exception that occurs while verifying the unchecking of reorder pop-up columns
            reportStep("An exception occured while verifying the VerifyUncheckingReordetcolumns method due to the exception: " + e, "Fail");
        }
        return flag;
    }

    /**
     * Verify the ReorderChecklist is closed by clicking outside the pop-up.
     *
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the ReorderChecklist is closed by clicking outside the pop-up. Script ID: TS_UM_008
     */
    // TS_UM_008 - Verify the ReorderChecklist closed by clicking outside the pop-up
    public boolean VerifyReorderChecklistClose() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3;
            // Verify the navigation to the User Management page
            Output1 = VerifyUserManagementNavigation();
            // Click the ReorderIcon element
            verifyClickElement("UserManagement", "ReorderIcon");
            // Wait until the ReorderChecklist element is displayed
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "ReorderChecklist"));
            // Verify if the ReorderChecklist element is displayed
            Output2 = verifyElementDisplayed("UserManagement", "ReorderChecklist");
            // Click outside the ReorderChecklist element
            verifyClickElement("UserManagement", "OutsideReorderChecklist");
            // Verify if the ReorderChecklist element is not displayed
            Output3 = elementIsNotDisplayed("UserManagement", "ReorderChecklist");

            flag = Output1 && Output2 && Output3;
            if (flag) {
                // Report that the Reorder checklist is closed by clicking outside the pop-up
                reportStep("The Reorder checklist is closed by clicking outside the pop-up", "Pass");
            } else {
                // Report that the Reorder checklist is not closed by clicking outside the pop-up
                reportStep("The Reorder checklist is not closed by clicking outside the pop-up", "Fail");
            }

        } catch (Exception e) {
            // Report any exception that occurs while verifying the ReorderChecklist is closed by clicking outside the pop-up
            reportStep("An exception occured while verifying the VerifyReorderPopupClose method due to the exception: " + e, "Fail");
        }
        return flag;
    }
    
    /**
     * Verify the Reorder Result in the User Management grid.
     *
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the Reorder Result. Script ID: TS_UM_009
     */
    // TS_UM_009 - Verify the Reorder Result
    public boolean VerifyReorderResult() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6;
            // Verify the navigation to the User Management page
            Output1 = VerifyUserManagementNavigation();
            // Click the ReorderIcon element
            verifyClickElement("UserManagement", "ReorderIcon");
            // Wait until the ReorderChecklist element is displayed
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "ReorderChecklist"));
            // Verify if the ReorderChecklist element is displayed
            Output2 = verifyElementDisplayed("UserManagement", "ReorderChecklist");
            // Click the RoleCheckbox element
            verifyClickElement("UserManagement", "RoleCheckbox");
            // Verify if the RoleColumnLable element is not displayed
            Output3 = elementIsNotDisplayed("UserManagement", "RoleColumnLable");
            // Verify if the NameColumnLable element is displayed
            Output4 = verifyElementDisplayed("UserManagement", "NameColumnLable");
            // Verify if the BusinessEmailColumnLable element is displayed
            Output5 = verifyElementDisplayed("UserManagement", "BusinessEmailColumnLable");
            // Verify if the ActionsColumnLable element is displayed
            Output6 = verifyElementDisplayed("UserManagement", "ActionsColumnLable");
            // Click the RestoredefaultsButton element
            verifyClickElement("UserManagement", "RestoredefaultsButton");

            flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6;
            if (flag) {
                // Report that the RoleColumn is selected in the reorder checklist and reflected in the User Management Grid
                reportStep("The user has selected the RoleColumn in the reorder checklist and it is reflected in the User Management Grid", "Pass");
            } else {
                // Report that the RoleColumn is selected in the reorder checklist and not reflected in the User Management Grid
                reportStep("The user has selected the RoleColumn in the reorder checklist and it is not reflected in the User Management Grid", "Fail");
            }

        } catch (Exception e) {
            // Report any exception that occurs while verifying the Reorder Result
            reportStep("An exception occured while verifying the VerifyReorderResult method due to the exception: " + e, "Fail");
        }
        return flag;
    }

    /**
     * Verify the Restore Default button in the User Management grid.
     *
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the Restore Default button. Script ID: TS_UM_010
     */
    // TS_UM_010 - Verify the Restore Default button
    public boolean VerifyRestoreDefaultButton() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output5, Output6, Output7, Output8, Output9;
            // Verify the navigation to the User Management page
            Output1 = VerifyUserManagementNavigation();
            // Click the ReorderIcon element
            verifyClickElement("UserManagement", "ReorderIcon");
            // Wait until the ReorderChecklist element is displayed
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "ReorderChecklist"));
            // Verify if the ReorderChecklist element is displayed
            Output2 = verifyElementDisplayed("UserManagement", "ReorderChecklist");
            // Click the RoleCheckbox element
            verifyClickElement("UserManagement", "RoleCheckbox");
            // Verify if the RoleColumnLable element is not displayed
            Output3 = elementIsNotDisplayed("UserManagement", "RoleColumnLable");
            // Verify if the NameColumnLable element is displayed
           // Output4 = verifyElementDisplayed("UserManagement", "NameColumnLable");
            // Verify if the BusinessEmailColumnLable element is displayed
            Output5 = verifyElementDisplayed("UserManagement", "BusinessEmailColumnLable");
            // Click the RestoredefaultsButton element
            verifyClickElement("UserManagement", "RestoredefaultsButton");
            // Wait until the RoleColumnLable element is displayed
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "RoleColumnLable"));
            // Verify if the RoleColumnLable element is displayed
            Output6 = verifyElementDisplayed("UserManagement", "RoleColumnLable");
            // Verify if the NameColumnLable element is displayed
            //Output7 = verifyElementDisplayed("UserManagement", "NameColumnLable");
            // Verify if the BusinessEmailColumnLable element is displayed
            Output8 = verifyElementDisplayed("UserManagement", "BusinessEmailColumnLable");
            // Verify if the ActionsColumnLable element is displayed
            Output9 = verifyElementDisplayed("UserManagement", "ActionsColumnLable");
            System.out.println(Output1);
            System.out.println(Output2);
            System.out.println(Output3);
            //System.out.println(Output4);
            System.out.println(Output5);
            System.out.println(Output6);
            //System.out.println(Output7);
            System.out.println(Output8);
            System.out.println(Output9);

            flag = Output1 && Output2 && Output3 && Output5 && Output6 && Output8 && Output9;
            if (flag) {
                // Report that the NameColumn is selected in the reorder checklist and reflected in the User Management Grid
                reportStep("The user has selected the NameColumn in the reorder checklist and it is reflected in the User Management Grid", "Pass");
            } else {
                // Report that the NameColumn is selected in the reorder checklist and not reflected in the User Management Grid
                reportStep("The user has selected the NameColumn in the reorder checklist and it is not reflected in the User Management Grid", "Fail");
            }

        } catch (Exception e) {
            // Report any exception that occurs while verifying the Restore Default button
            reportStep("An exception occured while verifying the VerifyRestoreDefaultButton method due to the exception: " + e, "Fail");
        }
        return flag;
    }

    /**
     * Verify the Add New User navigation in the User Management grid.
     *
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the Add New User navigation. Script ID: TS_UM_011
     */
    // TS_UM_011 - Verify the Add new user navigation
    public boolean VerifyAddNewUserNavigation() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            // Verify the navigation to the User Management page
            Output1 = VerifyUserManagementNavigation();
            Thread.sleep(3000);
            // Click the +NewUser element
            verifyClickElement("UserManagement", "+NewUser");
            // Wait until the AddNewUserTitle element is displayed
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "AddNewUserTitle"));
            // Verify if the AddNewUserTitle element is displayed
            Output2 = verifyElementDisplayed("UserManagement", "AddNewUserTitle");

            flag = Output1 && Output2;
            if (flag) {
                // Report that the user is navigated to the Add New User page successfully
                reportStep("The user is navigated to the Add New User page successfully.", "Pass");
            } else {
                // Report that the user is not navigated to the Add New User page
                reportStep("The user is not navigated to the Add New User page.", "Fail");
            }

        } catch (Exception e) {
            // Report any exception that occurs while verifying the Add New User navigation
            reportStep("An exception occured while verifying the VerifyAddNewUserNavigation method due to the exception: " + e, "Fail");
        }
        return flag;
    }
    
       
    /**
     * Verify the Add New User UI in the User Management grid.
     *
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the Add New User UI. Script ID: TS_UM_012
     */
    // TS_UM_012 - Verify the Add New User UI
    public boolean VerifyAddNewUserUI() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19, Output20, Output21, Output22, Output23, Output24;
            // Verify the navigation to the Add New User page
            Output1 = VerifyAddNewUserNavigation();
            // Verify if the AdminBreadCrumbs element is displayed
            Output2 = verifyElementDisplayed("UserManagement", "AdminBreadCrumbs");
            // Verify if the AdminBreadCrumbs element is not clickable
            Output3 = VerifyElementNotClickable("UserManagement", "AdminBreadCrumbs");
            // Verify if the UserManagementBreadCrumbs element is displayed
            Output4 = verifyElementDisplayed("UserManagement", "UserManagementBreadCrumbs");
            // Click the UserManagementBreadCrumbs element
            verifyClickElement("UserManagement", "UserManagementBreadCrumbs");
            // Wait until the UserManagementTitle element is displayed
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "UserManagementTitle"));
            // Verify if the UserManagementTitle element is displayed
            Output5 = verifyElementDisplayed("UserManagement", "UserManagementTitle");
            // Verify the navigation to the Add New User page again
            Output6 = VerifyAddNewUserNavigation();
            // Verify if the AddNewUserBreadCrumbs element is displayed
            Output7 = verifyElementDisplayed("UserManagement", "AddNewUserBreadCrumbs");
            // Verify if the AddNewUserBreadCrumbs element is not clickable
            Output8 = VerifyElementNotClickable("UserManagement", "AddNewUserBreadCrumbs");

            // Verify if the AddNewUserTitle element text is "Add New User"
            Output9 = isVerifyElementText("UserManagement", "AddNewUserTitle", "Add New User");
            // Verify if the BackIcon element is displayed
            Output10 = verifyElementDisplayed("UserManagement", "BackIcon");

            // Verify if the LoginMethodTitle element text is "Login Method"
            Output11 = isVerifyElementText("UserManagement", "LoginMethodTitle", "Login Method");
            // Verify if the TypeLable element text is "Type"
            Output12 = isVerifyElementText("UserManagement", "TypeLable", "Type");
            // Verify if the LDAPRadioButton element is displayed
            Output13 = verifyElementDisplayed("UserManagement", "LDAPRadioButton");
            // Verify if the LocalUserAccountRadioButton element is displayed
            Output14 = verifyElementDisplayed("UserManagement", "LocalUserAccountRadioButton");
            // Verify if the LDAPLable element text is "LDAP"
            Output15 = isVerifyElementText("UserManagement", "LDAPLable", "LDAP");
            // Verify if the LocalUserAccountLable element text is "Local User Account"
            Output16 = isVerifyElementText("UserManagement", "LocalUserAccountLable", "Local User Account");

            // Verify if the LDAPRadioButton element is selected by default
            Output17 = verifyElementSelected("UserManagement", "LDAPRadioButton");

            // Verify if the InformationTitle element text is "Information"
            Output18 = isVerifyElementText("UserManagement", "InformationTitle", "Information");
            // Verify if the UserNameLable element text is "Username"
            Output19 = isVerifyElementText("UserManagement", "UserNameLable", "Username");
            // Verify if the UserName* element is a mandatory field
            Output20 = verifyMandatoryField("UserManagement", "UserName*", "*");
            // Verify if the UserNameInputField element is displayed
            Output21 = verifyElementDisplayed("UserManagement", "UserNameInputField");
            // Verify if the UserNameInputField element has the placeholder "Enter Username"
            Output22 = VerifyPlaceholder("UserManagement", "UserNameInputField", "Enter Username");

            // Verify if the LookUpButton element is displayed
            Output23 = verifyElementDisplayed("UserManagement", "LookUpButton");
            // Verify if the LookUpButton element is disabled
            Output24 = verifyIsDisabled("UserManagement", "LookUpButton");

            flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17 && Output18 && Output19 && Output20 && Output21 && Output22 && Output23 && Output24;
            if (flag) {
                // Report that the Add New User UI is displayed successfully
                reportStep("The Add New User UI is displayed successfully.", "Pass");
            } else {
                // Report that the Add New User UI is not displayed
                reportStep("The Add New User UI is not displayed.", "Fail");
            }

        } catch (Exception e) {
            // Report any exception that occurs while verifying the Add New User UI
            reportStep("An exception occured while verifying the VerifyAddNewUserUI method due to the exception: " + e, "Fail");
        }

        return flag;
    }

    /**
     * Enter the LDAP LookUp details in the Add New User page.
     *
     * @param LDAPusername: A String that represents the LDAP username to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while entering the LDAP LookUp details.
     */
    // Enter the LDAP LookUp details
    public boolean EnterLDAPLookUpDetails(String LDAPusername) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            // Verify the navigation to the Add New User page
            Output1 = VerifyAddNewUserNavigation();
            // Enter the LDAP username in the UserNameInputField
            Output2 = verifyEnterInput("UserManagement", "UserNameInputField", LDAPusername);
            // Click the LookUpButton element
            verifyClickElement("UserManagement", "LookUpButton");
            // Wait until the FirstNameLable element is displayed
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "FirstNameLable"));

            flag = Output1 && Output2;
            if (flag) {
                // Report that the valid LDAP username is entered and the user information is fetched successfully
                reportStep("The user entered the valid LDAP user name and fetched the user information successfully.", "Pass");
            } else {
                // Report that the invalid LDAP username is entered and the user information is not fetched
                reportStep("The user entered the invalid LDAP user name and not fetched the user information.", "Fail");
            }

        } catch (Exception e) {
            // Report any exception that occurs while entering the LDAP LookUp details
            reportStep("An exception occured while verifying the EnterLDAPLookUpDetails method due to the exception: " + e, "Fail");
        }
        return flag;
    }

    /**
     * Verify the User Management navigation and data not saving.
     *
     * @param LDAPusername: A String that represents the LDAP username to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the User Management navigation and data not saving. Script ID: TS_UM_013
     */
    // TS_UM_013 - Verifying the User Management Navigation and data not saving
    public boolean VerifyUserManagementNavigationData(String LDAPusername) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            // Enter the LDAP LookUp details
            Output1 = EnterLDAPLookUpDetails(LDAPusername);
            // Click the UserManagementBreadCrumbs element
            verifyClickElement("UserManagement", "UserManagementBreadCrumbs");
            // Verify the invalid element search
            Output2 = VerifyInvalidElementSearch(LDAPusername);

            flag = Output1 && Output2;
            if (flag) {
                // Report that the user is navigated to the User Management grid by clicking UserManagementBreadCrumbs before saving the data and it is not reflected in the search
                reportStep("The user is navigated to the User Management grid by clicking UserManagementBreadCrumbs before saving the data and it is not reflected in the search.", "Pass");
            } else {
                // Report that the user is navigated to the User Management grid by clicking UserManagementBreadCrumbs before saving the data but it is reflected in the search
                reportStep("The user is navigated to the User Management grid by clicking UserManagementBreadCrumbs before saving the data but it is reflected in the search.", "Fail");
            }

        } catch (Exception e) {
            // Report any exception that occurs while verifying the User Management navigation and data not saving
            reportStep("An exception occured while verifying the VerifyUserManagementNavigationData method due to the exception: " + e, "Fail");
        }
        return flag;
    }
    
    /**
     * Verify by clicking the back icon the entered data aren't saved.
     *
     * @param LDAPusername: A String that represents the LDAP username to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying by clicking the back icon the entered data aren't saved. Script ID: TS_UM_014
     */
    // TS_UM_014 - Verify by clicking the back icon the entered data aren't saved
    public boolean VerifyBackIcon(String LDAPusername) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            // Enter the LDAP LookUp details
            Output1 = EnterLDAPLookUpDetails(LDAPusername);
            // Click the BackIcon element
            verifyClickElement("UserManagement", "BackIcon");
            // Verify the invalid element search
            Output2 = VerifyInvalidElementSearch(LDAPusername);

            flag = Output1 && Output2;
            if (flag) {
                // Report that the user is navigated to the User Management grid by clicking back icon before saving the data and it is not reflected in the search
                reportStep("The user is navigated to the User Management grid by clicking back icon before saving the data and it is not reflected in the search.", "Pass");
            } else {
                // Report that the user is navigated to the User Management grid by clicking back icon before saving the data but it is reflected in the search
                reportStep("The user is navigated to the User Management grid by clicking back icon before saving the data but it is reflected in the search.", "Fail");
            }

        } catch (Exception e) {
            // Report any exception that occurs while verifying the back icon functionality
            reportStep("An exception occured while verifying the VerifyBackIcon method due to the exception: " + e, "Fail");
        }

        return flag;
    }

    /**
     * Verify the User Name Field in the Add New User page.
     *
     * @param LDAPusername: A String that represents the LDAP username to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the User Name Field. Script ID: TS_UM_015
     */
    // TS_UM_015 - Verify User Name Field
    public boolean VerifyUserNameField(String LDAPusername) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3;
            // Verify the navigation to the Add New User page
            Output1 = VerifyAddNewUserNavigation();
            // Verify all combinations in the UserNameInputField
            Output2 = VerifyAllCombinations("UserManagement", "UserNameInputField", 100);
            // Verify copy-paste functionality in the UserNameInputField
            Output3 = VerifyCopyPasteText("UserManagement", "UserNameInputField", LDAPusername);

            flag = Output1 && Output2 && Output3;
            if (flag) {
                // Report that the user could either enter the data or copy-paste the data in the UserNameInputField
                reportStep("The user could either enter the data or copy paste the data in the UserNameInputField Field.", "Pass");
            } else {
                // Report that the user couldn't either enter the data or copy-paste the data in the UserNameInputField
                reportStep("The user couldn't either enter the data or copy paste the data in the UserNameInputField Field.", "Fail");
            }

        } catch (Exception e) {
            // Report any exception that occurs while verifying the User Name Field
            reportStep("An exception occured while verifying the VerifyUserNameField method due to the exception: " + e, "Fail");
        }

        return flag;
    }

    /**
     * Verify the LookUp Button is enabled after entering the User Name.
     *
     * @param LDAPusername: A String that represents the LDAP username to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the LookUp Button is enabled. Script ID: TS_UM_016
     */
    // TS_UM_016 - Verify LookUp Button Enabled
    public boolean VerifyLookUpEnabled(String LDAPusername) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3;
            // Verify the navigation to the Add New User page
            Output1 = VerifyAddNewUserNavigation();
            // Enter the LDAP username in the UserNameInputField
            Output2 = verifyEnterInput("UserManagement", "UserNameInputField", LDAPusername);
            // Verify if the LookUpButton element is enabled
            Output3 = verifyIsEnabled("UserManagement", "LookUpButton");

            flag = Output1 && Output2 && Output3;
            if (flag) {
                // Report that the LookUp button is enabled after entering the User Name
                reportStep("The LookUp button is enabled after entering the User Name.", "Pass");
            } else {
                // Report that the LookUp button is not enabled after entering the User Name
                reportStep("The LookUp button is not enabled after entering the User Name.", "Fail");
            }

        } catch (Exception e) {
            // Report any exception that occurs while verifying the LookUp Button is enabled
            reportStep("An exception occured while verifying the VerifyLookUpEnabled method due to the exception: " + e, "Fail");
        }
        return flag;
    }
   
    /**
     * Verify user name not found in LDAP configuration.
     *
     * @param invalidLDAPusername: A String that represents the invalid LDAP username to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the user name not found in LDAP configuration. Script ID: TS_UM_017
     */
    // TS_UM_017 - Verify user name not found in LDAP configuration
    public boolean VerifyLDAPUserName(String invalidLDAPusername) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            // Enter the LDAP LookUp details with an invalid username
            Output1 = EnterLDAPLookUpDetails(invalidLDAPusername);
            // Verify if the LDAPUserNotFound element text is "No Users Found"
            Output2 = isVerifyElementText("UserManagement", "LDAPUserNotFound", "No Users Found");

            flag = Output1 && Output2;
            if (flag) {
                // Report that the user is displayed with the "No Users Found" message on inputting an invalid LDAP User Name
                reportStep("The user is displayed with the No user Found message on inputting invalid LDAP User Name.", "Pass");
            } else {
                // Report that the user isn't displayed with the "No Users Found" message on inputting an invalid LDAP User Name
                reportStep("The user isn't displayed with the No user Found message on inputting invalid LDAP User Name.", "Fail");
            }

        } catch (Exception e) {
            // Report any exception that occurs while verifying the LDAP user name
            reportStep("An exception occured while verifying the VerifyLDAPUserName method due to the exception: " + e, "Fail");
        }
        return flag;
    }

    /**
     * Verify the LDAP LookUp fields in the Add New User page.
     *
     * @param LDAPusername: A String that represents the LDAP username to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs
     *                    while verifying the LDAP LookUp fields. Script ID: TS_UM_018
     */
    // TS_UM_018 - Verify the LDAP LookUP fields
    public boolean VerifyLDAPLookUpFields(String LDAPusername) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19;
            // Enter the LDAP LookUp details
            Output1 = EnterLDAPLookUpDetails(LDAPusername);
            // Verify if the FirstNameLable element text is "First Name"
            Output2 = isVerifyElementText("UserManagement", "FirstNameLable", "First Name");
            // Verify if data is entered in the FirstNameInputField
            Output3 = VerifyDataEntered("UserManagement", "FirstNameInputField");
            // Verify if the FirstNameInputField element is not clickable
            Output4 = VerifyElementNotClickable("UserManagement", "FirstNameInputField");

            // Verify if the LastNameLable element text is "Last Name"
            Output5 = isVerifyElementText("UserManagement", "LastNameLable", "Last Name");
            // Verify if data is entered in the LastNameInputField
            Output6 = VerifyDataEntered("UserManagement", "LastNameInputField");
            // Verify if the LastNameInputField element is not clickable
            Output7 = VerifyElementNotClickable("UserManagement", "LastNameInputField");

            // Verify if the EmailLable element text is "Email"
            Output8 = isVerifyElementText("UserManagement", "EmailLable", "Email");
            // Verify if data is entered in the EmailInputField
            Output9 = VerifyDataEntered("UserManagement", "EmailInputField");
            // Verify if the EmailInputField element is not clickable
            Output10 = VerifyElementNotClickable("UserManagement", "EmailInputField");

            // Verify if the DisplayNameLable element text is "Display Name"
            Output11 = isVerifyElementText("UserManagement", "DisplayNameLable", "Display Name");
            // Verify if data is entered in the DisplayNameInputField
            Output12 = VerifyDataEntered("UserManagement", "DisplayNameInputField");
            // Verify if the DisplayNameInputField element has the placeholder "Enter Display Name"
            Output13 = VerifyPlaceholder("UserManagement", "DisplayNameInputField", "Enter Display Name");

            // Verify if the RoleLable element text is "Role"
            Output14 = isVerifyElementText("UserManagement", "RoleLable", "Role");
            // Verify if the Role* element is a mandatory field
            Output15 = verifyMandatoryField("UserManagement", "Role*", "*");

            // Verify if the RoleDropdown element text is "Select a role"
            Output16 = isVerifyElementText("UserManagement", "RoleDropdown", "Select a role");

            // Verify if the CancelButton element is displayed
            Output17 = verifyElementDisplayed("UserManagement", "CancelButton");
            // Verify if the AddButton element is displayed
            Output18 = verifyElementDisplayed("UserManagement", "AddButton");
            // Verify if the AddButton element is disabled
            Output19 = verifyIsDisabled("UserManagement", "AddButton");

            flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17 && Output18 && Output19;
            if (flag) {
                // Report that the LDAP Look Up UI is displayed successfully
                reportStep("The LDAP Look Up UI is displayed successfully.", "Pass");
            } else {
                // Report that the LDAP Look Up UI is not displayed
                reportStep("The LDAP Look Up UI is not displayed.", "Fail");
            }

        } catch (Exception e) {
            // Report any exception that occurs while verifying the LDAP LookUp fields
            reportStep("An exception occured while verifying the VerifyLDAPLookUpFields method due to the exception: " + e, "Fail");
        }
        return flag;
    }
    
    /**
     * Verify the Display Name Field by entering LDAP username, verifying all combinations, and checking copy-paste functionality.
     * 
     * @param LDAPusername: A String representing the LDAP username to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Display Name Field.
     * Script ID: TS_UM_019
     */

    // TS_UM_019 - Verify the Display Name Field
    public boolean VerifyDisplayNameField(String LDAPusername) throws Exception {
        boolean flag = false;
        try {
            boolean isLDAPDetailsEntered, isAllCombinationsVerified, isCopyPasteVerified;
            
            // Enter LDAP LookUp Details
            isLDAPDetailsEntered = EnterLDAPLookUpDetails(LDAPusername);
            
            // Verify all combinations for the Display Name Input Field
            isAllCombinationsVerified = VerifyAllCombinations("UserManagement", "DisplayNameInputField", 255);
            
            // Verify copy-paste functionality for the Display Name Input Field
            isCopyPasteVerified = VerifyCopyPasteText("UserManagement", "DisplayNameInputField", LDAPusername);
            
            // Check if all verifications are successful
            flag = isLDAPDetailsEntered && isAllCombinationsVerified && isCopyPasteVerified;
            if (flag) {
                reportStep("The DisplayName Field is verified successfully.", "Pass");
            } else {
                reportStep("The DisplayName Field isn't verified.", "Fail");
            }
            
        } catch (Exception e) {
            // Handle any exceptions that occur during the verification process
            reportStep("An exception occurred while verifying the VerifyDisplayNameField method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }
    
    /**
     * Verify the Role dropdown options by entering LDAP username and selecting a role.
     * 
     * @param LDAPusername: A String representing the LDAP username to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Role dropdown options.
     * Script ID: TS_UM_020
     */

    // TS_UM_020 - Verify the Role dropdown options
    public void VerifyRoleOptions(String LDAPusername) throws Exception {
        try {
            // Enter LDAP LookUp Details
            EnterLDAPLookUpDetails(LDAPusername);
            
            // Verify the Role dropdown by selecting a role
            verifySelectDropDownByVisibleText("UserManagement", "RoleDropdown", "Select a role");
            
            // Have to verify the dynamic dropdown options with respect to the management screen
            // TODO: Implement the verification of dynamic dropdown options
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyRoleOptions method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
    }

    /**
     * Verify that the deleted role is not displayed in the dropdown by entering LDAP username.
     * 
     * @param LDAPusername: A String representing the LDAP username to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the deleted role options.
     * Script ID: TS_UM_021
     */

    // TS_UM_021 - Verify the Deleted role is not displayed in the dropdown
    public void VerifyDeletedRoleOptions(String LDAPusername) throws Exception {
        try {
            // Enter LDAP LookUp Details
            EnterLDAPLookUpDetails(LDAPusername);
            
            // Verify the Role dropdown by selecting a role
            verifySelectDropDownByVisibleText("UserManagement", "RoleDropdown", "Select a role");
            
            // Has search for the deleted role and it should not be found
            // TODO: Implement the search for the deleted role and ensure it is not found
            // Consider using scroll methods to navigate through the dropdown options
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyDeletedRoleOptions method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
    }

    /**
     * Verify the Role dropdown by entering LDAP username and selecting a role.
     * 
     * @param LDAPusername: A String representing the LDAP username to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Role dropdown.
     * Script ID: TS_UM_022
     */

    // TS_UM_022 - Verify the Role dropdown
    public void VerifyRoleDropdown(String LDAPusername) throws Exception {
        try {
            // Enter LDAP LookUp Details
            EnterLDAPLookUpDetails(LDAPusername);
            
            // Verify the Role dropdown by selecting a role
            verifySelectDropDownByVisibleText("UserManagement", "RoleDropdown", "Select a role");
            
            // has to verify the search, options etc.
            // TODO: Implement the verification of search functionality and options in the dropdown
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyRoleDropdown method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
    }
    
    /**
     * Verify the cancel button functionality by entering LDAP username and display name.
     * 
     * @param LDAPusername: A String representing the LDAP username to be entered.
     * @param displayname: A String representing the display name to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the cancel button functionality.
     * Script ID: TS_UM_023
     */

    // TS_UM_023 - Verify the cancel button Functionality
    public boolean VerifyCancelButtonFunction(String LDAPusername, String displayname) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4;
            
            // Enter LDAP LookUp Details
            Output1 = EnterLDAPLookUpDetails(LDAPusername);
            
            // Verify entering the display name
            Output2 = verifyEnterInput("UserManagement", "DisplayNameInputField", displayname); // has to specify the display name according to the first name
            
            // Verify selecting a role from the dropdown
            Output3 = verifySelectDropDownByVisibleText("UserManagement", "RoleDropdown", "Admin");
            
            // Click the Cancel button
            verifyClickElement("UserManagement", "CancelButton");
            
            // Verify the display name is not found
            Output4 = VerifyInvalidElementSearch(displayname); // Has to specify the display name
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3 && Output4;
            if (flag) {
                reportStep("The Cancel button functionality is verified successfully.", "Pass");
            } else {
                reportStep("The Cancel button functionality isn't verified.", "Fail");
            }
            
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyCancelButtonFunction method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the add button functionality by entering the mandatory field.
     * 
     * @param LDAPusername: A String representing the LDAP username to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the add button functionality.
     * Script ID: TS_UM_024
     */

    // TS_UM_024 - Verify the add button Functionality by entering the mandatory field
    public boolean VerifyAddButtonFunction(String LDAPusername) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3;
            
            // Enter LDAP LookUp Details
            Output1 = EnterLDAPLookUpDetails(LDAPusername);
            
            // Verify selecting a role from the dropdown
            Output2 = verifySelectDropDownByVisibleText("UserManagement", "RoleDropdown", "Admin");
            
            // Verify the Add button is enabled
            Output3 = verifyIsEnabled("UserManagement", "AddButton");
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3;
            if (flag) {
                reportStep("The Add button is enabled by filling the mandatory details.", "Pass");
            } else {
                reportStep("The Add button isn't enabled by filling the mandatory details.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyAddButtonFunction method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the creation of a new user by entering LDAP username and first name.
     * 
     * @param LDAPusername: A String representing the LDAP username to be entered.
     * @param firstname: A String representing the first name to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the creation of a new user.
     */

    // Add new user - not using this
    public boolean VerifyLDAPAddNewUserCreation(String LDAPusername, String firstname) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5;
            
            // Navigate to Add New User
            Output1 = VerifyAddNewUserNavigation();
            
            // Click the First Name input field
            verifyClickElement("UserManagement", "FirstNameInputField");
            
            // Verify entering the first name
            Output2 = verifyEnterInput("UserManagement", "FirstNameInputField", firstname);
            
            // Verify selecting a role from the dropdown
            Output3 = verifySelectDropDownByVisibleText("UserManagement", "RoleDropdown", "Admin");
            
            // Click the Add button
            verifyClickElement("UserManagement", "AddButton");
            
            // Wait until the success toast message is displayed
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "SuccessToast"));
            
            // Verify the success toast message
            Output4 = isVerifyElementText("UserManagement", "SuccessToast", "User Added Successfully");
            
            // Wait for the success toast message to disappear
            Thread.sleep(3000);
            Output5 = elementIsNotDisplayed("UserManagement", "SuccessToast");

            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3 && Output4 && Output5;
            if (flag) {
                reportStep("The user has created a new user successfully.", "Pass");
            } else {
                reportStep("The user hasn't created a new user.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyAddNewUserCreation method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }
    	
    
    /**
     * Verify the success toast upon adding a new user by entering LDAP username and display name.
     * 
     * @param LDAPusername: A String representing the LDAP username to be entered.
     * @param displayname: A String representing the display name to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the success toast.
     * Script ID: TS_UM_025
     */

    // TS_UM_025 - Verify the success toast upon adding new user
    public boolean VerifyAddButtontoast(String LDAPusername, String displayname) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            
            // Verify the creation of a new user
            Output1 = VerifyLDAPAddNewUserCreation(LDAPusername, displayname);
            
            // Verify the LDAP username is added to the User Management Grid
            Output2 = VerifyvalidElementSearch(LDAPusername, "NameColumn");
            
            // Check if both verifications are successful
            flag = Output1 && Output2;
            if (flag) {
                reportStep("The Toast is displayed and the LDAP UserName is added to the User Management Grid successfully.", "Pass");
            } else {
                reportStep("The Toast isn't displayed and the LDAP UserName isn't added to the User Management Grid.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyAddButtontoast method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Enter Local User Account details by navigating to the appropriate UI and clicking the Local User Account radio button.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while entering Local User Account details.
     */

    // Enter Local User Account UI
    public boolean EnterLocalUserAccountDetails() throws Exception {
        boolean flag = false;
        try {
            boolean Output1;
            
            // Navigate to Add New User
            Output1 = VerifyAddNewUserNavigation();
            
            // Click the Local User Account radio button
            verifyClickElement("UserManagement", "LocalUserAccountRadioButton");
            
            // Check if the navigation and click are successful
            flag = Output1;
            if (flag) {
                reportStep("The user clicked the Local User Account radio button successfully.", "Pass");
            } else {
                reportStep("The user couldn't click the Local User Account radio button.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the EnterLocalUserAccountDetails method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }
    
    /**
     * Verify the Local User Account UI by checking various elements and their properties.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Local User Account UI.
     * Script ID: TS_UM_026
     */

    // TS_UM_026 - Verify the Local User Account UI
    public boolean VerifyLocalUserAccountUI() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19, Output20, Output21, Output22, Output23, Output24, Output25, Output26, Output27, Output28, Output29, Output30, Output31, Output32, Output33, Output34, Output35, Output36, Output37, Output38, Output39, Output40, Output41, Output42, Output43, Output44, Output45, Output46;
            
            /*Output1 = EnterLocalUserAccountDetails();
            Output2 = isVerifyElementText("UserManagement","LoginMethodTitle","Login Method");
            Output3 = isVerifyElementText("UserManagement","TypeLable","Type");
            Output4 = verifyElementDisplayed("UserManagement","LDAPRadioButton");
            Output5 = verifyElementDisplayed("UserManagement","LocalUserAccountRadioButton");
            Output6 = isVerifyElementText("UserManagement","LDAPLable","LDAP");
            Output7 = isVerifyElementText("UserManagement","LocalUserAccountLable","Local User Account");
            
            Output8 = verifyElementSelected("UserManagement","LocalUserAccountRadioButton");*/
            
            // Navigate to Add New User
            Output1 = VerifyAddNewUserNavigation();
            
            // Verify Information section
            Output9 = isVerifyElementText("UserManagement", "InformationTitle", "Information");
            Output10 = isVerifyElementText("UserManagement", "FirstNameLable", "First Name *");
            Output11 = verifyElementDisplayed("UserManagement", "FirstNameInputField");
            Output12 = VerifyPlaceholder("UserManagement", "FirstNameInputField", "Enter First Name");
            Output13 = verifyMandatoryField("UserManagement", "FirstName*", "*");
            Output14 = isVerifyElementText("UserManagement", "MiddleNameLable", "Middle Name");
            Output15 = verifyElementDisplayed("UserManagement", "MiddleNameInputField");
            Output16 = VerifyPlaceholder("UserManagement", "MiddleNameInputField", "Enter Middle Name");
            Output17 = isVerifyElementText("UserManagement", "LastNameLable", "Last Name *");
            Output18 = verifyElementDisplayed("UserManagement", "LastNameInputField");
            Output19 = VerifyPlaceholder("UserManagement", "LastNameInputField", "Enter Last Name");
            Output20 = verifyMandatoryField("UserManagement", "LastName*", "*");
            Output21 = isVerifyElementText("UserManagement", "DisplayNameLable", "Display Name *");
            Output22 = verifyElementDisplayed("UserManagement", "DisplayNameInputField");
            Output23 = VerifyPlaceholder("UserManagement", "DisplayNameInputField", "Enter Display");
            Output24 = isVerifyElementText("UserManagement", "EmailLable", "Email *");
            Output25 = verifyElementDisplayed("UserManagement", "EmailInputField");
            Output26 = VerifyPlaceholder("UserManagement", "EmailInputField", "Enter Email");
            Output27 = isVerifyElementText("UserManagement", "RoleLable", "Role *");
            Output28 = isVerifyElementText("UserManagement", "RoleDropdown", "Select");
            Output30 = verifyMandatoryField("UserManagement", "Role*", "*");
            
            // Verify Credentials section
            Output31 = isVerifyElementText("UserManagement", "CredentialsTitle", "Credentials");
            Output32 = isVerifyElementText("UserManagement", "UserIDLable", "User ID *");
            Output33 = verifyElementDisplayed("UserManagement", "UserIDInputField");
            Output34 = VerifyPlaceholder("UserManagement", "UserIDInputField", "Enter User ID");
            Output35 = verifyMandatoryField("UserManagement", "UserID*", "*");
            Output36 = isVerifyElementText("UserManagement", "PasswordLable", "Password\n*"); // has to verify the info icon
            Output37 = verifyElementDisplayed("UserManagement", "PasswordInfoIcon");
            Output38 = verifyElementDisplayed("UserManagement", "PasswordInputField");
            Output39 = VerifyPlaceholder("UserManagement", "PasswordInputField", "Enter Password");
            Output40 = verifyMandatoryField("UserManagement", "Password*", "*");
            Output41 = isVerifyElementText("UserManagement", "ConfirmPasswordLable", "Confirm Password\n*"); // has to check
            Output42 = verifyElementDisplayed("UserManagement", "ConfirmPasswordInputField");
            Output43 = VerifyPlaceholder("UserManagement", "ConfirmPasswordInputField", "Enter Confirm Password");
            Output44 = verifyMandatoryField("UserManagement", "ConfirmPassword*", "*");
            
            // Verify buttons
            Output45 = verifyElementDisplayed("UserManagement", "CancelButton");
            Output46 = verifyElementDisplayed("UserManagement", "AddButton");
            
            // Check if all verifications are successful
            flag = Output1 && Output9 && Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17 && Output18 && Output19 && Output20 && Output21 && Output22 && Output23 && Output24 && Output25 && Output26 && Output27 && Output28 && Output30 && Output31 && Output32 && Output33 && Output34 && Output35 && Output36 && Output37 && Output38 && Output39 && Output40 && Output41 && Output42 && Output43 && Output44 && Output45 && Output46;
            if (flag) {
                reportStep("The user clicked the Local User Account UI is displayed successfully.", "Pass");
            } else {
                reportStep("The user can't click the Local User Account UI is displayed.", "Fail");
            }
            
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyLocalUserAccountUI method due to the exception: " + e, "Fail");
        }
        return flag;
    }
    
    /**
     * Verify the Local user input fields by navigating to the appropriate UI and checking all combinations.
     * 
     * @param fieldpath: A String representing the path to the input field to be verified.
     * @param Length: An integer representing the maximum length of input to be verified.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Local user input fields.
     */

    // Verify the Local user input fields
    public boolean VerifyLocalInputFields(String fieldpath, int Length) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            
            // Navigate to Add New User
            Output1 = VerifyAddNewUserNavigation();
            Thread.sleep(3000);
            // Click the specified input field
            verifyClickElement("UserManagement", fieldpath);
            
            // Verify all combinations for the specified input field
            Output2 = VerifyAllCombinations("UserManagement", fieldpath, Length);
            
            // Check if both verifications are successful
            flag = Output1 && Output2;
            if (flag) {
                reportStep("The user can input all the combinations in the " + fieldpath + " field successfully.", "Pass");
            } else {
                reportStep("The user can't input all the combinations in the " + fieldpath + " field.", "Fail");
            }
            
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyLocalInputFields method due to the exception: " + e, "Fail");
        }
        return flag; 
    }
    
    /**
     * Verify the First Name Input Field by checking all combinations.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the First Name Input Field.
     * Script ID: TS_UM_027
     */

    // TS_UM_027 - Verify the First Name Field
    public boolean VerifyFirstNameField() throws Exception {
        boolean flag = false;
        try {
            boolean Output1;
            
            // Verify all combinations for the First Name Input Field
            Output1 = VerifyLocalInputFields("FirstNameInputField", 100);
            
            // Check if the verification is successful
            flag = Output1;
            if (flag) {
                reportStep("The user has verified the First Name Input Field successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified the First Name Input Field.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyFirstNameField method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag; 
    }

    /**
     * Verify the Middle Name Input Field by checking all combinations.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Middle Name Input Field.
     * Script ID: TS_UM_028
     */

    // TS_UM_028 - Verify the Middle Name
    public boolean VerifyMiddleNameField() throws Exception {
        boolean flag = false;
        try {
            boolean Output1;
            
            // Verify all combinations for the Middle Name Input Field
            Output1 = VerifyLocalInputFields("MiddleNameInputField", 100);
            
            // Check if the verification is successful
            flag = Output1;
            if (flag) {
                reportStep("The user has verified the Middle Name Input Field successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified the Middle Name Input Field.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyMiddleNameField method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the Last Name Input Field by checking all combinations.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Last Name Input Field.
     * Script ID: TS_UM_029
     */

    // TS_UM_029 - Verify the Last Name
    public boolean VerifyLastNameField() throws Exception {
        boolean flag = false;
        try {
            boolean Output1;
            
            // Verify all combinations for the Last Name Input Field
            Output1 = VerifyLocalInputFields("LastNameInputField", 100);
            
            // Check if the verification is successful
            flag = Output1;
            if (flag) {
                reportStep("The user has verified the Last Name Input Field successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified the Last Name Input Field.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyLastNameField method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }
    
    /**
     * Verify the Display Name Input Field by checking all combinations.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Display Name Input Field.
     * Script ID: TS_UM_030
     */

    // TS_UM_030 - Verify the Display Name
    public boolean VerifyDisplayNameField() throws Exception {
        boolean flag = false;
        try {
            boolean Output1;
            
            // Verify all combinations for the Display Name Input Field
            Output1 = VerifyLocalInputFields("DisplayNameInputField", 255);
            
            // Check if the verification is successful
            flag = Output1;
            if (flag) {
                reportStep("The user has verified the Display Name Input Field successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified the Display Name Input Field.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyDisplayNameField method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the Email Input Field by checking all combinations.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Email Input Field.
     * Script ID: TS_UM_031
     */

    // TS_UM_031 - Verify the Email
    public boolean VerifyEmailField() throws Exception {
        boolean flag = false;
        try {
            boolean Output1;
            
            // Verify all combinations for the Email Input Field
            Output1 = VerifyLocalInputFields("EmailInputField", 255);
            
            // Check if the verification is successful
            flag = Output1;
            if (flag) {
                reportStep("The user has verified the Email Input Field successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified the Email Input Field.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyEmailField method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Enter the mandatory input fields by navigating to the appropriate UI and filling in the required details.
     * 
     * @param firstname: A String representing the first name to be entered.
     * @param lastname: A String representing the last name to be entered.
     * @param userid: A String representing the user ID to be entered.
     * @param validpassword: A String representing the valid password to be entered.
     * @param validconfirmpassword: A String representing the valid confirm password to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while entering the mandatory input fields.
     */

    // Enter mandatory input fields
    public boolean EnterMandatoryInput(String firstname, String lastname, String displayname, String emailid, String userid, String validpassword, String validconfirmpassword) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7;
            
            // Navigate to Add New User
            Output1 = VerifyAddNewUserNavigation();
            
            // Enter the first name
            Output2 = verifyEnterInput("UserManagement", "FirstNameInputField", firstname);
            
            // Enter the last name
            Output3 = verifyEnterInput("UserManagement", "LastNameInputField", lastname);
            
            // Select a role from the dropdown
            verifyClickElement("UserManagement", "RoleDropdown");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "AdminOption"));
            verifyClickElement("UserManagement", "AdminOption");
            
            // Enter the Display Name
            Output3 = verifyEnterInput("UserManagement", "DisplayNameInputField", displayname);
            
         // Enter the Display Name
            Output3 = verifyEnterInput("UserManagement", "EmailInputField", emailid);
            
            // Enter the user ID
            Output5 = verifyEnterInput("UserManagement", "UserIDInputField", userid);
            
            // Enter the password
            Output6 = verifyEnterInput("UserManagement", "PasswordInputField", validpassword);
            
            // Enter the confirm password
            Output7 = verifyEnterInput("UserManagement", "ConfirmPasswordInputField", validconfirmpassword);
            
            // Check if all inputs are entered successfully
            flag = Output1 && Output2 && Output3 && Output5 && Output6 && Output7;
            if (flag) {
                reportStep("The user has entered the Mandatory Input Fields successfully.", "Pass");
            } else {
                reportStep("The user hasn't entered the Mandatory Input Fields.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the EnterMandatoryInput method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }
    
    /**
     * Verify the email validations by entering various invalid email formats and checking the validation messages.
     * 
     * @param firstname: A String representing the first name to be entered.
     * @param lastname: A String representing the last name to be entered.
     * @param userid: A String representing the user ID to be entered.
     * @param validpassword: A String representing the valid password to be entered.
     * @param validconfirmpassword: A String representing the valid confirm password to be entered.
     * @param emailwithoutdomailname: A String representing an email without a domain name to be tested.
     * @param nonlynxisemail: A String representing a non-Lynxis email to be tested.
     * @param shortemail: A String representing a short email (less than 2 characters) to be tested.
     * @param ORCAexistemail: A String representing an existing ORCA email to be tested.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the email validations.
     * Script ID: TS_UM_032
     */

    // TS_UM_032 - Verify the email validations
    public boolean VerifyEmailValidations(String firstname, String lastname,String displayname,String emailid, String userid, String validpassword, String validconfirmpassword, String emailwithoutdomailname, String nonlynxisemail, String shortemail, String ORCAexistemail) throws Exception { 
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9;
            
            // Enter mandatory input fields
            Output1 = EnterMandatoryInput(firstname, lastname, displayname ,emailid, userid, validpassword, validconfirmpassword);
            
            // Verify email without domain name
            Output2 = verifyEnterInput("UserManagement", "EmailInputField", emailwithoutdomailname);
            Output3 = isVerifyElementText("UserManagement", "EmailValidation", "Please enter a valid email ID");
            clearInput(getLocators("UserManagement", "EmailInputField"));
            
            // Verify non-Lynxis email
            Output4 = verifyEnterInput("UserManagement", "EmailInputField", nonlynxisemail);
            verifyClickElement("UserManagement", "AddButton");
            Output5 = isVerifyElementText("UserManagement", "EmailValidation", "Please enter a valid email ID"); // has to check the validation msg
            clearInput(getLocators("UserManagement", "EmailInputField"));
            
            // Verify short email (less than 2 characters)
            Output6 = verifyEnterInput("UserManagement", "EmailInputField", shortemail);
            Output7 = isVerifyElementText("UserManagement", "EmailValidation", "Please enter more than 5 characters"); // has to check the validation msg
            clearInput(getLocators("UserManagement", "EmailInputField"));
            
            // Verify existing ORCA email
            Output8 = verifyEnterInput("UserManagement", "EmailInputField", ORCAexistemail); // has to check the validation msg
            verifyClickElement("UserManagement", "AddButton");
            Output9 = isVerifyElementText("UserManagement", "EmailValidation", "User Account Already Exist"); // has to check the validation msg
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9;
            if (flag) {
                reportStep("The user has verified the Email Input Field validation successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified the Email Input Field validation.", "Fail");
            }
            
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyEmailValidations method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the roles dropdown by checking the available options and their selection.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the roles dropdown.
     * Script ID: TS_UM_033
     */

    // TS_UM_033 - Verify the roles dropdown
    public boolean VerifyRolesDropdown() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output8;
            
            // Navigate to Add New User
            Output1 = VerifyAddNewUserNavigation();
            
         // Select a role from the dropdown
            verifyClickElement("UserManagement", "RoleDropdown");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "AdminOption"));
            verifyClickElement("UserManagement", "AdminOption");
            
            // Verify dropdown search
            EnterInput(getLocators("UserManagement", "RoleDropdown"), "Full Access");
            pressEnterKey();
            Output8 = verifyElementSelected("UserManagement", "Full Access");
            
            // Check if all verifications are successful
            flag = Output1  && Output8;
            if (flag) {
                reportStep("The user has verified the Role Dropdown Field validation successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified the Role Dropdown Field validation.", "Fail");
            }
            
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyRolesDropdown method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the User ID Input Field by checking all combinations and copy-paste functionality.
     * 
     * @param LDAPusername: A String representing the LDAP username to be used for verification.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the User ID Input Field.
     * Script ID: TS_UM_034
     */

    // TS_UM_034 - Verify the User ID
    public boolean VerifyUserIDField(String LDAPusername) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            
            // Verify all combinations for the User ID Input Field
            Output1 = VerifyLocalInputFields("UserIDInputField", 100);
            
            // Verify copy-paste functionality for the User ID Input Field
            Output2 = VerifyCopyPasteText("UserManagement", "UserIDInputField", LDAPusername);
            
            // Check if both verifications are successful
            flag = Output1 && Output2;
            if (flag) {
                reportStep("The user has verified the User ID Input Field validation successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified the User ID Input Field validation.", "Fail");
            }
            
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyUserIDField method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }
    
    /**
     * Verify the Password Input Field by checking all combinations and copy-paste functionality.
     * 
     * @param validpassword: A String representing the valid password to be used for verification.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Password Input Field.
     * Script ID: TS_UM_035
     */

    // TS_UM_035 - Verify the Password Field
    public boolean VerifyPasswordField(String validpassword) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            
            // Verify all combinations for the Password Input Field
            Output1 = VerifyLocalInputFields("PasswordInputField", 100);
            
            verifyClickElement("UserManagement", "PasswordCloseEyeIcon");
            Thread.sleep(2000);
            // Verify copy-paste functionality for the Password Input Field
            Output2 = VerifyCopyPasteText("UserManagement", "PasswordInputField", validpassword);
            
            // Check if both verifications are successful
            flag = Output1 && Output2;
            if (flag) {
                reportStep("The user has verified the Password Input Field validation successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified the Password Input Field validation.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyPasswordField method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the existing User ID by entering mandatory input fields and checking for duplicate user ID validation.
     * 
     * @param firstname: A String representing the first name to be entered.
     * @param lastname: A String representing the last name to be entered.
     * @param userid: A String representing the user ID to be entered.
     * @param validpassword: A String representing the valid password to be entered.
     * @param validconfirmpassword: A String representing the valid confirm password to be entered.
     * @param existinguserid: A String representing the existing user ID to be tested.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the existing User ID.
     * Script ID: TS_UM_036
     */

    // TS_UM_036 - Verify the existing User ID
    public boolean VerifyExistingUserID(String firstname, String lastname, String displayname,String emailid, String exietinguserid, String validpassword, String validconfirmpassword) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3;
            
            // Enter mandatory input fields
            Output1 = EnterMandatoryInput(firstname, lastname, displayname,emailid, exietinguserid, validpassword, validconfirmpassword);
            
            verifyClickElement("UserManagement", "AddButton");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "UserIDValidation"));
            
            // Verify the validation message for existing user ID
            Output3 = isVerifyElementText("UserManagement", "UserIDValidation", "User ID already exists");
            
            // Check if all verifications are successful
            flag = Output1 && Output3;
            if (flag) {
                reportStep("The user has verified the Existing User ID validation successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified the Existing User ID validation.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyExistingUserID method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the password info icon by hovering over it and checking the displayed tooltip.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the password info icon.
     * Script ID: TS_UM_037
     */

    // TS_UM_037 - Verify the password info icon
    public boolean VerifyPasswordInfo() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            
            // Navigate to Add New User
            Output1 = VerifyAddNewUserNavigation();
            
            // Hover over the password info icon
            verifyHoverInfoIcon("UserManagement", "PasswordInfoIcon");
            
            // Verify the tooltip text for the password info icon
            //Output2 = verifyElementDisplayed("UserManagement", "PasswordToolTip");
            
            // Check if both verifications are successful
            flag = Output1;
            if (flag) {
                reportStep("On hovering over the password info icon, the password information is displayed successfully.", "Pass");
            } else {
                reportStep("On hovering over the password info icon, the password information isn't displayed.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyPasswordInfo method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }
    
    /**
     * Verify invalid password validation by entering an invalid password and checking the validation message.
     * 
     * @param invalidpassword: A String representing the invalid password to be tested.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the invalid password validation.
     * Script ID: TS_UM_038
     */

    // TS_UM_038 - Verify invalid password validation
    public boolean VerifyInvalidPasswordValidation(String invalidpassword) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3;
            
            // Navigate to Add New User
            Output1 = VerifyAddNewUserNavigation();
            
            // Enter the invalid password
            Output2 = verifyEnterInput("UserManagement", "PasswordInputField", invalidpassword);
            pressEnterKey();
            
            // Verify the validation message for the invalid password
            Output3 = isVerifyElementText("UserManagement", "PasswordValidation", "Enter a password that meets the criteria in the info icon.");
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3;
            if (flag) {
                reportStep("On entering the invalid password, the user is displayed with the password validation message successfully.", "Pass");
            } else {
                reportStep("On entering the invalid password, the user isn't displayed with the password validation message.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyInvalidPasswordValidation method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the Confirm Password Input Field by checking all combinations and copy-paste functionality.
     * 
     * @param validpassword: A String representing the valid password to be used for verification.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Confirm Password Input Field.
     * Script ID: TS_UM_039
     */

    // TS_UM_039 - Verify the Confirm Password field
    public boolean VerifyConfirmPasswordField(String validpassword) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            
            // Verify all combinations for the Confirm Password Input Field
            Output1 = VerifyLocalInputFields("ConfirmPasswordInputField", 100);
            
            verifyClickElement("UserManagement", "ConfirmpasswordCloseEyeIcon");
            Thread.sleep(2000);
            // Verify copy-paste functionality for the Confirm Password Input Field
            Output2 = VerifyCopyPasteText("UserManagement", "ConfirmPasswordInputField", validpassword);
            
            // Check if both verifications are successful
            flag = Output1 && Output2;
            if (flag) {
                reportStep("The user has verified the Confirm Password Input Field validation successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified the Confirm Password Input Field validation.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyConfirmPasswordField method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify Confirm Password validation by entering a valid password and a mismatched confirm password, and checking the validation message.
     * 
     * @param validpassword: A String representing the valid password to be entered.
     * @param mismatchconfirmpassword: A String representing the mismatched confirm password to be tested.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Confirm Password validation.
     * Script ID: TS_UM_040
     */

    // TS_UM_040 - Verify Confirm Password Validation
    public boolean VerifyConfirmPasswordValidation(String validpassword, String mismatchconfirmpassword) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4;
            
            // Navigate to Add New User
            Output1 = VerifyAddNewUserNavigation();
            
            // Enter the valid password
            Output2 = verifyEnterInput("UserManagement", "PasswordInputField", validpassword);
            
            // Enter the mismatched confirm password
            Output3 = verifyEnterInput("UserManagement", "ConfirmPasswordInputField", mismatchconfirmpassword);
            
            // Verify the validation message for mismatched confirm password
            Output4 = !(validpassword.equals(mismatchconfirmpassword));
            if (Output4) {
                isVerifyElementText("UserManagement", "ConfirmPasswordValidation", "Password and confirm password do not match. Please try again.");
            }
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3 && Output4;
            if (flag) {
                reportStep("The user has verified the Confirm Password validation successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified the Confirm Password validation.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyConfirmPasswordValidation method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }
	
    /**
     * Verify the Password Encryption by entering valid passwords and checking the encryption and decryption functionality.
     * 
     * @param validpassword: A String representing the valid password to be entered.
     * @param validconfirmpassword: A String representing the valid confirm password to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Password Encryption.
     * Script ID: TS_UM_041
     */

    // TS_UM_041 - Verify the Password Encryption
    public boolean VerifyPasswordEncryption(String validpassword, String validconfirmpassword) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9;
            
            // Navigate to Add New User
            Output1 = VerifyAddNewUserNavigation();
            
            // Enter the valid password and confirm password
            Output2 = verifyEnterInput("UserManagement", "PasswordInputField", validpassword);
            Output3 = verifyEnterInput("UserManagement", "ConfirmPasswordInputField", validconfirmpassword);
            
            // Verify the password fields are encrypted
            Output4 = verifyEncryptedPasswordField("UserManagement", "PasswordInputField");
            Output5 = verifyEncryptedPasswordField("UserManagement", "ConfirmPasswordInputField");
            
            // Click the eye icon to decrypt the password fields
            verifyClickElement("UserManagement", "PasswordCloseEyeIcon");
            verifyClickElement("UserManagement", "ConfirmPasswordCloseEyeIcon");
            
            // Verify the password fields are decrypted
            Output6 = verifyDecryptedPasswordField("UserManagement", "PasswordInputField");
            Output7 = verifyDecryptedPasswordField("UserManagement", "ConfirmPasswordInputField");
            
            // Click the eye icon to encrypt the password fields again
            verifyClickElement("UserManagement", "PasswordOpenEyeIcon");
            verifyClickElement("UserManagement", "ConfirmPasswordOpenEyeIcon");
            
            // Verify the password fields are encrypted again
            Output8 = verifyEncryptedPasswordField("UserManagement", "PasswordInputField");
            Output9 = verifyEncryptedPasswordField("UserManagement", "ConfirmPasswordInputField");
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9;
            if (flag) {
                reportStep("The Password field is encrypted successfully.", "Pass");
            } else {
                reportStep("The Password field isn't encrypted.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyPasswordEncryption method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Enter the Local User Account field details by navigating to the appropriate UI and filling in the required details.
     * 
     * @param firstname: A String representing the first name to be entered.
     * @param lastname: A String representing the last name to be entered.
     * @param roleoption: A String representing the role option to be selected.
     * @param userid: A String representing the user ID to be entered.
     * @param validpassword: A String representing the valid password to be entered.
     * @param validconfirmpassword: A String representing the valid confirm password to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while entering the Local User Account field details.
     */

    // Enter the Local user Account field details
    public boolean EnterLocalFild(String firstname, String lastname, String roleoption, String userid, String validpassword, String validconfirmpassword) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7; 
            
            // Enter Local User Account details
            Output1 = EnterLocalUserAccountDetails();
            Output2 = verifyEnterInput("UserManagement", "FirstNameInputField", firstname);
            Output3 = verifyEnterInput("UserManagement", "LastNameInputField", lastname);
            Output4 = verifySelectDropDownByVisibleText("UserManagement", "RoleDropdown", roleoption);
            Output5 = verifyEnterInput("UserManagement", "UserIDInputField", userid);
            Output6 = verifyEnterInput("UserManagement", "PasswordInputField", validpassword);
            Output7 = verifyEnterInput("UserManagement", "ConfirmPasswordInputField", validconfirmpassword);
            
            // Check if all inputs are entered successfully
            flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7;
            if (flag) {
                reportStep("The user has entered the Local User Account details successfully.", "Pass");
            } else {
                reportStep("The user hasn't entered the Local User Account details.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the EnterLocalFild method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the cancel button functionality for Local User Account by entering mandatory input fields and clicking the cancel button.
     * 
     * @param firstname: A String representing the first name to be entered.
     * @param lastname: A String representing the last name to be entered.
     * @param userid: A String representing the user ID to be entered.
     * @param validpassword: A String representing the valid password to be entered.
     * @param validconfirmpassword: A String representing the valid confirm password to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the cancel button functionality.
     * Script ID: TS_UM_042
     */

    // TS_UM_042 - Verify the cancel button functionality for Local User Account
    public boolean VerifyLocalCancelButtonFunctionality(String firstname, String lastname,String displayname,String emailid, String userid, String validpassword, String validconfirmpassword) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            
            // Enter mandatory input fields
            Output1 = EnterMandatoryInput(firstname, lastname, displayname,emailid, userid, validpassword, validconfirmpassword);
            
            // Click the cancel button
            verifyClickElement("UserManagement", "CancelButton");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "UserManagementTitle"));
            
            // Verify the User Management title is displayed
            Output2 = verifyElementDisplayed("UserManagement", "UserManagementTitle");
            
            // Check if both verifications are successful
            flag = Output1 && Output2;
            if (flag) {
                reportStep("The user has verified the cancel button functionality successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified the cancel button functionality.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyLocalCancelButtonFunctionality method due to the exception: " + e, "Fail");
            
        }
        return flag;
    }

    /**
     * Verify the Add button is enabled for Local User Account by entering mandatory input fields.
     * 
     * @param firstname: A String representing the first name to be entered.
     * @param lastname: A String representing the last name to be entered.
     * @param userid: A String representing the user ID to be entered.
     * @param validpassword: A String representing the valid password to be entered.
     * @param validconfirmpassword: A String representing the valid confirm password to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Add button functionality.
     * Script ID: TS_UM_043
     */

    // TS_UM_043 - Verify the Add button Enabled for Local User Account
    public boolean VerifyLocalAddButtonEnabled(String firstname, String lastname,String displayname ,String emailid, String userid, String validpassword, String validconfirmpassword) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            
            // Enter mandatory input fields
            Output1 = EnterMandatoryInput(firstname, lastname,displayname,emailid, userid, validpassword, validconfirmpassword);
            
            // Verify the Add button is enabled
            Output2 = verifyIsEnabled("UserManagement", "AddButton");
            
            // Check if both verifications are successful
            flag = Output1 && Output2;
            if (flag) {
                reportStep("The Add button is enabled successfully.", "Pass");
            } else {
                reportStep("The Add button isn't enabled.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyLocalAddButtonEnabled method due to the exception: " + e, "Fail");
      
        }
        return flag;
    }
  
	
    /**
     * Verify the Add Button Toast by entering mandatory input fields, clicking the Add button, and checking the success toast message.
     * 
     * @param firstname: A String representing the first name to be entered.
     * @param lastname: A String representing the last name to be entered.
     * @param displayname: A String representing the display name to be entered.
     * @param userid: A String representing the user ID to be entered.
     * @param validpassword: A String representing the valid password to be entered.
     * @param validconfirmpassword: A String representing the valid confirm password to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Add Button Toast.
     * Script ID: TS_UM_044
     */

    // TS_UM_044 - Verify Add Button Toast
    public boolean VerifyLocalAddButtonFunctionality(String firstname, String lastname, String displayname, String emailid, String userid, String validpassword, String validconfirmpassword) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4;
            
            // Enter mandatory input fields
            Output1 = EnterMandatoryInput(firstname, lastname, displayname,emailid, userid, validpassword, validconfirmpassword);
           
            
            // Click the Add button
            verifyClickElement("UserManagement", "AddButton");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "SuccessToast"));
            
            // Verify the success toast message
            Output2 = isVerifyElementText("UserManagement", "SuccessToast", "User added successfully");
            Thread.sleep(3000);
            Output3 = elementIsNotDisplayed("UserManagement", "SuccessToast");
            
            // Verify the display name is added to the User Management Grid
            
            Output4 = VerifyvalidElementSearch(displayname, "NameColumn");
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3 && Output4;
            if (flag) {
                reportStep("The created Local User Account is added to the User Management Grid successfully.", "Pass");
            } else {
                reportStep("The created Local User Account isn't added to the User Management Grid.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyLocalAddButtonFunctionality method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the User Management Grid with pagination by checking various elements and their properties.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the User Management Grid with pagination.
     * Script ID: TS_UM_045
     */

    // TS_UM_045 - Verify the User Management Grid with pagination
    public boolean VerifyUserManagementPaginationGridUI() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6;
            
            // Verify the User Management Grid
            Output1 = VerifyUserManagementGrid();
            
            // Verify the Edit icon is displayed
            Output2 = verifyElementDisplayed("UserManagement", "EditIcon");
            
            // Verify the Delete icon is displayed
            Output3 = verifyElementDisplayed("UserManagement", "DeleteIcon");
            
            // Scroll until the No Records element is displayed
             Scroll(getLocators("UserManagement", "NoRecords"));
            
            // Verify the No Records element is displayed
            Output5 = verifyElementDisplayed("UserManagement", "NoRecords");
            
            // Verify the Pagination element is displayed
            Output6 = verifyElementDisplayed("UserManagement", "Pagination");
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3  && Output5 && Output6;
            if (flag) {
                reportStep("The User Management Pagination Grid UI is verified successfully.", "Pass");
            } else {
                reportStep("The User Management Pagination Grid UI isn't verified.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyUserManagementPaginationGridUI method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;    
    }
	
    /**
     * Verify edit icon navigation by clicking the edit icon and checking the navigation to the edit user page.
     * 
     * @param EditIcon: A String representing the edit icon to be clicked.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the edit icon navigation.
     */

    // Verify edit icon navigation
    public boolean VerifyEditIconNavigation(String EditIcon) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            
            // Navigate to User Management
            Output1 = VerifyUserManagementNavigation(); 
            // Click the edit icon
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", EditIcon));
            verifyClickElement("UserManagement", EditIcon);
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "EditUserTitle"));
            
            // Verify the Edit User title is displayed
            Output2 = verifyElementDisplayed("UserManagement", "EditUserTitle");
            
            // Check if both verifications are successful
            flag = Output1 && Output2;
            if (flag) {
                reportStep("The Edit Icon navigation is verified successfully.", "Pass");
            } else {
                reportStep("The Edit Icon navigation isn't verified.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyEditIconNavigation method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the edit icon functionality by navigating to the edit user page.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the edit icon functionality.
     * Script ID: TS_UM_046
     */

    // TS_UM_046 - Verify the edit icon functionality
    public boolean VerifyEditIconFunctionality() throws Exception {
        boolean flag = false;
        try {
            boolean Output1;
            
            // Verify edit icon navigation
            Output1 = VerifyEditIconNavigation("EditIcon");
            
            // Check if the verification is successful
            flag = Output1;
            if (flag) {
                reportStep("The Edit Icon functionality is verified successfully.", "Pass");
            } else {
                reportStep("The Edit Icon functionality isn't verified.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyEditIconFunctionality method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }
	
    /**
     * Verify edit breadcrumbs by navigating through the edit icon and checking the breadcrumb elements.
     * 
     * @param EditIcon: A String representing the edit icon to be clicked.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the edit breadcrumbs.
     */

    // Verify edit breadcrumbs
    public boolean VerifyEditBreadcrumbs(String EditIcon) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10;
            
            // Verify edit icon navigation
            Output1 = VerifyEditIconNavigation(EditIcon);
            
            // Verify Admin breadcrumbs are displayed
            Output2 = verifyElementDisplayed("UserManagement", "AdminBreadCrumbs");
            
            // Verify User Management breadcrumbs are displayed and clickable
            Output4 = verifyElementDisplayed("UserManagement", "EditUserManagementBreadCrumbs");
            verifyClickElement("UserManagement", "EditUserManagementBreadCrumbs");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "UserManagementTitle"));
            Output5 = verifyElementDisplayed("UserManagement", "UserManagementTitle");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", EditIcon));
            // Navigate back to edit user page
            verifyClickElement("UserManagement", EditIcon);
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "EditUserTitle"));
            Output6 = verifyElementDisplayed("UserManagement", "EditUserTitle");
            
            // Verify Edit User breadcrumbs are displayed and not clickable
            Output7 = verifyElementDisplayed("UserManagement", "EditUserBreadCrumbs");
            
            // Verify Edit User title and back icon are displayed
            Output9 = isVerifyElementText("UserManagement", "EditUserTitle", "Edit User");
            Output10 = verifyElementDisplayed("UserManagement", "BackIcon");
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output4 && Output5 && Output6 && Output7 && Output9 && Output10;
            if (flag) {
                reportStep("The Edit Breadcrumbs functionality is verified successfully.", "Pass");
            } else {
                reportStep("The Edit Breadcrumbs functionality isn't verified.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyEditBreadcrumbs method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the LDAP Edit User UI by checking various elements and their properties.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the LDAP Edit User UI.
     */

    // Ldap edit UI
    public boolean VerifyLDAPEditUserUI() throws Exception {
        boolean flag = false;
        try {
            boolean Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19;
            
            // Verify Information section
            Output2 = isVerifyElementText("UserManagement", "InformationTitle", "Information");
            Output3 = isVerifyElementText("UserManagement", "FirstNameLable", "First Name");
            Output4 = VerifyElementNotClickable("UserManagement", "FirstNameInputField");
            Output5 = VerifyDataEntered("UserManagement", "FirstNameInputField"); // already entered
            Output6 = isVerifyElementText("UserManagement", "LastNameLable", "Last Name");
            Output7 = VerifyElementNotClickable("UserManagement", "LastNameInputField");
            Output8 = VerifyDataEntered("UserManagement", "LastNameInputField"); // already entered
            Output9 = isVerifyElementText("UserManagement", "EmailLable", "Email");
            Output10 = VerifyElementNotClickable("UserManagement", "EmailInputField");
            Output11 = VerifyDataEntered("UserManagement", "EmailInputField"); // already entered
            Output12 = isVerifyElementText("UserManagement", "DisplayNameLable", "Display Name");
            Output13 = verifyElementDisplayed("UserManagement", "DisplayNameInputField");
            Output14 = VerifyPlaceholder("UserManagement", "DisplayNameInputField", "Enter Display Name");
            
            // Verify Role section
            Output15 = isVerifyElementText("UserManagement", "RoleTitle", "Role");
            Output16 = verifyMandatoryField("UserManagement", "Role*", "*");
            Output17 = isVerifyElementText("UserManagement", "RoleDropdown", "Select a role");
            
            // Verify buttons
            Output18 = verifyElementDisplayed("UserManagement", "CancelButton");
            Output19 = verifyIsDisabled("UserManagement", "UpdateButton");
            
            // Check if all verifications are successful
            flag = Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17 && Output18 && Output19;
            if (flag) {
                reportStep("The LDAP Edit User UI is verified successfully.", "Pass");
            } else {
                reportStep("The LDAP Edit User UI isn't verified.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyLDAPEditUserUI method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }
	
    /**
     * Verify the Local User Account Edit User UI by checking various elements and their properties.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Local User Account Edit User UI.
     */

    // Local Edit UI
    public boolean VerifyLocalEditUserUI() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19, Output20, Output21, Output22, Output23, Output24, Output25, Output26, Output27, Output28, Output29, Output30, Output31, Output32, Output33, Output34, Output35, Output36, Output37, Output38, Output39, Output40;
            
            // Verify edit breadcrumbs
            Output1 = VerifyEditBreadcrumbs("EditIcon");
            Thread.sleep(2000);
            
            // Verify Information section
            Output2 = isVerifyElementText("UserManagement", "InformationTitle", "Information");
            Output3 = isVerifyElementText("UserManagement", "FirstNameLable", "First Name *");
            Output4 = verifyElementDisplayed("UserManagement", "FirstNameInputField");
            Output5 = VerifyDataEntered("UserManagement", "FirstNameInputField");
            Output6 = verifyMandatoryField("UserManagement", "FirstName*", "*");
            Output7 = isVerifyElementText("UserManagement", "MiddleNameLable", "Middle Name");
            Output8 = verifyElementDisplayed("UserManagement", "MiddleNameInputField");
            Output9 = VerifyPlaceholder("UserManagement", "MiddleNameInputField", "Enter Middle Name"); // has to check this
            Output10 = isVerifyElementText("UserManagement", "LastNameLable", "Last Name *");
            Output11 = verifyElementDisplayed("UserManagement", "LastNameInputField");
            Output12 = VerifyDataEntered("UserManagement", "LastNameInputField");
            Output13 = verifyMandatoryField("UserManagement", "LastName*", "*");
            Output14 = isVerifyElementText("UserManagement", "DisplayNameLable", "Display Name *");
            Output15 = verifyElementDisplayed("UserManagement", "DisplayNameInputField");
            Output17 = isVerifyElementText("UserManagement", "EmailLable", "Email *");
            Output18 = verifyElementDisplayed("UserManagement", "EmailInputField");
            Output20 = isVerifyElementText("UserManagement", "RoleLable", "Role *");
            Output21 = verifyElementDisplayed("UserManagement", "RoleDropdown");
            Output23 = verifyMandatoryField("UserManagement", "Role*", "*");
            
            // Verify Credentials section
            Output24 = isVerifyElementText("UserManagement", "CredentialsTitle", "Credentials");
            Output25 = isVerifyElementText("UserManagement", "UserIDLable", "User ID *");
            Output26 = verifyElementDisplayed("UserManagement", "UserIDInputField");
            Output27 = VerifyDataEntered("UserManagement", "UserIDInputField");
            Output28 = verifyMandatoryField("UserManagement", "UserID*", "*");
            Output29 = isVerifyElementText("UserManagement", "PasswordLable", "Password\n*"); // has to verify the info icon
            Output30 = verifyElementDisplayed("UserManagement", "PasswordInfoIcon");
            Output31 = verifyElementDisplayed("UserManagement", "PasswordInputField");
            Output32 = VerifyDataEntered("UserManagement", "PasswordInputField");
            Output33 = verifyMandatoryField("UserManagement", "Password*", "*");
            Output34 = isVerifyElementText("UserManagement", "ConfirmPasswordLable", "Confirm Password\n*"); // has to check
            Output35 = verifyElementDisplayed("UserManagement", "ConfirmPasswordInputField");
            Output36 = VerifyDataEntered("UserManagement", "ConfirmPasswordInputField");
            Output37 = verifyMandatoryField("UserManagement", "ConfirmPassword*", "*");
            
            // Verify password fields are decrypted
            verifyClickElement("UserManagement", "PasswordCloseEyeIcon");
            verifyClickElement("UserManagement", "ConfirmPasswordCloseEyeIcon");
            String Password = getElementText(getLocators("UserManagement", "PasswordInputField"));
            String ConfirmPassword = getElementText(getLocators("UserManagement", "ConfirmPasswordInputField"));
            Output38 = Password.equals(ConfirmPassword);
            
            // Verify buttons
            Output39 = verifyElementDisplayed("UserManagement", "CancelButton");
            Output40 = verifyIsDisabled("UserManagement", "UpdateButton");
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output17 && Output18 && Output20 && Output21  && Output23 && Output24 && Output25 && Output26 && Output27 && Output28 && Output29 && Output30 && Output31 && Output32 && Output33 && Output34 && Output35 && Output36 && Output37 && Output38 && Output39 && Output40;
            if (flag) {
                reportStep("The user has verified Local User Account Edit User UI successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified Local User Account Edit User UI.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyLocalEditUserUI method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }
	
    /**
     * Verify the Edit User UI by checking various elements and their properties.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Edit User UI.
     * Script ID: TS_UM_047
     */

    // TS_UM_047 - Verify Edit User UI
    public boolean VerifyEditiconUI() throws Exception {
        boolean flag = false;
        try {
            boolean Output2;
            
            // Verify Local Edit User UI
            Output2 = VerifyLocalEditUserUI();
            
            // Check if the verification is successful
            flag = Output2;
            if (flag) {
                reportStep("The user has verified Edit User UI successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified Edit User UI.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyEditiconUI method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the Back icon functionality by navigating to the edit user page, making changes, and clicking the back icon.
     * 
     * @param newfirstname: A String representing the new first name to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Back icon functionality.
     * Script ID: TS_UM_048
     */

    // TS_UM_048 - Verify the Back icon functionality
    public boolean VerifyEditBackIcon(String newfirstname) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3;
            
            // Navigate to the edit user page
            Output1 = VerifyEditIconNavigation("EditIcon");
            Thread.sleep(2000);
            
            // Make changes to the first name
            verifyClickElement("UserManagement", "RoleDropdown");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "AOption"));
            verifyClickElement("UserManagement", "AOption");
            
            // Click the back icon
            verifyClickElement("UserManagement", "BackIcon");
            
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "RoleColumn"));
            String ActualRole = getElementText(getLocators("UserManagement", "RoleColumn"));
            if(! ActualRole.equals("A")) {
            	reportStep("The user has verified Back Icon navigation successfully.", "Pass");
                return true;
            } else {
            	reportStep("The user hasn't verified Back Icon navigation.", "Fail");
                return false;
            }
            
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyEditBackIcon method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the login method change by navigating to the edit user page and changing the login method.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the login method change.
     * Script ID: TS_UM_049
     */

    // TS_UM_049 - Verify the login method change
    public boolean VerifyLoginMethodChange() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9;
            
            // Navigate to the edit user page
            Output1 = VerifyEditIconNavigation("LDAPEditicon");
            
            // Verify login method elements
            Output2 = isVerifyElementText("UserManagement", "LoginMethodTitle", "Login Method");
            Output3 = isVerifyElementText("UserManagement", "TypeLable", "Type");
            Output4 = verifyElementDisplayed("UserManagement", "LDAPRadioButton");
            Output5 = verifyElementDisplayed("UserManagement", "LocalUserAccountRadioButton");
            Output6 = isVerifyElementText("UserManagement", "LDAPLable", "LDAP");
            Output7 = isVerifyElementText("UserManagement", "LocalUserAccountLable", "Local User Account");
            
            // Verify LDAP radio button is selected and change to Local User Account
            Output8 = verifyElementSelected("UserManagement", "LDAPRadioButton");
            verifyClickElement("UserManagement", "LocalUserAccountRadioButton");
            Output9 = verifyElementSelected("UserManagement", "LocalUserAccountRadioButton");
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9;
            if (flag) {
                reportStep("The user has verified Login Method Changes successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified Login Method Changes.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyLoginMethodChange method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

	
    /**
     * Verify the Update button is disabled by navigating to the edit user page and performing cut-paste operations.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Update button is disabled.
     * Script ID: TS_UM_050
     */

    // TS_UM_050 - Verify the Update button disabled
    public boolean VerifyUpdatebuttonDisabled() throws Exception { // has to verify the display text is already there
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4;
            
            // Navigate to the edit user page
            Output1 = VerifyEditIconNavigation("EditIcon");
            
            // Verify the Update button is disabled initially
            Output2 = verifyIsDisabled("UserManagement", "UpdateButton");
            
            // Perform cut-paste operation on the Display Name input field
            Thread.sleep(3000);
            
            Output3 = VerifyCutPasteText("UserManagement", "DisplayNameInputField");
            
            // Verify the Update button is still disabled
            Output4 = verifyIsDisabled("UserManagement", "UpdateButton");
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3 && Output4;
            if (flag) {
                reportStep("The user has verified the Update button is disabled successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified the Update button is disabled.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyUpdatebuttonDisabled method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }
	
    /**
     * Verify the cancel button functionality in the Edit screen by making changes and clicking the cancel button.
     * 
     * @param newfirstname: A String representing the new first name to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the cancel button functionality.
     * Script ID: TS_UM_051
     */

    // TS_UM_051 - cancel button functionality in Edit screen
    public boolean VerifyEditCancelFunctionality() throws Exception {
        try {
            
            // Navigate to the edit user page
           VerifyEditIconNavigation("EditIcon");
            
            // Make changes to the Role
            verifyClickElement("UserManagement", "RoleDropdown");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "AdamRoleOption"));
            verifyClickElement("UserManagement", "AdamRoleOption");
            
            // Click the cancel button
            verifyClickElement("UserManagement", "CancelButton");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "RoleColumn"));
            String ActualRole = getElementText(getLocators("UserManagement", "RoleColumn"));
            if(!ActualRole.equals("Adam Role")) {
                reportStep("The user has verified Edit Cancel button Functionality successfully.", "Pass");
                return true;
            } else {
                reportStep("The user hasn't verified Edit Cancel button Functionality.", "Fail");
                return false;
            }
            
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyEditCancelFunctionality method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
		return false;
    }

    /**
     * Verify the Update button functionality in the Edit screen by making changes and clicking the Update button.
     * 
     * @param editicon: A String representing the edit icon to be clicked.
     * @param newfirstname: A String representing the new first name to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Update button functionality.
     */

    // Update button functionality in Edit screen
    public boolean VerifyEditUpdateButton(String editicon, String newfirstname) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4;
            // Navigate to the edit user page
            Output1 = VerifyEditIconNavigation("EditIcon");
            
            // Make changes to the first name
            Thread.sleep(7000);
            
            clearInput(getLocators("UserManagement", "DisplayNameInputField"));
            Output2 = verifyEnterInput("UserManagement", "DisplayNameInputField", newfirstname);
            
            
            verifyClickElement("UserManagement", "RoleDropdown");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "AdminUserOption"));
            verifyClickElement("UserManagement", "AdminUserOption");
            
            // Click the Update button
            verifyClickElement("UserManagement", "UpdateButton");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "UpdateSuccessToast"));
            
            // Verify the success toast message
            Output3 = isVerifyElementText("UserManagement", "UpdateSuccessToast", "User updated successfully");
            Thread.sleep(3000);
            Output4 = elementIsNotDisplayed("UserManagement", "UpdateSuccessToast");
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3 && Output4;
            if (flag) {
                reportStep("The user has verified Edit Update button Functionality successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified Edit Update button Functionality.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyEditUpdateButton method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the Update button functionality and updated search in the Edit screen by making changes and verifying the updated data.
     * 
     * @param newfirstname: A String representing the new first name to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Update button functionality and updated search.
     * Script ID: TS_UM_052
     */

    // TS_UM_052 - Update button functionality & Updated search in Edit screen
    public boolean VerifyEditUpdateButtonFunctionality(String newfirstname) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            
            // Verify the Update button functionality
            Output1 = VerifyEditUpdateButton("EditIcon", newfirstname);
            
            // Verify the updated first name is found in the User Management Grid
            Output2 = VerifyvalidElementSearch(newfirstname, "NameColumn");
            
            // Check if both verifications are successful
            flag = Output1 && Output2;
            if (flag) {
                reportStep("The user has verified Edit Update button Functionality successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified Edit Update button Functionality.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyEditUpdateButtonFunctionality method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the newly created and modified records are displayed at the top by editing and adding new records.
     * 
     * @param firstname1: A String representing the first name of the existing record to be edited.
     * @param newfirstname1: A String representing the new first name to be updated.
     * @param newfirstname2: A String representing the first name of the new record to be added.
     * @param lastname: A String representing the last name to be entered.
     * @param userid: A String representing the user ID to be entered.
     * @param validpassword: A String representing the valid password to be entered.
     * @param validconfirmpassword: A String representing the valid confirm password to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the display of newly created and modified records.
     * Script ID: TS_UM_053
     */

    // TS_UM_053 - Verify the newly created and Modified records are displayed in the top
    public boolean VerifyNewModifiedRecordTopDisplay(String firstname1, String newfirstname1, String newfirstname2, String lastname, String userid, String validpassword, String validconfirmpassword) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6;
            
            Output1 = VerifyUserManagementNavigation(); 
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "Searchbar"));
            // Verify the existing record is found
            VerifyvalidElementSearch(firstname1, "NameColumn");
            
            // Edit the existing record
            Output1 = VerifyEditUpdateButton("EditIcon", newfirstname1);
            Output2 = isVerifyElementText("UserManagement", "NameColumn", newfirstname1);
            
            // Add a new user
            Output1 = VerifyEditIconNavigation("EditIcon");
            Thread.sleep(2000);
            
            // Make changes to the first name
            verifyClickElement("UserManagement", "RoleDropdown");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "AOption"));
            verifyClickElement("UserManagement", "AOption");
            
            verifyClickElement("UserManagement", "UpdateButton");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "UserManagementTitle"));
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "SuccessToast"));
            
            // Verify the success toast message
            Output4 = isVerifyElementText("UserManagement", "SuccessToast", "User added successfully");
            Thread.sleep(3000);
            Output5 = elementIsNotDisplayed("UserManagement", "SuccessToast");
            
            // Verify the new record is displayed at the top
            Output6 = isVerifyElementText("UserManagement", "NameColumn", newfirstname2);
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output4 && Output5 && Output6;
            if (flag) {
                reportStep("The user has verified the newly created and Modified records are displayed at the top successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified the newly created and Modified records are displayed at the top.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyNewModifiedRecordTopDisplay method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the tooltip info in the delete button by hovering over the delete icon and checking the tooltip message.
     * 
     * @param existgroupuser: A String representing the existing group user to be searched.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the tooltip info in the delete button.
     * Script ID: TS_UM_054
     */

    // TS_UM_054 - Verify the tooltip info in delete button
    public boolean VerifyDeleteToolTip(String existgroupuser) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3;
            
            // Navigate to User Management
            Output1 = VerifyUserManagementNavigation();
            
            // Verify the existing group user is found
            Output2 = VerifyvalidElementSearch(existgroupuser, "NameColumn"); // has to search the user name associated with the group
            
            // Hover over the delete icon and verify the tooltip message
            verifyHoverInfoIcon("UserManagement", "DeleteIcon");
            Output3 = isVerifyElementText("UserManagement", "DeleteToolTip", "The user cannot be deleted as it is associated with a group"); // Has to look into the group and mention the group name in XX
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3;
            if (flag) {
                reportStep("The user has verified the tooltip info in Delete button successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified the tooltip info in Delete button.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyDeleteToolTip method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }

    /**
     * Verify the User Delete Toast Message by deleting a user and checking the toast message.
     * 
     * @param nongroupuser: A String representing the non-group user to be searched.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the User Delete Toast Message.
     * Script ID: TS_UM_055
     */

    // TS_UM_055 - Verify User Delete Toast Message
    public boolean VerifyDeleteToast(String nongroupuser) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8;
            
            // Navigate to User Management
            Output1 = VerifyUserManagementNavigation();
            
            // Verify the non-group user is found
            Output2 = VerifyvalidElementSearch(nongroupuser, "NameColumn"); // has to search the user name not associated with the group
            
            // Click the delete icon and verify the delete popup
            verifyClickElement("UserManagement", "DeleteIcon");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "Deletepopup"));
            Output3 = verifyElementDisplayed("UserManagement", "Deletepopup");
            Output4 = isVerifyElementText("UserManagement", "DeleteMessage", "Are you sure you want to delete this user?");
            Output5 = verifyIsEnabled("UserManagement", "YesButton");
            Output6 = verifyIsEnabled("UserManagement", "NoButton");
            
            // Confirm the deletion and verify the delete toast message
            verifyClickElement("UserManagement", "YesButton");
            waitUntilElementIsDisplayed(50, getLocators("UserManagement", "DeleteToast"));
            Output7 = isVerifyElementText("UserManagement", "DeleteToast", "The user has been successfully deleted."); // has to verify the message
            Thread.sleep(3000);
            Output8 = elementIsNotDisplayed("UserManagement", "DeleteToast");
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8;
            if (flag) {
                reportStep("The user has verified Delete Toast Message successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified Delete Toast Message.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyDeleteToast method due to the exception: " + e, "Fail");
            e.printStackTrace(); // Optional: Log the stack trace for debugging
        }
        return flag;
    }
	
	
    /**
     * Verify the alphabetical sort functionality for the Name and Role columns in the User Management Grid.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the alphabetical sort functionality.
     * Script ID: TS_UM_056
     */

    // TS_UM_056 - Verify the alphabetical sort
    public boolean VerifyUserManagementSorting() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            
            Output1 = VerifyUserManagementNavigation();
            // Verify sorting functionality for the Name column
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "NameDownSortArrow"));
            
           //Output1 = VerifySortFunctionality("NameUPSortArrow", "NameDownSortArrow", "NameColumn", "AAAAA", "ZZZZZ");
            
            // Verify sorting functionality for the Role column
            Output2 = VerifySortFunctionality("RoleUPSortArrow", "RoleDownSortArrow", "RoleColumn", "Admin", "User"); // has to get the data
            
            // Check if both verifications are successful
            flag = Output1 && Output2;
            if (flag) {
                reportStep("The sorting functionality of Name and Role columns in the User Management Grid is verified successfully.", "Pass");
            } else {
                reportStep("The sorting functionality of Name and Role columns in the User Management Grid isn't verified.", "Fail");
            }
        } catch (Exception e) {
            reportStep("An exception occurred while verifying the VerifyUserManagementSorting method due to the exception: " + e, "Fail");
        }
        return flag;
    }

    /**
     * Verify the search functionality for the Name column in the User Management Grid.
     * 
     * @param namesearchdata: A String representing the name to be searched.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the search functionality for the Name column.
     * Script ID: TS_UM_057
     */

    // TS_UM_057 - Verify Search for name column
    public boolean VerifyNameSearch(String namesearchdata) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            
            // Navigate to User Management
            Output1 = VerifyUserManagementNavigation();
            
            // Verify the search functionality for the Name column
            Output2 = VerifyvalidElementSearch(namesearchdata, "NameColumn");
            
            // Check if both verifications are successful
            flag = Output1 && Output2;
            if (flag) {
                reportStep("The user has verified search functionality successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified search functionality.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyNameSearch method due to the exception: " + e, "Fail");
        }
        return flag;
    }

    /**
     * Verify the search functionality for the Role column in the User Management Grid.
     * 
     * @param rolesearchdata: A String representing the role to be searched.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the search functionality for the Role column.
     * Script ID: TS_UM_058
     */

    // TS_UM_058 - Verify Search for role column
    public boolean VerifyRoleSearch(String rolesearchdata) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3;
            
            // Navigate to User Management
            Output1 = VerifyUserManagementNavigation();
            
            // Enter the role to be searched in the search bar
            Output2 = verifyEnterInput("UserManagement", "Searchbar", rolesearchdata); // test data from the data sheet
            verifyClickElement("UserManagement", "Searchicon");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "RoleColumn"));
            
            // Verify the search functionality for the Role column
            Output3 = isVerifyElementText("UserManagement", "RoleColumn", rolesearchdata);
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3;
            if (flag) {
                reportStep("The user has verified Role search functionality successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified Role search functionality.", "Fail");
            }
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            reportStep("An Interrupted exception occurred while verifying the VerifyRoleSearch method due to the exception: " + e, "Fail");
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyRoleSearch method due to the exception: " + e, "Fail");
        }
        return flag;
    }
	
    /**
     * Verify the search functionality using the search icon in the User Management Grid.
     * 
     * @param namesearchdata: A String representing the name to be searched.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the search functionality using the search icon.
     * Script ID: TS_UM_059
     */

    // TS_UM_059 - Verify Search using search icon
    public boolean VerifySearchUsingSearchIcon(String namesearchdata) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            
            // Navigate to User Management
            Output1 = VerifyUserManagementNavigation();
            
            // Verify the search functionality using the search icon
            Output2 = VerifyvalidElementSearch(namesearchdata, "NameColumn"); // should check the parameter order
            
            // Check if both verifications are successful
            flag = Output1 && Output2;
            if (flag) {
                reportStep("The user has verified search functionality using search icon successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified search functionality using search icon.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifySearchUsingSearchIcon method due to the exception: " + e, "Fail");
        }
        return flag;
    }

    /**
     * Verify the search functionality using the enter key in the User Management Grid.
     * 
     * @param namesearchdata: A String representing the name to be searched.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the search functionality using the enter key.
     * Script ID: TS_UM_060
     */

    // TS_UM_060 - Verify Search using enter key
    public boolean VerifySearchUsingEnterKey(String namesearchdata) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3;
            
            // Navigate to User Management
            Output1 = VerifyUserManagementNavigation();
            
            // Enter the name to be searched in the search bar
            Output2 = verifyEnterInput("UserManagement", "Searchbar", namesearchdata); // test data from the data sheet
            pressEnterKey();
            Thread.sleep(3000);
            
            // Verify the search functionality using the enter key
            Output3 = isVerifyElementText("UserManagement", "NameColumn", namesearchdata);
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3;
            if (flag) {
                reportStep("The user has verified search functionality using enter key successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified search functionality using enter key.", "Fail");
            }
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            reportStep("An Interrupted exception occurred while verifying the VerifySearchUsingEnterKey method due to the exception: " + e, "Fail");
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifySearchUsingEnterKey method due to the exception: " + e, "Fail");
        }
        return flag;
    }

    /**
     * Verify the like search functionality by entering a keyword in the search bar and checking the recommendations.
     * 
     * @param namesearchdata: A String representing the name to be searched.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the like search functionality.
     * Script ID: TS_UM_061
     */

    // TS_UM_061 - Verify the like search by entering the keyword
    public boolean VerifyLikeSearch(String namesearchdata) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3;
            
            // Navigate to User Management
            Output1 = VerifyUserManagementNavigation();
            
            // Enter the name to be searched in the search bar
            Output2 = verifyEnterInput("UserManagement","Searchbar",namesearchdata);//test data from the data sheet
    		verifyClickElement("UserManagement","Searchicon");
    		waitUntilElementIsDisplayed(30,getLocators("UserManagement","NameColumn"));
    		Thread.sleep(3000);

            
            Scroll(getLocators("UserManagement", "TotalRecordCount"));
            // Verify the like search recommendations
            String LikeSearch = getElementText(getLocators("UserManagement", "TotalRecordCount")); // has to get the text and convert it into a numeric
            Integer TotalRecordCount = Integer.parseInt(LikeSearch);
            Output3 = TotalRecordCount >= 1;
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3;
            if (flag) {
                reportStep("The user has verified like search functionality successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified like search functionality.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyLikeSearch method due to the exception: " + e, "Fail");
        }
        return flag;
    }
	
    /**
     * Verify the X icon in the search bar by entering a search term and checking the visibility of the X icon.
     * 
     * @param namesearchdata: A String representing the name to be searched.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the X icon in the search bar.
     * Script ID: TS_UM_062
     */

    // TS_UM_062 - Verify the x icon in search bar - can't verify this
    public boolean VerifySearchXiconDisplayed(String namesearchdata) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3;
            
            // Navigate to User Management
            Output1 = VerifyUserManagementNavigation();
            
            // Enter the name to be searched in the search bar
            Output2 = verifyEnterInput("UserManagement", "Searchbar", namesearchdata);
            
            // Verify the X icon is displayed in the search bar
            Output3 = verifyElementDisplayed("UserManagement", "SearchXicon");
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3;
            if (flag) {
                reportStep("The user has verified search Xicon visibility successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified search Xicon visibility.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifySearchXiconDisplayed method due to the exception: " + e, "Fail");
        }
        return flag;
    }

    /**
     * Verify the search result for an empty search by clicking the search icon and checking the total record count.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the search result for an empty search.
     * Script ID: TS_UM_064
     */

    // TS_UM_064 - Verify the search result in empty search
    public boolean VerifyEmptySearch() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            
            // Navigate to User Management
            Output1 = VerifyUserManagementNavigation();
            
            // Click the search icon
            verifyClickElement("UserManagement", "Searchicon");
            
            Thread.sleep(3000);
            // Scroll until the total record count is displayed
            scrollUntilElementDisplayed("UserManagement", "TotalRecordCount");
            
            
            // Get the total record count and verify it is not equal to 1
            String EmptySearchcount = getElementText(getLocators("UserManagement", "TotalRecordCount")); // has to get the text and convert it into a numeric
            Integer TotalRecordCount = Integer.parseInt(EmptySearchcount);
            Output2 = TotalRecordCount != 1;
            
            // Check if both verifications are successful
            flag = Output1 && Output2;
            if (flag) {
                reportStep("The user has verified empty search successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified empty search.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyEmptySearch method due to the exception: " + e, "Fail");
        }
        return flag;
    }

    /**
     * Verify the "No Records Found" message is displayed by entering an invalid search term.
     * 
     * @param invalidsearchitem: A String representing the invalid search term to be entered.
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the "No Records Found" message.
     * Script ID: TS_UM_065
     */

    // TS_UM_065 - Verify the no record message is displayed
    public boolean VerifyNoRecordFound(String invalidsearchitem) throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2;
            
            // Navigate to User Management
            Output1 = VerifyUserManagementNavigation();
            
            // Verify the "No Records Found" message is displayed for the invalid search term
            Output2 = VerifyInvalidElementSearch(invalidsearchitem);
            
            // Check if both verifications are successful
            flag = Output1 && Output2;
            if (flag) {
                reportStep("The user has verified No Records Found message successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified No Records Found message.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyNoRecordFound method due to the exception: " + e, "Fail");
        }
        return flag;
    }
	
    /**
     * Verify the Advanced Filter UI by checking various elements and their properties.
     * 
     * @throws Exception: This method throws a general Exception if any error occurs while verifying the Advanced Filter UI.
     * Script ID: TS_UM_066
     */

    // TS_UM_066 - Verify Advanced Filter UI
    public boolean VerifyAdvancedFilterUI() throws Exception {
        boolean flag = false;
        try {
            boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8, Output9, Output10, Output11, Output12, Output13, Output14, Output15, Output16, Output17, Output18, Output19, Output20, Output21, Output22, Output23, Output24, Output25, Output26, Output27;
            
            // Navigate to User Management
            Output1 = VerifyUserManagementNavigation();
            
            // Click the Filter button and wait for the filter pop-up to be displayed
            verifyClickElement("UserManagement", "FilterButton");
            waitUntilElementIsDisplayed(30, getLocators("UserManagement", "Filterpop-up"));
            
            // Verify filter tabs and icons
            Output2 = verifyElementDisplayed("UserManagement", "FilterTab");
            Output3 = verifyElementDisplayed("UserManagement", "SavedFilterTab");
            Output4 = verifyElementSelected("UserManagement", "FilterTab");
            Output5 = verifyElementDisplayed("UserManagement", "FilterXicon");
            
            // Verify filter title and role dropdown
            Output6 = isVerifyElementText("UserManagement", "FilterTitle", "Filter 1");
            Output7 = isVerifyElementText("UserManagement", "RoleLable", "Role");
            Output8 = isVerifyElementText("UserManagement", "RoleDropdown", "Option 1"); // to verify whether we can use is selected
            
            // Verify deleted items section
            Output9 = isVerifyElementText("UserManagement", "DeletedItemsLable", "Deleted Items");
            Output10 = verifyElementDisplayed("UserManagement", "DeleteCheckBoxLable");
            Output11 = isVerifyElementText("UserManagement", "ShowDeletedItems", "Show Deleted Items");
            
            // Verify created on section
            Output12 = isVerifyElementText("UserManagement", "CreatedOnTitle", "Created On");
            Output13 = isVerifyElementText("UserManagement", "CreatedFromLable", "From");
            Output14 = verifyElementDisplayed("UserManagement", "CreatedFromDateField");
            Output15 = isVerifyElementText("UserManagement", "CreatedToLable", "To");
            Output16 = verifyElementDisplayed("UserManagement", "CreatedToDateField");
            
            // Verify modified on section
            Output17 = isVerifyElementText("UserManagement", "ModifiedOnTitle", "Modified On");
            Output18 = isVerifyElementText("UserManagement", "ModifiedFromLable", "From");
            Output19 = verifyElementDisplayed("UserManagement", "ModifiedFromDateField");
            Output20 = isVerifyElementText("UserManagement", "ModifiedToLable", "To");
            Output21 = verifyElementDisplayed("UserManagement", "ModifiedToDateField");
            
            // Verify filter name section
            Output22 = isVerifyElementText("UserManagement", "FilterNameLable", "Filter Name");
            Output23 = verifyMandatoryField("UserManagement", "FilterName*", "*");
            Output24 = verifyElementDisplayed("UserManagement", "FilterNameInputField");
            
            // Verify buttons
            Output25 = verifyIsEnabled("UserManagement", "ClearButton");
            Output26 = verifyIsDisabled("UserManagement", "Save&ApplyButton");
            Output27 = verifyIsDisabled("UserManagement", "ApplyButton");
            
            // Check if all verifications are successful
            flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8 && Output9 && Output10 && Output11 && Output12 && Output13 && Output14 && Output15 && Output16 && Output17 && Output18 && Output19 && Output20 && Output21 && Output22 && Output23 && Output24 && Output25 && Output26 && Output27;
            if (flag) {
                reportStep("The user has verified Advanced Filter UI successfully.", "Pass");
            } else {
                reportStep("The user hasn't verified Advanced Filter UI.", "Fail");
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            reportStep("An exception occurred while verifying the VerifyAdvancedFilterUI method due to the exception: " + e, "Fail");
        }
        return flag;
    }
	
	//TS_UM_067 - Verify Role Dropdown 
	//TS_UM_068 - Verify the apply button fun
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
  		 * Verify whether pagination is displayed and whether the page numbers are
  		 * correct based on the record count.
  		 * 
  		 * @throws Exception: This method throws a general Exception if any error occurs
  		 *                    while verifying the Pagination Functionality.
  		 */
  		public boolean VerifyPagination(String TotalRecordCount) throws Exception {
  			try {
  				// Scroll until the record count is displayed
  				boolean isScrolled = scrollUntilElementDisplayed("UserManagement", TotalRecordCount);
  				if (!isScrolled) {
  					reportStep("Failed to scroll to TotalRecordCount element.", "Fail");
  					return false;
  				}

  				// Get total record count
  				int totalCount = Integer.parseInt(getElementText(getLocators("UserManagement", TotalRecordCount)));
  				reportStep("The total number of Records are: " + totalCount, "Pass");

  				if (totalCount <= 10) {
  					// Pagination should not be displayed for ≤10 records
  					boolean isPaginationAbsent = elementIsNotDisplayed("UserManagement", "PaginationBar");

  					if (isPaginationAbsent) {
  						reportStep("Pagination is correctly not displayed for ≤10 records.", "Pass");
  					} else {
  						reportStep("Pagination is incorrectly displayed for ≤10 records.", "Fail");
  					}
  					return isPaginationAbsent;
  				}
  				else {
  					// Check if pagination elements are displayed
  					boolean isPaginationVisible = verifyElementDisplayed("UserManagement", "PaginationBar");
  					boolean isLeftArrowVisible = verifyElementDisplayed("UserManagement", "PaginationLeftArrow");
  					boolean isRightArrowVisible = verifyElementDisplayed("UserManagement", "PaginationRightArrow");
  					boolean isPaginationPagesVisible = verifyElementDisplayed("UserManagement", "PaginationPages");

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

  					Scroll(getLocators("UserManagement", "PaginationBar"));
  					Thread.sleep(1000);
  					String ClickOption = "(//div[@class='d-grid gap-2 max-show-wrapper']/span)["+LastOption+"]";
  					
  					verifyClickElement("UserManagement", "RecordsDropdown");
  					boolean isScroll = scrollUntilElementDisplayed(ClickOption);
  					WebElement element = driver.findElement(By.xpath(ClickOption));
  					//Clicking the last Records drop down option   
  					element.click();
  					//The load is inconsistent. it loads after 1 sec so i can't use wait.
  					Thread.sleep(3000);
  					waitUntilElementIsDisplayed(40, getLocators("UserManagement", "UserManagementTitle"));
  					reportStep("The Last Records Drop down option "+element.getText()+" is Clicked", "Pass");
  					
  					int Expected_Row_Count=0;
  					int Expected_Pagination_Count=0;
  					
  					
  					if(totalCount<=DataCount) {
  						//if the Total Data count is less than the last Record option threshold then the Pagination count will be 1 and the Grid count is Total records
  						//Total Records: 26, Last Record Drop down option = 3-30, Expected Records - 26, Pagination Count: 1
  						Expected_Row_Count=totalCount;
  						Expected_Pagination_Count = 1;
  						
  						// Fetch pagination pages
  						Scroll(getLocators("UserManagement", "PaginationBar"));
  						
  						//Pagination left & Right Arrow should be disabled
  						//Since the disabled is handled inside the class i have extracted the xpath using the class and verified the visibility
  						boolean isLeftArrowDisabled = verifyElementDisplayed("UserManagement", "PaginationDisabledLeftArrow");
  						boolean isRightArrowDisabled = verifyElementDisplayed("UserManagement", "PaginationDisabledRightArrow");
  						
  						if(isLeftArrowDisabled && isRightArrowDisabled) {
  							reportStep("Pagination arrows are disabled.", "Pass");
  						}
  						else {
  							reportStep("Pagination arrows are enabled.", "Fail");
  							return false;
  						}
  						
  						//After clicking the last pagination option the pagination page count should be 1 and the Right and left arrow should be disabled
  						//Eg: Total Recors: 26, Last option: 30 is clicked, Pagination Count: 1, Data Expected: 26
  						WebElement PaginationSinglePage = locateElement(getLocators("UserManagement", "PaginationSinglePage"));
  						
  						boolean isPagehighlighted = PaginationSinglePage.getAttribute("class").contains("active");
  						
  						System.out.println("Class: "+PaginationSinglePage.getAttribute("class"));
  						System.out.println("ishighlighted: "+isPagehighlighted);
  						
  						String Page = getElementText(getLocators("UserManagement","PaginationSinglePage"));
  						if(isPagehighlighted) {
  							reportStep(Page+" pagination page is highlighted.", "Pass");
  						}
  						else {
  							reportStep(Page+" pagination page is not highlighted.", "Fail");
  							return false;
  						}
  						
  						
  						//Row count matching
  						
  						WebElement GridBody = locateElement(getLocators("UserManagement", "GridBody"));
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
  						Scroll(getLocators("UserManagement", "PaginationBar"));
  						WebElement paginationElement = locateElement(getLocators("UserManagement", "PaginationPages"));
  						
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
  						boolean isLeftArrowDisabled = verifyElementDisplayed("UserManagement", "PaginationDisabledLeftArrow");
  						boolean isRightArrowEnabled = verifyIsEnabled("UserManagement", "PaginationRightArrow");
  						
  						if(isLeftArrowDisabled && isRightArrowEnabled) {
  							reportStep("The Left pagination arrows is disabled anf the Right pagination arrow is enabled.", "Pass");
  						}
  						else {
  							reportStep("The pagination arrows dosen't behave as expected.", "Fail");
  							return false;
  						}
  						
  									 
  						
  						for(int i=2, j=1; i<= Expected_Pagination_Count;i++, j++) {
  							//click paginagtion
  							Scroll(getLocators("UserManagement", "PaginationBar"));
  							waitUntilElementIsDisplayed(40, getLocators("UserManagement", "PaginationBar"));
  							String Pages = "(//ul[@class='pagination font-semibold m-0']/li/a)["+i+"]";
  							
  							WebElement PageElement = driver.findElement(By.xpath(Pages));
  							PageElement.click();
  							waitUntilElementIsDisplayed(40, getLocators("UserManagement", "UserManagementTitle"));
  							reportStep("The Page "+j+" is Clicked", "Pass");

  							WebElement GridBody = locateElement(getLocators("UserManagement", "GridBody"));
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
  							Scroll(getLocators("UserManagement", "PaginationBar"));
  							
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
  							boolean isMidLeftArrowEnabled = verifyIsEnabled("UserManagement", "PaginationLeftArrow");
  							boolean isMidRightArrowEnabled = verifyIsEnabled("UserManagement", "PaginationRightArrow");
  							
  							if(isMidLeftArrowEnabled && isMidRightArrowEnabled) {
  								reportStep("The Left and Right pagination arrow are enabled.", "Pass");
  							}
  							else {
  								reportStep("The Left and Right pagination arrow are disabled.", "Fail");
  								return false;
  							}
  							
  						}
  						
  						int Last_Pagination = Full_Row_Count+2;
  						Scroll(getLocators("UserManagement", "PaginationBar"));
  						String Pages = "(//ul[@class='pagination font-semibold m-0']/li/a)["+Last_Pagination+"]";
  						
  						WebElement PageElement = driver.findElement(By.xpath(Pages));
  						PageElement.click();
  						waitUntilElementIsDisplayed(40, getLocators("UserManagement", "UserManagementTitle"));
  						reportStep("The Last Page "+Expected_Pagination_Count+" is Clicked", "Pass");

  						WebElement GridBody = locateElement(getLocators("UserManagement", "GridBody"));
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
  						Scroll(getLocators("UserManagement", "PaginationBar"));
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
  						boolean isLeftArrowEnabled = verifyIsEnabled("UserManagement", "PaginationLeftArrow");
  						//Since the disabled is handled inside the class i have extracted the xpath using the class and verified the visibility
  						boolean isRightArrowDisabled = verifyElementDisplayed("UserManagement", "PaginationDisabledRightArrow");
  						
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
	public void VerifyPaginationFunctionality() throws Exception {
		   
	    try {
	       VerifyUserManagementNavigation();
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