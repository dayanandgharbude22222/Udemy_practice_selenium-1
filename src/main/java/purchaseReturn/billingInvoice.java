package purchaseReturn;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class billingInvoice {

	public WebDriver driver;

	@FindBy(xpath = "//a[text()=' Debit Note                        ']")
	private WebElement debitNoteOpen;
	
	@FindBy(xpath = "//a[text()=' Debit Note                          ']")
	private WebElement debitNoteOpen1;

	public billingInvoice(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void debitNoteOpen() {
		debitNoteOpen.click();

	}
	
	public void debitNoteOpen1() {
		debitNoteOpen1.click();

	}

}
