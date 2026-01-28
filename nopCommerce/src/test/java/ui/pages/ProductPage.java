package ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class ProductPage {
	
	WebDriver driver;

    By searchBox = By.id("small-searchterms");
    By addToCart = By.xpath("//button[contains(text(),'Add to cart')]");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchAndAdd(String product) {
        driver.findElement(searchBox).sendKeys(product + Keys.ENTER);
        driver.findElement(addToCart).click();
    }

}
