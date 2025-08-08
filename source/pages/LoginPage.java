package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	private WebDriver driver;
	
	private By userIdInput = By.id("formEmail");
	private By passwordInput = By.id("formPassword");
	private By loginButton = By.xpath("//button[@type='submit']");
	private By eyeIcon = By.xpath("//img[@class='passowrd-visible']");
	private By errorMessage = By.xpath("//p[@class='normal-text']");
	
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public boolean isLoginButtonEnabled(){
        return driver.findElement(loginButton).isEnabled();
    }

   
	 public boolean isPasswordMasked() {
	    return driver.findElement(passwordInput).getAttribute("type").equals("password");
	}
	
	public void togglePasswordVisibility() {
        driver.findElement(eyeIcon).click();
    }
		
	public void enterCredentials(String userId, String password) {
        driver.findElement(userIdInput).sendKeys(userId);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public String getErrorMessage(){
        return driver.findElement(errorMessage).getText();
    }

    public By getEyeIconLocator(){
        return eyeIcon;
    }
}

