package Kafka;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Kafka;




public class TS_OG_001 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_IG_001";
		testDescription = "OutGate portal flow - Low Confidence	";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_IG_001() throws Exception {
		Kafka a = new Kafka(driver, node); 	
		a.isLowConfidenceContainerCreated(testdataload("Kafka_Data", "TS_OG_001", "OCR_Portal_Json"), testdataload("Kafka_Data", "TS_OG_001", "LPR_READ_Json"));
		
		
	}                                        

}
