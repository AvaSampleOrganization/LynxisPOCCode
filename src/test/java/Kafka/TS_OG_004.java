package Kafka;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Kafka;


public class TS_OG_004 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_OG_004";
		testDescription = "OutGate portal flow - Low Confidence - Bobtail";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_OG_004() throws Exception {
		Kafka a = new Kafka(driver, node); 	
		a.launch_Wobrowser("Kafka");
		a.isKafkaOCRCreated(testdataload("Kafka_Data", "TS_OG_004", "OCR_Portal_Json"));
		a.isEquimentCorrectionTakeWorkItem();
	}                                        

}
