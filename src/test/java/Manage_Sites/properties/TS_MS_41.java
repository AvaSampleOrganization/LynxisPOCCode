package Manage_Sites.properties;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site;




public class TS_MS_41 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_41";
		testDescription = "\"Verify whether the Sort icon will be displayed to the user if there is more than two records are added to the below columns,\r\n"
				+ "\r\n"
				+ "*Lane\r\n"
				+ "*Type\r\n"
				+ "*Device\r\n"
				+ "*IP Address\r\n"
				+ "*# of IO's\"";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_MS_41() throws Exception {
		Manage_Site a = new Manage_Site(driver, node);
		a.login_as_local();
		a.NavigateToSite();   
		a.VerifyUIManageSites();                                 
	}       

}