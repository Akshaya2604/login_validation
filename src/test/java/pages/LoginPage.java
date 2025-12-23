package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
	Page page;

	public LoginPage(Page page) {
		this.page = page;
	}

	public void openLOginPage() {
		page.navigate("https://practice.expandtesting.com/login");
	}

	public void login(String email, String password) {
		page.locator("#username").fill(email);
		page.locator("#password").fill(password);
		page.locator("#submit-login").click();

	}

	public boolean isLoginSuccess() {
		page.waitForSelector(".alert-success");
		return page.locator(".alert-success").isVisible();
	}

	public boolean isLoginError() {
		page.waitForSelector(".alert-danger");
		return page.locator(".alert-danger").isVisible();
	}

	public String getErrorMessage() {
		return page.locator(".alert-danger").textContent();
	}
}
