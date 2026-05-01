package id.periplus.automation.pages;

import id.periplus.automation.config.TestConfig;
import id.periplus.automation.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class SearchResultPage extends BasePage {
    private final By productLinks = By.xpath(
            "//a[" +
                    "(contains(translate(@href,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'/p/')" +
                    " or contains(translate(@href,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'/product/')" +
                    " or contains(translate(@href,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'/products/')" +
                    " or contains(translate(@href,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'product_id=')" +
                    " or contains(translate(@href,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'isbn='))" +
                    " and not(contains(translate(@href,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'search'))" +
                    " and not(contains(translate(@href,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'category'))" +
                    " and not(contains(translate(@href,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'account'))" +
                    " and not(contains(translate(@href,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'wishlist'))" +
                    " and not(contains(translate(@href,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'cart'))" +
                    "]"
    );

    public SearchResultPage(WebDriver driver) {
        super(driver);
    }

    public ProductDetailPage openFirstProduct() {
        waitForPageReady();
        if (isStillOnHomePage()) {
            throw new IllegalStateException("Search tidak berpindah dari halaman Home. Pastikan tombol search dapat diklik.");
        }

        String urlBeforeClick = currentUrl();

        for (WebElement link : driver.findElements(productLinks)) {
            if (link.isDisplayed() && link.getAttribute("href") != null) {
                click(link);
                waitUntilProductPageIsOpened(urlBeforeClick);
                return new ProductDetailPage(driver);
            }
        }

        WebElement card = firstVisible(
                By.cssSelector(".product-grid"),
                By.cssSelector(".product-layout"),
                By.cssSelector(".single-product"),
                By.cssSelector(".product-thumb"),
                By.cssSelector(".product-item"),
                By.cssSelector(".book-item"),
                By.xpath("(//img[string-length(@src) > 5 and not(contains(@src,'logo')) and not(contains(@src,'icon'))])[1]/ancestor::*[self::a or @onclick or contains(@class,'product') or contains(@class,'item') or contains(@class,'card')][1]")
        );

        clickProductCard(card);
        waitUntilProductPageIsOpened(urlBeforeClick);
        return new ProductDetailPage(driver);
    }

    public String firstProductNameFromSearchResult() {
        WebElement title = firstVisible(
                By.cssSelector(".product-grid .product-title"),
                By.cssSelector(".product-grid .product-name"),
                By.cssSelector(".product-layout .product-title"),
                By.cssSelector(".product-layout .product-name"),
                By.cssSelector(".single-product .product-title"),
                By.cssSelector(".single-product .product-name"),
                By.xpath("(//*[contains(@class,'product') or contains(@class,'item') or contains(@class,'card')]//*[string-length(normalize-space(.)) > 5 and not(self::script) and not(self::style)])[1]")
        );
        return title.getText().trim();
    }

    private boolean isStillOnHomePage() {
        return currentUrl().equalsIgnoreCase(TestConfig.baseUrl() + "/")
                || currentUrl().equalsIgnoreCase(TestConfig.baseUrl());
    }

    private void clickProductCard(WebElement productCard) {
        scrollIntoView(productCard);
        WebElement clickableElement = (WebElement) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].closest('a, [onclick], .product-grid, .product-layout, .single-product, .product-thumb, .product-item, .book-item, .card') || arguments[0];",
                productCard
        );
        click(clickableElement);
    }

    private void waitUntilProductPageIsOpened(String urlBeforeClick) {
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.not(ExpectedConditions.urlToBe(urlBeforeClick)),
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[onclick*='cart'], button[id*='cart'], input[value*='Cart']")),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'add to cart')]"))
            ));
        } catch (RuntimeException ignored) {
            waitForPageReady();
        }
    }
}
