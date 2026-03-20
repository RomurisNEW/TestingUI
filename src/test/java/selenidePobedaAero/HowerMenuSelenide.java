package selenidePobedaAero;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class HowerMenuSelenide {

    SelenideElement headerPreparation = $("[href=\"/information#flight\"]");
    SelenideElement usefulInformation = $("[href=\"/information#useful\"]");
    SelenideElement infoCompany = $("[href=\"/information#company\"]");

    @Step("Проверка наличия оглавлений в всплывающем меню")
    public void infoHoverIsVisible(){
        headerPreparation.shouldBe(Condition.visible);
        usefulInformation.shouldBe(Condition.visible);
        infoCompany.shouldBe(Condition.visible);
    }
}
