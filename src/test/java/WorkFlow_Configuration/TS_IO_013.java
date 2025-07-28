package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_013 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_013";
		testDescription = "Verify whether the user is able to perform the functionalities in Field\r\n"
				+ "1. User can able to enter alphabetic characters\r\n"
				+ "2. User can able to enter Numeric characters\r\n"
				+ "3. User can able to enter Special characters\r\n"
				+ "4. User can able to enter a combination of alphabetic and numeric characters.\r\n"
				+ "5. User can able to enter a combination of numeric and special characters.\r\n"
				+ "6. User can able to enter a combination of special characters and alphabetic characters.\r\n"
				+ "7. User can able to enter alphanumeric characters along with special characters.\r\n"
				+ "8.User can able to copy & paste the alpha, numeric and special character \r\n"
				+ "9. User can able to enter a maximum of 255 characters\r\n"
				+ "10. If the user exceeds the limit, they should not be able to type any further";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_013() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Navigate_IO_Screen();
		a.VerifyFunctionalitiesInFields("Field_Type", 255);
	}                                                               
}        