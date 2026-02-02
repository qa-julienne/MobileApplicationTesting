package testBase;


import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;



public class BaseClass 
{
	public static AndroidDriver driver;
	
	
	@BeforeClass
	@Parameters({"deviceName"})
	public void LaunchAppTest(@Optional ("emulator-5554") String dn) throws URISyntaxException, MalformedURLException
	{
	
	UiAutomator2Options options = new UiAutomator2Options();
	options.setDeviceName(dn);
	
	options.setApp("/Users/juliennemckee/Workspace/December2025/MobileV1/resources/General-Store.apk");
	options.setChromedriverExecutable("/usr/local/bin/chromedriver");
	driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
	System.out.println(driver);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@AfterClass
	public void closeApp()//public keyword makes it run across the project
	{
		if (driver != null) {
	        driver.quit();
	    } else {
	        System.out.println("Driver was already null");
	    }
	}
	
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"//screenshots//" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;

	}
	
	
	
	
}
