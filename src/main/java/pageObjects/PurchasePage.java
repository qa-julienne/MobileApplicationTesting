package pageObjects;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class PurchasePage extends BasePage
{

	//Constructor
	public PurchasePage(AndroidDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	
	//Locators
	
	//driver.findElement(By.name("q")).sendKeys("CloudBerry QA Bootcamp");
	//driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
	@FindBy(name = "q")
	WebElement field_Search;
	
	
	
	//Action Methods 
	
	public void getContext()
	{
		try {
			Thread.sleep(30000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Set<String> contexts = driver.getContextHandles();
		System.out.println(contexts);
		
	}
	
	public void switchToWebView()
	{
		driver.context("WEBVIEW_com.androidsample.generalstore");
	}
	
	public void txtSearchField()
	{
		field_Search.sendKeys("Cloudberry QA Bootcamp");
	}
	
	public void enterSearch()
	{
		field_Search.sendKeys(Keys.ENTER);
	}
	
	public void keyBackButton()
	{
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
	}
	

}
