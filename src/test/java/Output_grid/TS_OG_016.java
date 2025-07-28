package Output_grid;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Output_grid;


public class TS_OG_016 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_OG_016";
		testDescription ="Verify whether the user is able to view the edited fields in the output grid.";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_OG_016() throws Exception {
		Output_grid a = new Output_grid(driver, node);
		a.login_as_local();
		a.OutputGridNavigation();   
		a.Add_Input_Navigation();
		a.verifyNewDevicesAddedInGrid();
		a.verifyEditPopUp();
		a.verify_fields_are_edited_savedin_grid();
		
	}                                                                                                                                                                                                 
  
}
