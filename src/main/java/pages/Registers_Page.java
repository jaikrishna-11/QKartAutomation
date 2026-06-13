package pages;

import org.openqa.selenium.By;
import base.BasePage;

public class Registers_Page extends BasePage {

    public Registers_Page(org.openqa.selenium.WebDriver driver) {
        super(driver);
    }

    By registerLink = By.xpath("//*[text()='Register']");
    By username = By.name("username");
    By password = By.id("password");
    By confirmPassword = By.name("confirmPassword");
    By registerNow = By.xpath("//*[text()='Register Now']");

    public void registerUser(String user, String pass) {
        clickElement(registerLink);
        enterText(username, user);
        enterText(password, pass);
        enterText(confirmPassword, pass);
        clickElement(registerNow);
    }
}