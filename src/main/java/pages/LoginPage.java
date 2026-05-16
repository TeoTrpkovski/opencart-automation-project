package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    By emailField = By.id("input-email");

    By passwordField = By.id("input-password");

    By loginButton = By.cssSelector("input.btn-primary");

    public void login(String email, String password) {

        driver.findElement(emailField).sendKeys(email);

        driver.findElement(passwordField).sendKeys(password);

        driver.findElement(loginButton).click();
    }
}
