package listeners;

import base.BaseTest;
import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class FailureListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        if (BaseTest.getDriver() instanceof TakesScreenshot camera) {
            try {
                byte[] png = camera.getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment(result.getName() + " failure", "image/png",
                    new ByteArrayInputStream(png), ".png");
            } catch (WebDriverException error) {
                result.getThrowable().addSuppressed(error);
            }
        }
    }
}
