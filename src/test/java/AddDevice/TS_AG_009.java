package AddDevice;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.AddDevice;
import pages.ManageRoles;
import pages.ManageSite;
import pages.UserManagement;

public class TS_AG_009  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_TG_009";
		testDescription = "Verify whether the user is able to perform the following functionalities in Device Alias Name Input Field.\\\"\\r\\n\"\r\n"
				+ "				+ \"				+ \\\"				+ \\\\\\\"1. User can able to enter alphabetic characters\\\"\\r\\n\"\r\n"
				+ "				+ \"				+ \\\"				+ \\\\\\\"2. User can able to enter Numeric characters\\\"\\r\\n\"\r\n"
				+ "				+ \"				+ \\\"				+ \\\\\\\"3. User can able to enter Special characters\\\"\\r\\n\"\r\n"
				+ "				+ \"				+ \\\"				+ \\\\\\\"4. User can able to enter a combination of alphabetic and numeric characters.\\\"\\r\\n\"\r\n"
				+ "				+ \"				+ \\\"				+ \\\\\\\"5. User can able to enter a combination of numeric and special characters.\\\"\\r\\n\"\r\n"
				+ "				+ \"				+ \\\"				+ \\\\\\\"6. User can able to enter a combination of special characters and alphabetic characters.\\\"\\r\\n\"\r\n"
				+ "				+ \"				+ \\\"				+ \\\\\\\"7. User can able to enter alphanumeric characters along with special characters.\\\"\\r\\n\"\r\n"
				+ "				+ \"				+ \\\"				+ \\\\\\\"8.User can able to copy & paste the alpha, numeric and special character\\\"\\r\\n\"\r\n"
				+ "				+ \"				+ \\\"				+ \\\\\\\"9. User can able to enter a maximum of 255 characters\\\\\\\";";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
	}
	

	@Test
	public void Test() throws Exception {
		AddDevice o= new AddDevice(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("John31", "Sample123");
		Thread.sleep(3000);
		o.isToneDeviceAliasNameCombinationsVerified("DeviceAliasName");
	}
	
	
}
