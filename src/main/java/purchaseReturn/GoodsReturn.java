package purchaseReturn;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GoodsReturn {

	public WebDriver driver;

	@FindBy(xpath = "//b[text()='Post Goods Return To Stock']")
	private WebElement postGoodsReturnToStock;

	@FindBy(xpath = "//a[text()=' Goods Return                        ']")
	private WebElement goodsReturnOpen;

	@FindBy(xpath = "//b[contains(text(),'Post Goods Receipt To Stock')]")
	private WebElement postgoodsdelivery;

	@FindBy(xpath = "//input[@type='checkbox']")
	private WebElement chkbox;

	@FindBy(xpath = "//button[@onclick='submitFormPDF()']")
	private WebElement save;

	@FindBy(xpath = "(//img[@src='img/icons/back-arrow.png'])[2]")
	private WebElement backbutton;

	public GoodsReturn(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void saveButton() {
		save.click();

	}

	public void dobbleBackButton() throws InterruptedException {
		Actions actions = new Actions(driver);
		actions.click(backbutton).perform();
		Thread.sleep(2000);
		actions.click(backbutton).perform();

	}

	public void checkBoxClick() {
		chkbox.click();

	}

	public void postGoodsReturnToStock() {
		postGoodsReturnToStock.click();

	}

	public void goodsReturnOpen() {
		goodsReturnOpen.click();
	}

	public void goodsDelivery() throws InterruptedException {
//      aaction.click();
//        Thread.sleep(2000);
//        purchaseReturn.click();
//        Thread.sleep(2000);
		// goodsdelivery.click();
//        Thread.sleep(2000);
		chkbox.click();
		Thread.sleep(2000);
		postGoodsReturnToStock.click();
		Thread.sleep(2000);
		save.click();
		Thread.sleep(50000);

		Actions actions = new Actions(driver);
		actions.click(backbutton).perform();
		Thread.sleep(2000);
		actions.click(backbutton).perform();
	}
//
//	public void purchaseReturn() {
//		purchaseReturn.click();
//
//	}
//	public void clickPurchase() {
//	purchaseOrder.click();
//
//}
}
