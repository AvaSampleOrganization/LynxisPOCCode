package Delete_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Delete_Lane;






public class TS_MS_23 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_23";
		testDescription = "Verify the user is able to Perform the Recover Lane Functionality.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_23() throws Exception {
		Delete_Lane a = new Delete_Lane(driver, node);
		a.login_as_local();   
		a.DeleteAreaNavigation();  
	 	a.ClickNoButton("NoConfirmationDeleteButton");       
	}                                                                                                                                                                                                                                                                                               

}
