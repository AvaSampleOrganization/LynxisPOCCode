package pages;

import java.sql.*;

/**
 * Class to establish a connection to an MS SQL Server database and execute
 * queries.
 */
public class Test {
	/**
	 * Main method to test the database connection and execute queries.
	 *
	 * @param args Command-line arguments.
	 */
	public static void main(String[] args) {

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
			executeQuery(conn, LaneIdQuery, null, null);

		} catch (SQLException e) {
			System.out.println("SQL Connection Error!" + e);
			e.printStackTrace();
		}
	}

	/**
	 * Executes a SQL query and processes the results.
	 *
	 * @param conn                Active database connection.
	 * @param query               SQL query string to execute.
	 * @param workflowExecutionId Workflow execution ID (nullable).
	 * @param StartTypeColumn     Start type column (nullable).
	 */
	public static void executeQuery(Connection conn, String query, String workflowExecutionId, String StartTypeColumn) {
		try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
			System.out.println("Executing Query: " + query);
			printResults(rs); // Generic print results method

			// Specific logic based on the query type (example)
			if (query.contains("lanes_and_portals")) {
				String laneId = LaneIdprintResults1(rs);
				String WorkflowDeploymentQuery = "select workflow_deployment_id from workflow_deployments where lane_id = "
						+ laneId + " and is_active = 1 and is_deleted = 0";
				executeQuery(conn, WorkflowDeploymentQuery, null, null); // Recursive call for next query

			} else if (query.contains("workflow_deployments")) {
				String workflowDeploymentId = WorkflowdeploymentIdprintResults2(rs);
				String WorkflowExecutionId = "select top 1 * from  workflow_executions where workflow_deployment_id = "
						+ workflowDeploymentId + " order by workflow_execution_id desc  -- Ingate portal 101";
				executeQuery(conn, WorkflowExecutionId, null, null);

			} else if (query.contains("workflow_executions")) {
				String workflowExecutionIdprintResults3 = WorkflowExecutionIdprintResults3(rs);
				String ManualInputTypeColumn = "MANUAL_INPUT_TERMINATOR";
				String ConnectorTypeColumn = "CONNECTOR";
				String ConnectorResponseTypeColumn = "CONNECTOR_RESPONSE";
				String WorkflowTerminatornResult = "WORKFLOW_TERMINATOR";
				String CompletedStatus = "COMPLETED";
				String StartexecutionStatus = ExecutionStatusQuery5(workflowExecutionIdprintResults3,
						ManualInputTypeColumn);
				String executionStatusQuery_Return_Start = ExecutionStatusQuery_Return_Status(conn,
						StartexecutionStatus);

				// Get Input Status
				String InputOutputexecutionStatus = ExecutionStatusQuery5(workflowExecutionIdprintResults3,
						ConnectorTypeColumn);
				String executionStatusQuery_Return_Status_Input = ExecutionStatusQuery_Return_Status(conn,
						InputOutputexecutionStatus);

				// Get Decision Type
				String DecisionTypeexecutionStatus = ExecutionStatusQuery5(workflowExecutionIdprintResults3,
						ConnectorResponseTypeColumn);
				String executionStatusQuery_Return_Status_Decision = ExecutionStatusQuery_Return_Status(conn,
						ConnectorResponseTypeColumn);

				// Get Decision Result
				String DecisionResultexecutionStatus = ExecutionStatusQuery5(workflowExecutionIdprintResults3,
						WorkflowTerminatornResult);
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

			} else if (query.contains("node_executions")) {

				String executionStatusprintResults = ExecutionStatusprintResults(rs);
				System.out.println("executionStatusprintResults :" + executionStatusprintResults);

			}

		} catch (SQLException e) {
			System.out.println("Error executing query: " + query);
			e.printStackTrace();
		}
	}

	// Helper methods (moved inside the main class)
	private static String LaneIdprintResults1(ResultSet rs) throws SQLException {
		rs.next();
		String value = rs.getString(1);
		System.out.println("LaneId: " + value);
		return value;
	}

	private static String WorkflowdeploymentIdprintResults2(ResultSet rs) throws SQLException {
		rs.next();
		String value = rs.getString(1);
		System.out.println("WorkflowDeploymentId: " + value);
		return value;
	}

	private static String WorkflowExecutionIdprintResults3(ResultSet rs) throws SQLException {
		rs.next();
		String value = rs.getString(1);
		System.out.println("WorkflowExecutionId: " + value);
		return value;
	}

	private static String ExecutionStatusprintResults(ResultSet rs) throws SQLException {
		rs.next();
		String value = rs.getString("execution_status");
		System.out.println("ExecutionStatus: " + value);
		return value;
	}

	private static String ExecutionStatusQuery5(String workflowExecutionIdprintResults3, String StartTypeColumn) {
		String ExecutionStatusQuery = "select * from node_executions where workflow_execution_id = "
				+ workflowExecutionIdprintResults3 + " and type = '" + StartTypeColumn + "'";
		return ExecutionStatusQuery;
	}

	private static String ExecutionStatusQuery_Return_Status(Connection conn, String query) {
		String executionStatusprintResults = null;
		try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
			executionStatusprintResults = ExecutionStatusprintResults(rs);

		} catch (SQLException e) {
			System.out.println("Error executing query: " + query);
			e.printStackTrace();
		}
		return executionStatusprintResults;
	}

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
}
