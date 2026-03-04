package testcases;

import org.testng.annotations.Test;

import shoppersstackpages.BaseClass;
 
import shoppersstackpages.HomePage;
import shoppersstackpages.LoginPage;


public class OrangeHRMEndEndTesting extends BaseClass {
	@Test
	
	public void ShoppersEndToEnd() throws InterruptedException {
	LoginPage lg=new LoginPage(driver);
	HomePage hg = new HomePage(driver);
	lg.enterURL();
	//lg.ClickOnLoginButton();
	lg.EnterLoginDetails();
	Thread.sleep(3000);
	hg. NavigateToAdmin();
	hg.NavigateToTimeTab();
	hg.ClickOnAccountSettings();
	hg.ClickOnLogout();
	
	 
	
	 
	

	 
	 
	
	
	

}
}
