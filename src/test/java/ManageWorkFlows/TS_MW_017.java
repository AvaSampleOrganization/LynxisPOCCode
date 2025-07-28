package ManageWorkFlows;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.ManageRoles;
import pages.ManageSite;
import pages.ManageWorkFlows;
import pages.UserManagement;

public class TS_MW_017  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_MW_017";
		testDescription = "Verify whether the user is able to perform the functionalities in Work Flow Name:\r\n"
				+ "					1. User can able to enter alphabetic characters\r\n"
				+ "					2. User can able to enter Numeric characters\r\n"
				+ "					3. User can able to enter Special characters\r\n"
				+ "					4. User can able to enter a combination of alphabetic and numeric characters.\r\n"
				+ "					5. User can able to enter a combination of numeric and special characters.\r\n"
				+ "					6. User can able to enter a combination of special characters and alphabetic characters.\r\n"
				+ "					7. User can able to enter alphanumeric characters along with special characters.\r\n"
				+ "					8.User can able to copy & paste the alpha, numeric and special character \r\n"
				+ "					9. User can able to enter a maximum of 200 characters\r\n"
				+ "					10. If the user exceeds the limit, they should not be able to type any further";
		category = "Smoke_test";
		testAuthor = "Lathika";
		
	}
	
	@Test
	public void Test() throws Exception {
		ManageWorkFlows o= new ManageWorkFlows(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample@123");
		Thread.sleep(3000);
		o.isWorkFlowNameCombinationVerified("TestWorkFlowName");
	}

}
