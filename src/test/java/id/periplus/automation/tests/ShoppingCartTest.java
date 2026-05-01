package id.periplus.automation.tests;

import id.periplus.automation.config.TestConfig;
import id.periplus.automation.core.BaseTest;
import id.periplus.automation.pages.CartPage;
import id.periplus.automation.pages.HomePage;
import id.periplus.automation.pages.ProductDetailPage;
import id.periplus.automation.pages.SearchResultPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ShoppingCartTest extends BaseTest {
    @Test(description = "Login, search product, add product to cart, and verify cart content")
    public void addOneProductToCart() {
        HomePage homePage = new HomePage(driver).open();

        homePage
                .goToLoginPage()
                .loginAs(TestConfig.email(), TestConfig.password());

        SearchResultPage searchResultPage = new HomePage(driver).searchProduct(TestConfig.searchKeyword());
        ProductDetailPage productDetailPage = searchResultPage.openFirstProduct();

        String productName = productDetailPage.productName();
        CartPage cartPage = productDetailPage.addToCart().open();

        Assert.assertTrue(cartPage.hasAnyCartItem(), "Cart seharusnya memiliki minimal satu produk.");
        Assert.assertTrue(cartPage.hasProduct(productName), "Produk yang ditambahkan tidak ditemukan di cart: " + productName);
    }
}
