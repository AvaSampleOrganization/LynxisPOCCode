package pages;

import java.sql.*;

import org.openqa.selenium.remote.RemoteWebDriver;

import com.aventstack.extentreports.ExtentTest;

import ProjectSpecificBase.WebBase;

/**
 * Class to establish a connection to an MS SQL Server database and execute
 * queries.
 */

public class MSSQLConnection {
	public static void main(String[] args) {
		/**
		 * Main method to test the database connection and execute queries.
		 * 
		 * @param args Command-line arguments.
		 */

		// Database connection details
		String url = "jdbc:sqlserver://172.25.150.22:1433;databaseName=GATE;encrypt=true;trustServerCertificate=true;";
		String user = "sa";
		String password = "pSc4jKDze28l";

		// Queries to execute
		// LaneIdQuery: SQL query to select lane_id based on lane_code
		String LaneIdQuery = "select lane_id from lanes_and_portals where lane_code = 'OUT-GATE-PORTAL-106'";

		try (Connection conn = DriverManager.getConnection(url, user, password)) {
			// Print success message if connection is established
			System.out.println("Connected to SQL Server successfully!");

			// Execute the query to retrieve lane_id
			executeLaneQuery(conn, LaneIdQuery);

		} catch (SQLException e) {
			System.out.println("SQL Connection Error!" + e);
			e.printStackTrace();
		}
	}

//	/**
//	 * Main method to test the database connection and execute queries.
//	 * 
//	 * @param args Command-line arguments.
//	 */
//	public static void DBQuery (String workflowExecutionIdprintResults3, String StartTypeColumn ) {
//		// Database connection details
//		String url = "jdbc:sqlserver://172.25.150.22:1433;databaseName=GATE;encrypt=true;trustServerCertificate=true;";
//		String user = "sa";
//		String password = "pSc4jKDze28l";
//
//		// Queries to execute
//		// LaneIdQuery: SQL query to select lane_id based on lane_code
//		String LaneIdQuery = "select lane_id from lanes_and_portals where lane_code = 'OUT-GATE-PORTAL-106'";
//		String ExecutionStatusQuery = "select * from node_executions where workflow_execution_id = "+ workflowExecutionIdprintResults3 + " and type = '" + StartTypeColumn + "'";
//		
//
//		try (Connection conn = DriverManager.getConnection(url, user, password)) {
//			// Print success message if connection is established
//			System.out.println("Connected to SQL Server successfully!");
//
//			// Execute the query to retrieve lane_id
//			executeLaneQuery(conn, LaneIdQuery);
//			StatusCheckQuery3(conn, ExecutionStatusQuery);
//	
//			
//
//		} catch (SQLException e) {
//			System.out.println("SQL Connection Error!" + e);
//			e.printStackTrace();
//		}
//	}

