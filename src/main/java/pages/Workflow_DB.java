package pages;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import ImplementationBase.ApiTestingWorkbench;
import ProjectSpecificBase.WebBase;

public class Workflow_DB extends WebBase {
	public Workflow_DB(RemoteWebDriver driver, ExtentTest node) {
		this.driver = driver;
		this.node = node;
	}

	public void login_as_local() throws Exception {
		Login_Gate obj = new Login_Gate(driver, node);
		obj.launch_webbrowser1();
		obj.verify_valid_Local_login();
	}

	public void login_as_kafka() {
		Login_Gate obj = new Login_Gate(driver, node);
		obj.launch_Kafkawebbrowser();
	}

	public void login_as_kiosk() {
		Login_Gate obj = new Login_Gate(driver, node);
		obj.launch_Kafkawebbrowser();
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
			waitUntilElementIsDisplayed(20, getLocators("Workflow_DB", key));
			clickElement(getLocators("Workflow_DB", key));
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
			boolean flag = verifyElementtext(getLocators("Workflow_DB", key), expected);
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
			boolean flag = isDisplayed(getLocators("Workflow_DB", key));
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
			if (a == false) {
				reportStep("The " + Key + " is disabled", "Pass");
				return true;
			} else {
				reportStep("The " + Key + " is enabled", "Fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An error occurred while verifying the button status: " + e, "Fail");
			return false;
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
		return random.nextInt(200000) + 1; // Generates a number from 0 to 999, then adds 1 to make it 1 to 1000
	}

	/**
	 * This method compares two string values: expected and actual. It reports a
	 * pass if both values match exactly, otherwise reports a fail.
	 *
	 * @param expected A String representing the expected value to compare.
	 * @param actual   A String representing the actual value to compare.
	 * @throws Exception Throws Exception if any error occurs during reporting.
	 */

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
	 * Utility method to assert and report element display status.
	 */
	public void assertElementIsDisplayed(String key, String elementName) throws Exception {
		if (elementIsDisplayed(getLocators("Workflow_DB", key))) {
			reportStep(elementName + " is displayed successfully.", "Pass");
		} else {
			reportStep(elementName + " is NOT displayed.", "Fail");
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
			waitUntilElementIsDisplayed(20, getLocators("Workflow_DB", key));
			EnterInput(getLocators("Workflow_DB", key), value);
			reportStep("The user has entered " + value + " in " + key, "Pass");
		} catch (Exception e) {
			reportStep("The user has not entered " + value + " in " + key + e, "Fail");
		}
	}

	public void SwitchIndex() {
		// Creating data in Kafka - open in the next instance
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("http://172.25.150.25:3000");
	}

	public void SwitchIndexKafka() throws Exception {
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get(getConfigurations("KAFKA"));
		waitUntilElementIsDisplayed(50, getLocators("Workflow_DB", "Dashboard"));
		assertElementIsDisplayed("Dashboard", "Upon Switching Tab user is ");

	}

	public void SwitchIndexKiosk() {
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get(getConfigurations("KIOSK"));
	}

	/**
	 * Main method to test the database connection and execute queries.
	 * 
	 * @param args Command-line arguments.
	 */

	public static class MSSQLConnection {
		public static void main(String[] args) {

			// Database connection details
			String url = "jdbc:sqlserver://172.25.150.22:1433;databaseName=GATE;encrypt=true;trustServerCertificate=true;";
			String user = "sa";
			String password = "pSc4jKDze28l";

			// Queries to execute
			// LaneIdQuery: SQL query to select lane_id based on lane_code
			String WorkFlowExecutionQuery = "SELECT TOP 1 * FROM workflow_executions WHERE lane_code = '104' ORDER BY workflow_execution_id DESC;";

			try (Connection conn = DriverManager.getConnection(url, user, password)) {
				// Print success message if connection is established
				System.out.println("Connected to SQL Server successfully!");

				// Execute the query to retrieve lane_id
				executeWorkflowQuery(conn, WorkFlowExecutionQuery);

			} catch (SQLException e) {
				System.out.println("SQL Connection Error!" + e);
				e.printStackTrace();
			}
		}

		// Method to execute simple queries
		/**
		 * Executes a lane query and processes the results to trigger subsequent
		 * workflow queries
		 * 
		 * @param conn  Active database connection (should be already established)
		 * @param query SQL query string to execute for lane information
		 */
		private static void executeWorkflowQuery(Connection conn, String query) {

			try
			// Create statement object for executing SQL queries
			(Statement stmt = conn.createStatement();

					// Execute the query and get result set
					ResultSet rs = stmt.executeQuery(query)) {
				// Debug: Print result set metadata
				System.out.println(rs);

				// Display the executing query for monitoring purposes
				System.out.println("\nExecuting Query: " + query);

				// Process first result set to get lane_id (method implementation not shown)
				String printResults1 = WorkflowIDprintResults1(rs);

				// Define column names for different execution types
				String StartTypeColumn = "START";
				String InputOutputTypeColumn = "INPUT_OUTPUT";
				String DecisionTypeColumn = "DECISION";
				String DecisionResult = "DECISION_RESULT";
				String ManualInput = "MANUAL_INPUT";

				// Define status constants
				String CompletedStatus = "COMPLETED";
				String QueuedStatus = "QUEUED";

				// Execute subsequent workflow query

				// Get execution status for each type
				String StartexecutionStatus = ExecutionStatusQuery5(printResults1, StartTypeColumn);
				System.out.println("StartexecutionStatus:" + StartexecutionStatus);
				String executionStatusQuery_Return_Start = ExecutionStatusQuery_Return_Status(conn,
						StartexecutionStatus);

				// Get Input Status
				String InputOutputexecutionStatus = ExecutionStatusQuery5(printResults1, InputOutputTypeColumn);
				System.out.println("InputOutputexecutionStatus:" + InputOutputexecutionStatus);
				String executionStatusQuery_Return_Status_Input = ExecutionStatusQuery_Return_Status(conn,
						InputOutputexecutionStatus);

				// Get Decision Type
				String DecisionTypeexecutionStatus = ExecutionStatusQuery5(printResults1, DecisionTypeColumn);
				System.out.println("DecisionTypeexecutionStatus:" + DecisionTypeexecutionStatus);
				String executionStatusQuery_Return_Status_Decision = ExecutionStatusQuery_Return_Status(conn,
						DecisionTypeexecutionStatus);

				// Get Decision Result
				String DecisionResultexecutionStatus = ExecutionStatusQuery5(printResults1, DecisionResult);
				System.out.println("DecisionResultexecutionStatus:" + DecisionResultexecutionStatus);
				String executionStatusQuery_Return_Status_Decision_Result = ExecutionStatusQuery_Return_Status(conn,
						DecisionResultexecutionStatus);

				// Get Manual Input
				String ManualexecutionStatus = ExecutionStatusQuery5(printResults1, ManualInput);
				System.out.println("ManualexecutionStatus:" + ManualexecutionStatus);
				String executionStatusQuery_Return_Status_ManualExecution = ExecutionStatusQuery_Return_Status(conn,
						ManualexecutionStatus);

				// Display execution status for each type
				if (executionStatusQuery_Return_Start.equals(CompletedStatus)) {
					System.out.println("Start Type : Completed Status Displayed");
				} else {
					System.out.println("Start Type : Completed Status is not Displayed");
				}

				if (executionStatusQuery_Return_Status_Input.equals(CompletedStatus)) {
					System.out.println("Input/Output : Completed Status Displayed");
				} else {
					System.out.println("Input/Output : Completed Status is not Displayed");
				}

				if (executionStatusQuery_Return_Status_Decision.equals(CompletedStatus)) {
					System.out.println("Decision : Completed Status Displayed");
				} else {
					System.out.println("Decision : Completed Status is not Displayed");
				}

				if (executionStatusQuery_Return_Status_Decision_Result.equals(CompletedStatus)) {
					System.out.println("Decision Result : Completed Status Displayed");
				} else {
					System.out.println("Decision Result : Completed Status is not Displayed");
				}

				if (executionStatusQuery_Return_Status_ManualExecution.equals(QueuedStatus)) {
					System.out.println("Manual Input : Queued Status Displayed");
				} else {
					System.out.println("Manual Input : Queued Status is not Displayed");
				}

			} catch (SQLException e) {
				System.out.println("Error executing query: " + query + e);
				e.printStackTrace();
			}
		}

		// Method to execute simple queries
		private static String ExecutionStatusQuery5(String workflowExecutionIdprintResults3, String StartTypeColumn) {

			String ExecutionStatusQuery = "select * from node_executions where workflow_execution_id = "
					+ workflowExecutionIdprintResults3 + " and type = '" + StartTypeColumn + "'";

			return ExecutionStatusQuery;

		}

		/**
		 * Retrieves and prints the execution status from a result set.
		 * 
		 * @param rs ResultSet containing the query results
		 * @return The execution status as a string
		 * @throws SQLException If an error occurs while accessing the result set
		 */

		private static String ExecutionStatusprintResults(ResultSet rs) throws SQLException {
			// Move to the first row in the result set
			rs.next();
			// Retrieve the execution status by column name
			String value = rs.getString("execution_status");
			System.out.println(value);
			return value;
		}

		// Method to execute simple queries
		private static String ExecutionStatusQuery_Return_Status(Connection conn, String query) {
			String executionStatusprintResults = null;
			try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
				System.out.println(rs);

				executionStatusprintResults = ExecutionStatusprintResults(rs);
				System.out.println("executionStatusprintResults :" + executionStatusprintResults);

			} catch (SQLException e) {
				System.out.println("Error executing query: " + query);
				e.printStackTrace();
			}
			return executionStatusprintResults;
		}

		/**
		 * Retrieves and prints the lane ID from a result set.
		 * 
		 * @param rs ResultSet containing the query results
		 * @return The lane ID as a string
		 * @throws SQLException If an error occurs while accessing the result set
		 */
		private static String WorkflowIDprintResults1(ResultSet rs) throws SQLException {
			// Move to the first row in the result set
			if (rs.next()) {
				// Retrieve the first column value (lane ID) as a string
				String value = rs.getString(1);
				// Print the retrieved value for debugging purposes
				System.out.println(value);
				return value; // This will be null if the column value is SQL NULL
			} else {
				// No row found, return null
				System.out.println("No data found in ResultSet.");
				return null;
			}
		}
	}

