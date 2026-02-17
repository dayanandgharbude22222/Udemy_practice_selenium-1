package purchaseOrder;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Billing {
	public WebDriver driver;

//    -----------------------------------(X-path)----------------------------------------------------------------------

	@FindBy(xpath = "//a[text()=' Vendor Invoice                        ']")
	private WebElement vendorInvoiceClick;

	@FindBy(xpath = "//a[text()=' Vendor Invoice                          ']")
	private WebElement vendorInvoiceOpen;

	@FindBy(xpath = "//span[@id='select2-invoiceheader-payment_terms-container']")
	private WebElement amount1;

	@FindBy(xpath = "//input[@type='search']")
	private WebElement amount2;

	@FindBy(xpath = "(//img[@src='img/icons/back-arrow.png'])[2]")
	private WebElement backbutton;

//-----------------------------------------------------------------------------------------------------------
	public Billing(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

//   ---------------------------------------------------------Method----------------------------------------------------------------

	public void vendorInvoiceClick() throws InterruptedException {
		vendorInvoiceClick.click();
		Thread.sleep(2000);
	}

	public void vendorInvoiceOpen() throws InterruptedException {
		vendorInvoiceOpen.click();
	}

	public void PaymentTerms() throws InterruptedException {
		Thread.sleep(2000);
		amount1.click();
		Thread.sleep(2000);
		amount2.click();
		amount2.sendKeys("100% Advance");
		Thread.sleep(2000);
		amount2.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
	}
}
