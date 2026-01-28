package tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import api.client.OrderApi;
import base.BaseTest;
import config.ConfigReader;
import listeners.TestListener;
import ui.pages.LoginPage;
import ui.pages.ProductPage;

@Listeners(TestListener.class)
public class PlaceOrderTest extends BaseTest{
	@Test
    public void placeOrderE2E() {

        LoginPage login = new LoginPage(driver);
        login.login(
            ConfigReader.get("username"),
            ConfigReader.get("password")
        );

        ProductPage product = new ProductPage(driver);
        product.searchAndAdd("Apple MacBook Pro");

        String token = "mock-token";
        String orderId = OrderApi.createOrder(token);

        Assert.assertNotNull(orderId);
    }
}
