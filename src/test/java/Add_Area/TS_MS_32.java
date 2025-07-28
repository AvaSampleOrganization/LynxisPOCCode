package Add_Area;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Add_Area;





public class TS_MS_32 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_32";
		testDescription = "Verify the User is able to navigate to the Add Area Screen.";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_32() throws Exception {
		Add_Area a = new Add_Area(driver, node);
		a.login_as_local();
		Thread.sleep(2000);
		a.AddAreaNavigation();     
		                             
	}                  

}
