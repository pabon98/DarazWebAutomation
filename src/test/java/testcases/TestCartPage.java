package testcases;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import pages.CartPage;
import utilities.DriverSetUp;

public class TestCartPage extends DriverSetUp {
    CartPage cartPage = new CartPage();

    @Test
    public void loadCartPage(){
        driver.get(cartPage.cartPage_url);
    }

    @Test
    public void goToCartProduct() throws InterruptedException {
        Actions actions = new Actions(driver);
        WebElement keyboardElement = driver.findElement(cartPage.mechanic_keyboard_locator);
        actions.moveToElement(keyboardElement).build().perform();
        Thread.sleep(2000);
        actions.click(keyboardElement).build().perform();
    }

}
