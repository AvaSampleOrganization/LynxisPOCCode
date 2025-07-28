package Manage_Site_Add_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site_Add_Lane;



public class TS_MS_123 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_123";
		testDescription = "Verify whether the user can return to the Manage site screen by clicking the back arrow in Add Lane page";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_123() throws Exception {
		Manage_Site_Add_Lane a = new Manage_Site_Add_Lane(driver, node);
		a.login_as_local();
		a.NavigateToAddLane();   
		a.VerifyBackicon("BackIconAddLane", "ManageSitesTitle");
	}             

}
