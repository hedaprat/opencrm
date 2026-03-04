package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountInfoPage extends BasePage {
   WebDriver driver;
	
    public AccountInfoPage(WebDriver driver) {
	       super(driver);
	}
    
    @FindBy(xpath="//input[@id='id_gender1']")
    WebElement acTitleMr;
    
    @FindBy(xpath="//input[@id='password']")
    WebElement acPwd;
    
    @FindBy(xpath="//select[@id='days']")
    WebElement acDropDay;
    
    @FindBy(xpath="//select[@id='months']")
    WebElement acDropMonth;
    
    @FindBy(xpath="//select[@id='years']")
    WebElement acDropYears;
    
    @FindBy(xpath="//input[@id='first_name']")
    WebElement acFtName;
    
    @FindBy(xpath="//input[@id='last_name']")
    WebElement acLastName;
    
    @FindBy(xpath="//input[@id='company']")
    WebElement acCompany;
    
    @FindBy(xpath="//input[@id='address1']")
    WebElement acAddress1;
    
    @FindBy(xpath="//select[@id='country']")
    WebElement acCountry;
    
    @FindBy(xpath="//input[@id='state']")
    WebElement acState;
    
    @FindBy(xpath="//input[@id='city']")
    WebElement acCity;
    
    @FindBy(xpath="//input[@id='zipcode']")
    WebElement acZipCode;
    
    @FindBy(xpath="//input[@id='mobile_number']")
    WebElement acMobile;
    
    @FindBy(xpath="//button[text()='Create Account']")
    WebElement acCreateAcBtn;
    
    public void selectMrTitle() {
    	acTitleMr.click();
    }
    
    public void enterPwd(String num) {
    	acPwd.sendKeys(num);
    }
    
    public void selectDay(int day) {
    	Select select = new Select(acDropDay);
    	select.selectByIndex(day);
    }
    
    public void selectMonth(int month) {
    	Select select = new Select(acDropMonth);
    	select.selectByIndex(month);
    }
    
    public void selectYears(int year) {
    	Select select = new Select(acDropYears);
    	select.selectByIndex(year);
    }
    
    public void enterFName(String fname) {
    	acFtName.sendKeys(fname);
    }
    
    public void enterLName(String lname) {
    	acLastName.sendKeys(lname);
    }
    
    
    
    public void enterAddress1(String addr1) {
    	acAddress1.sendKeys(addr1);
    }
    
    public void selectCo(int county) {
    	Select select = new Select(acCountry);
    	select.selectByIndex(county);
    }
    
    public void enterState(String state) {
    	acState.sendKeys(state);
    }
    
    public void enterCity(String city) {
    	acCity.sendKeys(city);
    }
    
    public void enterZCode(String zcode) {
    	acZipCode.sendKeys(zcode);
    }
    
    public void enterMobile(String mob) {
    	acMobile.sendKeys(mob);
    }
    
    public void submitAc() {
    	
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    	WebElement element = wait.until(ExpectedConditions.elementToBeClickable(acCreateAcBtn));
    	
    	acCreateAcBtn.click();
    }
    
    
    
    
    
    
    
  
  
    
    
    
    
  
    
 
    
    
    
  
    
    
    
    
    
    
    
	
	
}
