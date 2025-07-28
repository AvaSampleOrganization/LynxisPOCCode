package Edit_Area;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Edit_Area;






public class TS_MS_23 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_23";
		testDescription = "Verify the user is able to verify the edit functionality in the Edit Area Screen.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_23() throws Exception {
		Edit_Area a = new Edit_Area(driver, node);
		a.login_as_local();
		a.EditNavigation();      
		a.EditFunctionality("UpdateButton", "AreaNameField", "DescriptionField", "AddCodeField", "EditToaster");                                             
	}                                                                                                                                                                                                                                                                                                           

}
