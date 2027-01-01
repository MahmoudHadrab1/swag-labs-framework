package pages;

import config.Config;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {
    private final By cartLink = By.className("shopping_cart_link");
    private final By badge = By.className("shopping_cart_badge");
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(Config.TIMEOUT_SECONDS));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String value) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(locator));
        field.clear();
        field.sendKeys(value);
    }

    protected String text(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    protected boolean isVisible(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException timeout) {
            return false;
        }
    }

    private Integer badgeCount() {
        var badges = driver.findElements(badge);
        if (badges.isEmpty()) return 0;
        String value = badges.get(0).getText().trim();
        return value.isEmpty() ? null : Integer.valueOf(value);
    }

    protected int readBadge() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartLink));
        return wait.until(ExpectedConditions.refreshed(browser -> badgeCount()));
    }

    protected void waitForBadgeChange(int previous, String action) {
        wait.withMessage("Cart badge stayed at " + previous + " after " + action)
            .until(ExpectedConditions.refreshed(browser -> {
                Integer current = badgeCount();
                return current != null && current != previous;
            }));
    }

    protected void openCartLink() {
        click(cartLink);
    }

    protected WebElement cardNamed(By cards, By title, String name) {
        return wait.withMessage("Could not find product " + name).until(browser ->
            browser.findElements(cards).stream()
                .filter(card -> name.equals(card.findElement(title).getText()))
                .findFirst().orElse(null));
    }
}
