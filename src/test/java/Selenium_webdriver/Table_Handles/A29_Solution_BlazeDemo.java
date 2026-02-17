package Table_Handles;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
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

public class A29_Solution_BlazeDemo  extends Baseclass {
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
		
		//1
			driver.get("https://blazedemo.com/");
			driver.manage().window().maximize();
		//2	
			driver.findElement(By.xpath("//select[@name='fromPort']")).sendKeys("Boston");
		//3	
			driver.findElement(By.xpath("//select[@name='toPort']")).sendKeys("London");
		//4	
			driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
		//5
			int rows=driver.findElements(By.xpath("//table[@class='table']//tbody//tr")).size();
			System.out.println("number of rows in table:"+rows); //5
		
		//6 - capture prices then store in array
			
			String pricesArr[]=new String[rows];   //0-4
			
			for(int r=1;r<=rows;r++)
			{
				String price=driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]/td[6]")).getText();
				pricesArr[r-1]=price; //adding price into array
			}
			
		//7- Sort prices then find lower price value
			
			for(String arrvalue:pricesArr)
			{
				System.out.println(arrvalue);
			}
			
			Arrays.sort(pricesArr); // this will able to sort strings. so no need to convert to number
			String lowestPrice=pricesArr[0];
			System.out.println("Lower price:"+lowestPrice);
			
		//8- Find record in table having lower price
			
			for(int r=1;r<=rows;r++)
			{
				String price=driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]/td[6]")).getText();
				
				if(price.equals(lowestPrice))
				{
					driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]/td[1]//input")).click();
					break;
				}

			}
			
		//9 - Fill the details then click on Purchase Filight button
			
			driver.findElement(By.id("inputName")).sendKeys("John");
			driver.findElement(By.id("address")).sendKeys("1403 American Beauty Ln");
			driver.findElement(By.id("city")).sendKeys("Columbus");
			driver.findElement(By.id("state")).sendKeys("OH");
			driver.findElement(By.id("zipCode")).sendKeys("43240");
			driver.findElement(By.id("creditCardNumber")).sendKeys("6789067345231267");
			driver.findElement(By.id("creditCardYear")).clear();
			driver.findElement(By.id("creditCardYear")).sendKeys("2022");
			driver.findElement(By.id("nameOnCard")).sendKeys("John Canedy");
			driver.findElement(By.xpath("//input[@value='Purchase Flight']")).click();
		
		//10 - validation
			String msg=driver.findElement(By.xpath("//h1")).getText();
			
			if(msg.contains("Thank you for your purchase"))
			{
				System.out.println("Success !! Passed");
			}
			else
			{
				System.out.println("Failed");	
			}
		
			driver.quit();
		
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
