package pages;

import io.qameta.allure.Step;
import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
    private final By list = By.className("cart_list");
    private final By items = By.className("cart_item");
    private final By title = By.className("inventory_item_name");
    private final By removeButton = By.cssSelector("button[data-test^='remove-']");
    private final By checkoutButton = By.id("checkout");
    private final By shopping = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @Step("Read cart contents")
    public List<String> getItemNames() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(list))
            .findElements(title).stream().map(WebElement::getText).toList();
    }

    @Step("Remove {name} from cart")
    public CartPage remove(String name) {
        int before = readBadge();
        WebElement button = cardNamed(items, title, name).findElement(removeButton);
        wait.until(ExpectedConditions.elementToBeClickable(button)).click();
        wait.until(ExpectedConditions.stalenessOf(button));
        waitForBadgeChange(before, "removing " + name);
        return this;
    }

    @Step("Continue shopping")
    public ProductsPage continueShopping() {
        click(shopping);
        return new ProductsPage(driver);
    }

    @Step("Start checkout")
    public CheckoutInfoPage checkout() {
        click(checkoutButton);
        return new CheckoutInfoPage(driver);
    }
}
