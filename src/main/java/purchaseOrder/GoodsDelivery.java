package purchaseOrder;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GoodsDelivery {
	public WebDriver driver;

	@FindBy(xpath = "//li[@onclick='createGoodsReceipt()']")  //-- Goods delivery
	private WebElement goodsdelivery;

	@FindBy(xpath = "//b[contains(text(),'Post Goods Receipt To Stock')]")  //-- Post goods delivery
	private WebElement postgoodsdelivery;

	public GoodsDelivery(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void clickGoodsDelivery() {
		goodsdelivery.click();
	}

	public void clickPostGoodsDelivery() {
		postgoodsdelivery.click();
	}

}
