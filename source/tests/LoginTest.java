package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTests;
import pages.LoginPage;

public class LoginTest extends BaseTests{
		

	@Test(priority = 1)
	public void testLoginButtonDisabledWhenFieldAreEmpty() throws InterruptedException{
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginButtonEnabled(), "Login button should be displayed when feilds are empty");
        Thread.sleep(2000);
	}

	
    @Test(priority = 2)
	public void testPasswordMaskedbutton() throws InterruptedException{
    	LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isPasswordMasked(), "Password should be masked initially");
        loginPage.togglePasswordVisibility();
        Assert.assertFalse(loginPage.isPasswordMasked(), "Password should be unmasked after clicking eye icon");
        Thread.sleep(2000);

    }
	
	
	@Test(priority = 3)
	public void testInvalidLoginShowErrorMsg() throws InterruptedException{
		LoginPage loginPage = new LoginPage(driver);
        loginPage.enterCredentials("randomUser@gmail.com", "1234");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Invalid Credentials"));    

	}
	
	
	
	
	
}
