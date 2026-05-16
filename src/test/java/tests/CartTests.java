package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class CartTests extends BaseTest {

    @Test(groups = {"smoke"})
    public void testAddToCart() {

        HomePage homePage = new HomePage(driver);

        SearchPage searchPage =
                new SearchPage(driver);

        ProductPage productPage =
                new ProductPage(driver);

        homePage.searchProduct("MacBook");

        searchPage.clickProductByIndex(0);

        productPage.addToCart();

        Assert.assertTrue(
                productPage.isSuccessMessageDisplayed()
        );
    }
}