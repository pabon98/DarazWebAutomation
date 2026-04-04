package pages;

import org.openqa.selenium.By;

public class LoginPage {
    public By login_page_locator = By.xpath("//a[normalize-space()='Login']");
    // Password tab locators
    public By password_tab_locator = By.xpath("//div[text() = 'Password']");
    public By email_field_locator = By.xpath("//input[@placeholder = 'Please enter your Phone or Email']");
    public By password_field_locator = By.xpath("//input[@placeholder = 'Please enter your password']");
    public By login_btn_locator = By.xpath("//div[@class= 'iweb-button-mask']");

    // Phone Number tab locators
    public By phoneNumberTab_locator = By.xpath("//div[text()='Phone Number']");
    public By Phone_Number_inputField_Locator = By.xpath("//input[@placeholder= 'Please enter your phone number']");
    public By sendCodeViaSms_btn_locator = By.xpath("//button[.//div[contains(text(), 'Send code via SMS')]]");

    // Common Locators
    public By toast_message_locator = By.xpath("//div[@class= 'iweb-toast-wrap']");
    public By toast_message_mobile_locator = By.xpath("//div[contains(text(),'Please enter a valid phone number')]");

    // UserName Locator
    public By user_name_locator = By.xpath("//span[@id='myAccountTrigger']");

    // If verification shows
    public By verification_modal_box_close = By.xpath("//div[@class='baxia-dialog-close']");
    public By verification_box_text = By.xpath("//div[@class= 'warnning-text']");
    public By slider_btn_locator = By.xpath("//span[@id='nc_1_n1z']");

    // member login Page locators
    public String member_login_page = "https://member.daraz.com.bd/user/login";
    public By member_Email_locator = By.xpath("//input[@placeholder='Please enter your Phone Number or Email']");
    public By member_Passowrd_Locator = By.xpath("//input[@placeholder='Please enter your password']");
    public By member_Login_Locator = By.xpath("//button[normalize-space()='LOGIN']");



}
