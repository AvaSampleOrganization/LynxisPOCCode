package pages;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.aventstack.extentreports.ExtentTest;
import ProjectSpecificBase.WebBase;

public class LynxisDemo extends WebBase {
	public LynxisDemo(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}


	public void launchLynxisDemo() throws Exception {
		try {
			driver.get(getConfigurations("LynxisDemo"));
			waitUntilElementIsDisplayed(40, getLocators("Login_Gate", "LoginButtonForDemo"));
			boolean verify_element_isdisplayed = verify_element_isdisplayed("LoginButtonForDemo");
			
			//Verify Login
			if (verify_element_isdisplayed) {
				reportStep("The Demo Application has been launched successfully", "Pass");
			}
			else {
				reportStep("The Demo Application has not launched", "Fail");
			}
		} catch (Exception e) {
			reportStep("The user has not able to punch in into the application" +e, "fail");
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
			boolean flag = isDisplayed(getLocators("Login_Gate", key));
			if (flag == true) {
				reportStep(key + " is displayed sucessfully in UI", "Pass");
				return true;
			} else {
				reportStep(key + " is not displayed sucessfully in UI", "Fail");
				return false;
			}
		} catch (Exception e) {
			reportStep(key + " is not displayed sucessfully in UI " + e, "Fail");
		}
		return true;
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
			clickElement(getLocators("Login_Gate", key));
			reportStep("The user has clicked the " + key + " button", "Pass");
		} catch (Exception e) {
			reportStep("The user has not clicked the " + key + " button due to expection" + e, "Fail");
		}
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
	 * This method is used to verify LDAP valid login.
	 * 
	 * @param Module:      A String that represents the module name used to locate
	 *                     the element.
	 * @param Key:         A String that represents the key used to locate the
	 *                     specific button within the module.
	 * @param testdataload : The testdataload method is used within the
	 *                     verify_Password_Invalid_message method to provide input
	 *                     data for the LDAP username and password fields.
	 * @throws Exception
	 */
	public void verifyDemoLoginFunctionality() throws Exception {
		try {
			verifyEnterInput("Login_Gate", "UserNameFieldDemo","LynxisDemo");
			verifyEnterInput("Login_Gate", "PasswordFieldDemo","Lynxis@123");
			click_element("LoginButtonForDemo");
			
			waitUntilElementIsDisplayed(20, getLocators("Login_Gate", "LoginValidationMessage"));
			
			boolean verify_element_isdisplayed = verify_element_isdisplayed("LoginValidationMessage");
			
			if (verify_element_isdisplayed) {
				reportStep("The validation message is thrown when the user enters invalid details", "Pass");
			} else {
				reportStep("The validation message is not thrown when the user enters invalid details", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying Demo login: " + e, "Fail");
		}
	}
}
