package tests;

import base.BaseTest;
import data.TestData;
import io.qameta.allure.*;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.*;

public class CartTest extends BaseTest {
    @Feature("Cart")
    @Severity(SeverityLevel.CRITICAL)
    @Test(groups = "regression", description = "Remove Bike Light and verify remaining items and both badge counts")
    public void removeItem() {
        ProductsPage products = new LoginPage(getDriver()).loginAs(TestData.STANDARD_USER);
        TestData.CART.forEach(products::addToCart);
        Assert.assertEquals(products.getCartBadgeCount(), TestData.CART.size(), "Initial badge");
        CartPage cart = products.openCart().remove(TestData.LIGHT);
        List<String> names = cart.getItemNames();
        SoftAssert checks = new SoftAssert();
        checks.assertEquals(names.size(), TestData.REMAINING.size(), "Cart size");
        checks.assertFalse(names.contains(TestData.LIGHT), "Still in cart: " + TestData.LIGHT);
        for (String name : TestData.REMAINING) {
            checks.assertTrue(names.contains(name), "Missing from cart: " + name);
        }
        checks.assertEquals(cart.continueShopping().getCartBadgeCount(),
            TestData.REMAINING.size(), "Updated badge");
        checks.assertAll();
    }
}
