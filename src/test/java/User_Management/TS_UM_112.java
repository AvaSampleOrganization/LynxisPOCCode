package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;

public class TS_UM_112 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_112";
		testDescription = "Verify whether the user is able to perform the mentioned functionalities in Display Name field. \"The user is able to perform the following functionalities in Display Name field-\r\n"
				+ "1. User can able to enter alphabetic characters\r\n"
				+ "2. User can able to enter Numeric characters\r\n"
				+ "3. User can able to enter Special characters\r\n"
				+ "4. User can able to enter a combination of alphabetic and numeric characters.\r\n"
				+ "5. User can able to enter a combination of numeric and special characters.\r\n"
				+ "6. User can able to enter a combination of special characters and alphabetic characters.\r\n"
				+ "7. User can able to enter alphanumeric characters along with special characters.\r\n"
				+ "8.User can able to copy & paste the alpha, numeric and special character \r\n"
				+ "9. User can able to enter a maximum of 255 characters\"";
		category = "test";
		testAuthor = "Nagaraj";
	}
 
	@Test
	public void tS_UM_112() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		waitUntilElementIsDisplayed(20, getLocators("User_Management", "admin_tab"));
		a.verify_usermanagement_navigation();
		a.verify_AddNewUser_navigation();
		a.verifyAllCombinations("User_Management", "DisplayName_Input", 200);
		
	}

}
