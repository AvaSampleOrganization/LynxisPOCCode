package Output_grid;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Output_grid;


public class TS_OG_005 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_OG_005";
		testDescription = "\"Verify whether the user can able to enter the \\\" Device Code   \\\" field with ,\\r\\n\"\r\n"
				+ "				+ \"1. User can able to enter alphabetic characters\\r\\n\"\r\n"
				+ "				+ \"2. User can able to enter Numeric characters\\r\\n\"\r\n"
				+ "				+ \"3. User can able to enter Special characters\\r\\n\"\r\n"
				+ "				+ \"4. User can able to enter a combination of alphabetic and numeric characters.\\r\\n\"\r\n"
				+ "				+ \"5. User can able to enter a combination of numeric and special characters.\\r\\n\"\r\n"
				+ "				+ \"6. User can able to enter a combination of special characters and alphabetic characters.\\r\\n\"\r\n"
				+ "				+ \"7. User can able to enter alphanumeric characters along with special characters.\\r\\n\"\r\n"
				+ "				+ \"8.User can able to copy & paste the alpha, numeric and special character \\r\\n\"\r\n"
				+ "				+ \"9. User can able to enter a maximum of 255 characters\"";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_OG_005() throws Exception {
		Output_grid a = new Output_grid(driver, node);
		a.login_as_local();
		a.OutputGridNavigation();   
		a.Add_Input_Navigation();
		a.verify_all_combinations_of_input_fields("Output_grid","Device_code_field",255);        	
	}                                                                                     

}
