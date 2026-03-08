package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import utilities.DriverSetUp;

public class TestHomePage extends DriverSetUp {
    HomePage homePage = new HomePage();
    @Test
    public  void loadHomePage(){
        driver.get(homePage.home_url);
    }
    @Test
    public void testTitle(){
        Assert.assertEquals(driver.getTitle(), homePage.title);
    }

}
