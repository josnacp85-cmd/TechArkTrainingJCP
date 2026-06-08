package com.automation.test;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.automation.base.BaseSalesForce;

import com.automation.utility.ExtentReportsUtility;

public class CreateAccountTest extends BaseSalesForce{
	private static Logger mylog =  LogManager.getLogger(CreateAccountTest.class);
	protected ExtentReportsUtility extentObject=ExtentReportsUtility.getInstance();
	@Test
	public void testcase10() throws Exception
	{

		
		WebElement switchToAccounts = driver.findElement(By.xpath("//*[@id='Account_Tab']"));
		mylog.info(switchToAccounts.isDisplayed());
		 extentObject.logTestInfo("Account Page is displayed");
		

			clickElement(switchToAccounts,"Account Button");
			
			WebElement switchToNewAccounts = driver.findElement(By.xpath("//*[@id='hotlist']/table/tbody/tr/td[2]/input"));
			
           //	switchToNewAccounts.click();
				clickElement(switchToNewAccounts,"New Accounts option");
				
			
				WebElement accountname = driver.findElement(By.xpath("//input[@name='acc2']"));
				enterText(accountname, "savings", "Account Name");
				
				WebElement clickToSave = driver.findElement(By.xpath("//*[@id='bottomButtonRow']/input[1]"));
				
				clickElement(clickToSave,"Save Button");
				
			

	}
	
	@Test
	public  void testcase11() throws Exception
	{
	
		WebElement switchToAccounts = driver.findElement(By.xpath("//*[@id='Account_Tab']"));
		mylog.info(switchToAccounts.isDisplayed());
		 extentObject.logTestInfo("Account Page is displayed");
			
			clickElement(switchToAccounts,"Account Button");
			   WebElement switchToNewView = driver.findElement(By.xpath("//a[contains(text(),'Create New View')]"));
				clickElement(switchToNewView,"New View Button");
				WebElement ViewName = driver.findElement(By.xpath("//input[@id='fname']"));
				enterText(ViewName, "Last Week", "View Name");
				
				WebElement ViewUniquename = driver.findElement(By.xpath("//input[@id='devname']"));
				
				clickElement(ViewUniquename,"View Unique name Button"); 
				WebElement clickToSave = driver.findElement(By.xpath("//div[@class='pbBottomButtons']//td[@class='pbButtonb']/input[@title='Save']"));
		
				clickElement(clickToSave,"Save");
	}
	
	@Test
	public  void testcase12() throws Exception {
		
		WebElement switchToAccounts = driver.findElement(By.xpath("//*[@id='Account_Tab']"));
		
		clickElement(switchToAccounts,"Account Button");
		
		WebElement editView = driver.findElement(By.xpath("//a[contains(text(),'Edit')]"));
		
		clickElement(editView,"Account Button");
		
		WebElement ViewName = driver.findElement(By.xpath("//input[@id='fname']"));
		enterText(ViewName, "View Style38", "View Name");
		
		WebElement ViewUniquename = driver.findElement(By.xpath("//input[@id='devname']"));
		enterText(ViewUniquename, "ViewStyle", "View Unique name");
		
		WebElement specifyFilter = driver.findElement(By.xpath("//input[@id='fscope1']"));
	
		clickElement(specifyFilter,"Specify Filter");
		
		
		WebElement FilterbyField = driver.findElement(By.xpath("//table[@class='declarativeFilterTable']//select[@id='fcol1']"));
		Select select = new Select(FilterbyField);
		select.selectByVisibleText("Account Name");
		
		WebElement FilterbyOperator = driver.findElement(By.xpath("//table[@class='declarativeFilterTable']//select[@id='fop1']"));
		Select select2 = new Select(FilterbyOperator);
		select2.selectByVisibleText("contains");
		
		WebElement FilterbyValue = driver.findElement(By.xpath("//table[@class='declarativeFilterTable']//input[@id='fval1']"));
		enterText(FilterbyValue, "a", "FilterbyValue");
		
		WebElement FieldToDisplayName = driver.findElement(By.xpath("//table[@class='layout']//option[@value='ACCOUNT.NAME']"));
	
		clickElement(FieldToDisplayName,"Field To Display Name");
		
		WebElement FieldToDisplayRightAdd = driver.findElement(By.xpath("//table[@class='layout']//a[@id='colselector_select_0_right']"));
	
		clickElement(FieldToDisplayRightAdd,"Field To Display right Add Button ");
		WebElement FieldToDisplayNum = driver.findElement(By.xpath("//table[@class='layout']//option[contains(text(),'Account Number')]"));
	
		clickElement(FieldToDisplayNum,"Field To Display Num ");
		
		clickElement(FieldToDisplayRightAdd,"Field To Display right Add Button ");
		WebElement FieldToDisplayDate = driver.findElement(By.xpath("//table[@class='layout']//option[contains(text(),'Last Modified Date')]"));
	
		clickElement(FieldToDisplayDate,"Field To Display Date ");
	
		clickElement(FieldToDisplayRightAdd,"Field To Display right Add Button ");
	
		WebElement clickToSave = driver.findElement(By.xpath("//div[@class='pbBottomButtons']//td[@class='pbButtonb']/input[@title='Save']"));
		
		clickElement(clickToSave,"Save");
		 extentObject.logTestInfo("Edit View Saved successfully");
	}
	
