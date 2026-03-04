package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountCreatedPage extends BasePage {

	public AccountCreatedPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//b[normalize-space()='Account Created!']")
	WebElement acSuccessMsg;
	
	
	
	public String getSuccessMsgText() {
		return acSuccessMsg.getText();
	}
	

}
