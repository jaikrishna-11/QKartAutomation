package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.BasePage;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // LOCATORS
    By loginBtn = By.xpath("//*[text()='Login']");
    By registerBtn = By.xpath("//*[text()='Register']");
    By searchBox = By.xpath("//input[@placeholder='Search for items/categories']");
    By images = By.tagName("img");
    By links = By.tagName("a");

    // ACTION METHODS

    public boolean isLoginDisplayed() {
        return driver.findElement(loginBtn).isDisplayed();
    }

    public boolean isRegisterDisplayed() {
        return driver.findElement(registerBtn).isDisplayed();
    }

    public boolean isSearchDisplayed() {
        return driver.findElement(searchBox).isDisplayed();
    }

    public int getImageCount() {
        List<WebElement> imgList = driver.findElements(images);
        return imgList.size();
    }

    public int getLinkCount() {
        List<WebElement> linkList = driver.findElements(links);
        return linkList.size();
    }

    public String getPlaceholder() {
        return driver.findElement(searchBox).getAttribute("placeholder");
    }
}