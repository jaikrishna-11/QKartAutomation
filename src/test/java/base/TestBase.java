package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestBase {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {

        System.out.println("Launching browser...");

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

        driver.get("https://crio-qkart-frontend-qa.vercel.app/");

        System.out.println("Application opened");
    }

    @AfterMethod
    public void tearDown() {

        System.out.println("Closing browser...");

        if (driver != null) {
            driver.quit();
        }
    }
}