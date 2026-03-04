package shoppersstackpages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	public WebDriver driver;

	 
	public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);  
    }
    
	@FindBy   (xpath="//a[@href='/web/index.php/admin/viewAdminModule']")
	public WebElement NavigatetoAdmin ;
	 @FindBy   (xpath="//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[4]/a")
		public WebElement NavigatetoTime;
	 @FindBy   (xpath="//span[@class='oxd-userdropdown-tab']") 
		public WebElement  Accountsettings;
	 @FindBy   (xpath="//a[@href='/web/index.php/auth/logout']")  
		public WebElement  Logout;
	 
	 
 

    public void NavigateToAdmin() throws InterruptedException {
    	
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    	NavigatetoAdmin.click();
    	Thread.sleep(10000);
    	
    	
    }
 public void NavigateToTimeTab() throws InterruptedException {
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    	NavigatetoTime.click();
    	Thread.sleep(5000);
    	
    	
    }
 public void ClickOnAccountSettings() throws InterruptedException {
 	
 	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
 	 Accountsettings.click();
 	Thread.sleep(3000);
 	
 	
 }
 public void ClickOnLogout() throws InterruptedException {
	 	
	 	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
	 	Logout.click();
	 	Thread.sleep(3000);
	 	
	 	
	 }
	  
  
     

}
