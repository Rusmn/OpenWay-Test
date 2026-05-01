package id.periplus.automation.pages;

import id.periplus.automation.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductDetailPage extends BasePage {
    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public String productName() {
        WebElement heading = firstVisible(
                By.cssSelector("h1"),
                By.cssSelector(".product-name"),
                By.cssSelector(".product-title"),
                By.cssSelector(".prod-title"),
                By.cssSelector(".detail-title"),
                By.xpath("//h2[string-length(normalize-space(.)) > 2]"),
                By.xpath("//*[contains(@class,'title') and string-length(normalize-space(.)) > 2]")
        );
        return heading.getText().trim();
    }

    public CartPage addToCart() {
        WebElement button = firstClickable(
                By.cssSelector("button[onclick*='cart']"),
                By.cssSelector("button[id*='cart']"),
                By.cssSelector("a[id*='cart']"),
                By.cssSelector("input[type='button'][value*='Cart']"),
                By.cssSelector("input[type='submit'][value*='Cart']"),
                By.xpath("//button[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'add to cart')]"),
                By.xpath("//a[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'add to cart')]"),
                By.xpath("//input[contains(translate(@value,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'add to cart')]")
        );

        click(button);
        waitForCartConfirmation();
        return new CartPage(driver);
    }

    private void waitForCartConfirmation() {
        try {
            firstVisible(
                    By.xpath("//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'shopping cart')]"),
                    By.xpath("//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'success')]"),
                    By.xpath("//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'cart')]")
            );
        } catch (RuntimeException ignored) {
            waitForPageReady();
        }
    }
}
