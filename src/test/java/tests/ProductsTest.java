package tests;

import base.BaseTest;
import data.TestData;
import io.qameta.allure.*;
import java.util.*;
import model.Product;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.LoginPage;
import pages.ProductsPage;

public class ProductsTest extends BaseTest {
    private ProductsPage inventory(String user) {
        return new LoginPage(getDriver()).loginAs(user);
    }

    @Feature("Products")
    @Severity(SeverityLevel.CRITICAL)
    @Test(groups = "smoke", description = "Check product count, names and every approved price")
    public void catalogMatches() {
        List<Product> items = inventory(TestData.STANDARD_USER).getProducts();
        SoftAssert checks = new SoftAssert();
        checks.assertEquals(items.size(), TestData.CATALOG.size(), "Product count");
        Set<String> missing = new TreeSet<>(TestData.CATALOG.keySet());
        for (Product item : items) {
            String name = item.getName();
            checks.assertTrue(missing.remove(name), "Unexpected or repeated product: " + item);
            if (TestData.CATALOG.containsKey(name)) {
                checks.assertEquals(item.getPrice(), TestData.CATALOG.get(name).doubleValue(), "Price mismatch for " + name);
            }
        }
        checks.assertTrue(missing.isEmpty(), "Missing products: " + missing);
        checks.assertAll();
    }

    @Feature("Products")
    @Severity(SeverityLevel.NORMAL)
    @Test(groups = "regression", dataProvider = "sortOptions", dataProviderClass = TestData.class,
          description = "Compare inventory order with Java sorting for each dropdown option")
    @Parameters("Sort Option")
    public void sorting(TestData.SortOption option) {
        List<Product> actual = inventory(TestData.STANDARD_USER).sortBy(option.toString()).getProducts();
        List<Product> expected = new ArrayList<>(actual);
        expected.sort(option.comparator);
        Assert.assertEquals(actual.size(), TestData.CATALOG.size(), "Product count after sorting by " + option);
        Assert.assertEquals(actual, expected, "Wrong order for " + option
            + " | Expected " + expected + " | Actual " + actual);
    }

    @Feature("Products")
    @Severity(SeverityLevel.MINOR)
    @Test(groups = "regression", dataProvider = "imageUsers", dataProviderClass = TestData.class,
          description = "Verify each product has a distinct image source for the selected user")
    @Parameters("Username")
    public void productImages(String user) {
        List<String> sources = inventory(user).getImageSources();
        SoftAssert checks = new SoftAssert();
        checks.assertEquals(sources.size(), TestData.CATALOG.size(), user + " image count");
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (String src : sources) {
            if (src == null || src.isBlank()) {
                checks.fail(user + " has a product without an image source");
            } else {
                counts.merge(src, 1, Integer::sum);
            }
        }
        counts.forEach((source, count) -> checks.assertEquals(count.intValue(), TestData.IMAGE_USES_PER_SOURCE,
            user + " repeated image source: " + source + " (" + count + " products)"));
        checks.assertAll();
    }
}
