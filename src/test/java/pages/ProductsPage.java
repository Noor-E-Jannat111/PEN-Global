package pages;

import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {
    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public void addToCart(String productName) {
        click("add-to-cart-" + productName.toLowerCase().replace(" ", "-"));
    }

    public void openCart() {
        click("shopping-cart-link");
        waitForPage("cart.html");
    }
}
