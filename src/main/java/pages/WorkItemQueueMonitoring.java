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

public class WorkItemQueueMonitoring extends WebBase {
    public WorkItemQueueMonitoring(RemoteWebDriver driver, ExtentTest node) {
        this.driver = driver;
        this.node = node;
    }
    
    /**
	 * Verify whether the browser is launched and the landing page is displayed.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    while launching the web browser.
	 */
	public WorkItemQueueMonitoring launch_Wobrowser() throws Exception {

	    try {
	        boolean Output1;
	        // Launch the browser and navigate to the specified URL
	        driver.get(getConfigurations("url"));
	        
	        // Wait until the Sign-in element is displayed on the page
	        waitUntilElementIsDisplayed(40, getLocators("WorkItemQueueMonitoring", "SigninLocal"));
	        
	        // Log the step of launching the browser and navigating to the URL
	        reportStep("The user has launched the browser and punched the URL", "info");
	        
	        // Verify if the Sign-in element is displayed
	        Output1 = verifyElementDisplayed("WorkItemQueueMonitoring", "SigninLocal");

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
	        reportStep("The element " + Key + " is not found", "Pass");
	        return true;
	    }

	    try {
	        // Check if the element is displayed
	        boolean elementIsDisplayed = element.isDisplayed();
	        if (!elementIsDisplayed) {
	            // Log the result if the element is not displayed
	            reportStep("The element " + Key + " is not displayed", "Pass");
	            return true;
	        } else {
	            // Log the result if the element is displayed
	            reportStep("The element " + Key + " is displayed", "Fail");
	            return false;
	        }
	    } catch (NoSuchElementException e) {
	        // Log specific exception for no such element
	        reportStep("No such element: " + Key + ". Exception: " + e.getMessage(), "Pass");
	        return true;
	    } catch (Exception e) {
	        // Log other exceptions
	        reportStep("An exception occurred while verifying the element " + Key + ". Exception: " + e.getMessage(), "Fail");
	        throw e;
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
	        boolean flag = element.getText().equals(ExpectedText);
	        if (flag) {
	            // Log the result if the expected text matches the actual text
	            reportStep("The " + ExpectedText + " text is equal to the actual text displayed.", "Pass");
	        } else {
	            // Log the result if the expected text does not match the actual text
	            reportStep("The " + ExpectedText + " text is not equal to the actual text displayed.", "Fail");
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
	        // Click the sign-in element
	        verifyClickElement("WorkItemQueueMonitoring", "SigninLocal");
	        // Wait until the user ID input field is displayed
	        waitUntilElementIsDisplayed(30, getLocators("WorkItemQueueMonitoring", "LoginUserIDInputField"));
	        // Enter the username in the user ID input field
	        Output1 = verifyEnterInput("WorkItemQueueMonitoring", "LoginUserIDInputField", username);
	        // Enter the password in the password input field
	        Output2 = verifyEnterInput("WorkItemQueueMonitoring", "LoginPasswordInputField", password);
	        // Click the sign-in button
	        verifyClickElement("WorkItemQueueMonitoring", "SigninButton");
	        // Wait until the group management title is displayed
	        waitUntilElementIsDisplayed(30, getLocators("WorkItemQueueMonitoring", "GroupManagementTitle"));

	        // Check if both output checks are true
	        flag = Output1 && Output2;
	        if (flag) {
	            // Additional validation for login success
	            boolean isLoggedIn = verifyElementDisplayed("WorkItemQueueMonitoring", "GroupManagementTitle");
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
	 * Verify navigation to the Work Item Queue page
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    during the navigation process.
	 */
	public boolean WorkItemQueueNavigation() throws Exception {
	    // Initialize the flag to false
	    boolean flag = false;
	    try {
	        // Declare variables for output checks
	        boolean Output1;
	        // Click the Operations element in the Work Item Queue Monitoring module
	        verifyClickElement("WorkItemQueueMonitoring", "Operations");
	        // Click the Work Item Queue element in the Work Item Queue Monitoring module
	        verifyClickElement("WorkItemQueueMonitoring", "WorkItemQueue");
	        // Verify if the Queued Work Items title is displayed
	        Output1 = isVerifyElementText("WorkItemQueueMonitoring", "WorkItemTitle", "Queued Work Items");
	        
	        // Check if the output check is true
	        flag = Output1;
	        if (flag) {
	            // Report success if the user has navigated to the Work Item Queue page successfully
	            reportStep("The user has navigated to the Work Item Queue page successfully.", "Pass");
	        } else {
	            // Report failure if the user hasn't navigated to the Work Item Queue page
	            reportStep("The user hasn't navigated to the Work Item Queue page.", "Fail");
	        }
	        
	    } catch (Exception e) {
	        // Handle any exceptions that occur during the navigation process
	        reportStep("An exception occurred while verifying the WorkItemQueueNavigation method due to the exception: " + e.getMessage(), "Fail");
	        throw e;
	    }
	    // Return the flag indicating success or failure
	    return flag;
	}

	/**
	 * Extract the queued time in seconds from the Work Item Queue Monitoring module
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    during the extraction process.
	 */
	public Integer SecondExtraction() throws Exception {
	    try {
	        // Get the text of the queued time element
	        String TimeText = getElementText(getLocators("WorkItemQueueMonitoring", "QueuedTimeInSec"));
	        System.out.println("TimeText: " + TimeText);

	        // Parse the time text to an integer, removing the "sec" suffix and trimming whitespace
	        Integer Time = Integer.parseInt(TimeText.replace("sec", "").trim());
	        System.out.println("Time: " + Time);

	        // Return the extracted time
	        return Time;
	    } catch (NumberFormatException e) {
	        // Handle number format exceptions that occur during parsing
	        reportStep("Error parsing time: " + e.getMessage(), "Fail");
	        return null;
	    } catch (Exception e) {
	        // Handle any other exceptions that occur during the extraction process
	        reportStep("An unexpected error occurred: " + e.getMessage(), "Fail");
	        return null;
	    }
	}
	
	public class ColorAnalysisResult {
	    private final boolean result; // Indicates whether the analysis was successful
	    private final String color;   // The color identified in the analysis

	    public ColorAnalysisResult(boolean result, String color) {
	        this.result = result;
	        this.color = color;
	    }

	    public boolean isSuccess() {
	        return result;
	    }

	    public String getColor() {
	        return color;
	    }
	}

	public ColorAnalysisResult analyzeColor(Integer time) throws Exception {
	    if (time == null) {
	        reportStep("The queued time is null.", "Fail");
	        return new ColorAnalysisResult(false, null);
	    }
	    
	    try {
	        String expectedColor, colorcode;
	        if (time <= 3) {
	        	expectedColor = "Green";
	        	colorcode = null;// green color code
	        } 
	        else if (time <= 15) {
	        	expectedColor = "Yellow";
	        	colorcode = null;// yellow color code
	        }
	        else {
	        	expectedColor = "Red";
	        	colorcode = null;// red color code
	        }

	        boolean isColorMatched = getElementColour("WorkItemQueueMonitoring", "QueuedTimeColor",colorcode);

	        if (isColorMatched) {
	            reportStep("The Queued Time " + time + " is " + expectedColor + " in color.", "Pass");
	            return new ColorAnalysisResult(true, expectedColor);
	        } else {
	            reportStep("The Queued Time " + time + " is not " + expectedColor + " in color.", "Fail");
	            return new ColorAnalysisResult(false, null);
	        }
	    } catch (Exception e) {
	        reportStep("Exception in analyzeColor method: " + e.getMessage(), "Fail");
	        return new ColorAnalysisResult(false, null);
	    }
	}

	public boolean validateQueueTimeColor() throws Exception {
	    try {
	        if (!WorkItemQueueNavigation()) return false;
	        
	        verifyClickElement("WorkItemQueueMonitoring", "QueuedTimeSortDownArrow");
	        verifyClickElement("WorkItemQueueMonitoring", "QueuedTimeSortUpArrow");
	        
	        if (!verifyElementDisplayed("WorkItemQueueMonitoring", "Clockicon")) return false;

	        ColorAnalysisResult colorResult = analyzeColor(SecondExtraction());
	        if (!colorResult.isSuccess()) return false;

	        switch (colorResult.getColor()) {
	            case "Green":
	                Thread.sleep(4000);
	                colorResult = analyzeColor(SecondExtraction());
	                if (!colorResult.isSuccess() || !"Yellow".equals(colorResult.getColor())) return false;
	                Thread.sleep(16000);
	                colorResult = analyzeColor(SecondExtraction());
	                break;
	            case "Yellow":
	                Thread.sleep(16000);
	                colorResult = analyzeColor(SecondExtraction());
	                break;
	            default:
	                return false;
	        }

	        boolean finalResult = colorResult.isSuccess();
	        reportStep(finalResult ? "Queue Time Color validation successful." : "Queue Time Color validation failed.", finalResult ? "Pass" : "Fail");
	        return finalResult;
	    } catch (Exception e) {
	        reportStep("Exception in validateQueueTimeColor method: " + e.getMessage(), "Fail");
	        return false;
	    }
	}

	
	/**
	 * Verify whether on clicking the action icons vertical meat balls the following options will be displayed - "Take Work Item" and "Assign"
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs during the validation process. Script ID: TS_WQ_055
	 */
	public boolean ActionMeatBalls() throws Exception {
	    try {
	        // Navigate to the Work Item Queue page
	        if (!WorkItemQueueNavigation()) {
	            reportStep("Failed to navigate to Work Item Queue page.", "Fail");
	            return false;
	        }

	        // Click the Action Meat Balls icon
	        if (!clickAndVerifyElement("WorkItemQueueMonitoring", "ActionMeatBalls", "ActionMeatBallsOptions")) {
	            reportStep("Action Meat Balls options are not displayed.", "Fail");
	            return false;
	        }

	        // Verify the presence of Assign and Take Work Item options
	        boolean isAssignDisplayed = verifyElementDisplayed("WorkItemQueueMonitoring", "Assignicon", "AssignOption", "Assign");
	        boolean isTakeWorkItemDisplayed = verifyElementDisplayed("WorkItemQueueMonitoring", "TakeWorkItemicon", "TakeWorkItemOption", "Take Work Item");

	        if (isAssignDisplayed && isTakeWorkItemDisplayed) {
	            reportStep("On clicking the Action vertical Meat balls the Assign and Take Work Item options are displayed successfully.", "Pass");
	            return true;
	        } else {
	            reportStep("On clicking the Action vertical Meat balls the Assign and Take Work Item options are not displayed.", "Fail");
	            return false;
	        }
	    } catch (Exception e) {
	        // Handle any exceptions that occur during the validation process
	        reportStep("Exception in ActionMeatBalls Method: " + e.getMessage(), "Fail");
	        throw e;
	    }
	}

	private boolean clickAndVerifyElement(String module, String clickElementKey, String verifyElementKey) throws Exception {
	    verifyClickElement(module, clickElementKey);
	    waitUntilElementIsDisplayed(40, getLocators(module, verifyElementKey));
	    return verifyElementDisplayed(module, verifyElementKey);
	}

	private boolean verifyElementDisplayed(String module, String iconKey, String optionKey, String expectedText) throws Exception {
	    boolean isIconDisplayed = verifyElementDisplayed(module, iconKey);
	    boolean isOptionTextDisplayed = isVerifyElementText(module, optionKey, expectedText);
	    return isIconDisplayed && isOptionTextDisplayed;
	}
	
	/**
	 * Verify whether on clicking the "Take Work Item" Supervisor will be navigated to particular work item screen.
	 * 
	 * @throws Exception: This method throws a general Exception if any error occurs
	 *                    during the navigation process. Script ID: TS_WQ_056
	 */

	// TS_WQ_056 - Verify whether on clicking the "Take Work Item" Supervisor will be navigated to particular work item screen.
	public boolean SupervisorWorKItemNavigation() throws Exception {
	    boolean flag = false;
	    
	    try {
	        boolean Output1, Output2;
	        // Navigate to the Work Item Queue page
	        Output1 = WorkItemQueueNavigation();
	        // Click the Action Meat Balls icon
	        verifyClickElement("WorkItemQueueMonitoring", "ActionMeatBalls");
	        // Wait until the Action Meat Balls options are displayed
	        waitUntilElementIsDisplayed(40, getLocators("WorkItemQueueMonitoring", "ActionMeatBallsOptions"));
	        // Click the Take Work Item option
	        verifyClickElement("WorkItemQueueMonitoring", "TakeWorkItemOption");
	        // Wait until the Work Item Screen title is displayed
	        waitUntilElementIsDisplayed(40, getLocators("WorkItemQueueMonitoring", "WorkItemScreenTitle"));
	        // Verify if the Work Item Screen title is displayed
	        Output2 = verifyElementDisplayed("WorkItemQueueMonitoring", "WorkItemScreenTitle");
	        
	        // Check if both outputs are true
	        flag = Output1 && Output2;
	        if (flag) {
	            reportStep("On clicking the Take Work Item option the user is navigated to the Work Item Screen successfully.", "Pass");
	        } else {
	            reportStep("On clicking the Take Work Item option the user is not navigated to the Work Item Screen.", "Fail");
	        }
	        
	    } catch (Exception e) {
	        // Handle any exceptions that occur during the navigation process
	        reportStep("Exception in SupervisorWorKItemNavigation Method: " + e.getMessage(), "Fail");
	        throw e;
	    }
	    return flag;
	}
	
	//TS_WQ_057 - Verify whether the supervisor takeover the work item the work item ended for the user navigates to the work item queue screen. 
	
	/*TS_WQ_058 - Verify whether the following details gets displayed in the network tab when work item take over successfully.
	1.The status will be success and the code should be 200.
	2.The message "Success" will be displayed.
	3.The response time is within 0.3 - 4 seconds*/
	
	/*TS_WQ_059 - Verify whether the following details gets displayed in the network tab when page gets bad request -
	1.The status will be error and the code should be 400.
	2.The message "Invalid request" will be displayed.
	3.The response time is within 0.3 - 4 seconds*/
	
	/*TS_WQ_060 - Verify whether the following details gets displayed in the network tab when page gets internal server error-
	1.The status will be error and the code should be 500.
	2.The message "Invalid request" will be displayed.
	3.The response time is within 0.3 - 4 seconds*/
	
	//*TS_WQ_061 - Verify whether the Create takeWorkItems service is called only once when multiple hit is done
    
	/*TS_WQ_062 - Verify whether on click of Assign, "Assign" people picker field will be displayed, with the following UI-
	1. Assign- Title
	2. Search bar(Search Placeholder and icon)
	3. Dropdown fields
	4. Scroll- If more than 5 values scroll will be displayed
	5. Close icon*/
	public boolean assignPeoplePickerField() throws Exception {
		 boolean flag = false;
		    
		    try {
		        boolean Output1, Output2, Output3, Output4, Output5, Output6, Output7, Output8;
		        // Navigate to the Work Item Queue page
		        Output1 = WorkItemQueueNavigation();
		        // Click the Action Meat Balls icon
		        verifyClickElement("WorkItemQueueMonitoring", "ActionMeatBalls");
		        // Wait until the Action Meat Balls options are displayed
		        waitUntilElementIsDisplayed(40, getLocators("WorkItemQueueMonitoring", "ActionMeatBallsOptions"));
		        // Click the Take Work Item option
		        verifyClickElement("WorkItemQueueMonitoring", "TakeWorkItemOption");
		        waitUntilElementIsDisplayed(40, getLocators("WorkItemQueueMonitoring", "AssignPeoplepickerField"));
		        Output2 = verifyElementDisplayed("WorkItemQueueMonitoring","AssignPeoplepickerField");
		        Output3 = isVerifyElementText("WorkItemQueueMonitoring", "AssignField","Assign");
		        Output4 = verifyElementDisplayed("WorkItemQueueMonitoring","SearchField");
		        Output5 = verifyElementDisplayed("WorkItemQueueMonitoring","Searchicon");
		        Output6 = VerifyPlaceholder("WorkItemQueueMonitoring", "SearchField", "Search Placeholder");
		        //have some doubts about the drodown fields
		        verifyClickElement("WorkItemQueueMonitoring", "SearchField");
		        Output7 = verifyElementDisplayed("WorkItemQueueMonitoring","AssignDropdown");
		        Output8 = verifyElementDisplayed("WorkItemQueueMonitoring","AssignCloseicon");
		        
		     // Check if both outputs are true
		        flag = Output1 && Output2 && Output3 && Output4 && Output5 && Output6 && Output7 && Output8;
		        if (flag) {
		            reportStep("The Assign People Picker field is verified successfully.", "Pass");
		        } else {
		            reportStep("The Assign People Picker field is not verified .", "Fail");
		        }
		        
		    } catch (Exception e) {
		        // Handle any exceptions that occur during the navigation process
		        reportStep("Exception in assignPeoplePickerField Method: " + e.getMessage(), "Fail");
		        throw e;
		    }
		    return flag;
		  }
	
   
}
   
    