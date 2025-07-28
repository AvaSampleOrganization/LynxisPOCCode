package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_037  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_037";
		testDescription = "Verify whether on hovering the 'Password' field info icon the following message will be displayed-\r\n"
				+ " - Password must contain:\r\n"
				+ "  *At least 8 characters\r\n"
				+ "  *One uppercase letter\r\n"
				+ "  *One special character\r\n"
				+ "  *One number";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test037() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyPasswordInfo();
	}

}
