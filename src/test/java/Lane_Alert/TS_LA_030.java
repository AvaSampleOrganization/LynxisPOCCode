package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_030 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_030";
		testDescription = "Verify whether the user is able to perform the mentioned functionalities in \"Filter Name\" field."
				+ "The user is able to perform the following functionalities in Filter Name field-\r\n"
				+ "1. User can able to enter alphabetic characters\r\n"
				+ "2. User can able to enter Numeric characters\r\n"
				+ "3. User can able to enter Special characters\r\n"
				+ "4. User can able to enter a combination of alphabetic and numeric characters.\r\n"
				+ "5. User can able to enter a combination of numeric and special characters.\r\n"
				+ "6. User can able to enter a combination of special characters and alphabetic characters.\r\n"
				+ "7. User can able to enter alphanumeric characters along with special characters.\r\n"
				+ "8.User can able to copy & paste the alpha, numeric and special character \r\n"
				+ "9. User can able to enter a maximum of 255 characters";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_030() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Filter_Navigation();
		a.verifySaveAndApplyFunctions();
		a.VerifyFilterNameField();
		a.VerifyFunctionalitiesInFields("Filter_Name", 255);  
	}  

}