package org.course;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import java.util.List;


public class Tests {
    static WebDriver driver;

    @BeforeAll
    static void beforeAll(){
        System.setProperty("webdriver.chrome.driver", "src/main/resources/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://www.mts.by/");
        WebElement cookies = driver.findElement(By.xpath("//button[@id='cookie-agree']"));
        cookies.click();
    }
    @Test
    void checkTitle(){
        WebElement block = driver.findElement(By.xpath("//div[@class='pay__wrapper']/h2"));
        String title = block.getText();
        assertEquals("ОНЛАЙН ПОПОЛНЕНИЕ\nБЕЗ КОМИССИИ", title, "Название блока не совпадает!");

    }
    @Test
    void checkLogos(){
        List<WebElement> logos = driver.findElements(By.xpath("//div[@class='pay__partners']//ul/li"));
        assertTrue(logos.size()>0);
        System.out.println(logos.size());
    }
    @Test
    void link(){
        WebElement link = driver.findElement(By.xpath("//a[contains(text(),'Подробнее о сервисе')]"));
        link.click();
        String afterLink = driver.getCurrentUrl();
        assertTrue(afterLink.contains("poryadok-oplaty-i-bezopasnost-internet-platezhey"));
        driver.navigate().back();
    }
    @Test
    void pay(){
        WebElement phone = driver.findElement(By.xpath("//input[@id='connection-phone']"));
        phone.click();
        phone.sendKeys("297777777");
        WebElement sum = driver.findElement(By.xpath("//input[@id='connection-sum']"));
        sum.click();
        sum.sendKeys("1");
        WebElement continueButton = driver.findElement(By.xpath("//form[@id='pay-connection']//button[@type='submit'][contains(text(),'Продолжить')]"));
        continueButton.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//iframe[contains(@src, 'bepaid') or contains(@class, 'iframe')]")));
        WebElement body = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
        assertTrue(body.isDisplayed());
    }
}
