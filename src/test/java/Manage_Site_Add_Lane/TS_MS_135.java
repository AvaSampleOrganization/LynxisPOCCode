package Manage_Site_Add_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site_Add_Lane;



public class TS_MS_135 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_135";
		testDescription = "Verify whether the following breadcrumb will displayed in the Edit  Lane";
		category = "Test";
		testAuthor = "Uday";
	}
	
   
	@Test
	public void tS_MS_135() throws Exception {
		Manage_Site_Add_Lane a = new Manage_Site_Add_Lane(driver, node);
		a.login_as_local();
		a.EditNavigation();     
		a.VerifyBreadcrumbs("AdminBreadCrumbs", "ManageSiteBreadCrumbs", "EditscreenBreadCrumbs", "AdminScreen");
	}        

}
