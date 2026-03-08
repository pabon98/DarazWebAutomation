package testcases;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.Credentials;
import pages.LoginPage;
import utilities.DriverSetUp;
import java.time.Duration;


public class TestLoginPage extends DriverSetUp {
    LoginPage loginPage = new LoginPage();
    Credentials credentials = new Credentials();

    @Test
    public void LoadLoginPage() throws InterruptedException {
        driver.findElement(loginPage.login_page_locator).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }
    @Test
    public void signInWithInvalidCredentials() throws InterruptedException {
        driver.findElement(loginPage.password_tab_locator).click();
        driver.findElement(loginPage.email_field_locator).sendKeys("hasinanjumpabon@gmail.com");
        Thread.sleep(1000);
        driver.findElement(loginPage.password_field_locator).sendKeys("123456");
        Thread.sleep(1000);
        driver.findElement(loginPage.login_btn_locator).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(loginPage.toast_message_locator));
        Thread.sleep(2000);
    }

    @Test
    public void signInWithInvalidPhoneNumber() throws InterruptedException {
        // Going to Phone tab
        driver.findElement(loginPage.phoneNumberTab_locator).click();
        Thread.sleep(2000);
        driver.findElement(loginPage.Phone_Number_inputField_Locator).sendKeys("0123456");
        driver.findElement(loginPage.sendCodeViaSms_btn_locator).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(loginPage.toast_message_mobile_locator));
        Thread.sleep(2000);

    }

    @Test
    public void signInWithValidCredentials() throws InterruptedException {
        driver.findElement(loginPage.password_tab_locator).click();
        driver.findElement(loginPage.email_field_locator).sendKeys(credentials.getEmailPhone());
        Thread.sleep(1000);
        driver.findElement(loginPage.password_field_locator).sendKeys(credentials.getPassword());
        Thread.sleep(1000);
        driver.findElement(loginPage.login_btn_locator).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(loginPage.toast_message_locator));
        Thread.sleep(2000);

    }

    @Test
    public void testLoginPageUserName(){
        Assert.assertTrue(driver.findElement(loginPage.user_name_locator).isDisplayed());

    }

}
