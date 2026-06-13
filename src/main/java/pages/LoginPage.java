package pages;

import org.openqa.selenium.By;
import base.BasePage;

public class LoginPage extends BasePage {

	public LoginPage(org.openqa.selenium.WebDriver driver) {
		super(driver);
	}

	By loginLink = By.xpath("//*[text()='Login']");
	By username = By.name("username");
	By password = By.name("password");
	By loginBtn = By.xpath("//*[text()='Login to QKart']");
	By logout = By.xpath("//*[text()='Logout']");

	public void login(String u, String p) {
		clickElement(loginLink);
		enterText(username, u);
		enterText(password, p);
		clickElement(loginBtn);
	}

	public boolean isLogoutDisplayed() {
		try {
			return driver.findElement(logout).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
}