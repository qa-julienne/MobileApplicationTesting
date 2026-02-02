package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class CartPage extends BasePage
{
	//Constructor
	public CartPage(AndroidDriver driver) 
	{
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	//Locators
	
	//String lastPageProduct = driver.findElement(By.id("com.androidsample.generalstore:id/productName")).getText();
	@AndroidFindBy(id = "com.androidsample.generalstore:id/productName")
	WebElement getText_ProductName;
	
	//WebElement ele = driver.findElement(By.id("com.androidsample.generalstore:id/termsButton"));
	@AndroidFindBy(id = "com.androidsample.generalstore:id/termsButton")
	WebElement click_TermsAndConditions;
	
	//String tAndc = driver.findElement(By.id("com.androidsample.generalstore:id/alertTitle")).getText();
	@AndroidFindBy(id = "com.androidsample.generalstore:id/alertTitle")
	WebElement ConfirmationTxt_TermsAndConditions;
	
	//driver.findElement(AppiumBy.className("android.widget.CheckBox")).click();
	@AndroidFindBy(className = "android.widget.CheckBox")
	WebElement click_CheckBox;
	
	//driver.findElement(By.id("com.androidsample.generalstore:id/btnProceed")).click();
	@AndroidFindBy(id = "com.androidsample.generalstore:id/btnProceed")
	WebElement btn_CompletePurchase;
	
	
	
	//Action Methods
	
	public WebElement getProductPageConfirmation()
	{
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return getText_ProductName;
	}
	
	public void clickTermsAndConditions()
	{
		WebElement ele = click_TermsAndConditions;
		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
			    "elementId", ((RemoteWebElement) ele).getId(),
			    "duration", 5000
			));
	}
	
	public WebElement getTermsAndConditionsTitle()
	{
		return ConfirmationTxt_TermsAndConditions;
	}
	
	public void clickCheckBox()
	{
		click_CheckBox.click();
	}
	
	public void clickCompletePurchase()
	{
		btn_CompletePurchase.click();
	}
	
	public void switchToNativeView()
	{
		driver.context("NATIVE_APP");
	}
	
}
