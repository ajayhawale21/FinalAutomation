package base;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

//import POMOrder.HomePage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	public static WebDriver driver;
	public static Properties prop = new Properties();
	public static FileReader fr;
	// public static HomePage hp = null;

	@BeforeSuite
	public void setup() throws IOException {
//"C:\\Users\\Brigosha_Guest\\Desktop\\NewEclipse\\TestAutomation\\
		if (driver == null) {
			FileReader fr = new FileReader(
					"C:\\Users\\Brigosha_Guest\\Desktop\\NewEclipse\\FinalAutomation\\src\\test\\resources\\config.properties");
			prop.load(fr);

		}
		
		
		if (prop.getProperty("browser").equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.get(prop.getProperty("testUrl"));
			driver.manage().window().maximize();

		} else if (prop.getProperty("browser").equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			driver.get(prop.getProperty("testUrl"));
			driver.manage().window().maximize();

			driver.manage().deleteAllCookies();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		}

	}
	
	
	/*
	@BeforeSuite
	@Parameters("browser")
	public void parametrizingBrowser(String br) {
		switch(br.toLowerCase()) {
		case "chrome" :driver=new ChromeDriver ();
		driver.manage().window().maximize();
		break;
		case "firefox" :driver=new FirefoxDriver();
		driver.get("https://www.google.com/");
		break;
		default : System.out.println("type valid browssr name ...");return;
		}
		
		
		
		
		
		
	}
*/
	
	
	@AfterSuite
	public void teardown() {

		// driver.close();
		System.out.println("Teardown is successfull");

	}

}
