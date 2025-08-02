package testRunner;

import java.time.Duration;
import java.util.logging.Logger;

import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.github.bonigarcia.wdm.WebDriverManager;


//@RunWith(Cucumber.class)    // it is used to run cucumber with junits
@CucumberOptions(features="Features/Login.feature",
				 glue="stepDefination",
				 plugin={"pretty", "summary", "html:target/cucumberHtmlReport.html"}, //if missing steps are not shown even if dryrun true then use sammary
				 monochrome=true,
				 dryRun=false     // make true to check if any step is missing   
				 )
public class RunnerTest extends AbstractTestNGCucumberTests  {
	
	
	
		

}
