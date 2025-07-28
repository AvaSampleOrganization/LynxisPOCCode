package Manage_Sites.properties;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site;




public class TS_MS_46 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_46";
		testDescription = "Verify whether on click of \" X\" icon, \"Device name\" popup will be closed";
		category = "Test";
		testAuthor = "Uday";
	}  
	
 
	@Test
	public void tS_MS_46() throws Exception {
		Manage_Site a = new Manage_Site(driver, node);  
		a.login_as_local(); 
		a.NavigateToSite();
		a.CloseIconDevicePoPUp();                           
	}                                 

}
