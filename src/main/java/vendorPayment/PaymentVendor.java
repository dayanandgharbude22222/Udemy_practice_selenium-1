package vendorPayment;

import org.openqa.selenium.Keys;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaymentVendor {
	public WebDriver driver;

//    -----------------------------------(X-path)----------------------------------------------------------------------

	@FindBy(xpath = "//span[contains(text(),'Payments Made')]")
	private WebElement vendorPaymentMade;

	@FindBy(xpath = "//span[contains(text(),'Vendor Payment')]")
	private WebElement vendorPayment;
	
	@FindBy (xpath = "(//span[@class='select2-selection__arrow'])[1]")
	private WebElement paymentCategory;
	
	@FindBy (xpath = "//input[@type='search']")
	private WebElement paymentCategorySearchField;

	@FindBy (xpath = "(//span[@class='select2-selection__arrow'])[2]")
	private WebElement paymentMethod;
	
	@FindBy (xpath = "(//span[@class='select2-selection__arrow'])[5]")
	private WebElement cashAccount;

	@FindBy (xpath = "//input[@id='vendorpayment-amount_temp']")
	private WebElement amount;
	
	@FindBy (xpath = "//input[@type='checkbox']")
	private WebElement selectCheckBox;
	
	@FindBy (xpath = "//span[@id='selected_vendor_invoice_amount']")
	private WebElement totalAmountElement;
	
	@FindBy (xpath = "//span[@id='selected_vendor_invoice_amount']")
	private WebElement totalAmountField;
	
	
	
	
//-----------------------------------------------------------------------------------------------------------
	public PaymentVendor(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

//   ---------------------------------------------------------Method----------------------------------------------------------------

	 public void copyAmount() {
	        // Extract the total amount text
		   String totalAmount1 = totalAmountElement.getText();
	
	 }
	public void vendorPayment() throws InterruptedException {
		vendorPayment.click();
	}


	public void vendorPaymentMade() {
		vendorPaymentMade.click();
		
	}

	public void paymentCategory() throws InterruptedException {
		paymentCategory.click();
		Thread.sleep(2000);
		paymentCategorySearchField.click();
		paymentCategorySearchField.sendKeys("Final Payment");
		Thread.sleep(2000);
		paymentCategorySearchField.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		
		
	}

	public void paymentMethod() throws InterruptedException {
		paymentMethod.click();
		Thread.sleep(2000);
		paymentCategorySearchField.click();
		paymentCategorySearchField.sendKeys("Cash");
		Thread.sleep(2000);
		paymentCategorySearchField.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
	}

	public void cashAccount() throws InterruptedException {
		
		cashAccount.click();
		Thread.sleep(2000);
		paymentCategorySearchField.click();
		paymentCategorySearchField.sendKeys("Cash In Safe");
		Thread.sleep(2000);
		paymentCategorySearchField.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
	}

	public void amount() throws InterruptedException {
		amount.click();
		Thread.sleep(2000);
		amount.sendKeys("8");
		Thread.sleep(2000);
		amount.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
	}

	public void selectCheckBox() throws InterruptedException {
		selectCheckBox.click();
	}

}
