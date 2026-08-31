package org.course.pages;

import org.course.utils.DriverSingleton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class MainPage {
    private WebDriver driver;

    private By mainPageItems = By.xpath("//div[@class='main-page__content main-page__content-wrapper--snippet-rate-wallet']");
    private By addToCartButton = By.cssSelector("[data-testid='order-button']");
    private By goToCartButton = By.cssSelector("[data-testid='basket-header']");
    private By productName = By.cssSelector("[data-testid='product-card-link']");
    private By productPrice = By.cssSelector("ins[class*='colors_danger']");


    public MainPage(){
        this.driver = DriverSingleton.getDriver();
    }

    public void openMainPage(){
        driver.get("https://www.wildberries.ru/");
    }

    private List<WebElement> cards(){
        return driver.findElements(mainPageItems);
    }

    public void addProductToCart(int index){
        cards().get(index).findElement(addToCartButton).click();
    }

    public String getProductName(int index){
        return cards().get(index).findElement(productName).getText().trim();
    }

    public String getProductPrice(int index){
        return cards().get(index).findElement(productPrice).getText().trim();
    }

    public CartPage goToCart(){
        driver.findElement(goToCartButton).click();
        return new CartPage();
    }
}
