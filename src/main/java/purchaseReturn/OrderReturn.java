package purchaseReturn;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderReturn {

	public WebDriver driver;

	@FindBy(xpath = "//a[contains(text(),'Purchase Return')]")
	private WebElement purchaseReturn;

	public OrderReturn(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void purchaseReturn() {
		purchaseReturn.click();

	}

}
