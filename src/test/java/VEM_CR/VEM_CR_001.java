package VEM_CR;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.User_Management;
import pages.VEM_CR;

public class VEM_CR_001 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "VEM_CR_001";
		testDescription = "Verify whether the following Details are  displayed in the Portal Images feature,\r\n"
				+ "\r\n" + "1.Portal images/ Live feed Header\r\n" + "2.Images and Live feed switch buttons\r\n"
				+ "3.Maximized view of Back Camera will displayed in default.\r\n"
				+ "4. other camera angles such as,\r\n" + " -Middle Back\r\n" + "-Top Front\r\n" + "-Middle Left\r\n"
				+ "-Middle Right\r\n" + "-Bottom Left\r\n" + "-Bottom Right\r\n"
				+ " - maximized view of the chosen angle.\r\n" + "5. \">\" Button";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void vEM_CR_001() throws Exception {
		VEM_CR a = new VEM_CR(driver, node);
		a.NavigateToTakeWorkItems();
		a.PortalImagesFeatures();

	}

}