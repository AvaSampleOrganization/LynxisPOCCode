package Kafka;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Kafka;


public class TS_OG_007 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_OG_007";
		testDescription = "OutGate portal flow - Low Confidence - Three Container";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_OG_007() throws Exception {
		Kafka a = new Kafka(driver, node); 	
		a.launch_Wobrowser("Kafka");
		a.isKafkaDataCreated(testdataload("Kafka_Data", "TS_OG_007", "OCR_Portal_Json"), testdataload("Kafka_Data", "TS_OG_007", "LPR_READ_Json"));
		a.isEquimentCorrectionTakeWorkItem();
	}                                        

}
