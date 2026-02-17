package purchaseReturn;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Payments {

	public WebDriver driver;

	@FindBy(xpath = "//a[text()='Payment Return                    ']")
	private WebElement payentReturn;

	public Payments(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void payentReturn() {
		payentReturn.click();
	}
}
