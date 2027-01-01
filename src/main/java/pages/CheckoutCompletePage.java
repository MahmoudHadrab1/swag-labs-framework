package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {
    private final By header = By.className("complete-header");
    private final By home = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    @Step("Read order confirmation")
    public String getHeader() {
        return text(header);
    }

    @Step("Return to products")
    public ProductsPage backHome() {
        click(home);
        return new ProductsPage(driver);
    }
}
