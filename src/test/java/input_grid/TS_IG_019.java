package input_grid;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.input_grid;

public class TS_IG_019 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IG_019";
		testDescription = "\"Verify whether on click of \\\" Edit\\\" icon, \\\"Edit Input\\\" pop-up will be displayed to the user with pre-filled data with the below UI\\r\\n\"\r\n"
				+ "				+ \"\\r\\n\"\r\n" + "				+ \"* Title - Edit Input \\r\\n\"\r\n"
				+ "				+ \"* Cross Icon \\r\\n\"\r\n"
				+ "				+ \"* Device Code - MND, INP, ANS, Placeholder - Enter Device Code\\r\\n\"\r\n"
				+ "				+ \"* Device Name - MND, INP, ANS, Placeholder - Enter Device Name\\r\\n\"\r\n"
				+ "				+ \"* Reverse State? - TGL, OPT\\r\\n\"\r\n"
				+ "				+ \"* Initially High ? - TGL, OPT\\r\\n\"\r\n"
				+ "				+ \"* Port - MND, INP, ANS, Placeholder - Enter Port\\r\\n\"\r\n"
				+ "				+ \"* Label - Select Input \\r\\n\"\r\n"
				+ "				+ \"* Tile - DXX , Device and name of the device\\r\\n\"\r\n"
				+ "				+ \"* Cancel Button \\r\\n\"\r\n" + "				+ \"* Add button\";\r\n" + "";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IG_019() throws Exception {
		input_grid a = new input_grid(driver, node);
		a.login_as_local();
		a.InputGridNavigation();
		a.verifyNewDevicesAddedInGrid();
		a.verifyEditPopUp();
		a.verify_UI_edit_pop_up();

	}        

}
