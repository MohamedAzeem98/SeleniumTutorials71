package base;

import org.testng.annotations.BeforeClass;

import config.ConfigReader;
import io.restassured.RestAssured;

public class BaseApiTest {
	@BeforeClass
    public void apiSetup() {
        RestAssured.baseURI = ConfigReader.get("apiBaseUrl");
    }
}