	public void switchToTabByIndex(int tabIndex) {
		// Get all window handles and store them in a list
		List<String> tabs = new ArrayList<>(driver.getWindowHandles());

		// Check if the requested index is within bounds
		if (tabIndex >= 0 && tabIndex < tabs.size()) {
			driver.switchTo().window(tabs.get(tabIndex));
		} else {
			System.out.println("Tab index out of bounds: " + tabIndex);
		}
	}

	/**
	 * Connects to the database, retrieves the latest workflow execution for the
	 * specified lane code, and prints the execution status for the "START" node
	 * type.
	 *
	 * @param dbUrl      The JDBC URL for the SQL Server database.
	 * @param dbUser     The database username.
	 * @param dbPassword The database password.
	 * @param laneCode   The lane code to filter workflow executions.
	 * @throws SQLException If any SQL error occurs during the process.
	 */
	public String checkLatestWorkflowExecutionStatus(String dbUrl, String dbUser, String dbPassword, String laneCode)
			throws SQLException {
		String workflowExecutionQuery = "SELECT TOP 1 * FROM workflow_executions WHERE lane_code = '" + laneCode
				+ "' ORDER BY workflow_execution_id DESC;";
		System.out.println("workflowExecutionQuery :" + workflowExecutionQuery);

		String ExpectedValue = "COMPLETED,COMPLETED,COMPLETED,COMPLETED,COMPLETED,COMPLETED,QUEUED";
		List<String> expectedValueList = Arrays.asList(ExpectedValue.split(","));

		String workflowExecutionId = null;
		try (Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword)) {
			System.out.println("Connected to SQL Server successfully!");

			try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(workflowExecutionQuery)) {
				if (rs.next()) {
					workflowExecutionId = rs.getString("workflow_execution_id");
					System.out.println("Latest workflow_execution_id: " + workflowExecutionId);
					return workflowExecutionId;
				} else {
					System.out.println("No workflow executions found for lane_code: " + laneCode);
				}
			}

