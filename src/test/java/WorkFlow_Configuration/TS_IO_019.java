package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_019 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_019";
		testDescription = "Verify whether The edit icon will be displayed in the added grids and  Verify whether the user can able to edit the following columns:"
				+ "1.Field \r\n"
				+ "2.Field Type\r\n"
				+ "3.Default Value";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_019() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Navigate_IO_Screen();
		a.Edit_FieldMapping();
	}                   
}