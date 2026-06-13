package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.TestBase;
import pages.LoginPage;

public class LoginTestCase extends TestBase {

    @Test
    public void loginTest() {

        LoginPage login = new LoginPage(driver);

        login.login("admin123", "admin123");

        Assert.assertTrue(driver.getTitle().contains("QKart"));
    }
}