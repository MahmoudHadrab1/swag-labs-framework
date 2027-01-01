package tests;

import base.BaseTest;
import config.Config;
import data.TestData;
import io.qameta.allure.*;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.*;
import static utils.PriceReader.round2;

public class CheckoutTest extends BaseTest {
    private CheckoutInfoPage startCheckout() {
        return new LoginPage(getDriver()).loginAs(TestData.STANDARD_USER)
            .addToCart(TestData.BACKPACK).addToCart(TestData.LIGHT).openCart().checkout();
    }

    @Feature("Checkout")
    @Severity(SeverityLevel.CRITICAL)
    @Test(groups = "regression", dataProvider = "incompleteForms", dataProviderClass = TestData.class,
          description = "Verify the first missing checkout field produces the correct message")
    @Parameters({"First Name", "Last Name", "Postal Code", "Expected Error"})
    public void checkoutFormErrors(String first, String last, String zip, String expected) {
        String actual = startCheckout().fill(first, last, zip).continueExpectingError();
        Assert.assertEquals(actual, expected, "Checkout form validation message");
    }

    @Feature("Checkout")
    @Severity(SeverityLevel.BLOCKER)
    @Test(groups = "smoke", description = "Recalculate subtotal, tax and total, then confirm purchase")
    public void fullOrder() {
        CheckoutOverviewPage order = startCheckout()
            .fill(TestData.FIRST, TestData.LAST, TestData.ZIP).continueToOverview();
        List<Double> prices = order.getItemPrices();
        double subtotal = round2(prices.stream().mapToDouble(Double::doubleValue).sum());
        double tax = round2(subtotal * Config.TAX_RATE);
        SoftAssert checks = new SoftAssert();
        checks.assertEquals(prices.size(), TestData.ORDER.size(), "Order size");
        checks.assertEquals(order.getItemTotal(), subtotal, "Item total");
        checks.assertEquals(order.getTax(), tax, "Tax");
        checks.assertEquals(order.getTotal(), round2(subtotal + tax), "Order total");
        checks.assertAll();
        Assert.assertEquals(order.finish().getHeader(), TestData.CONFIRMATION, "Order confirmation heading");
    }
}
