package TestCase;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class SampleTest {
	WebDriver driver = null;

	@Test(priority = 3, invocationCount=3)
	public void walking() {
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");

		System.out.println("keep walking...." +Thread.currentThread().getId());
	}

	@Test(priority = 4)
	public void running() throws IOException {
		driver = new ChromeDriver();
		driver.get("https://www.gmail.com/");

		System.out.println("Run more..."+ Thread.currentThread().getId());
		TakesScreenshot ts=(TakesScreenshot)driver;
		File sourcefile=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File (System.getProperty("user.dir")+"\\screenshot\\testimage.jpeg");
		FileHandler.copy(sourcefile, dest);

	}
}
