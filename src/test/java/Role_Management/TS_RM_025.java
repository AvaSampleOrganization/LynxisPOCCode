package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.Role_Management;


public class TS_RM_025 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_025";
		testDescription = "Verify whether the no record found message displayed if there is no record found";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_025() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();  
		a.verify_no_records_found_if_there_is_no_records_found();
	}        

}
