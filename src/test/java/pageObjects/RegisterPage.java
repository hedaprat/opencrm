package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {

	public RegisterPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//input[@data-qa='login-email']")
	WebElement LoginEmail;
	
	
	@FindBy(xpath="//input[@data-qa='signup-email']")
	WebElement RegEmail;
	
	
	@FindBy(xpath="//input[@data-qa='signup-name']")
	WebElement RegName;
	
	@FindBy(xpath="//button[@data-qa='signup-button']")
	WebElement RegSignBtn;
	
	public void enterEmail(String rp_email) {
		RegEmail.sendKeys(rp_email);
		
	}
	
	public void enterName(String rp_name) {
		RegName.sendKeys(rp_name);
		
	}
	
	public void clickOnLogin() {
		RegSignBtn.click();
		
	}
	
	}


