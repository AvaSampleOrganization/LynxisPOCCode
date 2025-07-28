package Edit_Area;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Edit_Area;






public class TS_MS_20 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_20";
		testDescription = "Verify the user is able to Navigate to the Edit Area Screen.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_20() throws Exception {
		Edit_Area a = new Edit_Area(driver, node);
		a.login_as_local();   
		a.EditNavigation();                                             
	}                                                                                                                                                                                                

}
