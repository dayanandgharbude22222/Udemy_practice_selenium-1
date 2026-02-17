package Actions_Mouse;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import baseclass.Baseclass;
import io.github.bonigarcia.wdm.WebDriverManager;
import pomclasses.Pom1;
import purchaseOrder.Billing;
import purchaseOrder.CommonMethods;
import purchaseOrder.GoodsDelivery;
import purchaseOrder.OrderCreate;
import purchaseOrder.Payment;
import utilityclass.Utilityclass;
import vendorPayment.PaymentVendor;

public class A30_Solution_DragAndDropGuru99  extends Baseclass {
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
	//	public void login() throws InterruptedException, IOException {
	//		Thread.sleep(2000);
	//------------------------------------------------------  package day -------------------------------------		

	public static void main(String args[])
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver =new ChromeDriver();

		driver.get("http://demo.guru99.com/test/drag_drop.html");					

		//Element(BANK) which need to drag.		
		WebElement From1=driver.findElement(By.xpath("//*[@id='credit2']/a"));	

		//Element(DEBIT SIDE) on which need to drop.		
		WebElement To1=driver.findElement(By.xpath("//*[@id='bank']/li"));					

		//Element(SALES) which need to drag.		
		WebElement From2=driver.findElement(By.xpath("//*[@id='credit1']/a"));

		//Element(CREDIT SIDE) on which need to drop.  		
		WebElement To2=driver.findElement(By.xpath("//*[@id='loan']/li"));					

		//Element(500) which need to drag.		
		WebElement From3=driver.findElement(By.xpath("//*[@id='fourth']/a"));					

		//Element(DEBIT SIDE) on which need to drop.		
		WebElement To3=driver.findElement(By.xpath("//*[@id='amt7']/li"));					

		//Element(500) which need to drag.		
		WebElement From4=driver.findElement(By.xpath("//*[@id='fourth']/a"));					

		//Element(CREDIT SIDE) on which need to drop.		
		WebElement To4=driver.findElement(By.xpath("//*[@id='amt8']/li"));					

		//Using Action class for drag and drop.		
		Actions act=new Actions(driver);					

		//BANK drag and drop.		
		act.dragAndDrop(From1, To1).build().perform();

		//SALES drag and drop.		
		act.dragAndDrop(From2, To2).build().perform();

		//500 drag and drop debit side.		
		act.dragAndDrop(From3, To3).build().perform();	

		//500 drag and drop credit side. 		
		act.dragAndDrop(From4, To4).build().perform();		

		//Verifying the Perfect! message.		
		if(driver.findElement(By.xpath("//a[contains(text(),'Perfect')]")).isDisplayed())							
		{		
			System.out.println("Perfect Displayed !!!");					
		}
		else
		{
			System.out.println("Perfect not Displayed !!!");					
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
