package Config_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.Config_Lane;







public class TS_MS_22 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_22";
		testDescription = "Verify the user is able to verify the Cancel button.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_22() throws Exception {
		Config_Lane a = new Config_Lane(driver, node);
		a.login_as_local();   
		// Set implicit wait (if not set globally)
		driver.manage().timeouts().implicitlyWait(20, java.util.concurrent.TimeUnit.SECONDS);
		a.ConfigurationLaneNavigation();        
		a.CancelFunction();                                     
	}                                                                                                                                                                                                                                                                                                          

}
