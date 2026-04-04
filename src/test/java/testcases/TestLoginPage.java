package testcases;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.Credentials;
import pages.HomePage;
import pages.LoginPage;
import utilities.DriverSetUp;
import java.time.Duration;
import java.util.Objects;


public class TestLoginPage extends DriverSetUp {
    LoginPage loginPage = new LoginPage();
    Credentials credentials = new Credentials();
    HomePage homePage = new HomePage();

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
        // going to password tab locator
        driver.findElement(loginPage.password_tab_locator).click();
        driver.findElement(loginPage.email_field_locator).sendKeys(credentials.getEmailPhone());
        driver.findElement(loginPage.password_field_locator).sendKeys(credentials.getPassword());
        driver.findElement(loginPage.login_btn_locator).click();
        WebElement verifyBoxCloseElement = driver.findElement(loginPage.verification_modal_box_close);
        if(verifyBoxCloseElement.isDisplayed()){
            driver.findElement(loginPage.verification_modal_box_close).click();
            driver.findElement(loginPage.login_btn_locator).click();
            // Navigate to member login page If still showing modal Like robot or network error
            driver.navigate().to(loginPage.member_login_page);
            System.out.println(driver.getCurrentUrl());
        }
        if (Objects.equals(driver.getCurrentUrl(), loginPage.member_login_page)){
            driver.findElement(loginPage.member_Email_locator).sendKeys(credentials.getEmailPhone());
            driver.findElement(loginPage.member_Passowrd_Locator).sendKeys(credentials.getPassword());
            driver.findElement(loginPage.member_Login_Locator).click();
        }
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.presenceOfElementLocated(loginPage.toast_message_locator));
//        Thread.sleep(4000);

    }
    @Test
    public void testSearchProduct() throws InterruptedException {
        WebElement searchField = driver.findElement(homePage.search_product_locator);
        searchField.sendKeys("Laptop Keyboard", Keys.ENTER);
//        WebDriverWait productVisibleWait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        productVisibleWait.until(ExpectedConditions.textToBePresentInElementLocated(homePage.search_product_title, "Laptop Keyboard"));
        Thread.sleep(2000);
//        searchField.clear();


    }
    @Test
    public void testLoginPageUserName(){
        Assert.assertTrue(driver.findElement(loginPage.user_name_locator).isDisplayed());

    }



}
