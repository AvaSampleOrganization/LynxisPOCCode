package Manage_Sites.properties;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site;




public class TS_MS_48 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_48";
		testDescription = "Verify whether the search can be applied for \"Lane Type\" column in the grid";
		category = "Test";
		testAuthor = "Uday";
	}  
	
 
	@Test
	public void tS_MS_48() throws Exception {
		Manage_Site a = new Manage_Site(driver, node);  
		a.login_as_local(); 
		a.NavigateToSite();
		a.SearchFunction("LaneSearchField", "SecondElement", "SearchIcon", "FirstTypeElement");                       
	}                     
	
}