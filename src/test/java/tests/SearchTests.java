package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchPage;

public class SearchTests extends BaseTest {

    @Test(groups = {"smoke"})
    public void testSearchValidProduct() {

        HomePage homePage = new HomePage(driver);

        SearchPage searchPage =
                new SearchPage(driver);

        homePage.searchProduct("MacBook");

        Assert.assertTrue(
                searchPage.getSearchResultsCount() > 0
        );
    }

    @Test(groups = {"regression"})
    public void testSearchInvalidProduct() {

        HomePage homePage = new HomePage(driver);

        SearchPage searchPage =
                new SearchPage(driver);

        homePage.searchProduct("XYZ12345");

        Assert.assertTrue(
                searchPage.isNoResultsMessageDisplayed()
        );
    }
}