package singleСhecks;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import static org.awaitility.Awaitility.with;

public class CheckPobedaAero {

    WebDriver driver;
    WebDriverWait waitDriver;

    @BeforeEach
    public void startBrowser() {
//        System.setProperty("webdriver.chrome.driver", "/Users/RGrishin/Downloads/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().deleteAllCookies();
        driver.manage().window().setSize(new Dimension(1920, 1080));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        waitDriver = new WebDriverWait(driver, Duration.ofSeconds(10));

//      driver.get("https://www.google.com/");
//      driver.get("https://ya.ru/");

        driver.get("https://www.flypobeda.ru/");
    }

    @AfterEach
    public void closeBrowser() {
        driver.quit();
    }

    public static void waitVisibleElement(WebElement we) {
        with()
                .pollDelay(500, TimeUnit.MICROSECONDS)
                .atMost(200, TimeUnit.SECONDS)
                .until(we::isDisplayed);
    }

    @Test
    public void checkPobedaAeroSite(){

//        Для Google
//        driver.findElement(By.cssSelector("[aria-label=\"Найти\"]")).click();
//        driver.findElement(By.cssSelector("[aria-label=\"Найти\"]")).sendKeys("Сайт компании Победа");
//        driver.findElement(By.cssSelector("[aria-label=\"Найти\"]")).sendKeys(Keys.ENTER);
//        driver.findElement(By.xpath("[href=\"https://www.flypobeda.ru/\"] " +
//                "[id=\"_9fSvadCKK8eg5NoPk7GH6AU_47\"]")).click();

//        Для Яндекс
//        driver.findElement(By.cssSelector("[id=\"text\"]")).click();
//        driver.findElement(By.cssSelector("[id=\"text\"]")).sendKeys("Сайт компании Победа");
//        driver.findElement(By.cssSelector("[id=\"text\"]")).sendKeys(Keys.ENTER);
//        driver.findElement(By.xpath("//a/h2/span/b[text()=\"Победа\"]")).click();

        WebElement text = driver.findElement(By.xpath("//div[1][text()=\"Полетели в Калининград!\"]"));
        waitVisibleElement(text);
        Assertions.assertEquals("Полетели в Калининград!", text.getText().trim());

        driver.findElement(By.xpath("//div[2]/button[1][text()=\"РУС\"]")).click();
        driver.findElement(By.xpath("//div[2][text()=\"English\"]")).click();

        waitDriver.until(ExpectedConditions
                .textToBePresentInElementLocated
                        (By.xpath("//button[1]/div/span[2][text()=\"Ticket search\"]"),
                                "Ticket search"));
        Assertions.assertEquals("Ticket search",
                driver.findElement(By.xpath("//button[1]/div/span[2][text()=\"Ticket search\"]")).getText());
        Assertions.assertEquals("Online check-in",
                driver.findElement(By.xpath("//button[2]/div/span[2][text()=\"Online check-in\"]")).getText());
        Assertions.assertEquals("Manage my booking",
                driver.findElement(By.xpath("//button[3]/div/span[2][text()=\"Manage my booking\"]")).getText());
    }
}
