package testCases;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import pageObjects.CartPage;
import pageObjects.HomePage;
import pageObjects.ProductsPage;
import testBase.BaseClass;

public class TC05_AddToCart extends BaseClass
{

	@Test
	void testAddToCart()
	{
		HomePage hp = new HomePage(driver);
		hp.setName("Julienne");
		hp.clickLetsShop();
		ProductsPage pp = new ProductsPage(driver);
		pp.scrollToClickAddToCart();
		CartPage cp = new CartPage(driver);
		String lastPageProduct = cp.getProductPageConfirmation().getText();
		System.out.println(lastPageProduct);
		AssertJUnit.assertEquals(lastPageProduct, "Jordan 6 Rings");
		
	}
	
}
