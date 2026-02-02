package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class ProductsPage extends BasePage
{

	//Constructor
	public ProductsPage(AndroidDriver driver) 
	{
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	//Locators
	@AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.androidsample.generalstore:id/toolbar_title\")")
	WebElement confirmationText_Products;
	
	
	//driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
	@AndroidFindBy(id = "com.androidsample.generalstore:id/appbar_btn_cart")
	WebElement click_AddToCart;
	
			
	//Action Methods
	public WebElement getProductPageConfirmation()
	{
		return confirmationText_Products;
	}
	
	public void scrollToClickAddToCart()
	{
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))" + ".scrollTextIntoView(\"Jordan 6 Rings\")"));
		int productCount = driver.findElements(By.id("com.androidsample.generalstore:id/productName")).size();
		for(int i=0; i<productCount; i++)
		{
			String productName = driver.findElements(By.id("com.androidsample.generalstore:id/productName")).get(i).getText();
			
			if (productName.equalsIgnoreCase("Jordan 6 Rings")) 
			{
				driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).get(i).click();
			}
		}
		try {
			Thread.sleep(30000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		click_AddToCart.click();
	}

}
