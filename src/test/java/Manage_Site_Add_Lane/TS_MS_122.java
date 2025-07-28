package Manage_Site_Add_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site_Add_Lane;



public class TS_MS_122 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_122";
		testDescription = "Verify whether the following breadcrumb will displayed in the Add Lane";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_122() throws Exception {
		Manage_Site_Add_Lane a = new Manage_Site_Add_Lane(driver, node);
		a.login_as_local();
		a.NavigateToAddLane();   
		a.VerifyBreadcrumbs("AdminBreadCrumbs", "ManageSiteBreadCrumbs", "NewLaneBreadCrumbs", "AdminScreen");
	}      

}
