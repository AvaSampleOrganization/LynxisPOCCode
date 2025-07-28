package Edit_Area;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Edit_Area;






public class TS_MS_25 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_25";
		testDescription = "Verify the user is able to verify the functionality in the Edit Area Screen Description field.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_25() throws Exception {
		Edit_Area a = new Edit_Area(driver, node);
		a.login_as_local();
		a.EditNavigation();   
		a.VerifyFunctionalitiesInFields("DescriptionField", 500);                                        
	}                                                                                                                                                                                                                                                                                                  

}
