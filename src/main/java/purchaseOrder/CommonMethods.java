package purchaseOrder;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CommonMethods {

	public WebDriver driver;

	@FindBy(xpath = "//a[@data-toggle='dropdown'])[4]")  //--Action Button Dropdown Code
	private WebElement actionDropdown;
	
	@FindBy(xpath = "//a[@class='btn btn-warning dropdown-toggle pull-right hover-dropdown']")  //--Action Button Code
	private WebElement action;

	@FindBy(xpath = "//a[@class='btn btn-warning dropdown-toggle hover-dropdown pull-right']")  //--Action Button Code
	private WebElement actionDropdownPullright;
//------------------------------------------------------------------------------------
	
	@FindBy(xpath = "//input[@type='checkbox']")   //--Check Box Code
	private WebElement chkbox;
	
	@FindBy(xpath = "(//input[@type='checkbox'])[2]")   //--Check Box Code
	private WebElement chkboxselectAll;
//------------------------------------------------------------------------------------	

	@FindBy(xpath = "(//button[@onclick='submitForm()'])[3]")  //----Save Button
	private WebElement saveButton;
	
	@FindBy(xpath = "(//button[@onclick='submitForm()'])[2]")  //----Save Button
	private WebElement saveButton1;
	
	@FindBy(xpath = "//button[@onclick='submitFormPDF()']")  //----Save Button with pdf
	private WebElement save;
	
	@FindBy(xpath = "//span[@class='fa fa-caret-down']")  //----Save Button for draft And post opening
	private WebElement saveDrodown;
	
	@FindBy(xpath = "//a[@onclick='popupSummary()']")  //----Save Button saveAndPost
	private WebElement saveAndPost;
	
	@FindBy(xpath = "//button[@onclick='checkDownPay()']")  //----Save Button
	private WebElement savecheckDownPay;

	@FindBy(xpath = "(//button[contains(text(),'Save')])[1]")  //--Save Button with Pdf code 
	private WebElement savesubmit;
//--------------------------------------------------------------------------------------	

	@FindBy(xpath = "(//img[@src='img/icons/back-arrow.png'])[2]")  //-- Back Button Action 
	private WebElement backbutton;
	
	@FindBy(xpath = "//button[@class='swal-button swal-button--catch']")  //-- Back Button Action 
	private WebElement ok;

	public CommonMethods(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void actionButton() {  //--Action Button Code
		action.click();
	}

	public void clickCheckBox() {  //--Check Box Code
		chkbox.click();
	}

	public void clickSaveButton() {  //----Save Button
		save.click();
	}
	
	public void clickSavePDF() {  //--Save Button with Pdf code 
		savesubmit.click();
	}

	public void clickBackButton() throws InterruptedException {  //-- Back Button Action 
		Thread.sleep(5000);
		Actions actions = new Actions(driver);
		actions.click(backbutton).perform();
		Thread.sleep(2000);
		actions.click(backbutton).perform();
	}

	public void actionDropdown() {
		actionDropdown.click();
		
	}
	public void actionDropdownPullright() {
		actionDropdownPullright.click();
		
	}
	
	public void backButtonSingle() throws InterruptedException {  //-- Back Button Action Single
		Thread.sleep(5000);
		Actions actions = new Actions(driver);
		actions.click(backbutton).perform();
	}

	public void savecheckDownPay() {
		savecheckDownPay.click();
		
	}

	public void ok() {
		ok.click();
		
		
	}

	public void saveDrodown() {
		saveDrodown.click();
		
	}

	public void saveAndPost() {
		saveAndPost.click();
		
	}
	
	public void saveButton() {
		saveButton.click();
		
	}
	
	public void saveButton1() {
		saveButton1.click();
		
	}
	public void chkboxselectAll() {
		chkboxselectAll.click();
		
	}


	
}
