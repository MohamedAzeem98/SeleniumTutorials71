package listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;
import driver.DriverFactory;
import utils.ScreenshotUtil;

public class TestListener implements ITestListener {
	@Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = DriverFactory.getDriver();
        ScreenshotUtil.capture(driver, result.getName());
    }
}
