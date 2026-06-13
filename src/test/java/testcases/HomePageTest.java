package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.TestBase;
import pages.HomePage;

public class HomePageTest extends TestBase {

    @Test
    public void verifyHomePageElements() {

        HomePage home = new HomePage(driver);

        Assert.assertTrue(home.isLoginDisplayed());
        Assert.assertTrue(home.isRegisterDisplayed());
        Assert.assertTrue(home.isSearchDisplayed());

        System.out.println("Images: " + home.getImageCount());
        System.out.println("Links: " + home.getLinkCount());

        Assert.assertEquals(
                home.getPlaceholder(),
                "Search for items/categories");

        Assert.assertEquals(driver.getTitle(), "QKart");

        Assert.assertTrue(driver.getCurrentUrl().contains("https"));
    }
}