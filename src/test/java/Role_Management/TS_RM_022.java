package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.Role_Management;


public class TS_RM_022 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_022";
		testDescription = "Verify whether the search results is displayed by clicking the enter key .";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_022() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();  
		a.verify_search_results_are_displayed_clicking_enter_key("SecondElementInRole", "First_element_after_search");
	}     

}
