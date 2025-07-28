package Config_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.Config_Lane;







public class TS_MS_14 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_14";
		testDescription = "Verify the user is able to navigate to the Config screen.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_14() throws Exception {
		Config_Lane a = new Config_Lane(driver, node);
		a.login_as_local();   
		// Set implicit wait (if not set globally)
		driver.manage().timeouts().implicitlyWait(20, java.util.concurrent.TimeUnit.SECONDS);
		a.ConfigurationLaneNavigation();                 
	}                                                                                                                                                                                                                                                                                                           

}
