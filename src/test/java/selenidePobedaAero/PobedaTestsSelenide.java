package selenidePobedaAero;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;

@Epic("Тестирование сайта ПобедаАэро")
public class PobedaTestsSelenide {
    MainPageSelenide mainPageSelenide = new MainPageSelenide();
    HowerMenuSelenide howerMenuSelenide = new HowerMenuSelenide();
    TicketSearchPageSelenide ticketSearchPageSelenide = new TicketSearchPageSelenide();
    BookingManagementPageSelenide bookingManagementPageSelenide = new BookingManagementPageSelenide();

    String expectedTitle = "Авиакомпания «Победа» - " +
            "купить авиабилеты онлайн, дешёвые билеты на самолёт, прямые и трансферные рейсы с пересадками";

    @BeforeEach
    public void setup() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true));
        open("https://www.flypobeda.ru/");
    }

    @Feature("Test 1")
    @Description("Тест_1 всплывающее окно на главной странице перевозчика Победа")
    @DisplayName("Задание 1. Проверка всплывающего окна ПобедаАэро")
    @Test
    public void testPopupWindow() {
        mainPageSelenide.checkActualTitle(expectedTitle)
                .logoIsVisible()
                .hoverInfoMenu();

        howerMenuSelenide.infoHoverIsVisible();
    }

    @Feature("Test 2")
    @Description("Тест_2 проверяет поиск самолетов на сайте перевозчика Победа")
    @DisplayName("Задание 2. Инициализация поиска на сайте ПобедаАэро")
    @Test
    public void testInitSearch() {
        mainPageSelenide.checkActualTitle(expectedTitle)
                .logoIsVisible()
                .hoverInfoMenu();

        ticketSearchPageSelenide.fieldSelectionIsVisible()
                .enterFromFly("Москва")
                .enterToFly("Санкт-Петербург")
                .clickButtonSearch()
                .inputDepartingIsErrorChecked();
    }

    @Feature("Test 3")
    @Description("Тест_3 проверяет результаты поиска и бронирования билетов по Фамилии и номеру билета")
    @DisplayName("Задание 3. Провера результатов поиска и бронирования ПобедаАэро")
    @Test
    public void testCheckResultBookingSearch() {
        mainPageSelenide.checkActualTitle(expectedTitle)
                .logoIsVisible()
                .hoverInfoMenu();

        bookingManagementPageSelenide.openBookingPage()
                .setFieldsBookingAndSearch("Qwerty", "XXXXXX")
                .searchOrder()
                .checkMessageWithError();
    }
}
