package selenidePobedaAero;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class TicketSearchPageSelenide {

    SelenideElement fromFlyField = $("[id=\":Rlama5durm:\"]");
    SelenideElement toFlyField = $("[id=\":Rlqma5durm:\"]");
    SelenideElement inputDeparting = $("[id=\":Rlcma5durm:\"]");
    SelenideElement inputReturning = $("[id=\":Rtcma5durm:\"]");
    SelenideElement buttonSearch = $x("//button/span[text()=\"Поиск\"]");
    SelenideElement inputDataFieldError = $("div[data-failed=\"true\"] input[placeholder=\"Туда\"]");

    @Step("Проверка видимости полей для поиска перелетов")
    public TicketSearchPageSelenide fieldSelectionIsVisible() {
        fromFlyField.shouldBe(Condition.visible);
        toFlyField.shouldBe(Condition.visible);
        inputDeparting.shouldBe(Condition.visible);
        inputReturning.shouldBe(Condition.visible);
        return this;
    }

    @Step("Ввод города отправления - {city} и нажатие Enter")
    public TicketSearchPageSelenide enterFromFly(String city) {
        fromFlyField.shouldBe(Condition.visible).setValue(city).pressEnter();
        return this;
    }

    @Step("Ввод города прилета - {city} и нажатие Enter")
    public TicketSearchPageSelenide enterToFly(String city) {
        toFlyField.shouldBe(Condition.visible).setValue(city).pressEnter();
        return this;
    }

    @Step("Нажатие кнопки поиска перелета")
    public TicketSearchPageSelenide clickButtonSearch() {
        buttonSearch.shouldBe(Condition.visible).click();
        return this;
    }

    @Step("Проверка ошибки поиска перелат, выделение даты отправления красной обводкой")
    public TicketSearchPageSelenide inputDepartingIsErrorChecked() {
        inputDataFieldError.shouldBe(Condition.visible);
        return this;
    }
}
