package DBAutomation;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MSSQLConnection  {
	// Database connection details
	public static String url = "jdbc:sqlserver://172.25.150.22:1433;databaseName=OrcaGateWylie0513;encrypt=true;trustServerCertificate=true;";
	public static String user = "sa";
	public static String password = "pSc4jKDze28l";

	// Queries
	public static String getLastWorkflowIdQuery = "SELECT TOP 1 workflow_execution_id FROM workflow_executions ORDER BY created_at DESC";
	public static String getExecutionStatusQuery = "SELECT execution_status FROM workflow_executions WHERE workflow_execution_id = ?";
	public static String getExecutionVisitIDQuery = "SELECT visit_id FROM workflow_executions WHERE workflow_execution_id = ?";
	public static String getNodeExecutionsQuery = "SELECT * FROM node_executions WHERE workflow_execution_id = ?";
	public static String getTypesColumnDataQuery = "SELECT type FROM node_executions WHERE workflow_execution_id = ?";
	public static String getExecutionColumnDataQuery = "SELECT execution_status FROM node_executions WHERE workflow_execution_id = ?";
	public static String getPayloadColumnDataQuery = "SELECT execution_payload FROM node_executions WHERE workflow_execution_id = ?";
	public static String getLastPayloadColumnDataQuery = "SELECT TOP 1 execution_payload FROM node_executions WHERE workflow_execution_id = ? ORDER BY created_at DESC";
	public static String getWorkflowCountQuery = "SELECT COUNT(*) AS workflow_execution_id FROM workflow_executions where execution_status ='RUNNING' and Lane_code='101'";
	public static String getRunningWorkflowIdQuery = "SELECT workflow_execution_id from workflow_executions where execution_status ='RUNNING' and Lane_code='101'";

	
	public static void main(String[] args) {

		try (Connection conn = DriverManager.getConnection(url, user, password)) {
			System.out.println("Connected to SQL Server successfully!");

			// Step 1: Get the last inserted workflow_execution_id
			int workflowExecutionId = getLastWorkflowExecutionId();
			if (workflowExecutionId == -1) {
				System.out.println("No workflow executions found.");
				return;
			}
			System.out.println("Last Workflow Execution ID: " + workflowExecutionId);

			// Step 2: Wait until execution_status becomes "In-Progress"
			waitForExecutionStatus( workflowExecutionId, "In-Progress");

			// Step 3: Fetch node executions for the workflow_execution_id
			executeQueryWithParam(conn, getNodeExecutionsQuery, workflowExecutionId);

			waitForExecutionStatus( workflowExecutionId, "COMPLETED");

//			// Step 4: Trigger work item in Lynxis Gate (Assuming external method call)
//			triggerWorkItemInLynxisGate(workflowExecutionId);

			// Step 5: Wait until execution_status becomes "Completed"
			waitForExecutionStatus(workflowExecutionId, "COMPLETED");

			System.out.println("Workflow execution completed successfully!");

		} catch (SQLException e) {
			System.out.println("SQL Connection Error!");
			e.printStackTrace();
		}
	}

	/**
	 * Fetches the last inserted workflow_execution_id from the database.
	 *
	 * @param conn The database connection object.
	 * @param query The SQL query to execute.
	 * @return int Returns the last workflow_execution_id if found, otherwise -1.
	 * @throws SQLException 
	 */
	public static int getLastWorkflowExecutionId() throws SQLException {
		// Try-with-resources statement to ensure the Statement and ResultSet are closed automatically
		try(Connection conn = DriverManager.getConnection(url, user, password)){
			try (Statement stmt = conn.createStatement(); 
					ResultSet rs = stmt.executeQuery(getLastWorkflowIdQuery)) {

				// Check if the ResultSet contains any rows
				if (rs.next()) {
					// Return the workflow_execution_id from the first row
					return rs.getInt("workflow_execution_id");
				}
			} catch (SQLException e) {
				// Print an error message and stack trace if an SQLException occurs
				System.out.println("Error fetching last workflow_execution_id.");
				e.printStackTrace();
			}
			// Return -1 if no valid ID is found
			return -1;
		}
		
	}
	
	/**
	 * Fetches the Running workflow_execution_id from the database.
	 *
	 * @param conn The database connection object.
	 * @param query The SQL query to execute.
	 * @return int Returns the last workflow_execution_id if found, otherwise -1.
	 * @throws SQLException 
	 */
	public static int getRunningWorkflowExecutionId() throws SQLException {
		// Try-with-resources statement to ensure the Statement and ResultSet are closed automatically
		try(Connection conn = DriverManager.getConnection(url, user, password)){
			try (Statement stmt = conn.createStatement(); 
					ResultSet rs = stmt.executeQuery(getRunningWorkflowIdQuery)) {

				// Check if the ResultSet contains any rows
				if (rs.next()) {
					// Return the workflow_execution_id from the first row
					return rs.getInt("workflow_execution_id");
				}
			} catch (SQLException e) {
				// Print an error message and stack trace if an SQLException occurs
				System.out.println("Error fetching last workflow_execution_id.");
				e.printStackTrace();
			}
			// Return -1 if no valid ID is found
			return -1;
		}
		
	}

	/**
	 * Fetches the last data from execution_payload from the database.
	 *
	 * @param conn The database connection object.
	 * @param query The SQL query to execute.
	 * @return int Returns the last workflow_execution_id if found, otherwise -1.
	 * @throws SQLException 
	 */
	public static String getLastPayloadColumnData() throws SQLException {
		// Try-with-resources statement to ensure the Statement and ResultSet are closed automatically
		
		try(Connection conn = DriverManager.getConnection(url, user, password)){
			int workflowExecutionId = getRunningWorkflowExecutionId();
			System.out.println("Extracted the Last Execution ID: " + workflowExecutionId);

			// Prepare the SQL statement with the provided query
			PreparedStatement pstmt = conn.prepareStatement(getLastPayloadColumnDataQuery);
			pstmt.setInt(1, workflowExecutionId);
			System.out.println("Statement Created");

			// Execute the query and get the result set
			try (ResultSet rs = pstmt.executeQuery()) {
				System.out.println("PSTMT: " + pstmt);

				// Check if the ResultSet contains any rows
				if (rs.next()) {
					// Return the workflow_execution_id from the first row
					return rs.getString ("execution_payload");
				}
			}

			catch (SQLException e) {
				// Print an error message and stack trace if an SQLException occurs
				System.out.println("Error fetching last workflow_execution_id.");
				e.printStackTrace();
			}
			// Return -1 if no valid ID is found
			return null;
		}
	}
	
	/**
	 * Fetches the Visit_ID from the database.
	 *
	 * @throws SQLException 
	 */
	public static int getExecutionVisitIDData() throws SQLException {
		// Try-with-resources statement to ensure the Statement and ResultSet are closed automatically
		
		try(Connection conn = DriverManager.getConnection(url, user, password)){
			int workflowExecutionId = getRunningWorkflowExecutionId();
			System.out.println("Extracted the Last Execution ID: " + workflowExecutionId);

			// Prepare the SQL statement with the provided query
			PreparedStatement pstmt = conn.prepareStatement(getExecutionVisitIDQuery);
			pstmt.setInt(1, workflowExecutionId);
			System.out.println("Statement Created");

			// Execute the query and get the result set
			try (ResultSet rs = pstmt.executeQuery()) {
				System.out.println("PSTMT: " + pstmt);

				// Check if the ResultSet contains any rows
				if (rs.next()) {
					// Return the visit_id from the first row
					return rs.getInt("visit_id");
				}
			}

			catch (SQLException e) {
				// Print an error message and stack trace if an SQLException occurs
				System.out.println("Error fetching last workflow_execution_id.");
				e.printStackTrace();
			}
			// Return -1 if no valid ID is found
			return -1;
		}
		
	}

	/**
	 * Fetches the count workflow_execution_id from the database.
	 *
	 * @param conn The database connection object.
	 * @param query The SQL query to execute.
	 * @return int Returns the last workflow_execution_id if found, otherwise -1.
	 * @throws SQLException 
	 */
	public static int getWorkflowExecutionIdCount() throws SQLException {
		try (Connection conn = DriverManager.getConnection(url, user, password)){
			// Try-with-resources statement to ensure the Statement and ResultSet are closed automatically
			try (Statement stmt = conn.createStatement();
					ResultSet rs = stmt.executeQuery(getWorkflowCountQuery)) { 
				// Check if the ResultSet contains any rows
				if (rs.next()) {
					// Return the workflow_execution_id from the first row
					return rs.getInt("workflow_execution_id");
				}
			} catch (SQLException e) {
				// Print an error message and stack trace if an SQLException occurs
				System.out.println("Error fetching the count of workflow_execution_id.");
				e.printStackTrace();
			}
			// Return -1 if no valid ID is found
			return -1;

			
		}
	}

	/**
	 * Waits until the execution_status matches the expectedStatus for a given workflowExecutionId.
	 *
	 * @param conn The database connection object.
	 * @param query The SQL query to execute.
	 * @param workflowExecutionId The ID of the workflow execution to check.
	 * @param expectedStatus The expected status to wait for.
	 * @return boolean Returns true if the execution_status matches the expectedStatus, otherwise false.
	 */
	public static boolean waitForExecutionStatus(int workflowExecutionId, String expectedStatus) {
		try (Connection conn = DriverManager.getConnection(url, user, password)){
			// Prepare the SQL statement with the provided query
			try (PreparedStatement pstmt = conn.prepareStatement(getExecutionStatusQuery)) {
				// Set the workflowExecutionId parameter in the query
				pstmt.setInt(1, workflowExecutionId);
				// Execute the query and get the result set
				try (ResultSet rs = pstmt.executeQuery()) {
					// Check if the result set contains any rows
					if (rs.next()) { // Get only the latest rowr
						// Retrieve the execution_status from the result set and normalize it
						String status = rs.getString("execution_status").trim().toUpperCase();
						System.out.println("Current Status: " + status);

						// Compare the current status with the expected status
						if (status.equals(expectedStatus.toUpperCase())) {
							System.out.println("Status changed to " + expectedStatus + ", exiting loop.");
							return true; // Exit the method immediately if the status matches
						} else {
							System.out.println("Status did not change to " + expectedStatus + ", exiting loop.");
							return false; // Exit the method if the status does not match
						}
					}
				}
			}

		} catch (SQLException e) {
			// Print an error message and stack trace if an SQLException occurs
			System.out.println("Error while waiting for execution status: " + e);
			e.printStackTrace();
		}
		// Return false if the status did not match the expected status
		return false;
	}


	/**
	 * Executes a query with a parameter and prints the results.
	 *
	 * @param conn The database connection object.
	 * @param query The SQL query to execute.
	 * @param param The parameter to set in the query.
	 */
	private static void executeQueryWithParam(Connection conn, String query, int param) {
		// Try-with-resources statement to ensure the PreparedStatement and ResultSet are closed automatically
		try (PreparedStatement pstmt = conn.prepareStatement(query)) {
			// Set the parameter in the query
			pstmt.setInt(1, param);
			// Execute the query and get the result set
			try (ResultSet rs = pstmt.executeQuery()) {
				// Print the query and parameter for debugging purposes
				System.out.println("\nExecuting Query: " + query + " (Parameter: " + param + ")");
				// Print the results of the query
				printResults(rs);
			}
		} catch (SQLException e) {
			// Print an error message and stack trace if an SQLException occurs
			System.out.println("Error executing query: " + query);
			e.printStackTrace();
		}
	}

	/**
	 * Prints the results of a query from the ResultSet.
	 *
	 * @param rs The ResultSet containing the query results.
	 * @throws SQLException Throws a SQLException if any error occurs while processing the ResultSet.
	 */
	private static void printResults(ResultSet rs) throws SQLException {
		// Get metadata from the ResultSet to retrieve column information
		ResultSetMetaData metaData = rs.getMetaData();
		// Get the number of columns in the ResultSet
		int columnCount = metaData.getColumnCount();
		// Iterate through each row in the ResultSet
		while (rs.next()) {
			// Iterate through each column in the current row
			for (int i = 1; i <= columnCount; i++) {
				// Print the column name and value, separated by a pipe character
				//System.out.print(metaData.getColumnName(i) + ": " + rs.getString(i) + " | ");
			}
			// Print a newline character after each row
			//System.out.println();
		}
	}

	public static List<String> ExtractTypeColumnData(int workitemid) {
		// Extract data from the database and compare
		try {
			// Extract actual data from the database
			List<String> actualList = extractRunningColumnData(url, user, password, getTypesColumnDataQuery, workitemid);
			return actualList; 
			
		} catch (SQLException e) {
			// Print the stack trace if an SQLException occurs
			e.printStackTrace();
		}
		return null;
	}

	public static List<String> ExtractPayloadColumnData(int workitemid) {

		// Extract data from the database and compare
		try {
			// Extract actual data from the database
			List<String> actualList = extractRunningColumnData(url, user, password, getPayloadColumnDataQuery, workitemid);
			return actualList; 
			
		} catch (SQLException e) {
			// Print the stack trace if an SQLException occurs
			e.printStackTrace();
		}
		return null;
	}
	
	public static List<String> ExtractStatusColumnData(int workitemid) {

		// Extract data from the database and compare
		try {
			// Extract actual data from the database
			List<String> actualList = extractRunningColumnData(url, user, password, getExecutionColumnDataQuery, workitemid);
			return actualList; 
			
		} catch (SQLException e) {
			// Print the stack trace if an SQLException occurs
			e.printStackTrace();
		}
		return null;
	}
	
	/**
	 * Compares expected results with actual data extracted from the database.
	 * @param ExpectedResult is a list of expected Type column values for comparison.
	 * @return boolean Returns true if the actual data matches the expected results, otherwise false.
	 */
	public static boolean DataCompare(List<String> ExpectedResult, int workitemid) {
		// Create a list of expected results
		List<String> expectedList = ExpectedResult;

		// Extract data from the database and compare
		try {
			// Extract actual data from the database
			List<String> actualList = extractRunningColumnData(url, user, password, getTypesColumnDataQuery, workitemid);

			try {
				// Compare the actual data with the expected results
				System.out.println("actualList: "+actualList);
				System.out.println("expectedList: "+expectedList);
				if (actualList.equals(expectedList)) {
					System.out.println("The expected values are the same as expected");
					return true; // Return true if the data matches
				} else {
					System.out.println("The expected values are not the same as expected");
					return false; // Return false if the data does not match
				}
			} finally {
				// Any cleanup code can be added here if needed
			}

		} catch (SQLException e) {
			// Print the stack trace if an SQLException occurs
			e.printStackTrace();
		}
		return false; // Return false if an exception occurs
	}
	
	/**
	 * Compares expected results with actual data extracted from the database.
	 *
	 * @param ExpectedResult is a list of expected values for comparison.
	 * @return boolean Returns true if the actual data matches the expected results, otherwise false.
	 */
	public static boolean ExeDataCompare(List<String> ExpectedResult, int workitemid) {
		// Create a list of expected results
		List<String> expectedList = ExpectedResult;

		// Extract data from the database and compare
		try {
			// Extract actual data from the database
			List<String> actualList = extractRunningColumnData(url, user, password, getExecutionColumnDataQuery, workitemid);

			try {
				// Compare the actual data with the expected results
				System.out.println("actualList: "+actualList);
				System.out.println("expectedList: "+expectedList);
				if (actualList.equals(expectedList)) {
					System.out.println("The expected values are the same as expected");
					return true; // Return true if the data matches
				} else {
					System.out.println("The expected values are not the same as expected");
					return false; // Return false if the data does not match
				}
			} finally {
				// Any cleanup code can be added here if needed
			}

		} catch (SQLException e) {
			// Print the stack trace if an SQLException occurs
			e.printStackTrace();
		}
		return false; // Return false if an exception occurs
	}
	/**
	 * Extracts data from a specified column in the database.
	 *
	 * @param dbUrl The database URL.
	 * @param user The database user.
	 * @param password The database password.
	 * @param query The SQL query to execute.
	 * @return List<String> Returns a list of strings containing the data from the specified column.
	 * @throws SQLException Throws a SQLException if any error occurs during the database operation.
	 */
	public static List<String> extractColumnData(String dbUrl, String user, String password, String query) throws SQLException {
		// Initialize a list to store the extracted data
		List<String> dataList = new ArrayList<>();
		// Try-with-resources statement to ensure the Connection is closed automatically
		try (Connection conn = DriverManager.getConnection(dbUrl, user, password)) {
			System.out.println("Connection Established for Data Query");

			// Get the last workflow execution ID
			int workflowExecutionId = getLastWorkflowExecutionId();
			System.out.println("Extracted the Last Execution ID: " + workflowExecutionId);

			// Prepare the SQL statement with the provided query
			PreparedStatement pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, workflowExecutionId);
			System.out.println("Statement Created");

			// Execute the query and get the result set
			try (ResultSet rs = pstmt.executeQuery()) {
				System.out.println("PSTMT: " + pstmt);

				// Iterate through the result set and add the data to the list
				while (rs.next()) {
					dataList.add(rs.getString(1)); // Assuming the first column is required
				}
			}
		}
		// Return the list of extracted data
		return dataList;
	}
	
	
	/**
	 * Extracts data from a specified column in the database.
	 *
	 * @param dbUrl The database URL.
	 * @param user The database user.
	 * @param password The database password.
	 * @param query The SQL query to execute.
	 * @return List<String> Returns a list of strings containing the data from the specified column.
	 * @throws SQLException Throws a SQLException if any error occurs during the database operation.
	 */
	public static List<String> extractRunningColumnData(String dbUrl, String user, String password, String query, int workitemid) throws SQLException {
		// Initialize a list to store the extracted data
		List<String> dataList = new ArrayList<>();
		// Try-with-resources statement to ensure the Connection is closed automatically
		try (Connection conn = DriverManager.getConnection(dbUrl, user, password)) {
			System.out.println("Connection Established for Data Query");

			// Prepare the SQL statement with the provided query
			PreparedStatement pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, workitemid);
			System.out.println("Statement Created");

			// Execute the query and get the result set
			try (ResultSet rs = pstmt.executeQuery()) {
				System.out.println("PSTMT: " + pstmt);

				// Iterate through the result set and add the data to the list
				while (rs.next()) {
					dataList.add(rs.getString(1)); // Assuming the first column is required
				}
			}
		}
		// Return the list of extracted data
		return dataList;
	}
}