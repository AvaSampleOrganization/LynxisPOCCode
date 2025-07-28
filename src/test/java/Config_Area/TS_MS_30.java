package Config_Area;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Config_Area;







public class TS_MS_30 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_30";
		testDescription = "Verify the user is able to verify the Save button functionality.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_30() throws Exception {
		Config_Area a = new Config_Area(driver, node);
		a.login_as_local(); 
		// Set implicit wait (if not set globally)
		driver.manage().timeouts().implicitlyWait(20, java.util.concurrent.TimeUnit.SECONDS);
		a.ConfigurationAreaNavigation();  
		a.SaveFunctions2();
		a.ConfigurationAreaNavigation();
		a.DeleteSavedConfig();
	}                                                                                                                                                                                                                                                                                                                           

}
