package Checkbox_Dropdown;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import baseclass.Baseclass;
import pomclasses.Pom1;
import purchaseOrder.Billing;
import purchaseOrder.CommonMethods;
import purchaseOrder.GoodsDelivery;
import purchaseOrder.OrderCreate;
import purchaseOrder.Payment;
import utilityclass.Utilityclass;
import vendorPayment.PaymentVendor;

public class A25_HandleCheckboxes  extends Baseclass {
	Pom1 pm1;
	OrderCreate oc;
	GoodsDelivery gd;
	Billing bi;
	CommonMethods cm;
	Payment p;
	PaymentVendor pv;
	int Testid;

	@BeforeClass
	public void openBrowser() throws InterruptedException, IOException {
		initialize();

		pm1 = new Pom1(driver);
		oc = new OrderCreate(driver);
		gd = new GoodsDelivery(driver);
		bi = new Billing(driver);
		cm  = new CommonMethods(driver);
		p = new Payment(driver);
		pv= new PaymentVendor(driver);
	}
	
	
	@BeforeMethod
	public void login() throws InterruptedException, IOException {
		Thread.sleep(2000);
//------------------------------------------------------  package day -------------------------------------		
		
		driver.get("https://itera-qa.azurewebsites.net/home/automation");
		driver.manage().window().maximize();
		
		//select specific one checkbox
		//driver.findElement(By.xpath("//input[@id='monday']")).click();
		
		//total number of checkboxes
		List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		System.out.println("Total number of checkboxes:"+checkboxes.size()); //7
		
		//Select all the checkboxes
		/*for(int i=0;i<checkboxes.size();i++)
		{
			checkboxes.get(i).click();
		}*/
		
		/*for(WebElement chkbox:checkboxes)
		{
			chkbox.click();
		}*/
		
		//Select last 2 checkboxes
		// total Number of checkboxes-how many checkboxes to be selected= startign index
		//7-3= 4 ( startign index)
		/*for(int i=4;i<checkboxes.size();i++)
		{
			checkboxes.get(i).click();
		}*/
		
		//Select first 2 chekboxes
		
		/*for(int i=0;i<3;i++)
		{
			checkboxes.get(i).click();
		}*/
		
		/*for(int i=0;i<checkboxes.size();i++)
		{
			if(i<2)
			{
			checkboxes.get(i).click();
			}
		}*/
		
		//clear/Uncheck checkboxes
		
		//Using normal for loop
		for(int i=0;i<3;i++)
		{
			checkboxes.get(i).click();
		}
		
		Thread.sleep(4000);
		
		/*for(int i=0;i<checkboxes.size();i++)
		{
			if(checkboxes.get(i).isSelected())
			{
			checkboxes.get(i).click();
			}
		}*/
		
		for(WebElement chkbox:checkboxes)
		{
			if(chkbox.isSelected())
			{
				chkbox.click();
			}
		}
//--------------------------------------------------------------------------------------------	
	}
	@Test(priority = 1)
	public void verifyAmount() throws EncryptedDocumentException, IOException, InterruptedException {
	//	String actual = p.finalText();
		String expected = Utilityclass.getDataFromExcel(1, 35);
		Reporter.log(expected, true);
//		Assert.assertEquals(actual, expected);
	}

	@AfterMethod
	public void logout(ITestResult Result) throws InterruptedException, IOException {
		if (Result.getStatus() == ITestResult.FAILURE) {
			Utilityclass.takeScreenShot(driver, Testid);
		}
	}

	@AfterClass
	public void closeBrowser() {

	}
}
