package selenidePobedaAero;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class TicketSearchPageSelenide {

    SelenideElement fromFlyField = $("[id=\":Rlama5durm:\"]");
    SelenideElement toFlyField = $("[id=\":Rlqma5durm:\"]");
    SelenideElement inputDeparting = $("[id=\":Rlcma5durm:\"]");
    SelenideElement inputReturning = $("[id=\":Rtcma5durm:\"]");
    SelenideElement buttonSearch = $x("//button/span[text()=\"Поиск\"]");
    SelenideElement inputDataFieldError = $("div[data-failed=\"true\"] input[placeholder=\"Туда\"]");

    public TicketSearchPageSelenide fieldSelectionIsVisible() {
        fromFlyField.shouldBe(Condition.visible);
        toFlyField.shouldBe(Condition.visible);
        inputDeparting.shouldBe(Condition.visible);
        inputReturning.shouldBe(Condition.visible);
        return this;
    }

    public TicketSearchPageSelenide enterFromFly(String city) {
        fromFlyField.setValue(city).pressEnter();
        return this;
    }

    public TicketSearchPageSelenide enterToFly(String city) {
        toFlyField.setValue(city).pressEnter();
        return this;
    }

    public TicketSearchPageSelenide clickButtonSearch() {
        buttonSearch.click();
        return this;
    }

    public TicketSearchPageSelenide inputDepartingIsErrorChecked() {
        inputDataFieldError.shouldBe(Condition.visible);
        return this;
    }
}
