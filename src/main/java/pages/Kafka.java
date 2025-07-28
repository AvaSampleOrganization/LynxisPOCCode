package pages;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Random;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import com.aventstack.extentreports.ExtentTest;
import ProjectSpecificBase.WebBase;

public class Kafka extends WebBase {
	public Kafka(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	/**
	 * This method is used to launch the web browser
	 *
	 * @param locatorpath - The locator path is used.
	 * @throws Exception
	 */
	public void launch_Wobrowser1() throws Exception {
		try {
			String a = "url1";
			driver.get(a);
			Thread.sleep(4000);
			// waitUntilElementIsDisplayed(40, getLocators("Login_Gate", "LynxisGateLogo"));
			boolean b = elementIsDisplayed(getLocators("Login_Gate", "LynxisGateLogo"));
			if (b) {
				reportStep("The user has launch the browser and punched the URL", "Pass");
			} else {
				reportStep("The user is not able to launch the browser and punched the URL", "Fail");
			}
		} catch (Exception e) {
			reportStep("The user can not launch the browser" + e, "Fail");
		}
		// return null;
	}

	public void launch_Wobrowser(String Application) throws Exception {

		try {
			boolean Output1;
			// Launch the browser and navigate to the specified URL
			if (Application.equals("Kafka")) {
				driver.get(getConfigurations("url3"));

				// Wait until the Sign-in element is displayed on the page
				waitUntilElementIsDisplayed(40, getLocators("Kafka", "Kafka_Dashboard_Title"));

				// Log the step of launching the browser and navigating to the URL
				reportStep("The user has launched the browser and punched the URL", "info");

				// Verify if the Sign-in element is displayed
				Output1 = verify_element_isdisplayed("Kafka_Dashboard_Title");

				// Check if the Sign-in element is displayed and log the result
				if (Output1) {
					reportStep("The user has successfully landed on the Kafka Dashboard page.", "Pass");
				} else {
					reportStep("The user has not landed on the Kafka Dashboard page.", "Fail");
				}
			}

			else if (Application.equals("Gate")) {
				driver.get(getConfigurations("gate_url"));

				// Wait until the Sign-in element is displayed on the page
				waitUntilElementIsDisplayed(40, getLocators("ManageWorkFlows", "Sign_in_Local_Button"));

				// Log the step of launching the browser and navigating to the URL
				reportStep("The user has launched the browser and punched the URL", "info");

				// Verify if the Sign-in element is displayed
				Output1 = verify_element_isdisplayed("Sign_in_Local_Button");

				// Check if the Sign-in element is displayed and log the result
				if (Output1) {
					reportStep("The user has successfully landed on the login page.", "Pass");
				} else {
					reportStep("The user has not landed on the login page.", "Fail");
				}

			}

		} catch (Exception e) {
			// Log the failure to punch into the application
			reportStep("The user was not able to punch into the application" + e.getMessage(), "Fail");
		}
		return;
	}

	public void login_as_local() throws Exception {
		Login_Gate obj = new Login_Gate(driver, node);
		obj.launch_webbrowser1();
		obj.verify_valid_Local_login();
	}

	// To verify that the element is not displayed
	public boolean ElementIsNotDisplayed(String Module, String Key) throws Exception {
		boolean flag = false;
		try {
			boolean elementIsDisplayed = elementIsDisplayed(getLocators(Module, Key));
			if (elementIsDisplayed == false) {
				flag = true;
				reportStep("The element " + Key + "is not displayed", "Pass");
			} else {
				flag = false;
				reportStep("The element " + Key + "is displayed", "Fail");
			}
		} catch (Exception e) {
			String Exception = e.getMessage();
			System.out.println(Exception);
			try {
				if (Exception.contains("no such element")) {
					flag = true;
					reportStep("The element " + Key + "is not displayed", "Pass");
				} else {
					flag = false;
					reportStep("An exception occured while verifying the element " + Key + "and the exception is:" + e,
							"Fail");
				}
			} catch (Exception e2) {
				reportStep("An exception occured while verifying the element " + Key + "and the exception is:" + e2,
						"Fail");
			}
		}
		return flag;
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
			boolean flag = isDisplayed(getLocators("Kafka", key));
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
		if (allPassed) {
			System.out.println("All combinations passed.");
		} else {
			System.out.println("Some combinations failed.");
		}
	}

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

	public boolean scrollUntilElementDisplayed(WebElement element) throws Exception {

		try {

			// Ensure the element is present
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
				reportStep("The element is not found", "Fail");
				return false;
			}
		} catch (Exception e) {
			// Log the exception if an error occurs while scrolling
			reportStep("An error occurred while scrolling: " + e.getMessage(), "Fail");
			throw e;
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

			clickElement(getLocators("Kafka", key));
			reportStep("The user has clicked the " + key + " button", "Pass");
		} catch (Exception e) {
			reportStep("The user has not clicked the " + key + " button due to expection" + e, "Fail");
		}
	}

