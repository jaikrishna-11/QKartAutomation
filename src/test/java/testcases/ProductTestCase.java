package testcases;

import org.testng.annotations.Test;

import base.TestBase;
import pages.LoginPage;
import pages.ProductPage;

public class ProductTestCase extends TestBase {

    @Test
    public void productListTest() {

        LoginPage login = new LoginPage(driver);
        login.login("admin123", "admin123");

        ProductPage product = new ProductPage(driver);

        product.printProductsInTwoSteps();

        System.out.println("===== SUCCESSFULLY COMPLETED =====");
    }
}