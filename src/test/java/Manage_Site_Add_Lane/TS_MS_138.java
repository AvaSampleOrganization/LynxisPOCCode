package Manage_Site_Add_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site_Add_Lane;



public class TS_MS_138 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_138";
		testDescription = "\"Verify whether on click of the delete icon, delete confirmation, pop-up must be displayed with the following UI-\r\n"
				+ " \"\"Are you sure you want to delete the Lane\"\", with Yes and No button.\r\n"
				+ "\r\n"
				+ "\"";
		category = "Test";
		testAuthor = "Uday";
	}
	
   
	@Test
	public void tS_MS_138() throws Exception {
		Manage_Site_Add_Lane a = new Manage_Site_Add_Lane(driver, node);
		a.login_as_local();
		a.NavigateToAddLane();
		Thread.sleep(2000);
		a.clickElement(getLocators("Manage_Site_Add_Lane", "LaneFirstOpen"));
		a.DeleteFunctionality("LaneFirstDot", "ConfirmationDeleteButton", "YesConfirmationDeleteButton", "DeletedToasterMessage");
	}  
 
}
