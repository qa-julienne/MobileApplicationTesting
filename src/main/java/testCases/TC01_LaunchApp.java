package testCases;

import java.util.Properties;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;


import pageObjects.HomePage;
import testBase.BaseClass;

public class TC01_LaunchApp extends BaseClass
{

	@Test
	void testLauchApp()
	{
		
		HomePage hp = new HomePage(driver);
		String YourName = hp.getNameConfirmation().getText();
		AssertJUnit.assertEquals(YourName,"Your Name");
		
		

	}
	
}
