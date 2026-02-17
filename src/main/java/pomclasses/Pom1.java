package pomclasses;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pom1 {
    // Locators
    @FindBy(xpath = "//input[@name='LoginForm[username]']")
    private WebElement username;

    @FindBy(xpath = "//input[@name='LoginForm[password]']")
    private WebElement password;

    @FindBy(xpath = "//button[@class='btn btn-primary']")
    private WebElement btn;

    @FindBy(xpath = "(//span[@class='pull-right-container'])[30]")
    private WebElement sales;

    @FindBy(xpath = "(//span[contains(text(),'Purchase')])[3]")
    private WebElement purchaseOrder; // Added WebElement declaration for purchaseOrder

    // Constructor
    public Pom1(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // Methods
    public void name(String un) {
        username.sendKeys(un);
    }

    public void psw(String pass) {
        password.sendKeys(pass);
    }

    public void b1() {
        btn.click();
    }

    public void purchase() throws InterruptedException {
        purchaseOrder.click(); // Updated to interact with purchaseOrder WebElement
        Thread.sleep(4000);
    }

	
}
