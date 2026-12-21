package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;

import java.util.List;
import java.util.Map;

public class CheckoutTest {
    private WebDriver driver;

    @BeforeMethod
    public void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        // Stop Chrome's password warning popup from blocking the test
        options.setExperimentalOption("prefs", Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false,
                "profile.password_manager_leak_detection", false));
        System.setProperty("webdriver.chrome.driver", "C:\\Program Files\\choromedriver\\chromedriver-win64\\chromedriver.exe");
                driver = new ChromeDriver(options);
    }

    @DataProvider(name = "products")
    public Object[][] products() {
        return new Object[][]{
                {List.of("Sauce Labs Backpack"), "$29.99"},
                {List.of("Sauce Labs Backpack", "Sauce Labs Bike Light"), "$39.98"}
        };
    }

    @Test(dataProvider = "products")
    public void addToCartAndCheckout(List<String> items, String total) {
        new LoginPage(driver).login("standard_user", "secret_sauce");

        // Add the products and check the cart badge
        ProductsPage productsPage = new ProductsPage(driver);
        items.forEach(productsPage::addToCart);
        Assert.assertEquals(productsPage.textOf("shopping-cart-badge"), String.valueOf(items.size()));

        // The cart must contain the selected products
        productsPage.openCart();
        CartPage cartPage = new CartPage(driver);
        Assert.assertEquals(cartPage.productNames(), items);

        // Proceed to checkout and check the order overview
        cartPage.checkout();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillInformation("Noor", "Jannat", "1212");
        Assert.assertEquals(checkoutPage.productNames(), items);
        Assert.assertTrue(checkoutPage.textOf("subtotal-label").contains(total));

        // Complete the order
        checkoutPage.finish();
        Assert.assertEquals(checkoutPage.textOf("complete-header"), "Thank you for your order!");
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
