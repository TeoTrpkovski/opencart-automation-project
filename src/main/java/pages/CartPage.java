package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By cartItems =
            By.cssSelector(".table-responsive tbody tr");

    By removeButtons =
            By.cssSelector("button[data-original-title='Remove']");

    public int getCartItemsCount() {

        return driver.findElements(cartItems).size();
    }

    public void removeItemByIndex(int index) {

        driver.findElements(removeButtons)
                .get(index)
                .click();
    }
}