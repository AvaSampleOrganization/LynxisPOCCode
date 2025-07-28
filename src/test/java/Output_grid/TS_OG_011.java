package Output_grid;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Output_grid;


public class TS_OG_011 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_OG_011";
		testDescription ="\"Verify whether the UI of the \\\" Select Input\\\" tiles should be displayed in below format, \\r\\n\"\r\n"
				+ "				+ \"\\r\\n\"\r\n"
				+ "				+ \"1. D11 - Device Number\\r\\n\"\r\n"
				+ "				+ \"2. Label - Device ( Greyed out) \\r\\n\"\r\n"
				+ "				+ \"3. Name of the Device \\r\\n\"\r\n"
				+ "				+ \"";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_OG_011() throws Exception {
		Output_grid a = new Output_grid(driver, node);
		a.login_as_local();
		a.OutputGridNavigation();   
		a.Add_Input_Navigation();
		a.verify_UI_select_inputs();         	
	}                                                                                                                      

}
