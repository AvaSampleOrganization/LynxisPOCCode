package Output_grid;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Output_grid;


public class TS_OG_013 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_OG_013";
		testDescription ="Verify whether on entering the fields and by selecting the device and by clicking on X button, Entered data will not be saved to the Input Grid and pop-up will be closed";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_OG_013() throws Exception {
		Output_grid a = new Output_grid(driver, node);
		a.login_as_local();
		a.OutputGridNavigation();   
		a.Add_Input_Navigation();
		a.verify_clicking_x_icon_closes_popup();            	
	}                                                                                                                                                      

}
