package pages;

import io.qameta.allure.Step;
import java.util.List;
import model.Product;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import utils.PriceReader;

public class ProductsPage extends BasePage {
    private final By cards = By.className("inventory_item");
    private final By title = By.className("inventory_item_name");
    private final By price = By.className("inventory_item_price");
    private final By image = By.cssSelector("img.inventory_item_img");
    private final By add = By.cssSelector("button[data-test^='add-to-cart']");
    private final By sort = By.className("product_sort_container");
    private final By activeSort = By.className("active_option");

    public ProductsPage(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(cards));
    }

    @Step("Read inventory URL")
    public String getUrl() {
        return driver.getCurrentUrl();
    }

    @Step("Read product names and prices")
    public List<Product> getProducts() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cards))
            .stream().map(card -> new Product(card.findElement(title).getText(),
                PriceReader.read(card.findElement(price).getText()))).toList();
    }

    @Step("Sort products by {visibleText}")
    public ProductsPage sortBy(String visibleText) {
        new Select(wait.until(ExpectedConditions.elementToBeClickable(sort)))
            .selectByVisibleText(visibleText);
        // Wait for the application to render its sort label, including the default A to Z option.
        wait.until(ExpectedConditions.textToBe(activeSort, visibleText));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cards));
        return this;
    }

    @Step("Add {name} to cart")
    public ProductsPage addToCart(String name) {
        int before = readBadge();
        WebElement button = cardNamed(cards, title, name).findElement(add);
        wait.until(ExpectedConditions.elementToBeClickable(button)).click();
        waitForBadgeChange(before, "adding " + name);
        return this;
    }

    @Step("Read the item count on the cart badge")
    public int getCartBadgeCount() {
        return readBadge();
    }

    @Step("Wait for product images and read their sources")
    public List<String> getImageSources() {
        // A failed request also sets complete. Keep its source for the image assertions.
        return wait.withMessage("The inventory images or fonts are still loading")
            .until(ExpectedConditions.refreshed(browser -> {
                List<WebElement> items = browser.findElements(cards);
                if (items.isEmpty()) return null;
                List<WebElement> pictures = items.stream()
                    .map(item -> item.findElement(image)).toList();
                boolean ready = (Boolean) ((JavascriptExecutor) browser).executeScript(
                    "return document.readyState === 'complete' && document.fonts.status === 'loaded'"
                    + " && arguments[0].every(img => img.complete);", pictures);
                if (!ready) return null;
                return pictures.stream().map(pic -> pic.getDomProperty("src")).toList();
            }));
    }

    @Step("Open shopping cart")
    public CartPage openCart() {
        openCartLink();
        return new CartPage(driver);
    }
}
