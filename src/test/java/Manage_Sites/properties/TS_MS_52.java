package Manage_Sites.properties;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site;




public class TS_MS_52 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_52";
		testDescription = "Verify whether when there is no results for the searched keyword, \" No Records Found\" message should be displayed to the user";
		category = "Test";
		testAuthor = "Uday";
	}  
	
 
	@Test
	public void tS_MS_52() throws Exception {
		Manage_Site a = new Manage_Site(driver, node);     
		a.login_as_local(); 
		a.NavigateToSite();
		a.verifyHyphenDisplayedWhenNoRecords();                     
	}                   

}
