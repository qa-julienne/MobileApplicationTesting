package testCases;

import java.util.Properties;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.ProductsPage;
import testBase.BaseClass;

public class TC02_LetsShop extends BaseClass 
{
	
	@Test
	void testLetsShop()
	{
		HomePage hp = new HomePage(driver);
		hp.setName("Julienne");
		hp.clickLetsShop();
		ProductsPage pp = new ProductsPage(driver);
		String PageTitle = pp.getProductPageConfirmation().getText();
		System.out.println(PageTitle);
		AssertJUnit.assertEquals(PageTitle, "Products");
	}
}
