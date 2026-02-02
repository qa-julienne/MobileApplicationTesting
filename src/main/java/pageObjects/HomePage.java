package pageObjects;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class HomePage extends BasePage
{

	//Constructor
	public HomePage(AndroidDriver driver) 
	{
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	//Locators
	//String homePage = driver.findElement(By.xpath("//android.widget.TextView[@text=\"Your Name\"]")).getText();
	@FindBy(xpath = "//android.widget.TextView[@text=\"Your Name\"]")
	WebElement confirmationText_YourName;
	
	//driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.androidsample.generalstore:id/nameField\")")).sendKeys("Julienne");
	@AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.androidsample.generalstore:id/nameField\")")
	WebElement txt_Name;
	
	//driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.androidsample.generalstore:id/btnLetsShop\")")).click();
	@AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.androidsample.generalstore:id/btnLetsShop\")")
	WebElement btn_LetsShop;
	
	//driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"United States\")")).click();
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"United States\")")
	WebElement select_Country;
	
	//String toastMessage = driver.findElement(By.xpath("(//android.widget.Toast)[1]")).getAttribute("name");
	@FindBy(xpath = "(//android.widget.Toast)[1]")
	
	WebElement txt_ToastMessage;
	
	//Action Methods
	
	public WebElement getNameConfirmation()
	{
		return confirmationText_YourName;
	}

	
	public void setName(String name)
	{
		txt_Name.sendKeys(name);
	}
	
	public void clickLetsShop()
	{
		btn_LetsShop.click();
	}
	
	public void scrollToClickUnitedStates()
	{
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))" + ".scrollTextIntoView(\"United States\")"));
		select_Country.click();
	}
	
	public WebElement getToastMessage()
	{
		
		return txt_ToastMessage;
	}
	
}
