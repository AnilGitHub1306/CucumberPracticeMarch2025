package stepDefination;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
//import junit.framework.Assert;
import pageObject.LoginPage;
import testRunner.BaseClassTest;

public class LoginTest extends BaseClassTest {
	public static LoginPage loginPageVar;

	@Given("User launch the browser")
	public void user_launch_the_browser() {
		// ✅ Browser setup is now handled in @BeforeClass (BaseClassTest)
	}

	@When("user navigate to the url {string}")
	public void user_navigate_to_the_url(String Url) {
		driver.get(Url);
	}

	@When("User enter the valid username {string}")
	public void user_enter_the_valid_username(String UserName) {
		loginPageVar = new LoginPage(driver);
		loginPageVar.enterUserName(UserName);
	}

	@When("User enter the valid password {string}")
	public void user_enter_the_valid_password(String Password) {
		loginPageVar.enterPassword(Password);
	}

	@When("User click on login button")
	public void user_click_on_login_button() {
		loginPageVar.clickOnLoginButton();
	}

	@Then("Page title should be {string}")
	public void page_title_should_be(String PageTitle) {
		String actualpageTitle = loginPageVar.pageTitle();
		String expectedPageTitle = PageTitle;
		org.testng.Assert.assertEquals(actualpageTitle, expectedPageTitle);

	}

	@Then("User click on menu button")
	public void user_click_on_menu_button() {
		loginPageVar.clickOnMenuButton();
	}

	@Then("User click on logout button")
	public void user_click_on_logout_button() {
		loginPageVar.clickOnLogOutButton();
	}

	@Then("User close the browser")
	public void user_close_the_browser() {

	}

	@Then("Error massage should be dispalyed as {string}")
	public void error_massage_should_be_dispalyed_as(String ErrorMassage) {
		String actualErrorMassage = loginPageVar.LoginErrorMassage();
		String expextedErrorMassage = ErrorMassage;
		org.testng.Assert.assertEquals(expextedErrorMassage, actualErrorMassage);
	}

}
