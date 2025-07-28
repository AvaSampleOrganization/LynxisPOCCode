package Config_Area;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Config_Area;







public class TS_MS_27 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_27";
		testDescription = "Verify the user is able to verify the Functionalities in the Config Fields.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_27() throws Exception {
		Config_Area a = new Config_Area(driver, node);
		a.login_as_local();
		// Set implicit wait (if not set globally)
		driver.manage().timeouts().implicitlyWait(20, java.util.concurrent.TimeUnit.SECONDS);
		a.ConfigurationAreaNavigation();  
		a.VerifyFunctionalitiesInFields("ValueField");  
	}                                                                                                                                                                                                                                                                                                  

}
