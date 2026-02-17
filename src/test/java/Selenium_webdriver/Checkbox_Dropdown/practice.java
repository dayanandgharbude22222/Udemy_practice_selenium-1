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
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import baseclass.Baseclass;
import io.netty.handler.timeout.TimeoutException;
import pomclasses.Pom1;
import purchaseOrder.Billing;
import purchaseOrder.CommonMethods;
import purchaseOrder.GoodsDelivery;
import purchaseOrder.OrderCreate;
import purchaseOrder.Payment;
import utilityclass.Utilityclass;
import vendorPayment.PaymentVendor;

public class practice extends Baseclass {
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
		pm1.name(Utilityclass.getDataFromPF("username"));
		Thread.sleep(2000);
		pm1.psw(Utilityclass.getDataFromPF("password"));
		Thread.sleep(2000);
		pm1.b1();
		Thread.sleep(2000);   
		//------------------------------------------------------ Purchase Create -------------------------------------	
		pm1.purchase();
		Thread.sleep(2000);
		pv.vendorPayment();
		pv.vendorPaymentMade();
		Thread.sleep(2000);
		//		oc.clickPurchase();
		//		oc.Leave();
		//		oc.clickAction();
		//		oc.purchaseOrder();
		//		Thread.sleep(2000);
		oc.searchVendor();
		Thread.sleep(2000);
		pv.paymentCategory();
		pv.paymentMethod();
		pv.cashAccount();
		Thread.sleep(4000);
		//		pv.selectCheckBox();
		//		pv.amount();

		//-------1 ) Handle CheckBoxes ----------------------------------------------- -------------------------------------		

		// Scrolling Need
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500);");

		//total number of checkboxes
		List<WebElement> checkboxes=driver.findElements(By.xpath("//*[@id='inv_select_all']"));
		System.out.println("Total number of checkboxes:"+checkboxes.size()); 

		//Select all the checkboxes
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		WebElement waitElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='inv_select_all']")));
//		Actions actions = new Actions(driver);
//		actions.moveToElement(waitElement).click().perform();


		//Select all the Uncheckboxes
//		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));
//		WebElement unselectAllCheckbox = wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='inv_select_all']")));
//		actions.moveToElement(unselectAllCheckbox).click().perform();

		//select specific one checkbox
//		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(20));
//		WebElement waitElement2 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='vendor_billing_count0']")));
//		actions.moveToElement(waitElement2).click().perform();
		

//				for(int i=0;i<checkboxes.size();i++)
//				{
//					checkboxes.get(i).click();
//				}
//		
//				for(WebElement chkbox:checkboxes)
//				{
//					chkbox.click();
//				}
		
		
		

		
		
		
		
		
		
// Not Run---------------------------------------------------------------------------		
		
		//Select last 2 checkboxes
		// total Number of checkboxes-how many checkboxes to be selected= startign index
		//7-3= 4 ( startign index)
//		if (checkboxes.size() > 50) {
//		    for (int i = 50; i < checkboxes.size(); i++) {
//		        checkboxes.get(i).click();
//		    }
//		}


		
		
		
		//Select first 2 chekboxes

		for(int i=0;i<3;i++)
		{
			checkboxes.get(i).click();
		}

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
