package org.course;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Tag;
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
    @Test
    @Tag("Placeholders")
    void checkFirstTabPlaceholders(){
        WebElement phone = driver.findElement(By.xpath("//input[@id='connection-phone']"));
        String phonePlaceholder = phone.getAttribute("placeholder");
        assertEquals("Номер телефона", phonePlaceholder);

        WebElement sum = driver.findElement(By.xpath("//input[@id='connection-sum']"));
        String sumPlaceholder = sum.getAttribute("placeholder");
        assertEquals("Сумма", sumPlaceholder);

        WebElement mail = driver.findElement(By.xpath("//input[@id='connection-email']"));
        String mailPlaceholder = mail.getAttribute("placeholder");
        assertEquals("E-mail для отправки чека", mailPlaceholder);
    }
    @Test
    @Tag("Placeholders")
    void checkSecondTabPlaceholders(){
        WebElement selectHeader = driver.findElement(By.xpath("//button[@class='select__header']"));
        selectHeader.click();
        WebElement secondTab = driver.findElement(By.xpath("//p[contains(text(),'Домашний интернет')]"));
        secondTab.click();

        WebElement phone = driver.findElement(By.xpath("//input[@id='internet-phone']"));
        String phonePlaceholder = phone.getAttribute("placeholder");
        assertEquals("Номер абонента", phonePlaceholder);

        WebElement sum = driver.findElement(By.xpath("//input[@id='internet-sum']"));
        String sumPlaceholder = sum.getAttribute("placeholder");
        assertEquals("Сумма", sumPlaceholder);

        WebElement mail = driver.findElement(By.xpath("//input[@id='internet-email']"));
        String mailPlaceholder = mail.getAttribute("placeholder");
        assertEquals("E-mail для отправки чека", mailPlaceholder);
    }
    @Test
    @Tag("Placeholders")
    void checkThirdTabPlaceholders(){
        WebElement selectHeader = driver.findElement(By.xpath("//button[@class='select__header']"));
        selectHeader.click();
        WebElement thirdTab = driver.findElement(By.xpath("//p[contains(text(),'Рассрочка')]"));
        thirdTab.click();

        WebElement phone = driver.findElement(By.xpath("//input[@id='score-instalment']"));
        String phonePlaceholder = phone.getAttribute("placeholder");
        assertEquals("Номер счета на 44", phonePlaceholder);

        WebElement sum = driver.findElement(By.xpath("//input[@id='instalment-sum']"));
        String sumPlaceholder = sum.getAttribute("placeholder");
        assertEquals("Сумма", sumPlaceholder);

        WebElement mail = driver.findElement(By.xpath("//input[@id='instalment-email']"));
        String mailPlaceholder = mail.getAttribute("placeholder");
        assertEquals("E-mail для отправки чека", mailPlaceholder);
    }
    @Test
    @Tag("Placeholders")
    void checkFourthTabPlaceholders(){
        WebElement selectHeader = driver.findElement(By.xpath("//button[@class='select__header']"));
        selectHeader.click();
        WebElement fourthTab = driver.findElement(By.xpath("//p[contains(text(),'Задолженность')]"));
        fourthTab.click();

        WebElement phone = driver.findElement(By.xpath("//input[@id='score-arrears']"));
        String phonePlaceholder = phone.getAttribute("placeholder");
        assertEquals("Номер счета на 2073", phonePlaceholder);

        WebElement sum = driver.findElement(By.xpath("//input[@id='arrears-sum']"));
        String sumPlaceholder = sum.getAttribute("placeholder");
        assertEquals("Сумма", sumPlaceholder);

        WebElement mail = driver.findElement(By.xpath("//input[@id='arrears-email']"));
        String mailPlaceholder = mail.getAttribute("placeholder");
        assertEquals("E-mail для отправки чека", mailPlaceholder);
    }
    @Test
    void paymentFrame(){
        String sum = "1";
        String number = "297777777";

        WebElement phonePlace = driver.findElement(By.xpath("//input[@id='connection-phone']"));
        phonePlace.click();
        phonePlace.sendKeys(number);

        WebElement sumPlace = driver.findElement(By.xpath("//input[@id='connection-sum']"));
        sumPlace.click();
        sumPlace.sendKeys(sum);

        WebElement continueButton = driver.findElement(By.xpath("//form[@id='pay-connection']//button[@type='submit'][contains(text(),'Продолжить')]"));
        continueButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.cssSelector("iframe.payment-widget-iframe")));

        WebElement headerSum = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".pay-description__cost")));
        assertEquals(sum + ".00 BYN", headerSum.getText().trim());

        WebElement littleBottomTextSum = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[class='card-page__agreement ng-star-inserted'] span")));
        String littleText = littleBottomTextSum.getText();
        assertTrue(littleText.contains("Оплатить " + sum + ".00 BYN"));

        WebElement buttonSum = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[type='submit'] span")));
        String buttonText = buttonSum.getText();
        assertTrue(buttonText.contains("Оплатить " + sum + ".00 BYN"));

        WebElement phoneNumber = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[class='pay-description__text'] span")));
        String phoneNumberText = phoneNumber.getText();
        assertTrue(phoneNumberText.contains(number));

        WebElement cardNumberPlaceholder = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input#cc-number + label")));
        String cardNumberPlaceholderText = cardNumberPlaceholder.getText();
        assertEquals("Номер карты", cardNumberPlaceholderText);

        WebElement validityPeriod = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".content.ng-tns-c2312288139-4")));
        String validityPeriodText = validityPeriod.getText();
        assertEquals("Срок действия", validityPeriodText);

        WebElement cvc = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".content.ng-tns-c2312288139-5")));
        String cvcText = cvc.getText();
        assertEquals("CVC", cvcText);

        WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".content.ng-tns-c2312288139-3")));
        String nameText = name.getText();
        assertEquals("Имя и фамилия на карте", nameText);

        List<WebElement> logos = driver.findElements(By.cssSelector(".cards-brands.cards-brands__container.ng-tns-c3852363610-1.ng-trigger.ng-trigger-brandsState.ng-star-inserted"));
        assertTrue(logos.size()>0);
     }

}
