package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountCreatedPage;
import pageObjects.AccountInfoPage;
import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.BaseClass;

public class TC02_CreateNewAccount extends BaseClass {
	
	@Test
	public void verifyCreateAccount() {
		 
		HomePage hp = new HomePage(driver);
		hp.clickRegister();
		
		RegisterPage rp = new RegisterPage(driver);
		rp.enterName("prateekk");
		rp.enterEmail("pheda34@gmail.com");
		rp.clickOnLogin();
		
        AccountInfoPage ap = new AccountInfoPage(driver);
        ap.selectMrTitle();
        ap.enterPwd("3254365");
		ap.selectDay(5);
		ap.selectMonth(6);
		ap.selectYears(3);
		ap.enterFName("heda01");
		ap.enterLName("heda02");
		ap.enterAddress1("e1801");
		ap.selectCo(4);
		ap.enterState("ka");
		ap.enterCity("blr");
		ap.enterZCode("325346");
		ap.enterMobile("35346577");
		ap.submitAc();
		
		AccountCreatedPage ac = new AccountCreatedPage(driver);
		String expectedMsg = "ACCOUNT CREATED!";
		String actualMsg = ac.getSuccessMsgText();
		
		Assert.assertEquals(actualMsg, expectedMsg);
		
		
	}
	
}