			// Step 2: Get execution status for the "START" node
			String nodeExecutionQuery = "SELECT execution_status FROM node_executions WHERE workflow_execution_id = "
					+ workflowExecutionId;
			System.out.println("NodeQuery: " + nodeExecutionQuery);

			List<String> actualStatusValues = new ArrayList<String>();

			try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(nodeExecutionQuery)) {
				while (rs.next()) {
					actualStatusValues.add(rs.getString(1));
					System.out.println("actualStatusValues :" + actualStatusValues);
				}
			}
			System.out.println("Expected List: " + expectedValueList);
			System.out.println("Actual List: " + actualStatusValues);
			// Step 3: Print result based on status

			if (actualStatusValues.equals(expectedValueList)) {
				System.out.println("The expected Column " + actualStatusValues + " has Completed Status Displayed");
			} else {
				System.out.println(
						"The expected Column " + actualStatusValues + " does not have Completed Status Displayed");
			}

		} catch (SQLException e) {
			System.out.println("SQL Connection or Query Error: " + e.getMessage());
			throw e;
		}
		return workflowExecutionId;
	}

	/**
	 * Connects to the database, retrieves the latest workflow execution for the
	 * specified lane code, and prints the execution status for the "START" node
	 * type.
	 *
	 * @param dbUrl      The JDBC URL for the SQL Server database.
	 * @param dbUser     The database username.
	 * @param dbPassword The database password.
	 * @param laneCode   The lane code to filter workflow executions.
	 * @throws SQLException If any SQL error occurs during the process.
	 */
	public List<String> checkLatestWorkflowExecutionPayload(String dbUrl, String dbUser, String dbPassword,
			String laneCode) throws SQLException {
		String workflowExecutionQuery = "SELECT TOP 1 * FROM workflow_executions WHERE lane_code = '" + laneCode
				+ "' ORDER BY workflow_execution_id DESC;";
		System.out.println("workflowExecutionQuery :" + workflowExecutionQuery);

		try (Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword)) {
			System.out.println("Connected to SQL Server successfully!");

			// Step 1: Get latest workflow_execution_id for the lane
			String workflowExecutionId = null;
			try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(workflowExecutionQuery)) {
				if (rs.next()) {
					workflowExecutionId = rs.getString("workflow_execution_id");
					System.out.println("Latest workflow_execution_id: " + workflowExecutionId);
				} else {
					System.out.println("No workflow executions found for lane_code: " + laneCode);
					return null;
				}
			}

			// Step 2: Get execution status for the "START" node
			String nodeExecutionQuery = "SELECT execution_payload FROM node_executions WHERE workflow_execution_id = "
					+ workflowExecutionId;

			List<String> actualPayloadValues = new ArrayList<String>();

			try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(nodeExecutionQuery)) {
				while (rs.next()) {
					actualPayloadValues.add(rs.getString(1));
					System.out.println("actualPayloadValues :" + actualPayloadValues);
				}
			}

		} catch (SQLException e) {
			System.out.println("SQL Connection or Query Error: " + e.getMessage());
			throw e;
		}
		return null;
	}

	/**
	 * Verifies the navigation to Kafka topics and checks the display of the first
	 * topic.
	 *
	 * @throws Exception If any error occurs during the verification process.
	 */

	public void Verify_Kafka_Topics_Navigation() throws Exception {
		try {
			click_element("Topics_Tab");
			click_element("Topics_Title");

			enter_input_in_field("Search_Field", "DATA_CAPTURE_INPUT_OCR_PORTAL");
			waitUntilElementIsDisplayed(40, getLocators("Workflow_DB", "First_Topic"));
			assertElementIsDisplayed("First_Topic", "First Topic");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Kafka Navigation" + e, "Fail");
		}
	}

	// Inputing the generated random number in the Ket_Compiler input field

	/**
	 * Inputs the generated random number in the Ket_Compiler input field.
	 *
	 * @param a The random number to be entered.
	 * @throws Exception If any error occurs during the process.
	 */

	public boolean ActionClassEnterData(String a) throws Exception {

		try {
			Actions actions = new Actions(driver);
			actions.sendKeys(a).perform();
			System.out.println("The user has entered the Data:" + a);
			reportStep("The " + a + " data is entered the Key_Compiler field successfully.", "Pass");
			return true;
		} catch (Exception e) {
			reportStep("An exception occurred while verifying the isKafkaJsonDataCreated method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}

	// Entering the Json data using sendkeys in action class

	/**
	 * Enters the JSON data using sendKeys in the Actions class.
	 *
	 * @param jsonString The JSON string to be entered.
	 * @param inputField The WebElement representing the input field.
	 * @throws Exception If any error occurs during the process.
	 */

	public boolean ActionClassEnterData(String jsonString, WebElement inputField, String Json_Path) throws Exception {
		try {
			// Parse the JSON string to ensure it's valid
			JsonObject jsonObject = JsonParser.parseString(jsonString).getAsJsonObject();

			// Convert the JSON object to a string representation
			String data = jsonObject.toString();

			// Use Actions class to send the data to the input field
			Actions actions = new Actions(driver);
			actions.sendKeys(inputField, data).perform();

			System.out.println("The user has entered the Data: " + data);
			reportStep("The data from the following path: '" + Json_Path
					+ "' is entered in the Value_Compiler field successfully.", "Pass");
			return true;
		} catch (Exception e) {
			reportStep("An exception occurred while entering data due to the exception: " + e.getMessage(), "Fail");
			throw e;
		}
	}

	// Creating new WorkItem in Kafka

	/**
	 * Creates a new WorkItem in Kafka.
	 *
	 * @param Value_Json_Code The JSON code to be entered.
	 * @param topic           The Kafka topic to be searched.
	 * @throws Exception If any error occurs during the process.
	 */

	public boolean isKafkaJsonDataCreated(String Value_Json_Code, String topic, String Json_Path) throws Exception {
		try {
			// Set implicit wait (if not set globally)
			driver.manage().timeouts().implicitlyWait(20, java.util.concurrent.TimeUnit.SECONDS);
			waitUntilElementIsDisplayed(40, getLocators("Workflow_DB", "Kafka_Topics_Option"));
			click_element("Kafka_Topics_Option");
			assertElementIsDisplayed("Kafka_Topics_Option", "Kafka Topics Options");

			waitUntilElementIsDisplayed(40, getLocators("Workflow_DB", "Topics_Data_Column"));
			enter_input_in_field("Topics_Search_Bar", topic);
			Enterkey();
			waitUntilElementIsDisplayed(50, getLocators("Workflow_DB", "Topic_Option"));
			Thread.sleep(2000); // Since

			click_element("Topic_Option");

			waitUntilElementIsDisplayed(40, getLocators("Workflow_DB", "Production_Message_Button"));

			int Before = Integer.parseInt(getElementText(getLocators("Workflow_DB", "Message_Count")));

			click_element("Production_Message_Button");
			waitUntilElementIsDisplayed(40, getLocators("Workflow_DB", "Key_Compiler"));

			// Since we need to use a 6 digit number in the Key_Compiler field, a 6 digit
			// unique random number is generated for every iteration
			Random random = new Random();
			int randomNumber = 100000 + random.nextInt(900000);
			String Key_Ramdom_Value = Integer.toString(randomNumber);

			// Since we are using action class for data entry the Key_Compiler has to be
			// clicked 1st
			click_element("Key_Compiler");
			Boolean isKeyDataEntered = ActionClassEnterData(Key_Ramdom_Value);

			// Since we are using action class for data entry the Value_Compiler has to be
			// clicked 1st
			click_element("Value_Compiler");

			// Since we are entering the JSON file here the method overloading concept is
			// used in ActionClassEnterData method
			boolean isValueDataEntered = ActionClassEnterData(Value_Json_Code,
					locateElement(getLocators("Workflow_DB", "Value_Compiler")), Json_Path);
			Scroll(getLocators("Workflow_DB", "Data_Production_Message_Button"));
			click_element("Data_Production_Message_Button");
			waitUntilElementIsDisplayed(40, getLocators("Workflow_DB", "Success_Toast_Message"));

			boolean isSuccessToastDisplayed = verify_element_isdisplayed("Success_Toast_Message");
			waitUntilElementIsDisplayed(50, getLocators("Workflow_DB", "Message_Count"));
			// Thread.sleep(3000);
			int After = Integer.parseInt(getElementText(getLocators("Workflow_DB", "Message_Count")));
			System.out.println(Before);
			System.out.println(After);

			boolean isMessageCountEqual = Before < After;

			// The boolean values are && to report the final result
			if (isKeyDataEntered && isValueDataEntered && isSuccessToastDisplayed && isMessageCountEqual) {
				reportStep("The Equipment Correction Work Flow is triggered successfully.", "Pass");
				return true;
			} else {
				reportStep("The Equipment Correction Work Flow is not triggered.", "Fail");
				return false;
			}
		} catch (Exception e) {
			reportStep("An exception occurred while verifying the isKafkaJsonDataCreated method due to the exception: "
					+ e.getMessage(), "Fail");
			throw e;
		}

	}

	/**
	 * Verifies the JSON data.
	 *
	 * @throws Exception If any error occurs during the verification process.
	 */

	public void Verify_JSON() throws Exception {
		try {
			// Reading the Json data from the payload and storing it as a string
			ApiTestingWorkbench o = new ApiTestingWorkbench(driver, node);
			System.out.println("Object Created");

			String OCR_Portal_Json = o.readJsonFile("src/main/resources/payloads/Outgate.json");
			System.out.println("OCR_Portal_Json :" + OCR_Portal_Json);

			// Creating the Equipment correction work item by inputing the Json string
			boolean isKafkadatacreated = isKafkaJsonDataCreated(OCR_Portal_Json, "DATA_CAPTURE_INPUT_LPR_READ",
					"src/main/resources/payloads/Outgate.json");

			System.out.println("isKafkadatacreated: " + isKafkadatacreated);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the JSON" + e, "Fail");
		}
	}

	/**
	 * Verifies the production of a message in Kafka.
	 *
	 * @param Payload The payload to be entered in the Value_Field.
	 * @throws Exception If any error occurs during the process.
	 */

	public void Verify_Kafka_Produce_Message(String Payload) throws Exception {
		click_element("Produce_Message_Button");
		enter_input_in_field("Key_Field", "876" + generateRandomNumber());
		enter_input_in_field("Value_Field", Payload);
		click_element("Produce_Ok_Button");
		waitUntilElementIsDisplayed(40, getLocators("Workflow_DB", ""));
	}

	/**
	 * Verifies the navigation to Insights and Lane Monitor.
	 *
	 * @throws Exception If any error occurs during the verification process.
	 */

	public void Verify_Navigate_Insights() throws Exception {
		try {
			// Set implicit wait (set this once in your test setup if possible)
			driver.manage().timeouts().implicitlyWait(40, java.util.concurrent.TimeUnit.SECONDS);
			// Navigate to Insights
			click_element("Insights_Tab");
			// Navigate to Lane Monitor
			click_element("Lane_Monitor_Tab");
			// Click Lane Grid Title
			click_element("Lane_GridTitle");
			// Search for "203"
			enter_input_in_field("Search_Field", getConfigurations("laneCode"));
			Enterkey();
			// The implicit wait will handle the wait for the element below
			assertElementIsDisplayed("First_Lane", "First Lane");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Lane Monitor navigation: " + e, "Fail");
		}
	}

	/**
	 * Verifies the reset of a lane.
	 *
	 * @throws Exception If any error occurs during the verification process.
	 */

	public void Verify_Reset_Lane() throws Exception {
		try {
			click_element("First_Lane");
			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "Reset_Lane"));
			click_element("Reset_Lane");
			waitUntilElementIsDisplayed(50, getLocators("Workflow_DB", "Reset_Toaster"));
			assertElementIsDisplayed("Reset_Toaster", "Reset Toaster");
			reportStep("The lane is reset.", "Pass");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Reset Lane" + e, "Fail");
		}
	}

	/**
	 * This method navigates to the Take Work Items Equipment Correction screen.
	 *
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void NavigateToTakeWorkItemEquipmentCorrection() throws Exception {
		try {
			// Thread.sleep(5000);
			// Set implicit wait (usually set once after driver initialization)
			driver.manage().timeouts().implicitlyWait(40, java.util.concurrent.TimeUnit.SECONDS);

			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "Operations_Tab"));
			click_element("Operations_Tab");
			click_element("WorkItem_Title");

			driver.manage().timeouts().implicitlyWait(40, java.util.concurrent.TimeUnit.SECONDS);
			// Thread.sleep(5000);
			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "Filter"));
			click_element("Filter");
			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "Sites_Filter"));
			click_element("Sites_Filter");
			click_element("Wylie_Option");
			click_element("Areas_Filter");
			click_element("Outgate_Option");
			click_element("Lane_Filter");
			click_element("Outgate_3_Option");
			click_element("Apply_Button");

			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "OCRCorrection_Title"));

			// No need for Thread.sleep if implicit wait is set
			// If you still need to wait for some UI update, use explicit wait or a short
			// sleep

			click_element("WorkItem_GridTitle");
			click_element("WorkItem_GridTitle");

			String expectedTitle = "OCR ";
			String title = getElementText(getLocators("Workflow_DB", "OCRCorrection_Title"));
			System.out.println("Title :" + title);

			if (title.contains(expectedTitle)) { // We are utilizing the 'contains' method in our application to handle
													// OCR data. This approach allows us to effectively filter and
													// manage the information without needing to rely on exact matches.
				click_element("Action_Button");
				click_element("TakeWorkItemEquipmentCorrection");
				reportStep("The user is able to click the Equipment Correction successfully", "Pass");
			} else {
				reportStep("The Equipment Correction is not able to be clicked", "Fail");
				return;
			}

		} catch (Exception e) {
			reportStep("An error occurred while verifying the Take Work Items navigation in Equipment Correction: " + e,
					"Fail");
		}
	}

	/**
	 * This method checks if the Bare Chassis container displays the correct data.
	 *
	 * @param ContainerTypeKey: A String that represents the container type key used
	 *                          to locate the element.
	 * @param ChasisKey:        A String that represents the chassis key used to
	 *                          locate the element.
	 * @param RecordKey:        A String that represents the record key used to
	 *                          locate the element.
	 * @param Sumbit:           A String that represents the submit button key used
	 *                          to locate the element.
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void BareChasisContainerDataCheck(String ContainerTypeKey, String ChasisKey, String RecordKey, String Sumbit)
			throws Exception {
		try {
			// Set implicit wait at the start (if not already set globally)
			driver.manage().timeouts().implicitlyWait(50, java.util.concurrent.TimeUnit.SECONDS);
			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", ContainerTypeKey));
			click_element(ContainerTypeKey);
			enter_input_in_field(ChasisKey, "Test2" + generateRandomNumber());
			enter_input_in_field("PoratlBareChasis_License_Plate", "Test2" + generateRandomNumber());

			click_element("Bare_Chasis_Done");

			// Enterkey();
			waitUntilElementIsDisplayed(20, getLocators("Workflow_DB", RecordKey));
			boolean RecordsDisplayed = verify_element_isdisplayed(RecordKey);
			if (RecordsDisplayed) {
				reportStep("The " + RecordKey + " is displayed after entering the chasis number successfully in the"
						+ ContainerTypeKey, "Pass");
			} else {
				reportStep("The " + RecordKey + " is not displayed after entering the chasis number as expected in the"
						+ ContainerTypeKey, "Fail");
			}
		} catch (Exception e) {
			reportStep("An error Occurred while verifying" + ContainerTypeKey + "data check :" + e, "Fail");
		}
	}

	/**
	 * Verifies the Kiosk screen.
	 *
	 * @throws Exception If any error occurs during the verification process.
	 */

	public void Verify_Kiosk_Screen() throws Exception {
		try {

			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "Welcome_Title"));
			verify_element_text("Welcome_Title", "Welcome to Wylie CPKC Terminal");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Kisok screen" + e, "Fail");
		}
	}

	/**
	 * Verifies the entry of the CDL (Commercial Driver's License).
	 *
	 * @return The expected CDL value.
	 * @throws Exception If any error occurs during the verification process.
	 */

	public String Verify_Enter_CDL() throws Exception {
		String ExpectedCDL = "136170015";
		try {
			waitUntilElementIsDisplayed(40, getLocators("Workflow_DB", "CDL_Field"));
			enter_input_in_field("CDL_Field", ExpectedCDL);
			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "Continue_Button"));
			click_element("Lane_Number");
			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "Continue_Button"));
			click_element("Continue_Button");
			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "No_Button"));
			click_element("No_Button");
			waitUntilElementIsDisplayed(50, getLocators("Workflow_DB", "Please_Wait_Loader"));
			assertElementIsDisplayed("Please_Wait_Loader", "Please Wait Loader");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the CDL entry: " + e, "Fail");
			return null;
		}
		return ExpectedCDL;
	}

	/**
	 * This method navigates to the Take Work Items Equipment Correction screen.
	 *
	 * @throws Exception if there is an issue locating the element or interacting
	 *                   with it.
	 */

	public void Verify_Outgate_Workitem() throws Exception {
		waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "Popclose_button"));
		click_element("Popclose_button");

		Thread.sleep(5000);
		// Set implicit wait (usually set once after driver initialization)
		driver.manage().timeouts().implicitlyWait(40, java.util.concurrent.TimeUnit.SECONDS);

		waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "Operations_Tab"));
		click_element("Operations_Tab");
		click_element("WorkItem_Title");

		Thread.sleep(5000);

		waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "Filter"));
		click_element("Filter");
		waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "Sites_Filter"));
		click_element("Sites_Filter");
		click_element("Wylie_Option");
		click_element("Areas_Filter");
		click_element("Outgate_Option");
		click_element("Lane_Filter");
		click_element("Outgate_3_Option");
		click_element("Apply_Button");

		waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "WorkItem_GridTitle"));
		click_element("WorkItem_GridTitle");
		click_element("WorkItem_GridTitle");

		String expectedTitle = "Outgate ";
		String title = getElementText(getLocators("Workflow_DB", "Outgate_Title"));
		System.out.println("Title :" + title);

		if (title.contains(expectedTitle)) {
			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "Action_Button"));
			click_element("Action_Button");
			click_element("TakeWorkItemEquipmentCorrection");
			reportStep("The user is able to click the Equipment Correction successfully", "Pass");
		} else {
			reportStep("The Equipment Correction is not able to be clicked", "Fail");
			return;
		}
	}

	/**
	 * Connects to the database, retrieves the latest workflow execution for the
	 * specified lane code, and prints the execution status for the "START" node
	 * type.
	 *
	 * @param dbUrl      The JDBC URL for the SQL Server database.
	 * @param dbUser     The database username.
	 * @param dbPassword The database password.
	 * @param laneCode   The lane code to filter workflow executions.
	 * @return
	 * @throws SQLException If any SQL error occurs during the process.
	 */
	public String checkLatestWorkflowVisitId(String dbUrl, String dbUser, String dbPassword, String laneCode)
			throws SQLException {
		String workflowExecutionQuery = "SELECT TOP 1 * FROM workflow_executions WHERE lane_code = '" + laneCode
				+ "' ORDER BY workflow_execution_id DESC;";
		System.out.println("workflowExecutionQuery :" + workflowExecutionQuery);

		try (Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword)) {
			System.out.println("Connected to SQL Server successfully!");

			// Step 1: Get latest workflow_execution_id for the lane
			String workflowExecutionId = null;
			try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(workflowExecutionQuery)) {
				if (rs.next()) {
					workflowExecutionId = rs.getString("workflow_execution_id");
					System.out.println("Latest workflow_execution_id: " + workflowExecutionId);
				} else {
					System.out.println("No workflow executions found for lane_code: " + laneCode);
				}
			}

			// Step 2: Get execution status for the "START" node
			String visitId = null;
			String visitIdExecutionQuery = "SELECT visit_id FROM workflow_executions WHERE workflow_execution_id = '"
					+ workflowExecutionId + "'";

			try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(visitIdExecutionQuery)) {
				if (rs.next()) {
					visitId = rs.getString("visit_id");
					System.out.println("Latest workflow_execution visit_id: " + visitId);
				} else {
					System.out.println("No visit_id found for lane_code: " + laneCode);
				}
			}
			return visitId;

		} catch (SQLException e) {
			System.out.println("SQL Connection or Query Error: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Verifies the Visit ID by comparing the actual value with the expected value
	 * retrieved from the database.
	 *
	 * @param dbUrl      The JDBC URL for the SQL Server database.
	 * @param dbUser     The database username.
	 * @param dbPassword The database password.
	 * @param laneCode   The lane code to filter workflow executions.
	 * @return The expected Visit ID.
	 * @throws Exception If any error occurs during the verification process.
	 */

	public String Verify_Visit_ID() throws Exception {

		String ExpectedVistiId = checkLatestWorkflowVisitId("DBURL", "userName", "passWord", "laneCode");

		waitUntilElementIsDisplayed(40, getLocators("Workflow_DB", "Visit_ID"));
		String ActualVisitId = getElementValue("Workflow_DB", "Visit_ID");
		compareValues(ActualVisitId, ExpectedVistiId);
		return ExpectedVistiId;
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
	 * @return String: Returns the value attribute of the element if found and
	 *         displayed, otherwise returns null.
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
	 * Verifies the CDL (Commercial Driver's License) in the Outgate screen.
	 *
	 * @throws Exception If any error occurs during the verification process.
	 */

	public void Verify_CDL_Outgate() throws Exception {
		try {
			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "CDL_Field_Outgate"));

			String ActualCDL = getElementValue("Workflow_DB", "CDL_Field_Outgate");
			System.out.println("ActualCDL :" + ActualCDL);
			String ExpectedCDL = "136170015";
			compareValues(ExpectedCDL, ActualCDL);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the CDL id in the application" + e, "Fail");
		}
	}

	/**
	 * Clicks the Submit button in the Outgate screen.
	 *
	 * @throws Exception If any error occurs during the process.
	 */

	public void Click_Sumbit_Outgate() throws Exception {
		try {
			scrollbartill("Workflow_DB", "Submit_button");
			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "Submit_button"));
			click_element("Submit_button");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Sumbit button Click" + e, "Fail");
		}
	}

	/**
	 * Verifies the Return to Yard button functionality.
	 *
	 * @throws Exception If any error occurs during the verification process.
	 */

	public void Verify_Return_Yard() throws Exception {
		try {
			scrollbartill("Workflow_DB", "ReturnToYard_Button");
			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "ReturnToYard_Button"));
			click_element("ReturnToYard_Button");
			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "PortalRecordPage"));
			assertElementIsDisplayed("PortalRecordPage", "Workitem Screen");

		} catch (Exception e) {
			reportStep("An error occurred while verifying the Return to Yard button Click" + e, "Fail");
		}
	}

	/**
	 * Verifies the Return to Yard message in the Kiosk.
	 *
	 * @throws Exception If any error occurs during the verification process.
	 */

	public void Verify_ReturnYard_Kiosk() throws Exception {
		try {
			waitUntilElementIsDisplayed(40, getLocators("Workflow_DB", "Return_To_Yard"));
			verify_element_text("Return_To_Yard", "Turn Around and Return to Yard");
		} catch (Exception e) {
			reportStep("An error occurred while verifying the Return Yard in Kiosk" + e, "Fail");
		}
	}

	/**
	 * Verifies the Truck Exit JSON data.
	 *
	 * @throws Exception If any error occurs during the verification process.
	 */

	public void Verify_TruckExitJSON() throws Exception {
		try {
			// Reading the Json data from the payload and storing it as a string
			ApiTestingWorkbench o = new ApiTestingWorkbench(driver, node);
			System.out.println("Object Created");

			String OCR_Portal_Json = o.readJsonFile("src/main/resources/payloads/TruckExit.json");
			System.out.println("OCR_Portal_Json :" + OCR_Portal_Json);

			// Creating the Equipment correction work item by inputing the Json string
			boolean isKafkadatacreated = isKafkaJsonDataCreated(OCR_Portal_Json, "IO_INPUT_TRUCK_EXIT",
					"src/main/resources/payloads/TruckExit.json");

			System.out.println("isKafkadatacreated: " + isKafkadatacreated);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the JSON" + e, "Fail");
		}
	}

	/**
	 * Represents the result of a workflow execution.
	 */

	public class WorkflowExecutionResult {
		public String workflowExecutionId;
		public List<String> statusList;
		public List<String> payloadList;
		public List<String> typeList;

		/**
		 *      * Constructs a WorkflowExecutionResult object.      *      * @param
		 * workflowExecutionId The ID of the workflow execution.      * @param
		 * statusList The list of status values.      * @param payloadList The list of
		 * payload values.      * @param typeList The list of type values.     
		 */

		public WorkflowExecutionResult(String workflowExecutionId, List<String> statusList, List<String> payloadList,
				List<String> typeList) {
			this.workflowExecutionId = workflowExecutionId;
			this.statusList = statusList;
			this.payloadList = payloadList;
			this.typeList = typeList;

			writeToExcel("testcomponents/WorkFlowLogs.xlsx", workflowExecutionId, typeList, payloadList, statusList);
			// writeToExcel("testcomponents/WorkFlowLogs.xlsx", workflowExecutionId,
			// payloadList, payloadList, statusList);
		}
	}

	/**
	 * Checks the latest workflow execution status and payload for the specified
	 * lane code.
	 *
	 * @param dbUrl      The JDBC URL for the SQL Server database.
	 * @param dbUser     The database username.
	 * @param dbPassword The database password.
	 * @param laneCode   The lane code to filter workflow executions.
	 * @return A WorkflowExecutionResult object containing the execution details.
	 * @throws Exception If any error occurs during the process.
	 */

	public WorkflowExecutionResult checkLatestWorkflowExecutionStatusAndPayload(String dbUrl, String dbUser,
			String dbPassword, String laneCode) throws Exception {

		String workflowExecutionQuery = "SELECT TOP 1 * FROM workflow_executions WHERE lane_code = '" + laneCode
				+ "' ORDER BY workflow_execution_id DESC;";
		System.out.println("workflowExecutionQuery :" + workflowExecutionQuery);
		
		List<String> expectedValueList = getAllValuesUnderHeader("testdatapath", "TestData", "Status-TS_WD_001");
		
		String workflowExecutionId = null;
		List<String> actualStatusValues = new ArrayList<>();
		List<String> actualPayloadValues = new ArrayList<>();
		List<String> actualTypeValues = new ArrayList<>();

		try (Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword)) {
			System.out.println("Connected to SQL Server successfully!");

			// Step 1: Get latest workflow_execution_id for the lane
			try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(workflowExecutionQuery)) {
				if (rs.next()) {
					workflowExecutionId = rs.getString("workflow_execution_id");
					System.out.println("Latest workflow_execution_id: " + workflowExecutionId);
					reportStep("The Latest Workflow Execution ID :" + workflowExecutionId + "For the lane.", "Pass");
				} else {
					System.out.println("No workflow executions found for lane_code: " + laneCode);
					return new WorkflowExecutionResult(null, actualStatusValues, actualPayloadValues, actualTypeValues);
				}
			}

			// Step 2: Get execution status for the workflow_execution_id
			String nodeStatusQuery = "SELECT execution_status FROM node_executions WHERE workflow_execution_id = "
					+ workflowExecutionId;
			System.out.println("Node Status Query: " + nodeStatusQuery);

			try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(nodeStatusQuery)) {
				while (rs.next()) {
					actualStatusValues.add(rs.getString(1));
				}
			}

			// Step 3: Get execution payload for the workflow_execution_id
			String nodePayloadQuery = "SELECT execution_payload FROM node_executions WHERE workflow_execution_id = "
					+ workflowExecutionId;
			System.out.println("Node Payload Query: " + nodePayloadQuery);

			try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(nodePayloadQuery)) {
				while (rs.next()) {
					actualPayloadValues.add(rs.getString(1));
				}
			}

			// Step 4: Get execution payload for the workflow_execution_id
			String nodeTypeQuery = "SELECT type FROM node_executions WHERE workflow_execution_id = '"
					+ workflowExecutionId + "'";
			System.out.println("Node Type Query: " + nodeTypeQuery);

			try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(nodeTypeQuery)) {
				while (rs.next()) {
					actualTypeValues.add(rs.getString(1));
				}
			}

			// Step 5: Print and compare
			System.out.println("Expected Status List: " + expectedValueList);
			System.out.println("Actual Status List: " + actualStatusValues);
			System.out.println("Actual Payload List: " + actualPayloadValues);
			System.out.println("Actual Type List" + actualTypeValues);

			if (actualStatusValues.equals(expectedValueList)) {
				System.out.println(
						"The expected status column " + actualStatusValues + " has Completed Status Displayed");
			} else {
				System.out.println("The expected status column " + actualStatusValues
						+ " does not have Completed Status Displayed");
			}

		} catch (SQLException e) {
			System.out.println("SQL Connection or Query Error: " + e.getMessage());
			throw e;
		}

		return new WorkflowExecutionResult(workflowExecutionId, actualStatusValues, actualPayloadValues,
				actualTypeValues);
	}

	/**
	 * Verifies the Bloop JSON data.
	 *
	 * @throws Exception If any error occurs during the verification process.
	 */

	public void Verify_BloopJSON() throws Exception {
		try {
			// Reading the Json data from the payload and storing it as a string
			ApiTestingWorkbench o = new ApiTestingWorkbench(driver, node);
			System.out.println("Object Created");

			String OCR_Portal_Json = o.readJsonFile("src/main/resources/payloads/Bloop.json");
			System.out.println("OCR_Portal_Json :" + OCR_Portal_Json);

			// Creating the Equipment correction work item by inputing the Json string
			boolean isKafkadatacreated = isKafkaJsonDataCreated(OCR_Portal_Json, "IO_INPUT_B_LOOP",
					"src/main/resources/payloads/Bloop.json");

			System.out.println("isKafkadatacreated: " + isKafkadatacreated);
		} catch (Exception e) {
			reportStep("An error occurred while verifying the JSON" + e, "Fail");
		}
	}

	/**
	 * Verifies the Handle Manually button functionality.
	 *
	 * @throws Exception If any error occurs during the verification process.
	 */

	public void Verify_Handle_Manually() throws Exception {
		try {
			scrollbartill("Workflow_DB", "Handle_Manually_Button");
			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "Handle_Manually_Button"));
			click_element("Handle_Manually_Button");
			waitUntilElementIsDisplayed(30, getLocators("Workflow_DB", "PortalRecordPage"));
			assertElementIsDisplayed("PortalRecordPage", "Workitem Screen");

		} catch (Exception e) {
			reportStep("An error occurred while verifying the Return to Yard button Click" + e, "Fail");
		}
	}
	

}