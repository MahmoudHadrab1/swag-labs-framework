package data;

import config.Config;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import model.Product;
import org.testng.annotations.DataProvider;

public final class TestData {
    private TestData() {}

    public static final String STANDARD_USER = "standard_user";
    public static final int IMAGE_USES_PER_SOURCE = 1;
    public static final String INVENTORY_PATH = "inventory.html";
    public static final String BACKPACK = "Sauce Labs Backpack";
    public static final String LIGHT = "Sauce Labs Bike Light";
    public static final String ONESIE = "Sauce Labs Onesie";
    public static final Map<String, Double> CATALOG = Map.of(
        BACKPACK, 29.99, LIGHT, 9.99, "Sauce Labs Bolt T-Shirt", 15.99,
        "Sauce Labs Fleece Jacket", 49.99, ONESIE, 7.99,
        "Test.allTheThings() T-Shirt (Red)", 15.99);
    public static final List<String> ORDER = List.of(BACKPACK, LIGHT);
    public static final List<String> CART = List.of(BACKPACK, LIGHT, ONESIE);
    public static final List<String> REMAINING = List.of(BACKPACK, ONESIE);
    public static final String FIRST = "Sara";
    public static final String LAST = "Ali";
    public static final String ZIP = "12345";
    public static final String CONFIRMATION = "Thank you for your order!";

    public enum PasswordCase {
        EMPTY(""), INVALID("wrong_pass"), VALID(Config.PASSWORD);

        private final String value;

        PasswordCase(String value) {
            this.value = value;
        }

        public String value() {
            return value;
        }
    }

    @DataProvider(parallel = true)
    public static Object[][] credentials() {
        return new Object[][] {
            {"", PasswordCase.EMPTY, "Epic sadface: Username is required"},
            {STANDARD_USER, PasswordCase.EMPTY, "Epic sadface: Password is required"},
            {STANDARD_USER, PasswordCase.INVALID, "Epic sadface: Username and password do not match any user in this service"},
            {"locked_out_user", PasswordCase.VALID, "Epic sadface: Sorry, this user has been locked out."}
        };
    }

    public enum SortOption {
        NAME_ASC("Name (A to Z)", Comparator.comparing(Product::getName)),
        NAME_DESC("Name (Z to A)", Comparator.comparing(Product::getName).reversed()),
        PRICE_ASC("Price (low to high)", Comparator.comparingDouble(Product::getPrice)),
        PRICE_DESC("Price (high to low)", Comparator.comparingDouble(Product::getPrice).reversed());

        private final String label;
        public final Comparator<Product> comparator;

        SortOption(String label, Comparator<Product> comparator) {
            this.label = label;
            this.comparator = comparator;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    @DataProvider(parallel = true)
    public static Object[][] sortOptions() {
        return new Object[][] {
            {SortOption.NAME_ASC}, {SortOption.NAME_DESC},
            {SortOption.PRICE_ASC}, {SortOption.PRICE_DESC}
        };
    }

    @DataProvider(parallel = true)
    public static Object[][] imageUsers() {
        return new Object[][] {{STANDARD_USER}, {"problem_user"}};
    }

    @DataProvider(parallel = true)
    public static Object[][] incompleteForms() {
        return new Object[][] {
            {"", "", "", "Error: First Name is required"},
            {FIRST, "", "", "Error: Last Name is required"},
            {FIRST, LAST, "", "Error: Postal Code is required"}
        };
    }
}
