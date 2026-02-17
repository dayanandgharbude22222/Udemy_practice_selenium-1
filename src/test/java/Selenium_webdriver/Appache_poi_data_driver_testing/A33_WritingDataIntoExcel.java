package Appache_poi_data_driver_testing;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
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

public class A33_WritingDataIntoExcel  extends Baseclass {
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
		FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfile.xlsx"); 


		XSSFWorkbook workbook=new XSSFWorkbook();

		XSSFSheet sheet=workbook.createSheet();

		//Creating rows, cells and update data without loop
		/*XSSFRow row1=sheet.createRow(0);

		row1.createCell(0).setCellValue("welcome");
		row1.createCell(1).setCellValue("12345");
		row1.createCell(2).setCellValue("xyz");

		XSSFRow row2=sheet.createRow(1);

		row2.createCell(0).setCellValue("abc");
		row2.createCell(1).setCellValue("4567");
		row2.createCell(2).setCellValue("testing");
		 */


		//creating rows, cells and update data using loop

		Scanner sc=new Scanner(System.in);

		for(int r=0;r<=3;r++)
		{
			XSSFRow currentrow=sheet.createRow(r);

			for(int c=0;c<2;c++)
			{
				//currentrow.createCell(c).setCellValue("welcome");

				System.out.println("Enter a value:");
				String value=sc.next();
				currentrow.createCell(c).setCellValue(value);

			}
		}


		workbook.write(file);
		workbook.close();
		file.close();

		System.out.println("Writing is done!!!!");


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
