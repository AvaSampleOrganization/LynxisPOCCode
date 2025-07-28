package input_grid;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.input_grid;

public class TS_IG_010 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_IG_010";
		testDescription = "Verify whether the user can able to enter the \" Device Name   \" field with ,\r\n"
				+ "1. User can able to enter alphabetic characters\r\n"
				+ "2. User can able to enter Numeric characters\r\n"
				+ "3. User can able to enter Special characters\r\n"
				+ "4. User can able to enter a combination of alphabetic and numeric characters.\r\n"
				+ "5. User can able to enter a combination of numeric and special characters.\r\n"
				+ "6. User can able to enter a combination of special characters and alphabetic characters.\r\n"
				+ "7. User can able to enter alphanumeric characters along with special characters.\r\n"
				+ "8.User can able to copy & paste the alpha, numeric and special character \r\n"
				+ "9. User can able to enter a maximum of 255 characters";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_IG_010() throws Exception {
		input_grid a = new input_grid(driver, node);
		a.login_as_local();
		a.InputGridNavigation(); 
		a.Add_Input_Navigation();
		a.verify_all_combinations_of_input_fields("input_grid","Device_name_field",255);       	
	}        

}
