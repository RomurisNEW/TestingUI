package selenidePobedaAero;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;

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
        open("https://www.flypobeda.ru/");
    }

    @DisplayName("Задание 1. Проверка всплывающего окна ПобедаАэро")
    @Test
    public void testPopupWindow() {
        mainPageSelenide.checkActualTitle(expectedTitle)
                .logoIsVisible()
                .hoverInfoMenu();

        howerMenuSelenide.infoHoverIsVisible();
    }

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
