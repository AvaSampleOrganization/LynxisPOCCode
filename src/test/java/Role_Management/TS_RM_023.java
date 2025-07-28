package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.Role_Management;


public class TS_RM_023 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_023";
		testDescription = "Verify whether the search can be applied for following column in the grid\r\n"
				+ "- Role Name\r\n"
				+ " - Created By\r\n"
				+ " - Last Modified By";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_023() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();  
		a.verify_search_applied_in_createdby_Lastmodified();
	}    

}
