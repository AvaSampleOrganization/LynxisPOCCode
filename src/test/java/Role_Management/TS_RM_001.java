package Role_Management;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Role_Management;


public class TS_RM_001 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_001";
		testDescription = "Verify whether the following details displayed to the Manage Role initially";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_001() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();  
		a.Role_Management_Navigation();
		a.Verfiy_following_details_displayed_initially();              	
	}                                                     

}
