package testcases;

import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import utilities.DriverSetUp;

import java.time.Duration;

public class TestHomePage extends DriverSetUp {
    HomePage homePage = new HomePage();
    @Test
    public  void loadHomePage(){
        driver.get(homePage.home_url);
    }
    @Test
    public void testSearchProduct() {
     driver.findElement(homePage.search_product_locator).sendKeys("Laptop Keyboard", Keys.ENTER);
        WebDriverWait productVisibleWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        productVisibleWait.until(ExpectedConditions.textToBePresentInElementLocated(homePage.search_product_title, "Laptop Keyboard"));
    }
    @Test
    public void testTitle(){
        Assert.assertEquals(driver.getTitle(), homePage.title);
    }

}
