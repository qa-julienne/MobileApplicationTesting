package testCases;

import java.util.Set;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import pageObjects.CartPage;
import pageObjects.HomePage;
import pageObjects.ProductsPage;
import pageObjects.PurchasePage;
import testBase.BaseClass;

public class TC07_CompletePurchase extends BaseClass
{

	@Test
	void testCompletePurchase()
	{
	
		HomePage hp = new HomePage(driver);
		hp.setName("Julienne");
		hp.clickLetsShop();
		ProductsPage pp = new ProductsPage(driver);
		pp.scrollToClickAddToCart();
		CartPage cp = new CartPage(driver);
		cp.clickCheckBox();
		cp.clickCompletePurchase();
		PurchasePage pp2 = new PurchasePage(driver);
		pp2.getContext();
		pp2.switchToWebView();
		pp2.txtSearchField();
		pp2.enterSearch();
		pp2.keyBackButton();
		cp.switchToNativeView();
		String YourName = hp.getNameConfirmation().getText();
		AssertJUnit.assertEquals(YourName,"Your Name");
		
	}
	
}
