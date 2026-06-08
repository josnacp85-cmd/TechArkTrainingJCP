package com.automation.base;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.automation.utility.ExtentReportsUtility;
import com.google.common.io.Files;

public class BaseTest {
	public static WebDriver driver;
	public static WebDriverWait wait;
	private static Logger mylog = LogManager.getLogger(BaseTest.class);
	private ExtentReportsUtility extentObject=ExtentReportsUtility.getInstance();
	 
	public static void GoTourl(String url) throws Exception {
		System.out.println("Launching from GoToURL ");
		driver.get(url);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		//driver.close();
	}
	
	

		public void enterText(WebElement ele, String data, String objectName)
		{
			if(ele.isDisplayed())
			{
				ele.clear();
				ele.sendKeys(data);
				mylog.info("data is entred in the "+objectName);
				extentObject.logTestInfo("data is entred in the "+objectName);
				
			}
			else
			{
				mylog.error(objectName+" is not displayed");
				extentObject.logTestFailed(objectName+" is not displayed");
			}
		}

		
		
		public void clickElement(WebElement ele, String objectName)
		{
			if(ele.isEnabled())
			{
				Actions actions=new Actions(driver);
				actions.moveToElement(ele).build().perform();
				ele.click();
				mylog.info(objectName+" is clicked");
				extentObject.logTestInfo(objectName+" is clicked");
			   
			}
			else
			{
				mylog.error(objectName+" is disabled");
				extentObject.logTestFailed(objectName+" is disabled");
			}
		}
		
		public  void selectElement(WebElement ele, String objectName)
		{
			if(!ele.isSelected())
			{
				ele.click();
				mylog.info(objectName+" is slected");
				extentObject.logTestInfo(objectName+" is slected");
			}
			else
			{
				mylog.error(objectName+" was already selected");
				extentObject.logTestFailed(objectName+" was already selected");
			}
		}
		
		
		public void takeScreenshot(String filepath)
		{
			 TakesScreenshot screenCapture = (TakesScreenshot)driver;
			File src=screenCapture.getScreenshotAs(OutputType.FILE);
			File destFile=new File(filepath);
			try {
				Files.copy(src, destFile);
				mylog.info("screenshot captured");
				extentObject.logTestInfo("screenshot captured");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				mylog.error("problem occured during scrrenshot taking");
				extentObject.logTestFailed("problem occured during scrrenshot taking");
			}
			
		}
		public  void waitForAlertPresent(long timeInSec,String ObjectName)
		{
			//mylog.info(ObjectName+ "waiting for visibility of alert box for maximum of "+timeInSec+ "sec");
			//extentObject.logTestInfo(ObjectName+ "waiting for visibility of alert box for maximum of "+timeInSec+ "sec");
			wait = new WebDriverWait(driver,Duration.ofSeconds(timeInSec));
			wait.until(ExpectedConditions.alertIsPresent());
		}
		
		public void waitForVisiblityOfElement(WebElement ele, long timeInSec, String ObjectName)
		{
			//mylog.info(ObjectName+ "waiting for visibility of WebElement for maximum of "+timeInSec+ "sec");
			//extentObject.logTestInfo(ObjectName+ "waiting for visibility of WebElement for maximum of "+timeInSec+ "sec");
			wait=new WebDriverWait(driver,Duration.ofSeconds(timeInSec));
			wait.until(ExpectedConditions.visibilityOf(ele));
		}
		
		public void waitForElementToClickable(WebElement ele, long timeInSec, String ObjectName)
		{
			//mylog.info(ObjectName+ "waiting for visibility of WebElement for maximum of "+timeInSec+ "sec");
			//extentObject.logTestInfo(ObjectName+ "waiting for visibility of WebElement for maximum of "+timeInSec+ "sec");
			//wait=new WebDriverWait(driver,Duration.ofSeconds(timeInSec));
			wait.until(ExpectedConditions.elementToBeClickable(ele));
		}
		public static void selectText(WebElement ele, String value)
		{
			Select select=new Select(ele);
			select.selectByValue(value);
		}
		
		public static void selectIndex(WebElement ele, int value)
		{
			Select select=new Select(ele);
			select.selectByIndex(value);
		}
		
		public static void selectVisibleText(WebElement ele, String value)
		{
			Select select=new Select(ele);
			select.selectByVisibleText(value);
		}
		
		public static void isElementVisible(WebElement ele, String Value) {
			if(ele.isDisplayed()) {
				//mylog.info(Value +" is displayed");
				//extentObject.logTestInfo(Value +" is displayed");
			}
			else {
				//mylog.error(Value +" not displayed");
				//extentObject.logTestFailed(Value +" not displayed");
			}
	
		}
		
		public boolean checkMenuItems(List<String> expected, List<WebElement> elements) {
			List<String> elementsTexts = new ArrayList<String>();
			boolean retvalue=false;
				for (WebElement el : elements) {
					elementsTexts.add(el.getText().trim());
					//mylog.info(el.getText());
					//extentObject.logTestInfo(el.getText());
				}
				
				return elementsTexts.equals(expected);
		}

}
