package Manage_Site_Add_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site_Add_Lane;



public class TS_MS_139 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_139";
		testDescription = "\"Verify whether the user is able to perform the functionalities  on clicking the Cancle button:\r\n"
				+ "*The updated details will not get saved while clicking on the cancel button.\"";
		category = "Test";
		testAuthor = "Uday";
	}
	
   
	@Test
	public void tS_MS_139() throws Exception {
		Manage_Site_Add_Lane a = new Manage_Site_Add_Lane(driver, node);
		a.login_as_local();
		a.NavigateToAddLane();
		a.DeleteFunctionality("DeleteButton", "ConfirmationDeleteButton", "YesConfirmationDeleteButton", "DeletedToasterMessage");
	}  

}
