package pages;

import org.openqa.selenium.By;

public class HomePage {
    public String home_url = "https://www.daraz.com.bd/";
    public String title = "Online Shopping in Bangladesh: Order Now from Daraz.com.bd";
    public By search_product_locator = By.xpath("//input[@placeholder = 'Search in Daraz']");
    public By search_product_title = By.xpath("//h1[normalize-space()='Laptop keyboard']");
    public By flash_sale_locator = By.xpath("//p[@class='hp-mod-card-title one-line-clamp']");
}
