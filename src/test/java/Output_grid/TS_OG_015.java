package Output_grid;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Output_grid;


public class TS_OG_015 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_OG_015";
		testDescription ="Verify whether the user is able to navigate to the Edit screen and verify the edit screen UI pop up.";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_OG_015() throws Exception {
		Output_grid a = new Output_grid(driver, node);
		a.login_as_local();
		a.OutputGridNavigation();   
		a.Add_Input_Navigation();
		a.verifyNewDevicesAddedInGrid();
		a.verifyEditPopUp();
		a.verify_UI_edit_pop_up();
		
	}                                                                                                                                                                                                 

}
