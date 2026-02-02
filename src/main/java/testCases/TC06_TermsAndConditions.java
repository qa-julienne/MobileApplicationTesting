package testCases;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import pageObjects.CartPage;
import pageObjects.HomePage;
import pageObjects.ProductsPage;
import testBase.BaseClass;

public class TC06_TermsAndConditions extends BaseClass
{

	@Test
	void testTermsAndConditions()
	{
		HomePage hp = new HomePage(driver);
		hp.setName("Julienne");
		hp.clickLetsShop();
		ProductsPage pp = new ProductsPage(driver);
		pp.scrollToClickAddToCart();
		CartPage cp = new CartPage(driver);
		cp.clickTermsAndConditions();
		String tAndc = cp.getTermsAndConditionsTitle().getText();
		System.out.println(tAndc);
		AssertJUnit.assertEquals(tAndc, "Terms Of Conditions");
	}

}
