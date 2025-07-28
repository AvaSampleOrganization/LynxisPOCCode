package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_008 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_008";
		testDescription = "Verify whether the search can be applied for Work Item column in the grid";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_008() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
	 	a.Verify_Search("WorkItem_Second_Element","WorkItem_First_Element");
	}                               
   
}