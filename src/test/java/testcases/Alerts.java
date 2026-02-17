package testcases;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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
import directInvoice.DirectInvoice;
import pomclasses.Pom1;
import purchaseOrder.Billing;
import purchaseOrder.CommonMethods;
import purchaseOrder.GoodsDelivery;
import purchaseOrder.OrderCreate;
import purchaseOrder.Payment;
import utilityclass.Utilityclass;

public class Alerts extends Baseclass {
	Pom1 pm1;
	OrderCreate oc;
	GoodsDelivery gd;
	Billing bi;
	CommonMethods cm;
	Payment p;
	DirectInvoice div;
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
		div = new DirectInvoice(driver);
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
//------------------------------------------------------ Alerts -------------------------------------	
		//driver.navigate().to("http://the-internet.herokuapp.com/basic_auth");	
		//syntax
		//http://username:password@the-internet.herokuapp.com/basic_auth
		//driver.navigate().to("http://admin:admin@the-internet.herokuapp.com/basic_auth");
		
		// 2) - HandleAlertusingExplicitwait
//		driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
	
		//driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		//driver.switchTo().alert().accept();
//		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
//		driver.switchTo().alert().accept();
//		driver.switchTo().alert().dismiss();
		
//		driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
//		Thread.sleep(20);
//		driver.switchTo().alert().sendKeys("45");
//		driver.switchTo().alert().accept();
//		driver.switchTo().alert().dismiss();
//		System.out.println("Text" +driver.switchTo().alert().getText());
		
		WebDriverWait mymait= new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		
		Alert myalert=mymait.until(ExpectedConditions.alertIsPresent());
		myalert.accept();
		
	//	myalert.dismiss();
		
		
		
		
		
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
