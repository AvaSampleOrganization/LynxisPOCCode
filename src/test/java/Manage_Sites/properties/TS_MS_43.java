package Manage_Sites.properties;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Site;




public class TS_MS_43 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_43";
		testDescription = "Verify whether the below mentioned columns can be sorted from ascending to decending";
		category = "Test";
		testAuthor = "Uday";
	}  
	
 
	@Test  
	public void tS_MS_43() throws Exception {
		Manage_Site a = new Manage_Site(driver, node);  
		a.login_as_local();    
		a.NavigateToSite();  
		a.verifySortFunctionality("TypeGridTitle", "TypeSortedColumn");                      
	}                                                    

}