	// Method to execute simple queries
	/**
	 * Executes a lane query and processes the results to trigger subsequent
	 * workflow queries
	 * 
	 * @param conn  Active database connection (should be already established)
	 * @param query SQL query string to execute for lane information
	 */
	private static void executeLaneQuery(Connection conn, String query) {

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
			String printResults1 = LaneIdprintResults1(rs);
			// Construct workflow deployment query using retrieved lane_id
			String WorkflowDeploymentQuery = "select workflow_deployment_id from workflow_deployments where lane_id = "
					+ printResults1 + " and is_active = 1 and is_deleted = 0";
			// Execute subsequent workflow query
			executeWorkflowQuery2(conn, WorkflowDeploymentQuery);

		} catch (SQLException e) {
			System.out.println("Error executing query: " + query + e);
			e.printStackTrace();
		}
	}

	// Method to execute simple queries
	/**
	 * Executes a workflow query and processes the results to trigger subsequent
	 * workflow execution queries
	 * 
	 * @param conn  Active database connection (should be already established)
	 * @param query SQL query string to execute for workflow deployment information
	 * @return Always returns false; consider revising to indicate success or
	 *         failure
	 */
	private static boolean executeWorkflowQuery2(Connection conn, String query) {
		try
		// Create statement object for executing SQL queries
		(Statement stmt = conn.createStatement();
				// Execute the query and get result set
				ResultSet rs = stmt.executeQuery(query)) {
			// Debug: Print result set metadata
			System.out.println(rs);
			// Display the executing query for monitoring purposes
			System.out.println("\nExecuting Query: " + query);
			// Process result set to get workflow deployment ID
			String printResults2 = WorkflowdeploymentIdprintResults2(rs);
			// Construct workflow execution query using retrieved workflow deployment ID
			String WorkflowExecutionId = "select top 1 * from  workflow_executions where workflow_deployment_id = "
					+ printResults2 + " order by workflow_execution_id desc  -- Ingate portal 101";
			// Execute subsequent workflow execution query
			executeWorkflowExecutionQuery3(conn, WorkflowExecutionId);

		} catch (SQLException e) {
			System.out.println("Error executing query: " + query);
			e.printStackTrace();
		}
		return false;
	}

	// Method to execute simple queries

	/**
	 * Executes a workflow execution query and processes the results to check
	 * execution statuses
	 * 
	 * @param conn  Active database connection (should be already established)
	 * @param query SQL query string to execute for workflow execution information
	 * @return Always returns null; consider revising to return meaningful data
	 */
	private static String executeWorkflowExecutionQuery3(Connection conn, String query) {
		String executeWorkflowExecutionQuery3 = null;
		try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
			// Debug: Print result set metadata
			System.out.println(rs);

			// Process result set to get workflow execution ID
			String workflowExecutionIdprintResults3 = WorkflowExecutionIdprintResults3(rs);
			System.out.println("workflowExecutionIdprintResults3: " + workflowExecutionIdprintResults3);

			// Define column names for different execution types
			String StartTypeColumn = "START";
			String InputOutputTypeColumn = "INPUT_OUTPUT";
			String DecisionTypeColumn = "DECISION";
			String DecisionResult = "DECISION_RESULT";
			String ManualInput = "MANUAL_INPUT";

			// Define status constants
			String CompletedStatus = "COMPLETED";
			String QueuedStatus = "QUEUED";

			// Get execution status for each type
			String StartexecutionStatus = ExecutionStatusQuery5(workflowExecutionIdprintResults3, StartTypeColumn);
			System.out.println("StartexecutionStatus:" + StartexecutionStatus);
			String executionStatusQuery_Return_Start = ExecutionStatusQuery_Return_Status(conn, StartexecutionStatus);

			// Get Input Status
			String InputOutputexecutionStatus = ExecutionStatusQuery5(workflowExecutionIdprintResults3,
					InputOutputTypeColumn);
			System.out.println("InputOutputexecutionStatus:" + InputOutputexecutionStatus);
			String executionStatusQuery_Return_Status_Input = ExecutionStatusQuery_Return_Status(conn,
					InputOutputexecutionStatus);

			// Get Decision Type
			String DecisionTypeexecutionStatus = ExecutionStatusQuery5(workflowExecutionIdprintResults3,
					DecisionTypeColumn);
			System.out.println("DecisionTypeexecutionStatus:" + DecisionTypeexecutionStatus);
			String executionStatusQuery_Return_Status_Decision = ExecutionStatusQuery_Return_Status(conn,
					DecisionTypeexecutionStatus);

			// Get Decision Result
			String DecisionResultexecutionStatus = ExecutionStatusQuery5(workflowExecutionIdprintResults3,
					DecisionResult);
			System.out.println("DecisionResultexecutionStatus:" + DecisionResultexecutionStatus);
			String executionStatusQuery_Return_Status_Decision_Result = ExecutionStatusQuery_Return_Status(conn,
					DecisionResultexecutionStatus);

			// Get Manual Input
			String ManualexecutionStatus = ExecutionStatusQuery5(workflowExecutionIdprintResults3, ManualInput);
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
			System.out.println("Error executing query: " + query);
			e.printStackTrace();
		}
		return executeWorkflowExecutionQuery3;
	}

	// Method to execute simple queries
	private static void ExecutionStatusQuery4(Connection conn, String query) {
		try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
			System.out.println(rs);

			String executionStatusprintResults = ExecutionStatusprintResults(rs);
			System.out.println("executionStatusprintResults :" + executionStatusprintResults);

		} catch (SQLException e) {
			System.out.println("Error executing query: " + query);
			e.printStackTrace();
		}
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

	// Method to execute simple queries
	private static String ExecutionStatusQuery5(String workflowExecutionIdprintResults3, String StartTypeColumn) {

		String ExecutionStatusQuery = "select * from node_executions where workflow_execution_id = "
				+ workflowExecutionIdprintResults3 + " and type = '" + StartTypeColumn + "'";

		return ExecutionStatusQuery;

	}

	// Method to execute queries with a parameter
	private static void executeQueryWithParam(Connection conn, String query, int param) {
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

	// Method to print query results dynamically
	private static void printResults(ResultSet rs) throws SQLException {
		ResultSetMetaData metaData = rs.getMetaData();
		int columnCount = metaData.getColumnCount();

		while (rs.next()) {
			for (int i = 1; i <= columnCount; i++) {
				System.out.print(metaData.getColumnName(i) + ": " + rs.getString(i) + " | ");
			}
			System.out.println();
		}
	}

	/**
	 * Retrieves and prints the lane ID from a result set.
	 * 
	 * @param rs ResultSet containing the query results
	 * @return The lane ID as a string
	 * @throws SQLException If an error occurs while accessing the result set
	 */
	private static String LaneIdprintResults1(ResultSet rs) throws SQLException {
		// ResultSetMetaData metaData = rs.getMetaData();
		// int columnCount = metaData.getColumnCount();

		// Move to the first row in the result set
		rs.next();
		// Retrieve the first column value (lane ID) as a string
		String value = rs.getString(1);
		// Print the retrieved value for debugging purposes
		System.out.println(value);
		return value;
	}

	/**
	 * Retrieves and prints the workflow deployment ID from a result set.
	 * 
	 * @param rs ResultSet containing the query results
	 * @return The workflow deployment ID as a string
	 * @throws SQLException If an error occurs while accessing the result set
	 */
	private static String WorkflowdeploymentIdprintResults2(ResultSet rs) throws SQLException {
		// Move to the first row in the result set
		rs.next();
		// Retrieve the first column value (workflow deployment ID) as a string
		String value = rs.getString(1);
		// Print the retrieved value for debugging purposes
		System.out.println(value);
		return value;
	}

	/**
	 * Retrieves and prints the workflow execution ID from a result set.
	 * 
	 * @param rs ResultSet containing the query results
	 * @return The workflow execution ID as a string
	 * @throws SQLException If an error occurs while accessing the result set
	 */

	private static String WorkflowExecutionIdprintResults3(ResultSet rs) throws SQLException {
		// Move to the first row in the result set
		rs.next();
		// Retrieve the first column value (workflow execution ID) as a string
		String value = rs.getString(1);
		System.out.println(value);
		return value;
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

	private static String StatusCheckQuery3(Connection conn, String query) {
		String StatusCheckQuery3 = null;
		try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
			// Debug: Print result set metadata
			System.out.println(rs);

			// Process result set to get workflow execution ID
			String workflowExecutionIdprintResults3 = ExecutionStatusprintResults(rs);
			System.out.println("workflowExecutionIdprintResults3: " + workflowExecutionIdprintResults3);

			// Define column names for different execution types
			String ManualInputTypeColumn = "MANUAL_INPUT_TERMINATOR";
			String ConnectorTypeColumn = "CONNECTOR";
			String ConnectorResponseTypeColumn = "CONNECTOR_RESPONSE";
			String WorkflowTerminatornResult = "WORKFLOW_TERMINATOR";

			// Define status constants
			String CompletedStatus = "COMPLETED";

			// Get execution status for each type
			String StartexecutionStatus = ExecutionStatusQuery5(workflowExecutionIdprintResults3,
					ManualInputTypeColumn);
			System.out.println("StartexecutionStatus:" + StartexecutionStatus);
			String executionStatusQuery_Return_Start = ExecutionStatusQuery_Return_Status(conn, StartexecutionStatus);

			// Get Input Status
			String InputOutputexecutionStatus = ExecutionStatusQuery5(workflowExecutionIdprintResults3,
					ConnectorTypeColumn);
			System.out.println("InputOutputexecutionStatus:" + InputOutputexecutionStatus);
			String executionStatusQuery_Return_Status_Input = ExecutionStatusQuery_Return_Status(conn,
					InputOutputexecutionStatus);

			// Get Decision Type
			String DecisionTypeexecutionStatus = ExecutionStatusQuery5(workflowExecutionIdprintResults3,
					ConnectorResponseTypeColumn);
			System.out.println("DecisionTypeexecutionStatus:" + DecisionTypeexecutionStatus);
			String executionStatusQuery_Return_Status_Decision = ExecutionStatusQuery_Return_Status(conn,
					ConnectorResponseTypeColumn);

			// Get Decision Result
			String DecisionResultexecutionStatus = ExecutionStatusQuery5(workflowExecutionIdprintResults3,
					WorkflowTerminatornResult);
			System.out.println("DecisionResultexecutionStatus:" + DecisionResultexecutionStatus);
			String executionStatusQuery_Return_Status_Decision_Result = ExecutionStatusQuery_Return_Status(conn,
					WorkflowTerminatornResult);

			// Display execution status for each type
			if (executionStatusQuery_Return_Start.equals(CompletedStatus)) {
				System.out.println("Manual Type : Completed Status Displayed");
			} else {
				System.out.println("Manual Type : Completed Status is not Displayed");
			}

			if (executionStatusQuery_Return_Status_Input.equals(CompletedStatus)) {
				System.out.println("Connector : Completed Status Displayed");
			} else {
				System.out.println("Connector : Completed Status is not Displayed");
			}

			if (executionStatusQuery_Return_Status_Decision.equals(CompletedStatus)) {
				System.out.println("CONNECTOR_RESPONSE : Completed Status Displayed");
			} else {
				System.out.println("CONNECTOR_RESPONSE : Completed Status is not Displayed");
			}

			if (executionStatusQuery_Return_Status_Decision_Result.equals(CompletedStatus)) {
				System.out.println("WORKFLOW_TERMINATOR : Completed Status Displayed");
			} else {
				System.out.println("WORKFLOW_TERMINATOR : Completed Status is not Displayed");
			}

		} catch (SQLException e) {
			System.out.println("Error executing query: " + query);
			e.printStackTrace();
		}
		return StatusCheckQuery3;
	}

}
