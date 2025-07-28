package Add_Area;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Add_Area;





public class TS_MS_40 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_MS_40";
		testDescription = "\"Verify whether the error validation 'The Lane Code already exist'  displayed for the followings:\r\n"
				+ "1. When the Lane code is not unique\"";
		category = "Test";
		testAuthor = "Uday";
	}
	
 
	@Test
	public void tS_MS_40() throws Exception {
		Add_Area a = new Add_Area(driver, node);
		a.login_as_local();
		Thread.sleep(2000);
		a.AddAreaNavigation();          
		a.ValidationMessageCheck("AreaNameField", "DescriptionField", "AddCodeField", "AddButton"); 
		                             
	}                                                                                   

}
