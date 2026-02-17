package Actions_Mouse;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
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

public class A32_CaptureScreenshot  extends Baseclass {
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
		
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//Capture full page screenshot - selenium 3 & 4
		/*TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File trg=new File("C:\\Users\\pavan\\Aug19Batch\\seleniumproject\\screenshots\\fullpage.png");
		FileUtils.copyFile(src, trg);
		 */
		
		// capture screenshot of specific area from webpage -- selenium 4+
		
		/*WebElement featuredproducts=driver.findElement(By.xpath("//div[@class='product-grid home-page-product-grid']"));
		
		File src=featuredproducts.getScreenshotAs(OutputType.FILE);
		File trg=new File("C:\\Users\\pavan\\Aug19Batch\\seleniumproject\\screenshots\\featureproducts.png");
		FileUtils.copyFile(src, trg);
		*/
		
		// capture screenshot of specific Web element -- selenium 4+
		
			WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		
			File src=logo.getScreenshotAs(OutputType.FILE);
			File trg=new File("C:\\Users\\pavan\\Aug19Batch\\seleniumproject\\screenshots\\logo.png");
			FileUtils.copyFile(src, trg);
				
				
			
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
