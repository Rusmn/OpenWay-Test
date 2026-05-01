package id.periplus.automation.pages;

import id.periplus.automation.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {
    private final By accountMenu = By.xpath("//a[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'login') or contains(@href,'Login') or contains(@href,'account')]");
    private final By cartLink = By.xpath("//a[contains(@href,'cart') or contains(@href,'Cart') or contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'cart')]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(id.periplus.automation.config.TestConfig.baseUrl());
        waitForPageReady();
        return this;
    }

    public LoginPage goToLoginPage() {
        try {
            click(accountMenu);
        } catch (RuntimeException ignored) {
            openPath("/account/Login");
        }
        return new LoginPage(driver);
    }

    public SearchResultPage searchProduct(String keyword) {
        WebElement searchInput = firstVisible(
                By.cssSelector("input[name='filter_name']"),
                By.cssSelector("input[name='search']"),
                By.cssSelector("input[placeholder*='Search']"),
                By.cssSelector("input[type='search']"),
                By.xpath("//input[contains(translate(@placeholder,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'search')]")
        );
        type(searchInput, keyword);

        WebElement searchButton = firstClickable(
                By.cssSelector("button[type='submit']"),
                By.cssSelector("button.btn-search"),
                By.cssSelector("button[class*='search']"),
                By.xpath("//button[.//*[local-name()='svg'] or contains(@class,'search')]"),
                By.xpath("//button[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'search')]")
        );
        click(searchButton);

        return new SearchResultPage(driver);
    }

    public CartPage openCart() {
        try {
            click(cartLink);
        } catch (RuntimeException ignored) {
            openPath("/checkout/cart");
        }
        return new CartPage(driver);
    }
}
