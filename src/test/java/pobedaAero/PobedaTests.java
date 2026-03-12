package pobedaAero;

import org.junit.jupiter.api.*;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class PobedaTests {
    String driverPath = "/Users/RGrishin/Downloads/chromedriver.exe";
    WebDriver driver;
    MainPage mainPage;
    HowerMenu menuItems;
    TicketSearchPage ticketSearchPage;

    String expectedTitle = "Авиакомпания «Победа» - " +
            "купить авиабилеты онлайн, дешёвые билеты на самолёт, прямые и трансферные рейсы с пересадками";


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

    @DisplayName("Задание 1. Проверка всплывающего окна ПобедаАэро")
    @Test
    public void testPopupWindow(){
        mainPage = new MainPage(driver);
        menuItems = new HowerMenu(driver);

        Assertions.assertEquals(expectedTitle, mainPage.checkActualTitle());
        Assertions.assertTrue(mainPage.logoIsDisplayed());

        mainPage.hoverInfoMenu();
        Assertions.assertTrue(menuItems.infoHoverIsDisplayed());
    }

    @DisplayName("Задание 2. Инициализация поиска на сайте ПобедаАэро")
    @Test
    public void testInitSearch(){
        mainPage = new MainPage(driver);
        ticketSearchPage = new TicketSearchPage(driver);

        Assertions.assertEquals(expectedTitle, mainPage.checkActualTitle());
        Assertions.assertTrue(mainPage.logoIsDisplayed());

        Assertions.assertTrue(ticketSearchPage.fieldSelectionIsDisplayed());

        ticketSearchPage.enterFromFly("Москва");
        ticketSearchPage.enterToFly("Сантк-Петербург");
        ticketSearchPage.clickButtonSearch();
        Assertions.assertTrue(ticketSearchPage.inputDepartingIsErrorDisplayed());
    }
}
