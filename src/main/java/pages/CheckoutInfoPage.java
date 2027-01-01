package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutInfoPage extends BasePage {
    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By next = By.id("continue");
    private final By error = By.cssSelector("[data-test='error']");

    public CheckoutInfoPage(WebDriver driver) {
        super(driver);
    }

    @Step("Fill in checkout details")
    public CheckoutInfoPage fill(String first, String last, String zip) {
        type(firstName, first);
        type(lastName, last);
        type(postalCode, zip);
        return this;
    }

    @Step("Continue to order overview")
    public CheckoutOverviewPage continueToOverview() {
        click(next);
        return new CheckoutOverviewPage(driver);
    }

    @Step("Submit details and read the validation error")
    public String continueExpectingError() {
        click(next);
        return text(error);
    }
}
