package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_012 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_012";
		testDescription = "Verify whether the following in line grid columns display under the Field Mapping\r\n"
				+ "-Filed\r\n"
				+ "-Field Type\r\n"
				+ "-Default Value\r\n"
				+ "-Actions- Add icon";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_012() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Navigate_IO_Screen();
		a.FieldMapping_UI("Mapping_Field", "Field");
		a.FieldMapping_UI("Field_Type", "Field Type");
		a.FieldMapping_UI("Default_Value", "Default Value");
		a.FieldMapping_UI("Plus_Button", "Plus Button");   
	}                                                             
}        