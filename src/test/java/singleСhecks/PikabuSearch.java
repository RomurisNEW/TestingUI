package singleСhecks;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class PikabuSearch {

    WebDriver driver;

    @BeforeEach
    public void openBrowser() {
//        System.setProperty("webdriver.chrome.driver", "/Users/RGrishin/Downloads/chromedriver.exe");
        driver = new ChromeDriver();

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterEach
    public void closeBrowser(){
        driver.quit();
    }

    @Test
    public void pikabuSearchAndLogin(){

        driver.get("https://pikabu.ru/");

        Assertions.assertEquals("https://pikabu.ru/", driver.getCurrentUrl());
        Assertions.assertEquals(driver.getTitle(), "Горячее – самые интересные и обсуждаемые посты | Пикабу");

        driver.findElement(By.cssSelector(".header-right-menu__login-button")).click();
        Assertions.assertTrue(driver.findElement(By.cssSelector(".popup [id=\"signin-form\"]")).isDisplayed());
        Assertions.assertTrue(driver.findElement(By.cssSelector(".popup #signin-form input[name=\"username\"]")).isDisplayed());
        Assertions.assertTrue(driver.findElement(By.cssSelector(".popup #signin-form input[name=\"password\"]")).isDisplayed());
        Assertions.assertTrue(driver.findElement(By.cssSelector(".popup .button_width_100 .button__title")).isDisplayed());

        driver.findElement(By.cssSelector(".popup #signin-form input[name=\"username\"]")).click();
        driver.findElement(By.cssSelector(".popup #signin-form input[name=\"username\"]")).sendKeys("Qwerty");
        driver.findElement(By.cssSelector(".popup #signin-form input[name=\"password\"]")).click();
        driver.findElement(By.cssSelector(".popup #signin-form input[name=\"password\"]")).sendKeys("Qwerty");

        driver.findElement(By.cssSelector(".popup .button_width_100 .button__title")).click();

        String errorText = driver.findElement(By.cssSelector(".popup .auth__error_top")).getText();
        if (!errorText.isEmpty()) {
            Assertions.assertEquals("Ошибка. Вы ввели неверные данные авторизации",
                    errorText);
        } else {

            String textWarning = driver.findElement(By.cssSelector("#title-v-0")).getText();
            Assertions.assertEquals("Подтвердите, что вы не робот!", textWarning.trim());
        }
    }
}
