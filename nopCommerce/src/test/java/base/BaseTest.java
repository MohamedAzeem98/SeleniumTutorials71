package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import config.ConfigReader;
import driver.DriverFactory;

public class BaseTest {
	protected WebDriver driver;

	@BeforeMethod
    public void setUp() {
        driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("url"));
    }

    
	@AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
