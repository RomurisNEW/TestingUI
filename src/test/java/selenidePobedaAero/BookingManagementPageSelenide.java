package selenidePobedaAero;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;

public class BookingManagementPageSelenide {

    SelenideElement bookingMenu = $("[href=\"/services/booking-management\"]");
    SelenideElement lastNameClient = $("[placeholder=\"Фамилия клиента\"]");
    SelenideElement numberBooking = $("[placeholder=\"Номер бронирования или билета\"]");
    SelenideElement buttonSearch = $x("//button/span[text()=\"Поиск\"]");
    SelenideElement checkBoxAccept = $x("//p/label/wrap");
    SelenideElement buttonOrderSearch = $(".btn_formSearch");
    SelenideElement messageError = $("[ng-if=\"vm.errorMessage\"][class=\"message_error\"]");

    public BookingManagementPageSelenide openBookingPage() {
        bookingMenu.shouldBe(Condition.visible)
                .scrollIntoView(true)
                .click();
        return this;
    }

    public BookingManagementPageSelenide setFieldsBookingAndSearch(String lastName, String numberTicket) {
        lastNameClient.shouldBe(Condition.visible).setValue(lastName);
        numberBooking.shouldBe(Condition.visible).setValue(numberTicket);
        buttonSearch.click();

        switchTo().window(1);
        return this;
    }

    public BookingManagementPageSelenide searchOrder() {
        checkBoxAccept.shouldBe(Condition.visible, Duration.ofSeconds(100)).click();
        buttonOrderSearch.click();
        return this;
    }

    public BookingManagementPageSelenide checkMessageWithError(){
        messageError.shouldBe(Condition.visible, Duration.ofSeconds(100));
        return this;
    }
}
