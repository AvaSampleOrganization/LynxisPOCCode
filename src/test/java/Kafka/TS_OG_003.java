package Kafka;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Kafka;


public class TS_OG_003 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_OG_003";
		testDescription = "OutGate portal flow - Low Confidence - Bare Chassis";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_OG_003() throws Exception {
		Kafka a = new Kafka(driver, node); 	
		a.isLowConfidenceContainerCreated(testdataload("Kafka_Data", "TS_OG_003", "OCR_Portal_Json"), testdataload("Kafka_Data", "TS_OG_003", "LPR_READ_Json"));
		
	}                                        

}
