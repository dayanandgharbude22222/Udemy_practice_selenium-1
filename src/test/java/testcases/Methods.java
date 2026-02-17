package testcases;
import java.io.IOException;

import java.util.ArrayList;
import java.util.Set;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.JavascriptExecutor;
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

public class Methods extends Baseclass {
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
		oc.clickPurchase();
//		oc.Leave();
		oc.clickAction();
		oc.purchaseOrder();
		oc.searchCustomer();
		Thread.sleep(2000);
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,500)");
		oc.selectItem1();
		Thread.sleep(2000);
		cm.saveButton();
		Thread.sleep(25000);
		
// 1) -----Get Commands --------------------------- 		
		String getTitle=driver.getTitle();
		System.out.println(getTitle);
		
		String getCurrentUrl=driver.getCurrentUrl();
		System.out.println(getCurrentUrl);
		
//		String getPageSource=driver.getPageSource();
//		System.out.println(getPageSource);
		
// 2) ------Navigation Methods -------------------------	
		driver.navigate().to("https://www.erphorizon.com/company/projv3may/index.php?r=invoice/index");
		driver.navigate().forward();		
		driver.navigate().back();
		driver.navigate().refresh();

// 3) ------Browser Methods 1) Close---------------------------	
		driver.manage().window().minimize();
		driver.manage().window().maximize();
//		driver.switchTo().
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("window.open('https://www.erphorizon.com/company/projv3may/index.php?r=billing-header/index');");
        jsExecutor.executeScript("window.open('https://www.erphorizon.com/company/projv3may/index.php?r=request-for-quotation/index');");
        jsExecutor.executeScript("window.open('https://www.erphorizon.com/company/projv3may/index.php?r=copy-sales-order/create');");
        jsExecutor.executeScript("window.open('https://www.erphorizon.com/company/projv3may/index.php?r=material-goods/index');");

		Thread.sleep(20);
		
		Set<String> WindowHandles= driver.getWindowHandles();
		System.out.println(WindowHandles);
		
		int countWindows= WindowHandles.size();
		System.out.println(countWindows);
		
		 String []handles= WindowHandles.toArray(new String[0]);
		 
		 for (int i = 0; i < handles.length; i++) {
	            // Switch to the first window (index 0) and close it
	            if (i == 0) {
	                driver.switchTo().window(handles[i]);
	                driver.close();
	                System.out.println("First window closed.");
	            }
	            // Switch to the last window (last index) and close it
	            if (i == handles.length - 1) {
	                driver.switchTo().window(handles[i]);
	                driver.close();
	                System.out.println("Last window closed.");
	            }
	        }
		 
		 Set<String> WindowHandlesNew= driver.getWindowHandles();
			System.out.println(WindowHandlesNew);
			
			int countWindows1= WindowHandlesNew.size();
			System.out.println(countWindows1);
		 
//		driver.close();
		Thread.sleep(20);
//		driver.quit();

		
		
//-----------------------------------------------------Goods Delivery Page ----------------------------------- 		
//		cm.actionButton();
		Thread.sleep(2000);
//		gd.clickGoodsDelivery();
		Thread.sleep(2000);
		cm.clickCheckBox();
		Thread.sleep(2000);
		gd.clickPostGoodsDelivery();
		Thread.sleep(2000);
		cm.clickSaveButton();
		Thread.sleep(3000);
		cm.clickBackButton();
		Thread.sleep(2000);
			
//-----------------------------------------------------Billing Invoice --------------------------------------		
		cm.actionButton();
		Thread.sleep(2000);
		bi.vendorInvoiceClick();
		Thread.sleep(2000);
		cm.actionDropdownPullright();
//		cm.actionDropdown();
		bi.vendorInvoiceOpen();
		Thread.sleep(2000);
		bi.PaymentTerms();
		cm.savecheckDownPay();
		Thread.sleep(2000);
		cm.ok();
		Thread.sleep(2000);
//		cm.savecheckDownPay();
		cm.backButtonSingle();
//----------------------------------------------------- Payment --------------------------------------------		
		cm.actionButton();        
//		p.PaymentClick();
		Thread.sleep(2000);
		p.paymentMethod();
		p.FinalPayment();
		Thread.sleep(15000);
		Set<String> AllIds = driver.getWindowHandles();
		ArrayList<String> ar = new ArrayList<String>(AllIds);
		String MainPageID = ar.get(0);
		System.out.println(MainPageID);
		String WindowpopupID = ar.get(1);
		System.out.println(WindowpopupID);
		driver.switchTo().window(WindowpopupID);
		
		pv.paymentCategory();
		pv.paymentMethod();
		pv.cashAccount();
		pv.amount();
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,400)");
		Thread.sleep(4000);
//		cm.clickSavePDF();
		cm.saveButton1();
		Thread.sleep(4000);
		cm.backButtonSingle();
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
