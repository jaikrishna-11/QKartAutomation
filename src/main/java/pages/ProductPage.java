package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import base.BasePage;

public class ProductPage extends BasePage {

	public ProductPage(org.openqa.selenium.WebDriver driver) {
		super(driver);
	}

	By productCards = By.xpath("//div[contains(@class,'MuiCardContent-root')]");

	By productName = By.xpath(".//p");

	By productPrice = By.xpath(".//*[contains(text(),'$')]");

	public void printProductsInTwoSteps() {

		System.out.println("===== AVAILABLE PRODUCTS =====");

		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productCards));

		List<WebElement> cards = driver.findElements(productCards);

		System.out.println("\n--- PRODUCT NAMES ONLY ---");

		for (WebElement card : cards) {
			try {
				String name = card.findElement(productName).getText();
				if (!name.isEmpty()) {
					System.out.println(name);
				}
			} catch (Exception e) {
			}
		}

		System.out.println("\n--- PRODUCT NAME + PRICE ---");

		int count = 0;

		for (WebElement card : cards) {

			try {
				String name = "";
				String price = "";

				try {
					name = card.findElement(productName).getText();
				} catch (Exception e) {
				}

				try {
					price = card.findElement(productPrice).getText();
				} catch (Exception e) {
				}

				if (!name.isEmpty()) {
					System.out.println("Product: " + name + " | Price: " + price);
					count++;
				}

			} catch (Exception e) {
			}
		}

		System.out.println("================================");
		System.out.println("TOTAL PRODUCTS: " + count);
		System.out.println("================================");
	}
}