package shoppersstackpages;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	public WebDriver driver;
	public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);  
    }
	 
	
	@FindBy (xpath="//input[@placeholder='Username']")
	public WebElement Email;
	@FindBy (xpath="//input[@placeholder='Password']")
	public WebElement EnterPassword;
	@FindBy (xpath="//button[@type='submit']")
	public WebElement LoginClick;
	 
	  
	    public void enterURL() throws InterruptedException{
	    	
	    	
	    	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    	Thread.sleep(30000);
	    }
	    /*public void ClickOnLoginButton() {
	    	 
	    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    	LoginButten.click();
	    	
	    	 
	    }*/
	    public void EnterLoginDetails() throws InterruptedException {
	    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	    	Email.sendKeys("Admin");
	    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	    	 EnterPassword.sendKeys("admin123");
	    	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	    	 LoginClick.click();
	    }

	    
	   
	    	
	    	
	    	
	    }


