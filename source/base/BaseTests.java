package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTests {
	
	protected WebDriver driver;
	
	@BeforeClass
	public void setUp(){
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		//options.addArguments("--disable-notifications");
        driver = new ChromeDriver(options);
        driver.get("https://dev-dash.janitri.in/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        
    }	
	
	@AfterClass
	public void tearDown() {
		if (driver != null);
		    driver.quit();
	}

}
