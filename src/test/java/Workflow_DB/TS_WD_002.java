package Workflow_DB;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Workflow_DB;

public class TS_WD_002 extends WebBase {
	@BeforeTest
	public void setValues() {
		testName = "TS_WD_002";
		testDescription = "Verify Bloop - Return to Yard";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_WD_002() throws Exception {
		Workflow_DB a = new Workflow_DB(driver, node);
		a.login_as_local();
		a.Verify_Navigate_Insights();
		a.Verify_Reset_Lane();
		a.SwitchIndexKiosk();
		a.Verify_Kiosk_Screen();
		a.SwitchIndexKafka();
		a.Verify_BloopJSON();
		Thread.sleep(30000);
		a.checkLatestWorkflowExecutionStatus(getConfigurations("DBURL"), getConfigurations("userName"),
				getConfigurations("passWord"), getConfigurations("laneCode"));
		a.checkLatestWorkflowExecutionPayload(getConfigurations("DBURL"), getConfigurations("userName"),
				getConfigurations("passWord"), getConfigurations("laneCode"));
		a.SwitchIndex();
		a.login_as_local();
		a.NavigateToTakeWorkItemEquipmentCorrection();
		a.BareChasisContainerDataCheck("PortalBareChasisTitle", "PortalBareChasis_Chasis", "PortalRecordPage",
				"PortalSumbitButton_BareChasis");
		a.switchToTabByIndex(1);
		a.Verify_Enter_CDL();
		a.switchToTabByIndex(0);
		a.Verify_Outgate_Workitem();
		a.Verify_CDL_Outgate();
		a.Verify_Return_Yard();
		a.switchToTabByIndex(1);
		a.Verify_ReturnYard_Kiosk();
		a.switchToTabByIndex(2);
		a.Verify_TruckExitJSON();
		Thread.sleep(5000);
//		a.checkLatestWorkflowExecutionStatus(getConfigurations("DBURL"), getConfigurations("userName"),
//				getConfigurations("passWord"), getConfigurations("laneCode"));
//		a.checkLatestWorkflowExecutionPayload(getConfigurations("DBURL"), getConfigurations("userName"),
//				getConfigurations("passWord"), getConfigurations("laneCode"));
		a.checkLatestWorkflowExecutionStatusAndPayload(getConfigurations("DBURL"), getConfigurations("userName"),
				getConfigurations("passWord"), getConfigurations("laneCode"));
		// a.writeToExcel("testcomponents/WorkFlowLogs.xlsx", testName, null, null,
		// null);
	}
}
