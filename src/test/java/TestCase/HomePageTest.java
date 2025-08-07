package TestCase;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Ignore;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import POM.Homepage;
import base.BaseTest;

public class HomePageTest extends BaseTest {
	Homepage hp;

@Test(priority=1, enabled=false)
public void PopUpClosing() {
hp.closingPopup();
	
}
	
	@Test(priority=2)
	
	public  void addingProductToCart() {
	 hp=new Homepage(driver);
	hp.SelectingProduct("Samsung s24 Ultra");	
	hp.ChangingTab();
	
	}

	
		
	
	
	
	
	
}
