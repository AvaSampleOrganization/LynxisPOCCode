package Delete_Area;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Delete_Area;





public class TS_MS_37 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_37";
		testDescription = "Verify the user is able to Delete the Area and Displayed with the Confirmation message along with the Status.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_37() throws Exception {
		Delete_Area a = new Delete_Area(driver, node);
		a.login_as_local();   
		a.DeleteAreaNavigation();
		a.DeleteFunctionality("ConfirmationDeleteButton", "YesConfirmationDeleteButton");  
		                             
	}                                                                                                                                  

}
