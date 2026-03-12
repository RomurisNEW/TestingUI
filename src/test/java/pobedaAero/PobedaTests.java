package pobedaAero;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class PobedaTests {
    String driverPath = "/Users/RGrishin/Downloads/chromedriver.exe";
    WebDriver driver;
    MainPage mainPage;
    HowerMenu menuItems;

    @BeforeEach
    public void setup(){
        System.setProperty("webdriver.chrome.driver", driverPath);
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1920, 1080));

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.flypobeda.ru/");
    }

    @AfterEach
    public void closeBrowser() {
        driver.quit();
    }

    @Test
    public void testPopupWindow(){
        mainPage = new MainPage(driver);
        menuItems = new HowerMenu(driver);

        String expectedTitle = "Авиакомпания «Победа» - " +
                "купить авиабилеты онлайн, дешёвые билеты на самолёт, прямые и трансферные рейсы с пересадками";

        Assertions.assertEquals(expectedTitle, mainPage.checkActualTitle());
        Assertions.assertTrue(mainPage.logoIsDisplayed());

        mainPage.hoverInfoMenu();
        Assertions.assertTrue(menuItems.infoHoverIsDisplayed());
    }
}
