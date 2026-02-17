package Window_Handles;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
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
import pomclasses.Pom1;
import purchaseOrder.Billing;
import purchaseOrder.CommonMethods;
import purchaseOrder.GoodsDelivery;
import purchaseOrder.OrderCreate;
import purchaseOrder.Payment;
import utilityclass.Utilityclass;
import vendorPayment.PaymentVendor;

public class Practice  extends Baseclass {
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
		//------------- package day ------------------------------------------------------------------------------		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();



		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement abc=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='http://www.orangehrm.com']")));
		abc.click();

		//capture id's for browser windows
		Set<String> xyz=driver.getWindowHandles();
		System.out.println(xyz);

		//Approach1 - using List collection
		List<String> getWindowHandleslist = new ArrayList(xyz);// converted Set ---> List

		System.out.println(getWindowHandleslist);
		
		String MainWindow =getWindowHandleslist.get(0);
		String  Window_2=getWindowHandleslist.get(1);
		
		System.out.println("Main Window: " + MainWindow + ", Window 2: " + Window_2);
		
		//Swith to child window
		driver.switchTo().window(Window_2);
		WebElement d = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[contains(text(),'Contact Sales')])[2]")));
		d.click();
		driver.findElement(By.xpath("//input[@name='FullName']")).sendKeys("Rohit Sharma");
		driver.findElement(By.xpath("//input[@id='Form_getForm_Contact']")).sendKeys("7558647051");
		
		WebElement dropdown=driver.findElement(By.xpath("id="Form_getForm_Country""));
		
		
		//Switch to parent window
		driver.switchTo().window(MainWindow);
		

		
		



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
