package pages;

import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {
    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fillInformation(String firstName, String lastName, String postalCode) {
        type("firstName", firstName);
        type("lastName", lastName);
        type("postalCode", postalCode);
        click("continue");
        waitForPage("checkout-step-two.html");
    }

    public void finish() {
        click("finish");
        waitForPage("checkout-complete.html");
    }
}
