package stepDefinitions;

import java.nio.file.Paths;

import com.microsoft.playwright.*;
import io.cucumber.java.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.*;
import pages.LoginPage;


public class LoginStepDefinition {

	private static Playwright playwright;
	private static Browser browser;
	private Page page;
	private LoginPage loginPage;
	
	
	@Before
	public void setup() {
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		page = browser.newPage();
		loginPage =  new LoginPage(page);
	}
	
	@Given("User is on the login page")
	public void user_on_loginPage() {
		loginPage.gotoLoginPage();
		attachScrennshot("loginPageLoaded");
	}
	
	@When("User with valid login creds {string} and {string}")
	public void userLoginWithCred(String username, String password) {
		loginPage.login(username, password);
		attachScrennshot("Aftervalidlogin");	
	}
	
	@Then("User should be logged in successfully")
	public void loginSuccessValidation() {
		loginPage.isLoginSuccessful();
		attachScrennshot("loginsuccess");	
	}
	
	@After
	public void teardown() {
		page.close();
		browser.close();
		playwright.close();
	}
	
	@Attachment(value = "{screenshotname}",type = "image/png")
	public byte[] attachScrennshot(String screenshotname) {
		return page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("allure-results/"+screenshotname+".png")));
	}
	
}
