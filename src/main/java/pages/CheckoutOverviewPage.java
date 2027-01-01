package pages;

import io.qameta.allure.Step;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.PriceReader;

public class CheckoutOverviewPage extends BasePage {
    private final By subtotal = By.className("summary_subtotal_label");
    private final By tax = By.className("summary_tax_label");
    private final By total = By.className("summary_total_label");
    private final By prices = By.className("inventory_item_price");
    private final By finish = By.id("finish");

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    @Step("Read item subtotal")
    public double getItemTotal() {
        return PriceReader.read(text(subtotal));
    }

    @Step("Read tax")
    public double getTax() {
        return PriceReader.read(text(tax));
    }

    @Step("Read order total")
    public double getTotal() {
        return PriceReader.read(text(total));
    }

    @Step("Read individual item prices")
    public List<Double> getItemPrices() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(prices))
            .stream().map(element -> PriceReader.read(element.getText())).toList();
    }

    @Step("Finish order")
    public CheckoutCompletePage finish() {
        click(finish);
        return new CheckoutCompletePage(driver);
    }
}
