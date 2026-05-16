package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegisterPage;

public class RegistrationTests extends BaseTest {

    @DataProvider(name = "registrationData")
    public Object[][] registrationData() {

        return new Object[][]{
                {
                        "Teo",
                        "Test",
                        "test" + System.currentTimeMillis() + "@mail.com",
                        "070123123",
                        "Password123"
                }
        };
    }

    @Test(groups = {"smoke"}, dataProvider = "registrationData")
    public void testSuccessfulRegistration(
            String firstName,
            String lastName,
            String email,
            String phone,
            String password) {

        HomePage homePage = new HomePage(driver);

        RegisterPage registerPage =
                new RegisterPage(driver);

        homePage.navigateToRegister();

        registerPage.registerUser(
                firstName,
                lastName,
                email,
                phone,
                password
        );

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("Your Account Has Been Created")
        );
    }
}