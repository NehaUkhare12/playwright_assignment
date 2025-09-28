package pages;

import com.microsoft.playwright.Page;

public class LoginPage {

	private final Page page;
	private final String unameField = "input[name='username']";
	private final String pwdField = "input[name='password']";
	private final String loginBtn = "input[type='submit']";
	
	
	public LoginPage(Page page) {
		this.page = page;
	}
	
	public void gotoLoginPage() {
		page.navigate("https://parabank.parasoft.com/parabank/index.htm");
	}
	
	public void login(String username, String password) {
		page.fill(unameField, username);
		page.fill(pwdField, password);
		page.click(loginBtn);
	}
	
	public boolean isLoginSuccessful() {
		return page.url().contains("overview.htm");
	}
}
