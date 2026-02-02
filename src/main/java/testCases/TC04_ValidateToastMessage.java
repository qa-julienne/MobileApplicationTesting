package testCases;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import testBase.BaseClass;

public class TC04_ValidateToastMessage extends BaseClass
{

	@Test
	void testValidateToastMessage() throws InterruptedException
	{
		HomePage hp = new HomePage(driver);
		hp.clickLetsShop();
		String toastMessage = hp.getToastMessage().getAttribute("name");
		System.out.println(toastMessage);
		AssertJUnit.assertEquals(toastMessage, "Please enter your name");
	}
}
