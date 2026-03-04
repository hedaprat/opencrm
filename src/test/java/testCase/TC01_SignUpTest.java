package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC01_SignUpTest extends BaseClass {
	
	
    @Test(dataProvider="LoginData", dataProviderClass= DataProviders.class)
	public void VerifysignUp(String name, String pwd) {
		
		HomePage hp = new HomePage(driver);
		hp.clickRegister();
		
		RegisterPage rp = new RegisterPage(driver);
		rp.enterName(name);
		rp.enterEmail(pwd);
		rp.clickOnLogin();
		
		String expectedTitle = "Automation Exercise - Signup"; 
		String actualTitle = driver.getTitle();
		
		Assert.assertEquals(actualTitle, expectedTitle);
		
		logger.info("signup successfully.......");
		
		
	}

}
