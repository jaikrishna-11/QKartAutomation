package testcases;

import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.Registers_Page;

public class RegisterTestCase extends TestBase {

    @Test
    public void registerTest() {

        Registers_Page register = new Registers_Page(driver);

        register.registerUser("admin123", "admin123");

        Assert.assertTrue(driver.getTitle().contains("QKart"));
    }
}