package testCases;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.ProductsPage;
import testBase.BaseClass;

public class TC03_ShopSelectingUnitesStates extends BaseClass
{

	@Test
	void testShopSelectingUnitedStates()
	{
		HomePage hp = new HomePage(driver);
		hp.scrollToClickUnitedStates();
		hp.setName("Julienne");
		hp.clickLetsShop();
		ProductsPage pp = new ProductsPage(driver);
		String PageTitle = pp.getProductPageConfirmation().getText();
		System.out.println(PageTitle);
		AssertJUnit.assertEquals(PageTitle, "Products");
	}
}
