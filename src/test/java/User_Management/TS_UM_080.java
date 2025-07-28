package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_080 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_080";
		testDescription = "Verify whether on click of the edit user is able to edit the filter and filter name and save it";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_080() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		//a.filter_navigation();
		a.SaveFilter();
		a.verify_edit_filter_function();
		a.delete_saved_filter();
	}                                      

}  
