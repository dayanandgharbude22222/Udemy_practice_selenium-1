package Appache_poi_data_driver_testing;
import java.io.FileInputStream;
import java.io.IOException;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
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

public class A34_Solution_CITBank_CDCalculator_DataDrivenTesting  extends Baseclass {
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

		driver.get("https://www.cit.com/cit-bank/resources/calculators/certificate-of-deposit-calculator/");
		driver.manage().window().maximize();

		WebElement inideposit = driver.findElement(By.xpath("//input[@id='mat-input-0']"));		
		WebElement length = driver.findElement(By.xpath("//input[@id='mat-input-1']"));	
		WebElement apr = driver.findElement(By.xpath("//input[@id='mat-input-2']"));
		WebElement calbutton = driver.findElement(By.xpath("//button[@id='CIT-chart-submit']")); // 'Lets run the numbers' button

		System.out.println("user has identified all elements to calculate CD");

		String path="C:\\SeleniumPractice\\caldata2.xlsx";   // giving path to file to start reading
		int rows=XLUtils.getRowCount(path, "Sheet1");				// get a row count from the sheet
		System.out.println("row count is : " + rows);

		for(int i=1;i<=rows;i++)
		{			
			//Reading data from excel
			String inidepo= XLUtils.getCellData(path,"Sheet1",i,0);				//file,sheet,row #, col zero for initial deposit
			String interestrate=XLUtils.getCellData(path,"Sheet1",i, 1);		//interest rate
			String monthlength=XLUtils.getCellData(path,"Sheet1",i, 2);			//length
			String compoundingmonths=XLUtils.getCellData(path,"Sheet1",i, 3);	//compounding
			String exptotal=XLUtils.getCellData(path,"Sheet1",i, 4);	//expected total , will be compared with actual total

			//passing the data into the application
			inideposit.clear();
			length.clear();
			apr.clear();
			Thread.sleep(3000);
			inideposit.sendKeys(inidepo);   //using webelement and passing the values from xl cell data
			length.sendKeys(monthlength);
			apr.sendKeys(interestrate);

			//Dropdown (Boostrap) - Not having Select Tag
			WebElement compoundrp = driver.findElement(By.xpath("//mat-select[@id='mat-select-0']"));   //select class object compounddrp will find elelment by id
			compoundrp.click();

			List<WebElement> options=driver.findElements(By.xpath("//div[@id='mat-select-0-panel']//mat-option"));

			for(WebElement option:options)
			{
				if(option.getText().equals(compoundingmonths))
					option.click();
			}


			calbutton.click();   ///click on button to calculate cd calculation based on xl cell data
			String acttotal = driver.findElement(By.xpath("//span[@id='displayTotalValue']")).getText();

			System.out.println("act total is: " + acttotal);
			System.out.println("exp total is: " + exptotal);

			if(exptotal.equals(acttotal)) {			//if expected total = actual total then			

				XLUtils.setCellData(path, "Sheet1",i, 6,"Passed");	//setting passed in 6th column (index start with zero)
				XLUtils.fillGreenColor(path, "Sheet1",i, 6);	//filling the color in 6th column if passed then greeen or faile then red.
			}
			else
			{
				XLUtils.setCellData(path, "Sheet1",i, 6,"Failed");
				XLUtils.fillRedColor(path, "Sheet1",i, 6);
			}
		}
		System.out.println("calculation has been completed");
		driver.close();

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
