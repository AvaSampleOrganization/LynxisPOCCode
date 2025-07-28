package pages;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;

public class VEM_CR extends WebBase {
	public VEM_CR(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}
	public void VEMCRLogin() throws Exception {
		launch_webbrowser1();
		verify_valid_Local_login();
	}
	public void launch_webbrowser1() {
		try {
			driver.get(getConfigurations("url1"));
			waitUntilElementIsDisplayed(40, getLocators("User_Management", "admin_tab"));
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
	 * This method is used to verify Local valid login.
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
	public void verify_valid_Local_login() throws Exception {
		try {
			EnterInput(getLocators("Login_Gate", "Local_username"), "Automation");
			EnterInput(getLocators("Login_Gate", "Local_password"), "Sample@123");
			click_element("Local_sign_in");
			waitUntilElementIsDisplayed(20, getLocators("Login_Gate", "Local_dashboard"));
			boolean verify_element_isdisplayed = elementIsDisplayed(getLocators("Login_Gate", "Local_dashboard"));
			if (verify_element_isdisplayed) {
				reportStep("Local login verification successful.", "Pass");
			} else {
				reportStep("Local login verification failed.", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying local login: " + e, "Fail");
		}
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
			boolean flag = isDisplayed(getLocators("VEM_CR", key));
			if (flag) {
				reportStep(key + " is displayed sucessfully in UI", "Pass");
			} else {
				reportStep(key + " is not displayed sucessfully in UI", "Fail");
			}

		} catch (Exception e) {
			reportStep(key + " is not displayed sucessfully in UI " + e, "Fail");
		}
		return false;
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

			clickElement(getLocators("VEM_CR", key));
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
			boolean flag = verifyElementtext(getLocators("VEM_CR", key), expected);
			if (flag == true) {
				reportStep(key + " is displayed sucessfully in UI", "Pass");
			} else {
				reportStep(key + " is not displayed sucessfully in UI", "Fail");
			}

		} catch (Exception e) {
			reportStep(key + " is not displayed sucessfully in UI due to exception" + e, "Fail");
		}
		return false;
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
			if (a = false) {
				reportStep("The button is disabled", "Pass");
			} else {
				reportStep("The button is enabled", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the button status: " + e, "Fail");
		}
	}
	public void NavigateToTakeWorkItems() throws Exception {
		try {
			click_element("FirstWorkItem");
			waitUntilElementIsDisplayed(10, getLocators("VEM_CR", "TakeWorkItem"));
			click_element("TakeWorkItem");
			waitUntilElementIsDisplayed(10, getLocators("VEM_CR", "EquipmentCorrection"));
			boolean EquipmentCorrection = verify_element_isdisplayed("EquipmentCorrection");
			if (EquipmentCorrection) {
				reportStep("The User is able to navigate to the Equipment Correction screen successfully by clicking Take Work item successfully", "Pass");
			} else {
				reportStep("The User is not able to navigate to the Equipment Correction screen as expected after clicking Take Work item as expected", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Take work items navigation :" + e, "Fail");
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
	 * @throws Exception 
	 */
	public void PortalImagesFeatures() throws Exception {
		try {
			boolean PortalImages = verify_element_text("PortalImages_LiveFeedImages", "Portal Images/Live Feed");
			boolean MiddleBack = verify_element_text("MiddleBack", "Middle Back");
			boolean TopFront = verify_element_text("TopFront", "Top Front");
			boolean MiddleLeft = verify_element_text("MiddleLeft", "Middle Left");
			boolean MiddleRight = verify_element_text("MiddleRight", "Middle Right");
			boolean BottomRight = verify_element_text("BottomRight", "Bottom Right");
			boolean BottomLeft = verify_element_text("BottomLeft", "Bottom Left");
			click_element("LiveFeed");
			waitUntilElementIsDisplayed(10, getLocators("VEM_CR", "LiveFeed"));
			boolean LiveFeedbackSwitch = verify_element_text("LiveFeed", "Live Feed");
			boolean MaximizedView = verify_element_isdisplayed("MaximizedView");
			boolean CamViewOptions = verify_element_isdisplayed("CamViewOptions");
			if (PortalImages && MiddleBack && TopFront && MiddleLeft && MiddleRight && BottomRight && BottomLeft && LiveFeedbackSwitch && MaximizedView && CamViewOptions) {
				reportStep("The user is able to view all the UI elements in the Portal Images successfully", "Pass");
			} else {
				reportStep("The user is not able to view all the UI elements in the Portal Images as expceted", "Fail");
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Portal Images :" + e, "Fail");
		}
	}
}