package tests;

import base.BaseTest;
import data.TestData;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    @Feature("Login")
    @Severity(SeverityLevel.BLOCKER)
    @Test(groups = "smoke", description = "Verify a standard user reaches the inventory")
    public void validLogin() {
        String url = new LoginPage(getDriver()).loginAs(TestData.STANDARD_USER).getUrl();
        Assert.assertTrue(url.contains(TestData.INVENTORY_PATH), "Unexpected destination: " + url);
    }

    @Feature("Login")
    @Severity(SeverityLevel.CRITICAL)
    @Test(groups = "regression", dataProvider = "credentials", dataProviderClass = TestData.class,
          description = "Verify the exact message for missing, invalid or locked credentials")
    @Parameters({"Username", "Password Case", "Expected Error"})
    public void loginErrors(String user, TestData.PasswordCase password, String expected) {
        Assert.assertEquals(new LoginPage(getDriver()).loginExpectingError(user, password.value()), expected,
            "Login error for " + (user.isEmpty() ? "empty username" : user));
    }
}
