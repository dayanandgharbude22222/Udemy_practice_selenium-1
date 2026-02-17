package testcases;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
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

public class StaticTable extends Baseclass {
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
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		
	
		//1) find total number of rows in a table
		int rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size(); //multiple table
//		int rows=driver.findElements(By.tagName("tr")).size();  // single table
		
		System.out.println("Number of rows:"+rows);  //7
		
		//2) find total number of columns in a table
		
	int cols=driver.findElements(By.xpath("//table[@name='BookTable']//th")).size(); //multiple tables
//		//int cols=driver.findElements(By.tagName("th")).size();  //single table
				
		System.out.println("Number of columsn is:"+cols); //4
	
//		3) Read data from specific row and column (ex: 5th row and 1st colum)
		String bookName1=driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
		System.out.println(bookName1);  //Master In Selenium
		
		String name=driver.findElement(By.xpath("//table[@name='BookTable']//tr[7]//td[2]")).getText();
		System.out.println(name);
		
		//4) read data from all the rows and colums

System.out.println("BookName"+"\t"+"Author"+"\t"+"Subject"+"\t"+"Price");
		
		for(int r=2;r<=rows;r++)
		{
			for(int c=1;c<=cols;c++)
			{
			String value=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
			System.out.print(value+"\t");
			}
			System.out.println();
		}
		
		
		
		//5) Print book names whose author is Mukesh
		
//				for(int r=2;r<=rows;r++)
//				{
//					String authorName=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
//					
//					if(authorName.equals("Mukesh"))
//					{
//						String bookName=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
//						System.out.println(bookName+"\t"+authorName);
//					}
//					
//				}
		
				//6) Find total price of all the books
				int total=0;
			for(int r=2;r<rows;r++)
			{
				String values=driver.findElement(By.xpath("//table[@name='BookTable']//tr[" +r+"]//td[4]")).getText();	
				total=total+Integer.parseInt(values);
	
			}
			
			System.out.println("Total Price of the books:"+total);
	
				
				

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
