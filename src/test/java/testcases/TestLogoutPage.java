package testcases;

import org.testng.annotations.Test;
import pages.LogoutPage;
import utilities.DriverSetUp;

public class TestLogoutPage extends DriverSetUp {
    LogoutPage logoutPage = new LogoutPage();
    @Test
    public void logOutUser() throws InterruptedException {
        driver.findElement(logoutPage.myAccount_locator).click();
        Thread.sleep(2000);
        driver.findElement(logoutPage.logout_locator).click();
    }
}
