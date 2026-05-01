package id.periplus.automation.pages;

import id.periplus.automation.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        openPath("/account/Login");
        return this;
    }

    public HomePage loginAs(String email, String password) {
        WebElement emailInput = firstVisible(
                By.cssSelector("input[type='email']"),
                By.cssSelector("input[name='email']"),
                By.cssSelector("input[name='username']"),
                By.xpath("//input[contains(translate(@placeholder,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'email')]")
        );

        WebElement passwordInput = firstVisible(
                By.cssSelector("input[type='password']"),
                By.cssSelector("input[name='password']"),
                By.cssSelector("input[name='pass']")
        );

        type(emailInput, email);
        type(passwordInput, password);

        try {
            WebElement loginButton = firstClickable(
                    By.cssSelector("button[type='submit']"),
                    By.cssSelector("input[type='submit']"),
                    By.xpath("//button[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'login')]"),
                    By.xpath("//input[contains(translate(@value,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'login')]")
            );
            click(loginButton);
        } catch (RuntimeException ignored) {
            passwordInput.sendKeys(Keys.ENTER);
            waitForPageReady();
        }

        return new HomePage(driver);
    }
}
