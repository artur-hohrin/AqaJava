package org.course.pages;

import org.course.utils.DriverSingleton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage {
    private WebDriver driver;

    private By cartPageItems = By.cssSelector(".accordion__list");
    private By cartSinglePrice = By.cssSelector("div[class*='red-price']");
    private By productName = By.cssSelector("span.good-info__good-name");

    public CartPage(){
        this.driver = DriverSingleton.getDriver();
    }

    private List<WebElement> cards(){
        return driver.findElements(cartPageItems);
    }

    public String getSinglePrice(int index){
       return cards().get(index).findElement(cartSinglePrice).getText().trim();
    }

    public String getProductName(int index){
        return cards().get(index).findElement(productName).getText().trim();
    }
}
