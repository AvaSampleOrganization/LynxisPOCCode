package Add_Area;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Add_Area;





public class TS_MS_33 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_33";
		testDescription = "Verify the user is able to Add Area against a Site.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_33() throws Exception {
		Add_Area a = new Add_Area(driver, node);
		a.login_as_local();
		Thread.sleep(2000);
		a.AddAreaNavigation();        
		a.AddArea("AreaNameField", "DescriptionField", "AddCodeField", "AddButton", "SearchField", "FirstElementAfterSearch");    
		                             
	}                                                

}
