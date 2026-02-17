package Checkbox_Dropdown;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.apache.poi.EncryptedDocumentException;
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

public class A25_AssignmentDropDown  extends Baseclass {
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

		driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		driver.manage().window().maximize();

		//setup over



		//Handle drop downs without using 'select' class
		//****************************************************

		//select country
		/*driver.findElement(By.id("country-list")).click(); //click on Select country drop down
		List<WebElement> country=driver.findElements(By.xpath("//select[@id='country-list']//option")); // capture all countries

		System.out.println(country.size()); // Count number of countries

		for(WebElement opt:country) // Select country
		{
			if(opt.getText().equals("France"))
			{
				opt.click();
					break;
			}
		}

		Thread.sleep(3000);

		//Now select state
		driver.findElement(By.id("state-list")).click(); //click on Select state drop down
		List<WebElement> states=driver.findElements(By.xpath("//select[@id='state-list']//option")); // capture all states

		System.out.println(states.size()); // Count number of states

		for(WebElement opt:states) // Select country
		{
			if(opt.getText().equals("Alsace"))
			{
				opt.click();
				break;
			}
		}
		 */

		//Now , Handle drop downs using 'select' class
		//****************************************************


		//Select Country
		WebElement country=driver.findElement(By.id("country-list"));
		Select countrydrp=new Select(country);

		List<WebElement> cnt=countrydrp.getOptions();
		System.out.println(cnt.size());

		countrydrp.selectByVisibleText("France");

		Thread.sleep(3000);

		//Select state
		WebElement state=driver.findElement(By.id("state-list"));
		Select statedrp=new Select(state);

		cnt=statedrp.getOptions();
		System.out.println(cnt.size());

		statedrp.selectByVisibleText("Alsace");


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
