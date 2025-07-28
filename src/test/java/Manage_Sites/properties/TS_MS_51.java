package Manage_Sites.properties;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site;




public class TS_MS_51 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_51";
		testDescription = "Verify whether the search results is displayed by clicking the enter key .";
		category = "Test";
		testAuthor = "Uday";
	}  
	
 
	@Test
	public void tS_MS_51() throws Exception {
		Manage_Site a = new Manage_Site(driver, node);  
		a.login_as_local(); 
		a.NavigateToSite();
		a.SearchUsingEnterKey("LaneSearchField", "SecondElement", "FirstElementAfterSearch");                   
	}                         

}