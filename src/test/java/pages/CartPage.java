package pages;

import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void checkout() {
        click("checkout");
        waitForPage("checkout-step-one.html");
    }
}
