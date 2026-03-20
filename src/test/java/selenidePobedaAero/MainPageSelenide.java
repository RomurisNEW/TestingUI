package selenidePobedaAero;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.*;

public class MainPageSelenide {

    SelenideElement logo = $("[alt=\"«Авиакомпания «Победа», Группа «Аэрофлот»\"]");

    SelenideElement infoMenu = $x("//a[text()=\"Информация\"]");

    @Step("Проверка названия оглавления {expectedTitle}")
    public MainPageSelenide checkActualTitle (String expectedTitle){
        title().equals(expectedTitle);
        return this;
    }

    @Step("Проверка логотипа на главной странице")
    public MainPageSelenide logoIsVisible(){
        logo.shouldBe(Condition.visible);
        return this;
    }

    @Step("Проверка всплывающего меню при наведении курсора")
    public MainPageSelenide hoverInfoMenu(){
        infoMenu.hover();
        return this;
    }
}
