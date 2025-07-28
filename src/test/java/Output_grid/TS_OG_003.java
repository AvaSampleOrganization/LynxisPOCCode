package Output_grid;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Output_grid;


public class TS_OG_003 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_OG_003";
		testDescription = "Verify whether the following UI is displayed to the user in the \\\" Add Input\\\" pop-up \\r\\n\"\r\n"
				+ "				+ \"\\r\\n\"\r\n"
				+ "				+ \"* Title - Add Input \\r\\n\"\r\n"
				+ "				+ \"* Cross Icon \\r\\n\"\r\n"
				+ "				+ \"* Device Code - MND, INP, ANS, Placeholder - Enter Device Code\\r\\n\"\r\n"
				+ "				+ \"* Device Name - MND, INP, ANS, Placeholder - Enter Device Name\\r\\n\"\r\n"
				+ "				+ \"* Reverse State? - TGL, OPT\\r\\n\"\r\n"
				+ "				+ \"* Initially High ? - TGL, OPT\\r\\n\"\r\n"
				+ "				+ \"* Port - MND, INP, ANS, Placeholder - Enter Port\\r\\n\"\r\n"
				+ "				+ \"* Label - Select Input \\r\\n\"\r\n"
				+ "				+ \"* Tile - DXX , Device and name of the device\\r\\n\"\r\n"
				+ "				+ \"* Cancel Button \\r\\n\"\r\n"
				+ "				+ \"* Add button";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_OG_003() throws Exception {
		Output_grid a = new Output_grid(driver, node);
		a.login_as_local();
		a.OutputGridNavigation();  
		a.verifyUIElementsDisplayedInPopUp();      	
	}                     

}
