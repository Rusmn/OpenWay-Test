package id.periplus.automation.core;

import id.periplus.automation.config.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TestConfig.timeout());
    }

    protected void openPath(String path) {
        String normalizedPath = path.startsWith("/") ? path : "/" + path;
        driver.get(TestConfig.baseUrl() + normalizedPath);
        waitForPageReady();
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected WebElement firstVisible(By... locators) {
        return firstVisible(Arrays.asList(locators));
    }

    protected WebElement firstVisible(List<By> locators) {
        for (By locator : locators) {
            try {
                return new WebDriverWait(driver, TestConfig.timeout().dividedBy(4))
                        .until(ExpectedConditions.visibilityOfElementLocated(locator));
            } catch (TimeoutException ignored) {
            }
        }
        throw new TimeoutException("Tidak ada locator yang visible: " + locators);
    }

    protected WebElement firstClickable(By... locators) {
        for (By locator : locators) {
            try {
                return new WebDriverWait(driver, TestConfig.timeout().dividedBy(4))
                        .until(ExpectedConditions.elementToBeClickable(locator));
            } catch (TimeoutException ignored) {
            }
        }
        throw new TimeoutException("Tidak ada locator yang clickable: " + Arrays.toString(locators));
    }

    protected void click(By locator) {
        click(clickable(locator));
    }

    protected void click(WebElement element) {
        scrollIntoView(element);
        try {
            element.click();
        } catch (RuntimeException clickIssue) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
        waitForPageReady();
    }

    protected void type(WebElement element, String value) {
        scrollIntoView(element);
        element.clear();
        element.sendKeys(value);
    }

    protected void submitSearch(WebElement element, String value) {
        type(element, value);
        element.sendKeys(Keys.ENTER);
        waitForPageReady();
    }

    protected String currentUrl() {
        return driver.getCurrentUrl();
    }

    protected boolean hasText(String text) {
        return driver.getPageSource().toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT));
    }

    protected void waitForPageReady() {
        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState")
                .equals("complete"));
    }

    protected void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center', inline:'nearest'});",
                element
        );
    }
}
