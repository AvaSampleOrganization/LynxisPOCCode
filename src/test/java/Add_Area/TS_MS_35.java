package Add_Area;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Add_Area;





public class TS_MS_35 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_35";
		testDescription = "Verify the user is able to Cancel button in Add screen.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_35() throws Exception {
		Add_Area a = new Add_Area(driver, node);
		a.login_as_local();
		Thread.sleep(2000);
		a.AddAreaNavigation();        
		a.AddButtonEnableCheck("AreaNameField", "DescriptionField", "AddCodeField", "AddButton");        
		                             
	}                                                                              

}
