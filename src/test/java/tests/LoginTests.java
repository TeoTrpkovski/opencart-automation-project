package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTests extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                {"trpkovskiteo@gmail.com", "Test123"}
        };
    }

    @Test(dataProvider = "loginData", groups = {"smoke"})
    public void testValidLogin(String email, String password) {

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        homePage.navigateToLogin();

        loginPage.login(email, password);

        // validation (OpenCart usually shows "My Account" or account page content)
        boolean loggedIn = driver.getPageSource().contains("My Account");

        Assert.assertTrue(loggedIn, "Login failed - My Account not found");
    }
}