	// Verify whether the entered values are encrypted in "Password" and " "Confirm
	// Password" field and on click of eye icon the values are displayed, again on
	// click on eye icon it should be encrypted.

	public boolean ActionClassEnterData(String a) throws Exception {

		try {
			Actions actions = new Actions(driver);
			actions.sendKeys(a).perform();
			System.out.println("The user has entered the Data:" + a);
			reportStep("The data is entered successfully.", "Pass");
			return true;
		} catch (Exception e) {
			reportStep("An exception occurred while verifying the isKafkaJsonDataCreated method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}

	public boolean isKafkaJsonDataCreated(String Topic_Option, String Value_Json_Code) throws Exception {
		try {
			waitUntilElementIsDisplayed(40, getLocators("Kafka", "Kafka_Topics_Option"));
			click_element("Kafka_Topics_Option");
			waitUntilElementIsDisplayed(40, getLocators("Kafka", Topic_Option));
			click_element(Topic_Option);
			waitUntilElementIsDisplayed(40, getLocators("Kafka", "Production_Message_Button"));
			click_element("Production_Message_Button");
			waitUntilElementIsDisplayed(40, getLocators("Kafka", "Key_Compiler"));
			boolean OP = verify_element_isdisplayed("Key_Compiler");
			boolean OP1 = verify_element_isdisplayed("Value_Compiler");

			System.out.println(OP);
			System.out.println(OP1);

			Random random = new Random();
			String Key_Ramdom_Value = Integer.toString(random.nextInt(10) + 1);
			click_element("Key_Compiler");
			boolean isKeyDataEntered = ActionClassEnterData(Key_Ramdom_Value);

			click_element("Value_Compiler");
			boolean isValueDataEntered = ActionClassEnterData(Value_Json_Code);
			Scroll(getLocators("Kafka", "Data_Production_Message_Button"));
			click_element("Data_Production_Message_Button");
			waitUntilElementIsDisplayed(40, getLocators("Kafka", "Success_Toast_Message"));

			boolean isSuccessToastDisplayed = verify_element_isdisplayed("Success_Toast_Message");

			if (isKeyDataEntered && isValueDataEntered && isSuccessToastDisplayed) {
				reportStep("The " + Topic_Option + " data is created successfully.", "Pass");
				return true;
			} else {
				reportStep("The " + Topic_Option + " data is not created.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("An exception occurred while verifying the isKafkaJsonDataCreated method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}

	// TS_WD_001 - OCR and LPR data creation in Kafka
	public boolean isKafkaDataCreated(String OCR_Portal_Json, String LPR_READ_Json) throws Exception {
		try {
			boolean isOCRDataCreated = isKafkaJsonDataCreated("OCR_Portal_Option", OCR_Portal_Json);
			boolean isLPRDataCreated = isKafkaJsonDataCreated("LPR_READ_Option", LPR_READ_Json);

			if (isOCRDataCreated && isLPRDataCreated) {
				reportStep("The Kafta OCR and LPR datas are created successfully.", "Pass");
				return true;
			} else {
				reportStep("The Kafta OCR and LPR datas are not created.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("An exception occurred while verifying the isKafkaDataCreated method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}

	// TS_WD_001 - OCR and LPR data creation in Kafka
	public boolean isKafkaOCRCreated(String OCR_Portal_Json) throws Exception {
		try {
			boolean isOCRDataCreated = isKafkaJsonDataCreated("OCR_Portal_Option", OCR_Portal_Json);

			if (isOCRDataCreated) {
				reportStep("The Kafta OCR are created successfully.", "Pass");
				return true;
			} else {
				reportStep("The Kafta OCR are not created.", "Fail");
				return false;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("An exception occurred while verifying the isKafkaDataCreated method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}

	public boolean isNavigatedToWorkItemQueue() throws Exception {
		// Initialize the flag to false
		boolean flag = false;
		try {
			// Declare variables for output checks
			boolean Output1;
			waitUntilElementIsDisplayed(40, getLocators("Kafka", "Operations_Header"));
			click_element("Operations_Header");
			waitUntilElementIsDisplayed(40, getLocators("Kafka", "Work_Item_Queue_Option"));
			click_element("Work_Item_Queue_Option");
			waitUntilElementIsDisplayed(40, getLocators("Kafka", "Work_Item_Queue_Title"));
			Output1 = verify_element_isdisplayed("Work_Item_Queue_Title");
			// Check if the output check is true
			flag = Output1;
			if (flag) {
				// Report success if the user has navigated to the Work Item Queue page
				// successfully
				reportStep("The user has navigated to the Work Item Queue page successfully.", "Pass");
			} else {
				// Report failure if the user hasn't navigated to the Work Item Queue page
				reportStep("The user hasn't navigated to the Work Item Queue page.", "Fail");
			}

		} catch (Exception e) {
			// Handle any exceptions that occur during the navigation process
			reportStep(
					"An exception occurred while verifying the isNavigatedToWorkItemQueue method due to the exception: "
							+ e.getMessage(),
					"Fail");
			throw e;
		}
		// Return the flag indicating success or failure
		return flag;
	}

	public boolean isTakeWorkItemPerformed(String expectedworkitemtext) throws Exception {
		try {
			waitUntilElementIsDisplayed(40, getLocators("Kafka", "Queued_Work_Item_Column"));

			String WorkItem = null;
			int Queued_Size = Integer.parseInt(getElementText(getLocators("Kafka", "Queued_Work_Item_Count")));
			String Matched_Work_Item = null, Actions_Meat_Balls_path = null, Take_Work_Item_Option_path = null;

			// Since the elements are not populating uniformly scrollUntilElementDisplayed
			// couldn't be used separately.
			// To handle this scroll is implemented for each grid element.
			// Wait is used for the population of next element.
			for (int i = 1; i <= Queued_Size; i++) {
				WorkItem = "(//tbody)[2]/tr[" + i + "]/td[2]/span/span[1]";
				WebElement element = driver.findElement(By.xpath(WorkItem));
				scrollUntilElementDisplayed(element);
				// WebElement dosen't have web driver wait. So, Thread.sleep is used
				Thread.sleep(300);
			}
			WebElement element = driver.findElement(By.xpath(WorkItem));
			if (element.getText().equals(expectedworkitemtext)) {
				Matched_Work_Item = element.getText();
			}

			if (Matched_Work_Item != null) {
				Actions_Meat_Balls_path = "(((//tbody)[2]/tr/td/span/span[2])[" + Queued_Size
						+ "]/preceding-sibling::span[text()='" + Matched_Work_Item
						+ "']/ancestor::td/following-sibling::td)[4]//button";
				Take_Work_Item_Option_path = "(((//tbody)[2]/tr/td/span/span[2])[" + Queued_Size
						+ "]/preceding-sibling::span[text()='" + Matched_Work_Item
						+ "']/ancestor::td/following-sibling::td)[4]//button/following-sibling::span/span[text()='Take Work Item']";
				WebElement Actions_Meat_Balls = driver.findElement(By.xpath(Actions_Meat_Balls_path));
				WebElement Take_Work_Item_Option = driver.findElement(By.xpath(Take_Work_Item_Option_path));

				Actions_Meat_Balls.click();
				Thread.sleep(2000);
				Take_Work_Item_Option.click();
				return true;
			} else {
				System.out.println("No match");
				return false;
			}

		} catch (Exception e) {
			reportStep("An exception occurred while verifying the isTakeWorkItemPerformed method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}

	public boolean isEquimentCorrectionTakeWorkItem() throws Exception {
		try {
			boolean Output1 = isNavigatedToWorkItemQueue();
			if (!Output1)
				return false;
			boolean Output2 = isTakeWorkItemPerformed("Equipment ...");
			if (!Output2)
				return false;
			waitUntilElementIsDisplayed(40, getLocators("Kafka", "Chassis_Input_Field"));
			WebElement Work_Item_Bread_Crumbs = locateElement(getLocators("Kafka", "Work_Item_Bread_Crumbs"));
			String displayedelement = Work_Item_Bread_Crumbs.getText();
			verifyClearInput("Kafka", "Chassis_Input_Field");
			Random random = new Random();
			String Chassis_Value = Integer.toString(random.nextInt(10) + 1);
			EnterInput((getLocators("Kafka", "Chassis_Input_Field")), Chassis_Value);
			Scroll(getLocators("Kafka", "Done_Button"));
			click_element("Done_Button");
			waitUntilElementIsDisplayed(40, getLocators("Kafka", "Queued_Work_Item_Column"));
			WebElement Queued_Work_Item_Column = locateElement(getLocators("Kafka", "Queued_Work_Item_Column"));
			boolean displayed = Queued_Work_Item_Column.isDisplayed();
			System.out.println(displayed);
			if (displayed) {
				reportStep(
						"The " + displayedelement + " Work item have been assigned to 'Take Work Item' successfully.",
						"Pass");
				return true;
			} else {
				reportStep("The " + displayedelement + " Work item haven't been assigned to 'Take Work Item'.", "Fail");
				return false;
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("An exception occurred while verifying the isTakeWorkItemVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	public boolean isDamageTakeWorkItem() throws Exception {
		try {
			boolean Output1 = isTakeWorkItemPerformed("Damage Ins...");
			if (!Output1)
				return false;

			// has to get the UI
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			reportStep("An exception occurred while verifying the isTakeWorkItemVerified method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}
	}

	// Database connection details
	static String url = "jdbc:sqlserver://172.25.150.22:1433;databaseName=GATE;encrypt=true;trustServerCertificate=true;";
	static String user = "sa";
	static String password = "pSc4jKDze28l";

	// Queries
	static String getLastWorkflowIdQuery = "SELECT TOP 1 workflow_execution_id FROM workflow_executions ORDER BY created_at DESC";
	static String getExecutionStatusQuery = "SELECT execution_status FROM workflow_executions WHERE workflow_execution_id = ?";
	static String getNodeExecutionsQuery = "SELECT * FROM node_executions WHERE workflow_execution_id = ?";

	// Fetch the last inserted workflow_execution_id
	private static int getLastWorkflowExecutionId(Connection conn, String query) {

		try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {

			if (rs.next()) {
				return rs.getInt("workflow_execution_id");
			}
		} catch (SQLException e) {
			System.out.println("Error fetching last workflow_execution_id.");
			e.printStackTrace();
		}
		return -1; // Return -1 if no valid ID found
	}

	public int LastWorkItemExecutionId() throws SQLException {

		// Database connection details
		String url = "jdbc:sqlserver://172.25.150.22:1433;databaseName=GATE;encrypt=true;trustServerCertificate=true;";
		String user = "sa";
		String password = "pSc4jKDze28l";
		String getLastWorkflowIdQuery = "SELECT TOP 1 workflow_execution_id FROM workflow_executions ORDER BY created_at DESC";

		try (Connection conn1 = DriverManager.getConnection(url, user, password)) {
			System.out.println("Connected to SQL Server successfully!");

			int workflowExecutionId = getLastWorkflowExecutionId(conn1, getLastWorkflowIdQuery);

			if (workflowExecutionId == -1) {
				System.out.println("No workflow executions found.");
				return workflowExecutionId;
			}
			System.out.println("Last Workflow Execution ID: " + workflowExecutionId);
		}
		return 0;
	}

	// Wait until execution_status matches expectedStatus
	public static boolean waitForExecutionStatus(int workflowExecutionId, String expectedStatus) {

		// Database connection details
		String url = "jdbc:sqlserver://172.25.150.22:1433;databaseName=GATE;encrypt=true;trustServerCertificate=true;";
		String user = "sa";
		String password = "pSc4jKDze28l";
		String getExecutionStatusQuery = "SELECT execution_status FROM workflow_executions WHERE workflow_execution_id = ?";

		try {
			Connection conn = DriverManager.getConnection(url, user, password);

			// Infinite loop until we find the expected status
			try (PreparedStatement pstmt = conn.prepareStatement(getExecutionStatusQuery)) {
				pstmt.setInt(1, workflowExecutionId);
				try (ResultSet rs = pstmt.executeQuery()) {
					if (rs.next()) { // Get only the latest row
						String status = rs.getString("execution_status").trim().toUpperCase();
						System.out.println("Current Status: " + status);

						if (status.equals(expectedStatus.toUpperCase())) {
							System.out.println("Status changed to " + expectedStatus + ", exiting loop.");

							return true; // Exit the method immediately
						} else {
							System.out.println("Status changed to " + expectedStatus + ", exiting loop.");
							return false;
						}
					}
				}
			}

		} catch (SQLException e) {
			System.out.println("Error while waiting for execution status." + e);
			e.printStackTrace();
		}
		return false;
	}

	// Execute query with a parameter
	public static void executeQueryWithParam(Connection conn, String query, int param) {
		try (PreparedStatement pstmt = conn.prepareStatement(query)) {
			pstmt.setInt(1, param);
			try (ResultSet rs = pstmt.executeQuery()) {
				System.out.println("\nExecuting Query: " + query + " (Parameter: " + param + ")");
				printResults(rs);
			}
		} catch (SQLException e) {
			System.out.println("Error executing query: " + query);
			e.printStackTrace();
		}
	}

	// Print query results
	public static void printResults(ResultSet rs) throws SQLException {
		ResultSetMetaData metaData = rs.getMetaData();
		int columnCount = metaData.getColumnCount();

		while (rs.next()) {
			for (int i = 1; i <= columnCount; i++) {
				System.out.print(metaData.getColumnName(i) + ": " + rs.getString(i) + " | ");
			}
			System.out.println();
		}
	}

	// Simulate triggering work item in Lynxis Gate
	public static void triggerWorkItemInLynxisGate(int workflowExecutionId) {
		System.out.println("Triggering work item for Workflow Execution ID: " + workflowExecutionId);
		// Add actual API call or automation steps here
		try {
			Thread.sleep(5000); // Simulating delay
			System.out.println("Work item completed in Lynxis Gate.");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
//	/**
//	 * This method is used to verify Local valid login.
//	 * 
//	 * @param Module:      A String that represents the module name used to locate
//	 *                     the element.
//	 * @param Key:         A String that represents the key used to locate the
//	 *                     specific button within the module.
//	 * @param testdataload : The testdataload method is used within the
//	 *                     verify_Password_Invalid_message method to provide input
//	 *                     data for the LDAP username and password fields.
//	 * @throws Exception
//	 */
//	public void verify_valid_Local_login() throws Exception {
//		try {
//			click_element("Sign_in_local");
//			waitUntilElementIsDisplayed(10, getLocators("Login_Gate", "Local_username"));
//			EnterInput(getLocators("Login_Gate", "Local_username"), "adam21");
//			EnterInput(getLocators("Login_Gate", "Local_password"), "Sample123");
//			click_element("Local_sign_in");
//			waitUntilElementIsDisplayed(20, getLocators("Login_Gate", "EnVisionLogo"));
//			boolean verify_element_isdisplayed = elementIsDisplayed(getLocators("Login_Gate", "EnVisionLogo"));
//			if (verify_element_isdisplayed) {
//				reportStep("Local login verification successful.", "Pass");
//			} else {
//				reportStep("Local login verification failed.", "Fail");
//			}
//		} catch (Exception e) {
//			reportStep("An error occurred while verifying local login: " + e, "Fail");
//		}
//	}

	// TS_IG_001 - Low confidence - container
	public boolean isLowConfidenceContainerCreated(String OCR_Portal_Json, String LPR_READ_Json) throws Exception {

		// Connect the DB and fetch the last data count
		int Before_Adding = LastWorkItemExecutionId();

		// Open the application and fetch the Queue number
		login_as_local();
		isNavigatedToWorkItemQueue();
		waitUntilElementIsDisplayed(40, getLocators("Kafka", "Queued_Work_Item_Column"));
		int Intital_Queued_Size = Integer.parseInt(getElementText(getLocators("Kafka", "Queued_Work_Item_Count")));
		driver.quit();

		// Creating data in Kafka - open in the next instance
		launch_Wobrowser("Kafka");
		boolean isKafkadatacreated = isKafkaDataCreated(OCR_Portal_Json, LPR_READ_Json);
		if (!isKafkadatacreated)
			return false;

		// Connect the DB and fetch the last data
		int After_Adding = LastWorkItemExecutionId();

		if (Before_Adding + 1 == After_Adding) {
			// To verify whether the last data status is in-progress
			boolean result = waitForExecutionStatus(After_Adding, "In-Progress");
			if (result) {
				reportStep("The " + After_Adding + " Work Item is In-Progress.", "Pass");
			} else {
				reportStep("The " + After_Adding + " Work Item is not In-Progress.", "Fail");
				return false;
			}
		} else {
			return false;
		}
		driver.quit();

		// Performing take work flow in the application
		login_as_local();
		isNavigatedToWorkItemQueue();
		waitUntilElementIsDisplayed(40, getLocators("Kafka", "Queued_Work_Item_Column"));
		int Final_Queued_Size = Integer.parseInt(getElementText(getLocators("Kafka", "Queued_Work_Item_Count")));
		if (Intital_Queued_Size + 1 == Final_Queued_Size) {
			isEquimentCorrectionTakeWorkItem();

		}

		else
			return false;

		// To verify whether the last data status is completed --
		boolean result = waitForExecutionStatus(After_Adding, "COMPLETED");
		if (result) {
			reportStep("The " + After_Adding + " Work Item is Completed.", "Pass");
		} else {
			reportStep("The " + After_Adding + " Work Item is not Completed.", "Fail");
			return false;
		}

		return true;
	}

}
