package id.periplus.automation.pages;

import id.periplus.automation.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Locale;

public class CartPage extends BasePage {
    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage open() {
        openPath("/checkout/cart");
        return this;
    }

    public boolean hasProduct(String productName) {
        open();
        String expectedName = productName.toLowerCase(Locale.ROOT);
        String pageText = driver.findElement(By.tagName("body")).getText().toLowerCase(Locale.ROOT);
        return pageText.contains(expectedName);
    }

    public boolean hasAnyCartItem() {
        open();
        return !driver.findElements(By.cssSelector("table tbody tr, .cart-item, .product-name, .cart-product"))
                .stream()
                .filter(element -> element.isDisplayed())
                .toList()
                .isEmpty()
                || hasText("subtotal")
                || hasText("total");
    }
}
