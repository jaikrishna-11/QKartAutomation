package utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JSUtils {

	private JavascriptExecutor js;

	public JSUtils(WebDriver driver) {
		this.js = (JavascriptExecutor) driver;
	}

	public void scrollDown() {
		js.executeScript("window.scrollBy(0,500)");
	}

	public void scrollUp() {
		js.executeScript("window.scrollBy(0,-500)");
	}

	public void scrollToElement(WebElement element) {
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}

	public void clickByJS(WebElement element) {
		js.executeScript("arguments[0].click();", element);
	}

	public void typeByJS(WebElement element, String value) {
		js.executeScript("arguments[0].value='" + value + "';", element);
	}
}
