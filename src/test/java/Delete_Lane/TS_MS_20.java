package Delete_Lane;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Delete_Lane;






public class TS_MS_20 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_20";
		testDescription = "Verify the user is able to Navigate to the Delete Lane Screen.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_20() throws Exception {
		Delete_Lane a = new Delete_Lane(driver, node);
		a.login_as_local();   
		a.DeleteAreaNavigation();  
		                             
	}                                                                                                                                                                                                    

}
