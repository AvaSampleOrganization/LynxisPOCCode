package Edit_Area;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Edit_Area;






public class TS_MS_30 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_30";
		testDescription = "Verify the data is already entered in the input field.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_30() throws Exception {
		Edit_Area a = new Edit_Area(driver, node);
		a.login_as_local();
		a.EditNavigation();   
		a.VerifyDataEntered("Edit_Area", "AreaNameField");                                         
	}                                                                                                                                                                                                                                                                                                              
  
}
