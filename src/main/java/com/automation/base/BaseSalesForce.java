package com.automation.base;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.automation.utility.Constants;
import com.automation.utility.PropertiesUtility;
import com.salesforce.oauth.SalesforceAuth;

public class BaseSalesForce extends BaseTest{
	
	private static Logger mylog = LogManager.getLogger(BaseSalesForce.class);	
	
	@BeforeMethod()
	@Parameters("BrowserName")
	public static void LaunchSalesForceAuth(@Optional("chrome") String browserName) throws InterruptedException {
<<<<<<< HEAD
		String consumerK="{Key}";
		String consumerS="{valiue}";
=======
		String consumerK="${consumer_K}";  
		String consumerS="${consumer_s}"; 
>>>>>>> 8657c92 (Remove Secret - final - rebase)
		SalesforceAuth auth=new SalesforceAuth(consumerK, consumerS, false);
	   String url=(auth.start());
	     mylog.info(url);
	    
	     if(driver == null) {
	    	 switch(browserName.toLowerCase()){
				case "chrome":
					driver=new ChromeDriver();
				break;
				case "firefox":
					driver=new FirefoxDriver();
				break;
				case "ie":
					driver=new InternetExplorerDriver();
				break;
				case "safari":
					driver=new SafariDriver();
				break;
				case "edge":
					driver=new EdgeDriver();
				break;
				default:mylog.info("Invalid Driver");
				break;
				}
			}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		}
	
	
	
	//@BeforeMethod()
	@Parameters("BrowserName")
	public static void LaunchSalesForceLogin(@Optional("chrome") String browserName) throws Exception {
		
		switch(browserName.toLowerCase()){
			case "chrome":
				driver=new ChromeDriver();
			break;
			case "firefox":
				driver=new FirefoxDriver();
			break;
			case "ie":
				driver=new InternetExplorerDriver();
			break;
			case "safari":
				driver=new SafariDriver();
			break;
			case "edge":
				driver=new EdgeDriver();
			break;
			default:mylog.info("Invalid Driver");
			break;
			
		}
		//driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url=PropertiesUtility.readDataFromPropertiesFile(Constants.APPLICATION_PROPERTIES, "url");
		GoTourl(url);
		}
	
	//@AfterMethod
	public static void closeBrowserWindow() throws InterruptedException {
		Thread.sleep(5000);
		driver.close();
	}
	
	public void salesforcelogin()
	{
		String UserNameData=PropertiesUtility.readDataFromPropertiesFile(Constants.APPLICATION_PROPERTIES,"userName");
		String PasswordData=PropertiesUtility.readDataFromPropertiesFile(Constants.APPLICATION_PROPERTIES,"passWord");
	WebElement usernamefield = driver.findElement(By.xpath("//*[@id=\"username\"]"));
	enterText(usernamefield,UserNameData, "usernameinfo");
	WebElement passworrdfield = driver.findElement(By.xpath("//*[@id=\"password\"]"));
	enterText(passworrdfield,PasswordData,"passwordinfo");
	WebElement submit= driver.findElement(By.xpath("//*[@id=\"Login\"]"));
	
	submit.click();
	
	
	}	

}
