package input_grid;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.input_grid;

public class TS_IG_006 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_IG_006";
		testDescription = "Verify whether the following UI is displayed to the user in the \" Add Input\" pop-up \r\n"
				+ "\r\n"
				+ "* Title - Add Input \r\n"
				+ "* Cross Icon \r\n"
				+ "* Device Code - MND, INP, ANS, Placeholder - Enter Device Code\r\n"
				+ "* Device Name - MND, INP, ANS, Placeholder - Enter Device Name\r\n"
				+ "* Reverse State? - TGL, OPT\r\n"
				+ "* Initially High ? - TGL, OPT\r\n"
				+ "* Port - MND, INP, ANS, Placeholder - Enter Port\r\n"
				+ "* Label - Select Input \r\n"
				+ "* Tile - DXX , Device and name of the device\r\n"
				+ "* Cancel Button \r\n"
				+ "* Add button";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_IG_006() throws Exception {
		input_grid a = new input_grid(driver, node);
		a.login_as_local();
		a.InputGridNavigation(); 
		a.verifyUIElementsDisplayedInPopUp();       	
	}    

}
