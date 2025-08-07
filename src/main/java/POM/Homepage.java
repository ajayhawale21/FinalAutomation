package POM;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage {

	WebDriver driver;

	@FindBy(xpath = "//span[@role='button']")
	WebElement closeBtn; // first pop up comes, that close button

	@FindBy(xpath = "//div[@class='YBLJE4']/parent::div/parent::a/parent::div")
	WebElement mobileAcc;

	@FindBy(xpath = "//input[@class='Pke_EE']")
	WebElement SearchField; // enter samsung s24 ultra

	@FindBy(xpath = "//button[@class='_2iLD__']")
	WebElement SearchIcon;

	@FindBy(xpath = "(//div[text()='Samsung Galaxy S24 Ultra 5G (Titanium Black, 256 GB)'])[1]")
	WebElement SamsungLink;

	@FindBy(xpath = "//button[@class='QqFHMw vslbG+ In9uk2']") //// button[@class='QqFHMw vslbG+ In9uk2']
	WebElement AddToCartBtn;

	@FindBy(xpath = "//li[@id='swatch-1-storage']")
	WebElement GB512Option;
	
	@FindBy(xpath="//span[@class='OGrnIL']")
	WebElement BuyNowBtn;

	public Homepage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void closingPopup() {

		if (closeBtn.isDisplayed()) {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated((By) closeBtn));
			closeBtn.click();
			System.out.println("Initial popup Displayed");
		} else {
			System.out.println("Initial Pop-up didint came");
		}
	}

	public void SelectingProduct(String MobName) {
		SearchField.sendKeys(MobName);
		SearchIcon.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.elementToBeClickable(SamsungLink));
		SamsungLink.click();
	}

	public void ChangingTab() {

		String ParentWindow = driver.getWindowHandle();

		System.out.println("parent window is :" + ParentWindow);

		Set<String> allwindows = driver.getWindowHandles();
		for (String a : allwindows) {
			if (a != ParentWindow) {
				driver.switchTo().window(a);
			}
		}
		Actions act = new Actions(driver);
		act.moveToElement(BuyNowBtn).build().perform();

		GB512Option.click();
		String fontSize=SamsungLink.getCssValue("font-size");
		String fontColor=SamsungLink.getCssValue("color");
		
		System.out.println(fontSize);
		System.out.println(fontColor);

		// page scroll down till ADD To CART Button
		JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", BuyNowBtn);

		WebDriverWait wa = new WebDriverWait(driver, Duration.ofSeconds(5));
		wa.until(ExpectedConditions.elementToBeClickable(BuyNowBtn));

		js.executeScript("arguments[0].click();", BuyNowBtn);
		
		
		//AddToCartBtn.click();
		System.out.println("Mobile is added to cart successfully .");
	}

}
