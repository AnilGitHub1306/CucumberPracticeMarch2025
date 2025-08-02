package testRunner;

import java.time.Duration;
import java.util.logging.Logger;

import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import pageObject.LoginPage;

public class BaseClassTest{

	public static WebDriver driver;
	public static Logger log;

	@BeforeClass
	public static void setBrowser( ) {

		log = Logger.getLogger("CucumberPracticeMarch2025");
		PropertyConfigurator.configure("log4j.properties");

		 String browser = System.getProperty("browser", "chrome"); // ✅ Also allow CMD
		// execution

		if (browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			log.info("Crome browser setup");
			driver = new ChromeDriver();
			log.info("Crome browser opened");
		} else if (browser.equalsIgnoreCase("firefox")) {

			WebDriverManager.firefoxdriver().setup();
			log.info("Firefox browser setup");
			driver = new FirefoxDriver();
			log.info("Firefox browser opened");
		} else if (browser.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			log.info("Edge browser setup");
			driver = new EdgeDriver();
			log.info("Edge browser opened");
		} else {
			throw new IllegalArgumentException("Invalid browser name: " + browser);
		}

		log.info(browser + " browser launched successfully!");

		driver.manage().deleteAllCookies();
		log.info("All cookies are deleted");
		driver.manage().window().maximize();
		log.info("Browser window maximised");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		log.info("Implicit Wait applied globaly");

	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.close();
			log.info("Browser closed-----------------");
		}
	}

}
