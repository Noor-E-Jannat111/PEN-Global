package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class BasePage {
    // An element that exists only after the page has finished changing
    private static final Map<String, String> PAGE_MARKERS = Map.of(
            "inventory.html", "product-sort-container",
            "cart.html", "checkout",
            "checkout-step-one.html", "firstName",
            "checkout-step-two.html", "finish",
            "checkout-complete.html", "complete-header");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Try again if the page redraws while an element is being used
        this.wait.ignoring(StaleElementReferenceException.class);
    }

    protected By dataTest(String value) {
        return By.cssSelector("[data-test='" + value + "']");
    }

    protected void click(String value) {
        wait.until(d -> {
            d.findElement(dataTest(value)).click();
            return true;
        });
    }

    protected void type(String value, String text) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(dataTest(value))).sendKeys(text);
    }

    public String textOf(String value) {
        return wait.until(d -> d.findElement(dataTest(value)).getText());
    }

    public List<String> productNames() {
        return wait.until(d -> d.findElements(dataTest("inventory-item-name")).stream()
                .map(WebElement::getText)
                .toList());
    }

    protected void waitForPage(String page) {
        wait.until(ExpectedConditions.urlContains(page));
        wait.until(ExpectedConditions.visibilityOfElementLocated(dataTest(PAGE_MARKERS.get(page))));
    }
}
