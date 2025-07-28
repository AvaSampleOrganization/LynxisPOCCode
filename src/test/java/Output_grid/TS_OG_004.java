package Output_grid;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Output_grid;


public class TS_OG_004 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_OG_004";
		testDescription = "Verify the user is able to add the output, and verify the added output is displayed in the grid.";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_OG_004() throws Exception {
		Output_grid a = new Output_grid(driver, node);
		a.login_as_local();
		a.OutputGridNavigation(); 
		a.Add_Input_Navigation();
		a.verifyNewDevicesAddedInGrid();        	
	}                                                                               

}
