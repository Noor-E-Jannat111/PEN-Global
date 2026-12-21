package pages;

import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        driver.get("https://www.saucedemo.com/");
        type("username", username);
        type("password", password);
        click("login-button");
        waitForPage("inventory.html");
    }
}
