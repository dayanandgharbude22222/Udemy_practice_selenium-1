package purchaseOrder;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Payment {
	public WebDriver driver;

//    -----------------------------------(X-path)----------------------------------------------------------------------
	@FindBy(xpath = "//a[text()=' Payment                    ']") // --Payment
	private WebElement payment;

	@FindBy(xpath = "//a[@class='btn btn-warning dropdown-toggle pull-right hover-dropdown dropdown_action_open']") // --Record Payments Drop-down																																												
	private WebElement paymentMethod;

	@FindBy(xpath = "//a[text()='Final Payment                      ']") // --Final Payment Method
	private WebElement finalPayment;

	@FindBy(xpath = "(//a[@style='cursor:pointer'])[1]")
	private WebElement payment1;

	@FindBy(xpath = "//a[@class='btn btn-warning dropdown-toggle pull-right hover-dropdown dropdown_action_open']")
	private WebElement dropdownactionopen;
	
	@FindBy(xpath = "//a[contains(text(),'openPayment()')]")
	private WebElement paymentButton;
//------------------------------------------------------------------------
	@FindBy(xpath = "(//li[@style='cursor: pointer;'])[19]")
	private WebElement popup3;

	@FindBy(xpath = "//td[@id='settlement_total']")
	private WebElement settlement;

	@FindBy(xpath = "//input[@id='customerpayment-amount_temp']")
	private WebElement amount;

	@FindBy(xpath = "//span[contains(text(),'Select Payment')]")
	private WebElement paymentmethod;

	@FindBy(xpath = "//span[contains(text(),'Select Account')]")
	private WebElement selectaccount;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']")
	private WebElement paymentmethod1;

	@FindBy(xpath = "((//tr[@style='background-color:#F9F908;font-size:15px;font-weight:bold'])//td)[2]")
	private WebElement finaltext;

	@FindBy(xpath = "//select[@id='select2-vendorpayment-payment_category-container']")
	private WebElement PaymentMethod;

	@FindBy(xpath = "//span[@title='Final Payment']")
	private WebElement finalPaymentMethod;

	@FindBy(xpath = "//span[@id='select2-vendorpayment-payment_method-container']")
	private WebElement PaymentMethods;

	@FindBy(xpath = "//span[contains(text(),'Credit Card')]")
	private WebElement PaymentMethodCash;

	@FindBy(xpath = "//span[text()='1000020000-Petty Cash']")
	private WebElement accountCash;

	@FindBy(xpath = "(//i[@class='fa fa-close pull-right'])[1]")
	private WebElement calender;
	
//--------------------------------------------------------------------------------
	

//-----------------------------------------------------------------------------------------------------------
	public Payment(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
//   ---------------------------------------------------------Method----------------------------------------------------------------

	public void paymentCategory() throws InterruptedException {
		// paymentCategory.click();
		Thread.sleep(2000);
//		save.click();
		Thread.sleep(2000);
//		calender.click();
//		Thread.sleep(2000);
		PaymentMethod.click();
		Thread.sleep(2000);
		finalPaymentMethod.click();
	}

	public void PaymentMethodCash() throws InterruptedException {
		PaymentMethods.click();
		Thread.sleep(2000);
		PaymentMethodCash.click();
		Thread.sleep(2000);

	}

	public void accountCash() throws InterruptedException {

		accountCash.click();
		Thread.sleep(2000);

	}

	// ------------------------ Methods for interacting with

	public void paymentButton() { // --Payment
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		WebElement paymentButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("paymentButton")));
		paymentButton.click();

	}

	public void paymentMethod() { // --Record Payments Drop-down
		paymentMethod.click();
	}

	public void FinalPayment() { // --Final Payment Method
		finalPayment.click();
	}

	public void clickDropdownActionOpen() {
		dropdownactionopen.click();
	}

	public void clickPopup3() {
		popup3.click();
	}

	public String getSettlementText() {
		return settlement.getText();
	}

	public void enterAmount(String text) {
		amount.sendKeys(text);
	}

	public void clickPaymentMethod() {
		paymentmethod.click();
	}

	public void clickSelectAccount() {
		selectaccount.click();
	}

	public void clickPaymentMethod1() {
		paymentmethod1.click();
	}

	public String getFinalText() {
		return finaltext.getText();
	}

	public void clickPaymentMethodDropDown() {
		PaymentMethod.click();
	}

	public void clickFinalPaymentMethod() {
		finalPaymentMethod.click();
	}

	public void clickPaymentMethods() {
		PaymentMethods.click();
	}

	public void clickPaymentMethodCash() {
		PaymentMethodCash.click();
	}

	public void clickAccountCash() {
		accountCash.click();
	}

	public void clickCalender() {
		calender.click();
	}

	public void vendorPaymentMade() {
		// TODO Auto-generated method stub
		
	}

//	public void paymentClick() {
//		paymentClick.click();		
//	}
}
