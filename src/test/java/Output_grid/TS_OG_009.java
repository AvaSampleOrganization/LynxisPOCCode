package Output_grid;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Output_grid;


public class TS_OG_009 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_OG_009";
		testDescription = "Verify whether the user should be able to enable the \\\" Reverse State?\\\" toggle to select \\\"Yes\\\"";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_OG_009() throws Exception {
		Output_grid a = new Output_grid(driver, node);
		a.login_as_local();
		a.OutputGridNavigation();   
		a.Add_Input_Navigation();
		a.verifyToggleEnabled("Output_grid", "Reverse_state_toggle");         	
	}                                                                                                               

}
