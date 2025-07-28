package Output_grid;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Output_grid;


public class TS_OG_002 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_OG_002";
		testDescription = "Verify whether on click of \" + Output\" button, \" Add Output\" pop-up will be displayed to the user. ";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_OG_002() throws Exception {
		Output_grid a = new Output_grid(driver, node);
		a.login_as_local();
		a.OutputGridNavigation();  
		a.verifyAddInputPopUpDisplayed(10);      	
	}          

}
