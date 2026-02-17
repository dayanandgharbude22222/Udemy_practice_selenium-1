package Actions_Mouse;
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

public class A31_InteractwithElementsUsingJS  extends Baseclass {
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
		//ChromeDriver driver=new ChromeDriver();
		
				driver.get("https://testautomationpractice.blogspot.com/");
				driver.manage().window().maximize();
				
				driver.switchTo().frame(0);
				
				JavascriptExecutor js=(JavascriptExecutor) driver;
				//JavascriptExecutor js=driver;
				
				
				//First name - inputbox
				WebElement inputbox=driver.findElement(By.id("RESULT_TextField-1"));
				js.executeScript("arguments[0].setAttribute('value','john')", inputbox);
				
				//Radio button
				WebElement male_Rd=driver.findElement(By.id("RESULT_RadioButton-7_0"));
				//male_Rd.click();  //ClickInterceptedException
				js.executeScript("arguments[0].click();",male_Rd);
				
				
				//Checkbox
				WebElement chkbox=driver.findElement(By.id("RESULT_CheckBox-8_0"));
				js.executeScript("arguments[0].click();",chkbox);
				
				
				//button
				WebElement button=driver.findElement(By.id("FSsubmit"));
				js.executeScript("arguments[0].click();",button);
				
		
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
