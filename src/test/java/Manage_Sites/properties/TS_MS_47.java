package Manage_Sites.properties;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site;




public class TS_MS_47 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_47";
		testDescription = "Verify whether the search can be applied for \"Name\" Lane in the grid";
		category = "Test";
		testAuthor = "Uday";
	}  
	
 
	@Test
	public void tS_MS_47() throws Exception {
		Manage_Site a = new Manage_Site(driver, node);  
		a.login_as_local(); 
		a.NavigateToSite();
		a.SearchFunction("LaneSearchField", "SecondElement", "SearchIcon", "FirstElementAfterSearch");                       
	}                                      

} 
