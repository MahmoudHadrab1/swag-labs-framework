package pages;

import config.Config;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By username = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By submit = By.id("login-button");
    private final By error = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Swag Labs")
    public LoginPage open() {
        driver.get(Config.BASE_URL);
        return this;
    }

    private void submitCredentials(String user, String password) {
        type(username, user);
        type(passwordField, password);
        click(submit);
    }

    @Step("Log in as {user}")
    public ProductsPage loginAs(String user) {
        submitCredentials(user, Config.PASSWORD);
        return new ProductsPage(driver);
    }

    @Step("Submit credentials and read the login error")
    public String loginExpectingError(String user, String password) {
        // Keep the raw password out of the step as well as the test parameters.
        Allure.getLifecycle().updateStep(step -> step.getParameters().clear());
        submitCredentials(user, password);
        return text(error);
    }
}
