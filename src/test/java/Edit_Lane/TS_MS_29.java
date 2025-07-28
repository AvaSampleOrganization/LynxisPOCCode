package Edit_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Edit_Lane;





public class TS_MS_29 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_29";
		testDescription = "Verify the user is able to Navigate to the Edit Lane Screen and verify the UI.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_29() throws Exception {
		Edit_Lane a = new Edit_Lane(driver, node);
		a.login_as_local();   
		a.EditNavigation(); 
		a.VerifyUIEditScreen();  
		                             
	}                                                                                                                                                   

}
