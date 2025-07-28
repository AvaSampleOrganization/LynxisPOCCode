package EditSite;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.AddDevice;
import pages.EditSite;
import pages.ManageRoles;
import pages.ManageSite;
import pages.UserManagement;

public class TS_ES_010  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_ES_010";
		testDescription = "\"Verify whether the user is able to perform the following functionalities in Email Input Field."
				+ "				+ \"				+ \\\"1. User can able to enter alphabetic characters"
				+ "				+ \"				+ \\\"2. User can able to enter Numeric characters"
				+ "				+ \"				+ \\\"3. User can able to enter Special characters"
				+ "				+ \"				+ \\\"4. User can able to enter a combination of alphabetic and numeric characters."
				+ "				+ \"				+ \\\"5. User can able to enter a combination of numeric and special characters."
				+ "				+ \"				+ \\\"6. User can able to enter a combination of special characters and alphabetic characters."
				+ "				+ \"				+ \\\"7. User can able to enter alphanumeric characters along with special characters."
				+ "				+ \"				+ \\\"8.User can able to copy & paste the alpha, numeric and special character"
				+ "				+ \"				+ \\\"9. User can able to enter a maximum of 255 characters";
		category = "Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test() throws Exception {
		EditSite o= new EditSite(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("John31", "Sample123");
		Thread.sleep(3000);
		o.isSiteBusinessFieldVerified("SiteBusiness");
		
	}

}