	@Test
	public  void testcase13() throws Exception
    {
    	
		WebElement switchToAccounts = driver.findElement(By.xpath("//*[@id='Account_Tab']"));
		mylog.info(switchToAccounts.isDisplayed());

		clickElement(switchToAccounts,"Account Button");
		WebElement switchToMerge= driver.findElement(By.xpath("//table[@class='toolsContent']//a[contains(text(),'Merge Accounts')]"));
		clickElement(switchToMerge,"Merge Option");
		WebElement switchtoSearchbox= driver.findElement(By.xpath("//input[@id='srch']"));
		enterText(switchtoSearchbox, "sa", "switchtoSearchbox");
		WebElement switchtoSearchbtn= driver.findElement(By.xpath("//input[@name='srchbutton']"));
		clickElement(switchtoSearchbtn,"Search Button");
		WebElement switchtoSelectbox1= driver.findElement(By.xpath("//table[@class='list']//input[@id='cid2']"));
		clickElement(switchtoSelectbox1,"Selectbox1  Button");
		WebElement switchtoSelectbox2= driver.findElement(By.xpath("//table[@class='list']//input[@id='cid3']"));
		clickElement(switchtoSelectbox2,"Selectbox2 Button");
		WebElement switchtoNextbtn= driver.findElement(By.xpath("//div[@class='pbWizardFooter']//input[@name='goNext']"));
		clickElement(switchtoNextbtn,"Next Button");
		WebElement switchtoMergebtn= driver.findElement(By.xpath("//div[@class='pbTopButtons']//input[@title='Merge']"));
		clickElement(switchtoMergebtn,"Merge Button");
		Alert alert=driver.switchTo().alert();
		alert.accept();
		 extentObject.logTestpassed("Merged account sucessfully ");
		
    }
	
	@Test
	public  void testcase14() throws Exception
    {
    
		WebElement switchToAccounts = driver.findElement(By.xpath("//*[@id='Account_Tab']"));
		mylog.info(switchToAccounts.isDisplayed());
		clickElement(switchToAccounts,"Account Button");
		
		WebElement switchToAccountsActivity= driver.findElement(By.xpath("//div[@class='lbBody']//a[contains(text(),'Accounts with last activity > 30 days')]"));
	
		clickElement(switchToAccountsActivity,"Account activity Button");
		Thread.sleep(2000);
		WebElement switchToDateField= driver.findElement(By.xpath("//input[@name='dateColumn']"));
		clickElement(switchToDateField,"Date Field");
		WebElement switchToDateFieldselect= driver.findElement(By.xpath("//div[contains(text(),'Created Date')]"));
		clickElement(switchToDateFieldselect,"Date Selected");
		//Select select=new Select(switchToDateField);
		//select.selectByVisibleText("Created Date");
		
        WebElement startDate= driver.findElement(By.xpath("//input[@name='startDate']/parent::div/img"));
        
	
		clickElement(startDate,"Start Date Button");
		
		List<WebElement> Frombuttons = driver.findElements(By.xpath("//button[text()='Today']"));

		WebElement FromToday = Frombuttons.get(0);
		
		clickElement(FromToday,"Todays Date");
		
		WebElement EndDate = driver.findElement(By.xpath("//input[@name='endDate']/parent::div/img"));
	
		clickElement(EndDate,"End Date");
		List<WebElement> Tobuttons = driver.findElements(By.xpath("//button[text()='Today']"));

		WebElement ToToday = Tobuttons.get(1);
		
	
		clickElement(ToToday,"Todays date");
		WebElement save= driver.findElement(By.xpath("//button[contains(text(),'Save')]"));
        
    	clickElement(save,"Save Button");
        
        String mainWindow=driver.getWindowHandle();
		for(String childWindow :driver.getWindowHandles()) {
			if(!childWindow.equalsIgnoreCase(mainWindow)) {
				driver.switchTo().window(childWindow);
			}
		}
        WebElement ReporterName= driver.findElement(By.id("saveReportDlg_reportNameField"));
        
     
    	clickElement(ReporterName,"Reporter Name");
        enterText(ReporterName, "New Report38", "Repoerter Name added");
    
       WebElement ReporterUniqueName= driver.findElement(By.id("saveReportDlg_DeveloperName"));
   
    	clickElement(ReporterUniqueName,"Reporter Unique Name");
       WebElement saveandrun= driver.findElement(By.xpath("//table[@id='dlgSaveAndRun']//button"));
       
   	clickElement(saveandrun,"Save and Run Button");
    extentObject.logTestpassed("New Report created");
   	
    }
	
}
